package com.puzzle.sudoku_application;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.puzzle.sudoku_application.configuration.SystemUiConfigurator;
import com.puzzle.sudoku_application.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        initializeBinding();
        SystemUiConfigurator.enableImmersiveMode(this,binding.main);
        SystemUiConfigurator.autoHideSystemBars(this);
    }


    private void initializeBinding() {
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
}