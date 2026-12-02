package com.example.medicatrack.utilities;

import com.example.medicatrack.R;
import com.example.medicatrack.model.Medicamento;
import com.example.medicatrack.model.enums.Color;
import com.example.medicatrack.model.enums.Forma;
import com.example.medicatrack.model.enums.Frecuencia;
import com.example.medicatrack.model.enums.Unidad;

import java.time.DayOfWeek;

public final class ResourcesUtility
{
    public static String enumToText(Frecuencia frecuencia)
    {
        switch (frecuencia)
        {
            case NECESIDAD:
                return "En necesidad";
            case TODOS_DIAS:
                return "Todos los días";
            case DIAS_ESPECIFICOS:
                return "Días específicos";
            case INTERVALO_REGULAR:
                return "Intervalo regular";
        }
        return null;
    }

    public static String enumToText(Unidad unidad)
    {
        switch (unidad)
        {
            case G:
                return "gramos";
            case MG:
                return "miligramos";
            case ML:
                return "mililitros";
            case MCG:
                return "microgramos";
            case PORCENTAJE:
                return "%";
        }
        return null;
    }

    public static String enumToText(Forma forma)
    {
        switch (forma)
        {
            case JARABE:
                return "Jarabe";
            case CREMA:
                return "Crema";
            case SUSPENSION:
                return "Suspensión";
            case TABLETA:
                return "Tableta";
            case CAPSULA:
                return "Cápsula";
            case GRAGEAS:
                return "Grageas";
            case PARCHE:
                return "Parche";
            case POLVO:
                return "Polvo";
            case GRANULADO:
                return "Granulado";
            case SUPOSITORIO:
                return "Supositorio";
            case OVULO:
                return "Ovulo";
            case SOLUCION:
                return "Solución";
            case EMULSION:
                return "Emulsión";
            case GOTA:
                return "Gotas";
            case AMPOLLA:
                return "Ampolla";
            case VIAL:
                return "Vial";
            case POMADA:
                return "Pomada";
            case GEL:
                return "Gel";
            case PASTA:
                return "Pasta";
            case INHALADOR:
                return "Inhalador";
            case NEBULIZADOR:
                return "Nebulizador";
            case IMPLANTE:
                return "Implante";
            case SPRAY:
                return "Spray";
            case ESPUMA:
                return "Espuma";
        }
        return null;
    }

    public static String enumToText(Color color)
    {
        switch (color)
        {
            case OTICA:
                return "Otica";
            case RECTAL:
                return "Rectal";
            case ORAL:
                return "Oral";
            case INHALATORIA:
                return "Inhalatoria";
            case OFTALMICA:
                return "Oftalmica";
            case NASAL:
                return "Nasal";
            case TOPICA:
                return "Topica";
            case TRANSDERMICA:
                return "Transdermica";
            case VAGINAL:
                return "Vaginal";
            case URETRAL:
                return "Uretral";
            case INYECTABLE:
                return "Inyectable";
            case SUBCUTANEO:
                return "Subcutaneo";
        }
        return null;
    }

    public static String enumToText(DayOfWeek dayOfWeek)
    {
        switch (dayOfWeek)
        {
            case FRIDAY:
                return "Viernes";
            case MONDAY:
                return "Lunes";
            case SUNDAY:
                return "Domingo";
            case TUESDAY:
                return "Martes";
            case SATURDAY:
                return "Sábado";
            case THURSDAY:
                return "Jueves";
            case WEDNESDAY:
                return "Miércoles";
        }
        return null;
    }

