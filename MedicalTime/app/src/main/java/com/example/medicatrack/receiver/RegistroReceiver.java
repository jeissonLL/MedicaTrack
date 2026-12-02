package com.example.medicatrack.receiver;

import android.Manifest;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;


import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import com.example.medicatrack.MainActivity;
import com.example.medicatrack.R;
import com.example.medicatrack.model.Medicamento;

import com.example.medicatrack.model.Registro;
import com.example.medicatrack.model.enums.RegistroEstado;
import com.example.medicatrack.repo.MedicamentoRepository;
import com.example.medicatrack.repo.RegistroRepository;
import com.example.medicatrack.service.MedicamentoService;
import com.example.medicatrack.utilities.ResourcesUtility;

import java.util.UUID;


public class RegistroReceiver extends BroadcastReceiver {

    public static final String NOTIFICAR = "com.example.medicatrack.receiver.EVENTO_NOTIFICAR";
    public static final String REGISTRAR_TOMADO = "com.example.medicatrack.receiver.EVENTO_REGISTRAR_TOMADO";
    public static final String REGISTRAR_NO_TOMADO = "com.example.medicatrack.receiver.EVENTO_REGISTRAR_NO_TOMADO";

    public static final String REGISTRAR_PENDIENTE = "com.example.medicatrack.receiver.EVENTO_REGISTRAR_PENDIENTE";

    public static final String REGISTRAR = "com.example.medicatrack.receiver.EVENTO_REGISTRAR";
    public static final String NUEVA_ALARMA = "com.example.medicatrack.receiver.EVENTO_NUEVA_ALARMA";


