package com.example.nacion_appdevay2627;

import android.content.Intent;
import android.os.Bundle;

import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import com.example.nacion_appdevay2627.databinding.ActivityMainBinding;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fcvStationContainer, new StationListFragment())
                    .commit();
        }
    }

//    public static  final String EXTRA_STATION_CODE = "extra_station_code";
//    public static  final String EXTRA_STATUS = "extra_status";
//    public static  final String EXTRA_ISSUE_NOTE = "extra_issue_note";
//
//    private ActivityMainBinding binding;
//    private String[] currentCode = {"PC-07", "PC-08", "PC-09"};
//    private int currentStation = 0;
//    private String currentStatus = "Needs Check";
//    private String currentNote = "Emulator slow to boot";
//
//    private final ActivityResultLauncher<Intent> detailLauncher =
//            registerForActivityResult(new
//            ActivityResultContracts.StartActivityForResult(),result ->{
//
//        if (result.getResultCode() == RESULT_OK && result.getData() != null){
//            currentStatus = result.getData().getStringExtra(EXTRA_STATUS);
//            currentNote = result.getData().getStringExtra(EXTRA_ISSUE_NOTE);
//            binding.tvStationStatus.setText(currentStatus);
//            binding.tvStationSpec.setText("Note: " + currentNote);
//            Toast.makeText(this,"Updated " + currentCode +" -> " +
//            currentStatus, Toast.LENGTH_SHORT).show();
//        }
//    });

//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        binding = ActivityMainBinding.inflate(getLayoutInflater());
//        setContentView(binding.getRoot());
//
//        binding.btnInspectStation.setOnClickListener(v -> {
//            Intent intent = new Intent(this, StationDetailActivity.class);
//            intent.putExtra(EXTRA_STATION_CODE, currentCode);
//            intent.putExtra(EXTRA_STATUS, currentStatus);
//            intent.putExtra(EXTRA_ISSUE_NOTE, currentNote);
//            detailLauncher.launch(intent);
//        });
//
//        binding.btnShareReport.setOnClickListener(v -> {
//            Intent shareIntent = new Intent(Intent.ACTION_SEND);
//            shareIntent.setType("text/plain");
//            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "LabCheck Report: " +
//                    currentCode);
//            shareIntent.putExtra(Intent.EXTRA_TEXT,
//                    "Station: " + currentCode + "\nStatus: " + currentStatus +
//                            "\nNote: " + currentNote);
//
//            startActivity(Intent.createChooser(shareIntent, "Share Station Status"));
//        });
//
//        binding.buttonSwitchStation.setOnClickListener(v ->{
//            currentStation ++;
//            if (currentStation >= currentCode.length) {
//                currentStation = 0;
//            }
//            binding.tvStationSpec.setText(currentCode[currentStation]);
//        });

//        private static final String TAG = "LabCheckLifecycle";
//        private static final String KEY_LOG = "key_lifecycle_log";
//        private final StringBuilder traceBuilder = new StringBuilder();

//        if (savedInstanceState != null) {
//            traceBuilder.append(savedInstanceState.getString(KEY_LOG, ""));
//        }
//        recordEvent("onCreate");
//
//        binding.btnShareReport.setOnClickListener(v ->
//                recordEvent("Manual check-in probe (pkg=" + getPackageName() + ")"));
    }



//    @Override
//    protected void onStart() {
//        super.onStart();
//        recordEvent("onStart");
//    }
//
//    @Override
//    protected void onResume() {
//        super.onResume();
//        recordEvent("onResume");
//    }
//
//    @Override
//    protected void onPause() {
//        super.onPause();
//        recordEvent("onPause");
//    }
//
//    @Override
//    protected void onStop() {
//        super.onStop();
//        recordEvent("onStop");
//    }
//
//    @Override
//    protected void onDestroy() {
//        recordEvent("onDestroy");
//        super.onDestroy();
//    }
//
//    @Override
//    protected void onSaveInstanceState(@NonNull Bundle outState) {
//        super.onSaveInstanceState(outState);
//        outState.putString(KEY_LOG, traceBuilder.toString());
//    }
//
//    private void recordEvent(String eventName) {
//        String ts = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
//        String line = "[" + ts + "] " + eventName + "\n";
//        traceBuilder.append(line);
//        Log.d(TAG, line.trim());
//        if (binding != null) {
//            binding.tvHeadline.setText(traceBuilder.toString());
//        }
//    }

