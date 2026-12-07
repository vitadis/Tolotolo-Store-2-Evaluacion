package com.tolotoloapp;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

public class HomeFragment extends Fragment {

    public HomeFragment() {
        super(R.layout.fragment_home);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        NavController navController = Navigation.findNavController(view);

        view.findViewById(R.id.btnDownloads).setOnClickListener(v ->
                navController.navigate(R.id.action_home_to_downloads)
        );
        view.findViewById(R.id.btnHealthControl).setOnClickListener(v ->
                navController.navigate(R.id.action_home_to_health)
        );
        view.findViewById(R.id.btnSettings).setOnClickListener(v ->
                navController.navigate(R.id.action_home_to_settings)
        );
    }
}