    @Override
    public void onReceive(Context context, Intent intent) {

        switch (intent.getAction()) {
            case NOTIFICAR: {
                Medicamento medicamento = intent.getExtras().getParcelable("Medicamento");

                // Ver si esta en la bd (no fue eliminado)
                MedicamentoRepository.getInstance(context).getById(medicamento.getId(), ((result, value) -> {
                    if(result && value != null)
                    {
                        Registro registro = intent.getExtras().getParcelable("Registro");

                        // Notificacion
                        String CHANNEL_ID = context.getString(R.string.channel_id);
                        int _id = UUID.randomUUID().hashCode();

                        int requestCodeActivity = UUID.randomUUID().hashCode();
                        int requestCodeServiceTomado = UUID.randomUUID().hashCode();
                        int requestCodeServiceNoTomado = UUID.randomUUID().hashCode();
                        //Todos los requestCode deben ser distintos para que no se sobreescriban mutuamente

                        // Actividad de destino
                        Intent destinoAct = new Intent(context, MainActivity.class); // CAMBIAR POR LA QUE HAYA CREADO EL EZE
                        destinoAct.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        destinoAct.setAction(REGISTRAR); // Con esta action se va a preguntar por el intent
                        destinoAct.putExtra("Medicamento", medicamento); // Se pasa el medicamento a registrar
                        destinoAct.putExtra("Registro", registro); // Se pasa el registro

                        PendingIntent pendingIntentAct = PendingIntent.getActivity(context, requestCodeActivity, destinoAct, PendingIntent.FLAG_IMMUTABLE);
                        // ---------------------

                        // MODIFICO EL REGISTRO PENDIENTE A POSPUESTO (todavia no se confirmo ni cancelo)
                        registro.setEstado(RegistroEstado.POSPUESTO);
                        RegistroRepository.getInstance(context).update(registro, resultado -> {
                            if (resultado)
                                System.out.println("Registro (estado = POSPUESTO) actualizado para el medicamento " + medicamento.getNombre());
                        });
                        // ---------------------------

                        // Para el boton de TOMADO
                        Intent btnTomado = new Intent(context, MedicamentoService.class);
                        btnTomado.setAction(REGISTRAR_TOMADO);
                        btnTomado.putExtra("Registro", registro); // Se pasa el registro creado

                        btnTomado.putExtra("idNot", _id);
                        PendingIntent piBtnTomado = PendingIntent.getService(context, requestCodeServiceTomado, btnTomado, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
                        // ---------------------

                        // Para el boton de NO TOMADO
                        Intent btnNoTomado = new Intent(context, MedicamentoService.class);
                        btnNoTomado.setAction(REGISTRAR_NO_TOMADO);
                        btnNoTomado.putExtra("Registro", registro); // Se pasa el registro creado

                        btnNoTomado.putExtra("idNot", _id);
                        PendingIntent piBtnNoTomado = PendingIntent.getService(context, requestCodeServiceNoTomado, btnNoTomado, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
                        // ---------------------

                        // Crear notificacion
                        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                                .setSmallIcon(R.drawable.pastillas_default)
                                .setLargeIcon(getImageMed(medicamento, context))
                                .setContentTitle("Recordatorio")
                                .setContentText("Debes consumir: " + medicamento.getNombre() + " • " + medicamento.getConcentracion() + " " + ResourcesUtility.enumToText(medicamento.getUnidad()))
                                .setAutoCancel(true)
                                .setPriority(NotificationCompat.PRIORITY_HIGH)
                                .setContentIntent(pendingIntentAct)
                                .addAction(R.drawable.pastillas_default, "Tomado", piBtnTomado)
                                .addAction(R.drawable.pastillas_default, "No tomado", piBtnNoTomado);
                        NotificationManagerCompat notificationManagerCompat = NotificationManagerCompat.from(context);

                        // ---------------------------
                        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                            // TODO: Consider calling
                            //    ActivityCompat#requestPermissions
                            // here to request the missing permissions, and then overriding
                            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                            //                                          int[] grantResults)
                            // to handle the case where the user grants the permission. See the documentation
                            // for ActivityCompat#requestPermissions for more details.
                            return;
                        }
                        notificationManagerCompat.notify(_id, builder.build()); // el UUID.randomUUID().hashCode() es para que coloque distintos id, y se agrupen las notificaciones
                        // ---------------------

                        // Crear siguiente alarma
                        Intent intentAlarma = new Intent(context, MedicamentoService.class);
                        intentAlarma.setAction(NUEVA_ALARMA);
                        intentAlarma.putExtra("Medicamento", medicamento);
                        context.startService(intentAlarma);
                        // ---------------------
                    }
                }));

            }
            break;
            case Intent.ACTION_BOOT_COMPLETED:
            {
                // Cuando el dispositivo se termine de encender, hay que reestablecer todas las alarmas (porque se borran)
                // TODO
            }
            break;
        }
    }

    private Bitmap getImageMed(Medicamento medicamento, Context context) {

        int img = 0;

        switch (medicamento.getForma()) {
            case CREMA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.crema_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.crema_otica;
                        break;
                    case ORAL:
                        img = R.drawable.crema_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.crema_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.crema_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.crema_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.crema_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.crema_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.crema_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.crema_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.crema_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.crema_subcutaneo;
                        break;
                }
            }
            break;
            case JARABE: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.jarabe_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.jarabe_otica;
                        break;
                    case ORAL:
                        img = R.drawable.jarabe_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.jarabe_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.jarabe_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.jarabe_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.jarabe_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.jarabe_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.jarabe_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.jarabe_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.jarabe_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.jarabe_subcutaneo;
                        break;
                }
            }
            break;
            case SUSPENSION: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.suspension_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.suspension_otica;
                        break;
                    case ORAL:
                        img = R.drawable.suspension_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.suspension_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.suspension_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.suspension_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.suspension_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.suspension_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.suspension_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.suspension_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.suspension_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.suspension_subcutaneo;
                        break;
                }
            }
            break;
            case TABLETA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.tableta_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.tableta_otica;
                        break;
                    case ORAL:
                        img = R.drawable.tableta_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.tableta_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.tableta_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.tableta_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.tableta_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.tableta_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.tableta_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.tableta_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.tableta_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.tableta_subcutaneo;
                        break;
                }
            }
            break;
            case CAPSULA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.capsula_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.capsula_otica;
                        break;
                    case ORAL:
                        img = R.drawable.capsula_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.capsula_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.capsula_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.capsula_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.capsula_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.capsula_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.capsula_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.capsula_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.capsula_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.capsula_subcutaneo;
                        break;
                }
            }
            break;

            case GRAGEAS: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.grageas_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.grageas_otica;
                        break;
                    case ORAL:
                        img = R.drawable.grageas_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.grageas_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.grageas_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.grageas_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.grageas_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.grageas_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.grageas_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.grageas_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.grageas_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.grageas_subcutaneo;
                        break;
                }
            }
            break;

            case PARCHE: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.parche_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.parche_otica;
                        break;
                    case ORAL:
                        img = R.drawable.parche_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.parche_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.parche_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.parche_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.parche_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.parche_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.parche_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.parche_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.parche_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.parche_subcutaneo;
                        break;
                }
            }
            break;

            case POLVO: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.polvo_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.polvo_otica;
                        break;
                    case ORAL:
                        img = R.drawable.polvo_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.polvo_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.polvo_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.polvo_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.polvo_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.polvo_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.polvo_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.polvo_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.polvo_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.polvo_subcutaneo;
                        break;
                }
            }
            break;

            case GRANULADO: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.granulado_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.granulado_otica;
                        break;
                    case ORAL:
                        img = R.drawable.granulado_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.granulado_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.granulado_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.granulado_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.granulado_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.granulado_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.granulado_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.granulado_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.granulado_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.granulado_subcutaneo;
                        break;
                }
            }
            break;

            case SUPOSITORIO: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.supositorio_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.supositorio_otica;
                        break;
                    case ORAL:
                        img = R.drawable.supositorio_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.supositorio_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.supositorio_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.supositorio_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.supositorio_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.supositorio_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.supositorio_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.supositorio_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.supositorio_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.supositorio_subcutaneo;
                        break;
                }
            }
            break;

            case OVULO: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.ovulo_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.ovulo_otica;
                        break;
                    case ORAL:
                        img = R.drawable.ovulo_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.ovulo_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.ovulo_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.ovulo_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.ovulo_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.ovulo_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.ovulo_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.ovulo_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.ovulo_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.ovulo_subcutaneo;
                        break;
                }
            }
            break;

            case SOLUCION: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.solucion_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.solucion_otica;
                        break;
                    case ORAL:
                        img = R.drawable.solucion_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.solucion_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.solucion_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.solucion_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.solucion_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.solucion_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.solucion_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.solucion_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.solucion_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.solucion_subcutaneo;
                        break;
                }
            }
            break;

            case EMULSION: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.emulsion_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.emulsion_otica;
                        break;
                    case ORAL:
                        img = R.drawable.emulsion_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.emulsion_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.emulsion_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.emulsion_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.emulsion_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.emulsion_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.emulsion_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.emulsion_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.emulsion_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.emulsion_subcutaneo;
                        break;
                }
            }
            break;

            case GOTA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.gota_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.gota_otica;
                        break;
                    case ORAL:
                        img = R.drawable.gota_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.gota_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.gota_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.gota_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.gota_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.gota_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.gota_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.gota_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.gota_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.gota_subcutaneo;
                        break;
                }
            }
            break;

            case AMPOLLA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.ampolla_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.ampolla_otica;
                        break;
                    case ORAL:
                        img = R.drawable.ampolla_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.ampolla_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.ampolla_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.ampolla_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.ampolla_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.ampolla_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.ampolla_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.ampolla_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.ampolla_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.ampolla_subcutaneo;
                        break;
                }
            }
            break;

            case VIAL: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.vial_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.vial_otica;
                        break;
                    case ORAL:
                        img = R.drawable.vial_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.vial_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.vial_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.vial_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.vial_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.vial_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.vial_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.vial_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.vial_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.vial_subcutaneo;
                        break;
                }
            }
            break;

            case POMADA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.pomada_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.pomada_otica;
                        break;
                    case ORAL:
                        img = R.drawable.pomada_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.pomada_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.pomada_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.pomada_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.pomada_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.pomada_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.pomada_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.pomada_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.pomada_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.pomada_subcutaneo;
                        break;
                }
            }
            break;

            case GEL: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.gel_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.gel_otica;
                        break;
                    case ORAL:
                        img = R.drawable.gel_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.gel_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.gel_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.gel_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.gel_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.gel_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.gel_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.gel_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.gel_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.gel_subcutaneo;
                        break;
                }
            }
            break;

            case PASTA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.pasta_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.pasta_otica;
                        break;
                    case ORAL:
                        img = R.drawable.pasta_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.pasta_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.pasta_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.pasta_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.pasta_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.pasta_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.pasta_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.pasta_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.pasta_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.pasta_subcutaneo;
                        break;
                }
            }
            break;

            case INHALADOR: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.inhalador_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.inhalador_otica;
                        break;
                    case ORAL:
                        img = R.drawable.inhalador_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.inhalador_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.inhalador_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.inhalador_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.inhalador_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.inhalador_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.inhalador_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.inhalador_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.inhalador_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.inhalador_subcutaneo;
                        break;
                }
            }
            break;

            case NEBULIZADOR: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.nebulizador_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.nebulizador_otica;
                        break;
                    case ORAL:
                        img = R.drawable.nebulizador_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.nebulizador_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.nebulizador_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.nebulizador_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.nebulizador_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.nebulizador_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.nebulizador_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.nebulizador_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.nebulizador_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.nebulizador_subcutaneo;
                        break;
                }
            }
            break;

            case IMPLANTE: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.implante_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.implante_otica;
                        break;
                    case ORAL:
                        img = R.drawable.implante_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.implante_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.implante_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.implante_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.implante_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.implante_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.implante_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.implante_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.implante_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.implante_subcutaneo;
                        break;
                }
            }
            break;

            case SPRAY: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.spray_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.spray_otica;
                        break;
                    case ORAL:
                        img = R.drawable.spray_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.spray_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.spray_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.spray_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.spray_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.spray_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.spray_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.spray_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.spray_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.spray_subcutaneo;
                        break;
                }
            }
            break;

            case ESPUMA: {
                switch (medicamento.getColor()) {
                    case RECTAL:
                        img = R.drawable.espuma_rectal;
                        break;
                    case OTICA:
                        img = R.drawable.espuma_otica;
                        break;
                    case ORAL:
                        img = R.drawable.espuma_oral;
                        break;
                    case INHALATORIA:
                        img = R.drawable.espuma_inhalatoria;
                        break;
                    case OFTALMICA:
                        img = R.drawable.espuma_oftalmica;
                        break;
                    case NASAL:
                        img = R.drawable.espuma_nasal;
                        break;
                    case TOPICA:
                        img = R.drawable.espuma_topica;
                        break;
                    case TRANSDERMICA:
                        img = R.drawable.espuma_transdermica;
                        break;
                    case VAGINAL:
                        img = R.drawable.espuma_vaginal;
                        break;
                    case URETRAL:
                        img = R.drawable.espuma_uretral;
                        break;
                    case INYECTABLE:
                        img = R.drawable.espuma_inyectable;
                        break;
                    case SUBCUTANEO:
                        img = R.drawable.espuma_subcutaneo;
                        break;
                }
            }
            break;
        }

        Drawable drawable = ContextCompat.getDrawable(context, img);
        Canvas canvas = new Canvas();
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        canvas.setBitmap(bitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);

        return bitmap;
    }
}
