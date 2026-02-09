package com.puzzle.sudoku_application.configuration;


import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;

public class SystemUiConfigurator {

    public static void enableImmersiveMode(FragmentActivity activity, View bindingView) {
        EdgeToEdge.enable(activity);
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());

        windowInsetsController.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);

        ViewCompat.setOnApplyWindowInsetsListener(bindingView, (v, insets) -> {
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
            return insets;
        });
    }

    public static void autoHideSystemBars(FragmentActivity activity) {
        View decorView = activity.getWindow().getDecorView();
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(activity.getWindow(), decorView);

        decorView.setOnSystemUiVisibilityChangeListener(i -> {
            if (i == 0) {
                windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
            }
        });
    }
}