    public static int getMedicamentoImage(Medicamento medicamento)
    {
        switch (medicamento.getForma())
        {
            case CREMA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.crema_rectal;
                    case OTICA:
                        return R.drawable.crema_otica;
                    case ORAL:
                        return R.drawable.crema_oral;
                    case OFTALMICA:
                        return R.drawable.crema_oftalmica;
                    case INHALATORIA:
                        return R.drawable.crema_inhalatoria;
                    case NASAL:
                        return R.drawable.crema_nasal;
                    case TOPICA:
                        return R.drawable.crema_topica;
                    case TRANSDERMICA:
                        return R.drawable.crema_transdermica;
                    case VAGINAL:
                        return R.drawable.crema_vaginal;
                    case URETRAL:
                        return R.drawable.crema_uretral;
                    case INYECTABLE:
                        return R.drawable.crema_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.crema_subcutaneo;
                }
            case JARABE:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.jarabe_rectal;
                    case OTICA:
                        return R.drawable.jarabe_otica;
                    case ORAL:
                        return R.drawable.jarabe_oral;
                    case OFTALMICA:
                        return R.drawable.jarabe_oftalmica;
                    case INHALATORIA:
                        return R.drawable.jarabe_inhalatoria;
                    case NASAL:
                        return R.drawable.jarabe_nasal;
                    case TOPICA:
                        return R.drawable.jarabe_topica;
                    case TRANSDERMICA:
                        return R.drawable.jarabe_transdermica;
                    case VAGINAL:
                        return R.drawable.jarabe_vaginal;
                    case URETRAL:
                        return R.drawable.jarabe_uretral;
                    case INYECTABLE:
                        return R.drawable.jarabe_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.jarabe_subcutaneo;
                }
            case CAPSULA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.capsula_rectal;
                    case OTICA:
                        return R.drawable.capsula_otica;
                    case ORAL:
                        return R.drawable.capsula_oral;
                    case OFTALMICA:
                        return R.drawable.capsula_oftalmica;
                    case INHALATORIA:
                        return R.drawable.capsula_inhalatoria;
                    case NASAL:
                        return R.drawable.capsula_nasal;
                    case TOPICA:
                        return R.drawable.capsula_topica;
                    case TRANSDERMICA:
                        return R.drawable.capsula_transdermica;
                    case VAGINAL:
                        return R.drawable.capsula_vaginal;
                    case URETRAL:
                        return R.drawable.capsula_uretral;
                    case INYECTABLE:
                        return R.drawable.capsula_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.capsula_subcutaneo;
                }
            case TABLETA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.tableta_rectal;
                    case OTICA:
                        return R.drawable.tableta_otica;
                    case ORAL:
                        return R.drawable.tableta_oral;
                    case OFTALMICA:
                        return R.drawable.tableta_oftalmica;
                    case INHALATORIA:
                        return R.drawable.tableta_inhalatoria;
                    case NASAL:
                        return R.drawable.tableta_nasal;
                    case TOPICA:
                        return R.drawable.tableta_topica;
                    case TRANSDERMICA:
                        return R.drawable.tableta_transdermica;
                    case VAGINAL:
                        return R.drawable.tableta_vaginal;
                    case URETRAL:
                        return R.drawable.tableta_uretral;
                    case INYECTABLE:
                        return R.drawable.tableta_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.tableta_subcutaneo;
                }
            case SUSPENSION:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.suspension_rectal;
                    case OTICA:
                        return R.drawable.suspension_otica;
                    case ORAL:
                        return R.drawable.suspension_oral;
                    case OFTALMICA:
                        return R.drawable.suspension_oftalmica;
                    case INHALATORIA:
                        return R.drawable.suspension_inhalatoria;
                    case NASAL:
                        return R.drawable.suspension_nasal;
                    case TOPICA:
                        return R.drawable.suspension_topica;
                    case TRANSDERMICA:
                        return R.drawable.suspension_transdermica;
                    case VAGINAL:
                        return R.drawable.suspension_vaginal;
                    case URETRAL:
                        return R.drawable.suspension_uretral;
                    case INYECTABLE:
                        return R.drawable.suspension_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.suspension_subcutaneo;
                }
            case GRAGEAS:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.grageas_rectal;
                    case OTICA:
                        return R.drawable.grageas_otica;
                    case ORAL:
                        return R.drawable.grageas_oral;
                    case OFTALMICA:
                        return R.drawable.grageas_oftalmica;
                    case INHALATORIA:
                        return R.drawable.grageas_inhalatoria;
                    case NASAL:
                        return R.drawable.grageas_nasal;
                    case TOPICA:
                        return R.drawable.grageas_topica;
                    case TRANSDERMICA:
                        return R.drawable.grageas_transdermica;
                    case VAGINAL:
                        return R.drawable.grageas_vaginal;
                    case URETRAL:
                        return R.drawable.grageas_uretral;
                    case INYECTABLE:
                        return R.drawable.grageas_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.grageas_subcutaneo;
                }
            case PARCHE:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.parche_rectal;
                    case OTICA:
                        return R.drawable.parche_otica;
                    case ORAL:
                        return R.drawable.parche_oral;
                    case OFTALMICA:
                        return R.drawable.parche_oftalmica;
                    case INHALATORIA:
                        return R.drawable.parche_inhalatoria;
                    case NASAL:
                        return R.drawable.parche_nasal;
                    case TOPICA:
                        return R.drawable.parche_topica;
                    case TRANSDERMICA:
                        return R.drawable.parche_transdermica;
                    case VAGINAL:
                        return R.drawable.parche_vaginal;
                    case URETRAL:
                        return R.drawable.parche_uretral;
                    case INYECTABLE:
                        return R.drawable.parche_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.parche_subcutaneo;
                }
            case POLVO:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.polvo_rectal;
                    case OTICA:
                        return R.drawable.polvo_otica;
                    case ORAL:
                        return R.drawable.polvo_oral;
                    case OFTALMICA:
                        return R.drawable.polvo_oftalmica;
                    case INHALATORIA:
                        return R.drawable.polvo_inhalatoria;
                    case NASAL:
                        return R.drawable.polvo_nasal;
                    case TOPICA:
                        return R.drawable.polvo_topica;
                    case TRANSDERMICA:
                        return R.drawable.polvo_transdermica;
                    case VAGINAL:
                        return R.drawable.polvo_vaginal;
                    case URETRAL:
                        return R.drawable.polvo_uretral;
                    case INYECTABLE:
                        return R.drawable.polvo_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.polvo_subcutaneo;
                }
            case GRANULADO:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.granulado_rectal;
                    case OTICA:
                        return R.drawable.granulado_otica;
                    case ORAL:
                        return R.drawable.granulado_oral;
                    case OFTALMICA:
                        return R.drawable.granulado_oftalmica;
                    case INHALATORIA:
                        return R.drawable.granulado_inhalatoria;
                    case NASAL:
                        return R.drawable.granulado_nasal;
                    case TOPICA:
                        return R.drawable.granulado_topica;
                    case TRANSDERMICA:
                        return R.drawable.granulado_transdermica;
                    case VAGINAL:
                        return R.drawable.granulado_vaginal;
                    case URETRAL:
                        return R.drawable.granulado_uretral;
                    case INYECTABLE:
                        return R.drawable.granulado_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.granulado_subcutaneo;
                }
            case SUPOSITORIO:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.supositorio_rectal;
                    case OTICA:
                        return R.drawable.supositorio_otica;
                    case ORAL:
                        return R.drawable.supositorio_oral;
                    case OFTALMICA:
                        return R.drawable.supositorio_oftalmica;
                    case INHALATORIA:
                        return R.drawable.supositorio_inhalatoria;
                    case NASAL:
                        return R.drawable.supositorio_nasal;
                    case TOPICA:
                        return R.drawable.supositorio_topica;
                    case TRANSDERMICA:
                        return R.drawable.supositorio_transdermica;
                    case VAGINAL:
                        return R.drawable.supositorio_vaginal;
                    case URETRAL:
                        return R.drawable.supositorio_uretral;
                    case INYECTABLE:
                        return R.drawable.supositorio_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.supositorio_subcutaneo;
                }

            case OVULO:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.ovulo_rectal;
                    case OTICA:
                        return R.drawable.ovulo_otica;
                    case ORAL:
                        return R.drawable.ovulo_oral;
                    case OFTALMICA:
                        return R.drawable.ovulo_oftalmica;
                    case INHALATORIA:
                        return R.drawable.ovulo_inhalatoria;
                    case NASAL:
                        return R.drawable.ovulo_nasal;
                    case TOPICA:
                        return R.drawable.ovulo_topica;
                    case TRANSDERMICA:
                        return R.drawable.ovulo_transdermica;
                    case VAGINAL:
                        return R.drawable.ovulo_vaginal;
                    case URETRAL:
                        return R.drawable.ovulo_uretral;
                    case INYECTABLE:
                        return R.drawable.ovulo_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.ovulo_subcutaneo;
                }
            case SOLUCION:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.solucion_rectal;
                    case OTICA:
                        return R.drawable.solucion_otica;
                    case ORAL:
                        return R.drawable.solucion_oral;
                    case OFTALMICA:
                        return R.drawable.solucion_oftalmica;
                    case INHALATORIA:
                        return R.drawable.solucion_inhalatoria;
                    case NASAL:
                        return R.drawable.solucion_nasal;
                    case TOPICA:
                        return R.drawable.solucion_topica;
                    case TRANSDERMICA:
                        return R.drawable.solucion_transdermica;
                    case VAGINAL:
                        return R.drawable.solucion_vaginal;
                    case URETRAL:
                        return R.drawable.solucion_uretral;
                    case INYECTABLE:
                        return R.drawable.solucion_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.solucion_subcutaneo;
                }
            case EMULSION:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.emulsion_rectal;
                    case OTICA:
                        return R.drawable.emulsion_otica;
                    case ORAL:
                        return R.drawable.emulsion_oral;
                    case OFTALMICA:
                        return R.drawable.emulsion_oftalmica;
                    case INHALATORIA:
                        return R.drawable.emulsion_inhalatoria;
                    case NASAL:
                        return R.drawable.emulsion_nasal;
                    case TOPICA:
                        return R.drawable.emulsion_topica;
                    case TRANSDERMICA:
                        return R.drawable.emulsion_transdermica;
                    case VAGINAL:
                        return R.drawable.emulsion_vaginal;
                    case URETRAL:
                        return R.drawable.emulsion_uretral;
                    case INYECTABLE:
                        return R.drawable.emulsion_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.emulsion_subcutaneo;
                }
            case GOTA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.gota_rectal;
                    case OTICA:
                        return R.drawable.gota_otica;
                    case ORAL:
                        return R.drawable.gota_oral;
                    case OFTALMICA:
                        return R.drawable.gota_oftalmica;
                    case INHALATORIA:
                        return R.drawable.gota_inhalatoria;
                    case NASAL:
                        return R.drawable.gota_nasal;
                    case TOPICA:
                        return R.drawable.gota_topica;
                    case TRANSDERMICA:
                        return R.drawable.gota_transdermica;
                    case VAGINAL:
                        return R.drawable.gota_vaginal;
                    case URETRAL:
                        return R.drawable.gota_uretral;
                    case INYECTABLE:
                        return R.drawable.gota_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.gota_subcutaneo;
                }
            case AMPOLLA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.ampolla_rectal;
                    case OTICA:
                        return R.drawable.ampolla_otica;
                    case ORAL:
                        return R.drawable.ampolla_oral;
                    case OFTALMICA:
                        return R.drawable.ampolla_oftalmica;
                    case INHALATORIA:
                        return R.drawable.ampolla_inhalatoria;
                    case NASAL:
                        return R.drawable.ampolla_nasal;
                    case TOPICA:
                        return R.drawable.ampolla_topica;
                    case TRANSDERMICA:
                        return R.drawable.ampolla_transdermica;
                    case VAGINAL:
                        return R.drawable.ampolla_vaginal;
                    case URETRAL:
                        return R.drawable.ampolla_uretral;
                    case INYECTABLE:
                        return R.drawable.ampolla_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.ampolla_subcutaneo;
                }

            case VIAL:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.vial_rectal;
                    case OTICA:
                        return R.drawable.vial_otica;
                    case ORAL:
                        return R.drawable.vial_oral;
                    case OFTALMICA:
                        return R.drawable.vial_oftalmica;
                    case INHALATORIA:
                        return R.drawable.vial_inhalatoria;
                    case NASAL:
                        return R.drawable.vial_nasal;
                    case TOPICA:
                        return R.drawable.vial_topica;
                    case TRANSDERMICA:
                        return R.drawable.vial_transdermica;
                    case VAGINAL:
                        return R.drawable.vial_vaginal;
                    case URETRAL:
                        return R.drawable.vial_uretral;
                    case INYECTABLE:
                        return R.drawable.vial_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.vial_subcutaneo;
                }

            case POMADA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.pomada_rectal;
                    case OTICA:
                        return R.drawable.pomada_otica;
                    case ORAL:
                        return R.drawable.pomada_oral;
                    case OFTALMICA:
                        return R.drawable.pomada_oftalmica;
                    case INHALATORIA:
                        return R.drawable.pomada_inhalatoria;
                    case NASAL:
                        return R.drawable.pomada_nasal;
                    case TOPICA:
                        return R.drawable.pomada_topica;
                    case TRANSDERMICA:
                        return R.drawable.pomada_transdermica;
                    case VAGINAL:
                        return R.drawable.pomada_vaginal;
                    case URETRAL:
                        return R.drawable.pomada_uretral;
                    case INYECTABLE:
                        return R.drawable.pomada_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.pomada_subcutaneo;
                }
            case GEL:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.gel_rectal;
                    case OTICA:
                        return R.drawable.gel_otica;
                    case ORAL:
                        return R.drawable.gel_oral;
                    case OFTALMICA:
                        return R.drawable.gel_oftalmica;
                    case INHALATORIA:
                        return R.drawable.gel_inhalatoria;
                    case NASAL:
                        return R.drawable.gel_nasal;
                    case TOPICA:
                        return R.drawable.gel_topica;
                    case TRANSDERMICA:
                        return R.drawable.gel_transdermica;
                    case VAGINAL:
                        return R.drawable.gel_vaginal;
                    case URETRAL:
                        return R.drawable.gel_uretral;
                    case INYECTABLE:
                        return R.drawable.gel_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.gel_subcutaneo;
                }

            case PASTA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.pasta_rectal;
                    case OTICA:
                        return R.drawable.pasta_otica;
                    case ORAL:
                        return R.drawable.pasta_oral;
                    case OFTALMICA:
                        return R.drawable.pasta_oftalmica;
                    case INHALATORIA:
                        return R.drawable.pasta_inhalatoria;
                    case NASAL:
                        return R.drawable.pasta_nasal;
                    case TOPICA:
                        return R.drawable.pasta_topica;
                    case TRANSDERMICA:
                        return R.drawable.pasta_transdermica;
                    case VAGINAL:
                        return R.drawable.pasta_vaginal;
                    case URETRAL:
                        return R.drawable.pasta_uretral;
                    case INYECTABLE:
                        return R.drawable.pasta_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.pasta_subcutaneo;
                }

            case INHALADOR:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.inhalador_rectal;
                    case OTICA:
                        return R.drawable.inhalador_otica;
                    case ORAL:
                        return R.drawable.inhalador_oral;
                    case OFTALMICA:
                        return R.drawable.inhalador_oftalmica;
                    case INHALATORIA:
                        return R.drawable.inhalador_inhalatoria;
                    case NASAL:
                        return R.drawable.inhalador_nasal;
                    case TOPICA:
                        return R.drawable.inhalador_topica;
                    case TRANSDERMICA:
                        return R.drawable.inhalador_transdermica;
                    case VAGINAL:
                        return R.drawable.inhalador_vaginal;
                    case URETRAL:
                        return R.drawable.inhalador_uretral;
                    case INYECTABLE:
                        return R.drawable.inhalador_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.inhalador_subcutaneo;
                }

            case NEBULIZADOR:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.nebulizador_rectal;
                    case OTICA:
                        return R.drawable.nebulizador_otica;
                    case ORAL:
                        return R.drawable.nebulizador_oral;
                    case OFTALMICA:
                        return R.drawable.nebulizador_oftalmica;
                    case INHALATORIA:
                        return R.drawable.nebulizador_inhalatoria;
                    case NASAL:
                        return R.drawable.nebulizador_nasal;
                    case TOPICA:
                        return R.drawable.nebulizador_topica;
                    case TRANSDERMICA:
                        return R.drawable.nebulizador_transdermica;
                    case VAGINAL:
                        return R.drawable.nebulizador_vaginal;
                    case URETRAL:
                        return R.drawable.nebulizador_uretral;
                    case INYECTABLE:
                        return R.drawable.nebulizador_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.nebulizador_subcutaneo;
                }

            case IMPLANTE:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.implante_rectal;
                    case OTICA:
                        return R.drawable.implante_otica;
                    case ORAL:
                        return R.drawable.implante_oral;
                    case OFTALMICA:
                        return R.drawable.implante_oftalmica;
                    case INHALATORIA:
                        return R.drawable.implante_inhalatoria;
                    case NASAL:
                        return R.drawable.implante_nasal;
                    case TOPICA:
                        return R.drawable.implante_topica;
                    case TRANSDERMICA:
                        return R.drawable.implante_transdermica;
                    case VAGINAL:
                        return R.drawable.implante_vaginal;
                    case URETRAL:
                        return R.drawable.implante_uretral;
                    case INYECTABLE:
                        return R.drawable.implante_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.implante_subcutaneo;
                }

            case SPRAY:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.spray_rectal;
                    case OTICA:
                        return R.drawable.spray_otica;
                    case ORAL:
                        return R.drawable.spray_oral;
                    case OFTALMICA:
                        return R.drawable.spray_oftalmica;
                    case INHALATORIA:
                        return R.drawable.spray_inhalatoria;
                    case NASAL:
                        return R.drawable.spray_nasal;
                    case TOPICA:
                        return R.drawable.spray_topica;
                    case TRANSDERMICA:
                        return R.drawable.spray_transdermica;
                    case VAGINAL:
                        return R.drawable.spray_vaginal;
                    case URETRAL:
                        return R.drawable.spray_uretral;
                    case INYECTABLE:
                        return R.drawable.spray_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.spray_subcutaneo;
                }

            case ESPUMA:
                switch (medicamento.getColor())
                {
                    case RECTAL:
                        return R.drawable.espuma_rectal;
                    case OTICA:
                        return R.drawable.espuma_otica;
                    case ORAL:
                        return R.drawable.espuma_oral;
                    case OFTALMICA:
                        return R.drawable.espuma_oftalmica;
                    case INHALATORIA:
                        return R.drawable.espuma_inhalatoria;
                    case NASAL:
                        return R.drawable.espuma_nasal;
                    case TOPICA:
                        return R.drawable.espuma_topica;
                    case TRANSDERMICA:
                        return R.drawable.espuma_transdermica;
                    case VAGINAL:
                        return R.drawable.espuma_vaginal;
                    case URETRAL:
                        return R.drawable.espuma_uretral;
                    case INYECTABLE:
                        return R.drawable.espuma_inyectable;
                    case SUBCUTANEO:
                        return R.drawable.espuma_subcutaneo;
                }
        }
        return 0;
    }

}
