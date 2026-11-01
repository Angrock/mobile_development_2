package ru.mirea.goncharov.catcare.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.squareup.picasso.Picasso;

import java.util.List;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class BreedDetailsFragment extends Fragment {

    private static final String ARG_BREED_ID = "arg_breed_id";

    public static BreedDetailsFragment newInstance(String breedId) {
        BreedDetailsFragment fragment = new BreedDetailsFragment();
        Bundle args = new Bundle();
        args.putString(ARG_BREED_ID, breedId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_breed_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String breedId = getArguments() != null ? getArguments().getString(ARG_BREED_ID) : "";

        ImageView imageAvatar = view.findViewById(R.id.imageBreedDetailAvatar);
        TextView textName = view.findViewById(R.id.textBreedDetailName);
        TextView textOriginLife = view.findViewById(R.id.textBreedDetailOriginLife);
        TextView textTemperament = view.findViewById(R.id.textBreedDetailTemperament);
        TextView textDesc = view.findViewById(R.id.textBreedDetailDescription);
        Button buttonBack = view.findViewById(R.id.buttonDetailBack);

        buttonBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        MainViewModel viewModel = new ViewModelProvider(requireActivity()).get(MainViewModel.class);
        viewModel.getCatalogMediatorLiveData().observe(getViewLifecycleOwner(), breeds -> {
            if (breeds != null) {
                for (Breed b : breeds) {
                    if (b.getId().equals(breedId)) {
                        textName.setText(b.getName());
                        textOriginLife.setText(String.format("Страна: %s | Продолжительность жизни: %s", b.getOrigin(), b.getLifeSpan()));
                        textTemperament.setText(String.format("Темперамент: %s", b.getTemperament()));
                        textDesc.setText(b.getDescription());

                        if (b.getImageUrl() != null && !b.getImageUrl().trim().isEmpty()) {
                            Picasso.get()
                                    .load(b.getImageUrl())
                                    .placeholder(R.drawable.ic_cat_avatar)
                                    .error(R.drawable.ic_cat_avatar)
                                    .fit()
                                    .centerCrop()
                                    .into(imageAvatar);
                        } else {
                            imageAvatar.setImageResource(R.drawable.ic_cat_avatar);
                        }
                        break;
                    }
                }
            }
        });
    }
}
