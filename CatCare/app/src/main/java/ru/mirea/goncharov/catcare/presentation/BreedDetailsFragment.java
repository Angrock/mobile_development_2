package ru.mirea.goncharov.catcare.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.squareup.picasso.Picasso;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.databinding.FragmentBreedDetailsBinding;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class BreedDetailsFragment extends Fragment {

    public static final String ARG_BREED_ID = "arg_breed_id";
    private FragmentBreedDetailsBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentBreedDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String breedId = getArguments() != null ? getArguments().getString(ARG_BREED_ID, "") : "";

        binding.buttonDetailBack.setOnClickListener(v -> Navigation.findNavController(v).navigateUp());

        CatCareViewModelFactory factory = new CatCareViewModelFactory(requireContext());
        MainViewModel viewModel = new ViewModelProvider(requireActivity(), factory).get(MainViewModel.class);
        viewModel.getCatalogMediatorLiveData().observe(getViewLifecycleOwner(), breeds -> {
            if (breeds != null) {
                for (Breed b : breeds) {
                    if (b.getId().equals(breedId)) {
                        binding.textBreedDetailName.setText(b.getName());
                        binding.textBreedDetailOriginLife.setText(
                                String.format("Страна: %s | Продолжительность жизни: %s", b.getOrigin(), b.getLifeSpan())
                        );
                        binding.textBreedDetailTemperament.setText(
                                String.format("Темперамент: %s", b.getTemperament())
                        );
                        binding.textBreedDetailDescription.setText(b.getDescription());

                        if (b.getImageUrl() != null && !b.getImageUrl().trim().isEmpty()) {
                            Picasso.get()
                                    .load(b.getImageUrl())
                                    .placeholder(R.drawable.ic_cat_avatar)
                                    .error(R.drawable.ic_cat_avatar)
                                    .fit()
                                    .centerCrop()
                                    .into(binding.imageBreedDetailAvatar);
                        } else {
                            binding.imageBreedDetailAvatar.setImageResource(R.drawable.ic_cat_avatar);
                        }
                        break;
                    }
                }
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
