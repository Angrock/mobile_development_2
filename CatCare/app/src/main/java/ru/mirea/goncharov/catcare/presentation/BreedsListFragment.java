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
import androidx.recyclerview.widget.LinearLayoutManager;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.databinding.FragmentBreedsListBinding;
import ru.mirea.goncharov.catcare.presentation.adapters.BreedAdapter;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class BreedsListFragment extends Fragment {

    private FragmentBreedsListBinding binding;
    private MainViewModel mainViewModel;
    private BreedAdapter breedAdapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentBreedsListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.recyclerViewBreeds.setLayoutManager(new LinearLayoutManager(requireContext()));

        breedAdapter = new BreedAdapter(
                breed -> {
                    // Navigate to BreedDetailsFragment using Jetpack Navigation action and arguments
                    Bundle args = new Bundle();
                    args.putString("arg_breed_id", breed.getId());
                    Navigation.findNavController(view).navigate(R.id.action_breeds_to_details, args);
                },
                breed -> {
                    if (mainViewModel != null) {
                        mainViewModel.toggleFavoriteBreed(breed);
                    }
                }
        );
        binding.recyclerViewBreeds.setAdapter(breedAdapter);

        CatCareViewModelFactory factory = new CatCareViewModelFactory(requireContext());
        mainViewModel = new ViewModelProvider(requireActivity(), factory).get(MainViewModel.class);
        mainViewModel.getCatalogMediatorLiveData().observe(getViewLifecycleOwner(), breeds -> {
            if (breeds != null) {
                breedAdapter.setItems(breeds);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
