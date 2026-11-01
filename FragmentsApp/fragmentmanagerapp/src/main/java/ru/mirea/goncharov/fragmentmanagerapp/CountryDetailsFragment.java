package ru.mirea.goncharov.fragmentmanagerapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class CountryDetailsFragment extends Fragment {

    private ShareViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_country_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textFlag = view.findViewById(R.id.detailFlagEmoji);
        TextView textName = view.findViewById(R.id.detailCountryName);
        TextView textCapital = view.findViewById(R.id.detailCapital);
        TextView textPopulation = view.findViewById(R.id.detailPopulation);
        TextView textArea = view.findViewById(R.id.detailArea);
        TextView textCurrency = view.findViewById(R.id.detailCurrency);
        TextView textDesc = view.findViewById(R.id.detailDescription);
        Button btnBack = view.findViewById(R.id.buttonBackToList);

        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        viewModel = new ViewModelProvider(requireActivity()).get(ShareViewModel.class);
        viewModel.getSelectedCountry().observe(getViewLifecycleOwner(), country -> {
            if (country != null) {
                textFlag.setText(country.getFlagEmoji());
                textName.setText(country.getName());
                textCapital.setText(String.format("Столица: %s", country.getCapital()));
                textPopulation.setText(String.format("Население: %s", country.getPopulation()));
                textArea.setText(String.format("Территория: %s", country.getArea()));
                textCurrency.setText(String.format("Валюта: %s", country.getCurrency()));
                textDesc.setText(country.getDescription());
            }
        });
    }
}
