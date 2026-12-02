package com.example.medicatrack;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.preference.Preference;


import com.example.medicatrack.databinding.ActivityMainBinding;
import com.example.medicatrack.model.Medicamento;

import com.example.medicatrack.model.Registro;
import com.example.medicatrack.model.enums.RegistroEstado;
import com.example.medicatrack.repo.MedicamentoRepository;
import com.example.medicatrack.repo.RegistroRepository;
import com.example.medicatrack.utilities.ResourcesUtility;
import com.example.medicatrack.viewmodels.MedicamentoViewModel;
import com.example.medicatrack.viewmodels.RegistroViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.medicatrack.creacion.CreacionActivity;
import com.example.medicatrack.receiver.RegistroReceiver;

import com.example.medicatrack.repo.persist.database.Database;
import com.google.android.material.snackbar.Snackbar;


public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    private final ActivityResultLauncher<String> permisoNotificacionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                SharedPreferences.Editor editor = PreferenceManager.getDefaultSharedPreferences(getApplicationContext()).edit();
                if (isGranted) {
                    editor.putBoolean("recibir_not", true);
                    createNotificationChannel();
                } else {
                    editor.putBoolean("recibir_not", false);
                }
                editor.apply();
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(getApplicationContext());
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        SharedPreferences.Editor editor = sharedPreferences.edit();

        if (!notificationManager.areNotificationsEnabled()) {
            editor.putBoolean("recibir_not", false);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                    ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                permisoNotificacionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            } else {
                createNotificationChannel();
            }
        } else if (sharedPreferences.getBoolean("recibir_not", true)) {
            editor.putBoolean("recibir_not", true);
            createNotificationChannel();
        } else {
            notificationManager.deleteNotificationChannel(getString(R.string.channel_id));
            editor.putBoolean("recibir_not", false);
        }
        editor.apply();

        boolean temaOscuro = sharedPreferences.getBoolean("switch_tema", false);
        AppCompatDelegate.setDefaultNightMode(
                temaOscuro ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );

        setSupportActionBar(binding.toolbar);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        MedicamentoViewModel viewModel = new ViewModelProvider(this).get(MedicamentoViewModel.class);

        viewModel.activarFab.observe(this, aBoolean -> {
            binding.fab.setVisibility(aBoolean ? FloatingActionButton.VISIBLE : FloatingActionButton.GONE);
        });

        viewModel.navegarInfo.observe(this, aBoolean -> {
            if (aBoolean) {
                navController.navigate(R.id.action_global_medicamentoInfoFragment);
                viewModel.navegarInfo.postValue(false);
            }
        });

        ActivityResultLauncher<Intent> creacionLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Medicamento a = result.getData().getParcelableExtra("Medicamento", Medicamento.class);
                        viewModel.nuevoMedicamento.setValue(a);
                        Toast.makeText(getApplicationContext(), "Se ha agregado un nuevo medicamento.", Toast.LENGTH_LONG).show();
                    }
                });

        binding.fab.setOnClickListener(view -> {
            Intent intent = new Intent(this, CreacionActivity.class);
            creacionLauncher.launch(intent);
        });

        if (RegistroReceiver.REGISTRAR.equals(getIntent().getAction())) {
            RegistroViewModel registroViewModel = new ViewModelProvider(this).get(RegistroViewModel.class);
            Medicamento medicamento = getIntent().getParcelableExtra("Medicamento", Medicamento.class);
            Registro registro = getIntent().getParcelableExtra("Registro", Registro.class);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Alerta")
                    .setIcon(ResourcesUtility.getMedicamentoImage(medicamento))
                    .setMessage("¿Has consumido: " + medicamento.getNombre() + " • " + String.format("%.2f", medicamento.getConcentracion()) + " " + ResourcesUtility.enumToText(medicamento.getUnidad()) + "?")
                    .setPositiveButton("Si", (dialog, id) -> {
                        registro.setEstado(RegistroEstado.CONFIRMADO);
                        RegistroRepository.getInstance(getApplicationContext()).update(registro, result -> {});
                        registroViewModel.nuevoRegistro.setValue(registro);
                    })
                    .setNegativeButton("No", (dialog, id) -> {
                        registro.setEstado(RegistroEstado.CANCELADO);
                        RegistroRepository.getInstance(getApplicationContext()).update(registro, result -> {});
                        registroViewModel.nuevoRegistro.setValue(registro);
                    });
            builder.create().show();
            getIntent().setAction("INTENT_TRATADO");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
            navController.navigate(R.id.action_global_settingsFragment);
            return true;
        }
        if (id == R.id.action_map) {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=Farmacias cercanas");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        binding.fab.setVisibility(FloatingActionButton.GONE);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = getString(R.string.channel_name);
            String description = getString(R.string.channel_description);
            String CHANNEL_ID = getString(R.string.channel_id);
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}
