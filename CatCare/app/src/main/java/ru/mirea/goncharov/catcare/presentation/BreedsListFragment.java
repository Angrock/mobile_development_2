package ru.mirea.goncharov.catcare.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.presentation.adapters.BreedAdapter;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class BreedsListFragment extends Fragment {

    private MainViewModel mainViewModel;
    private BreedAdapter breedAdapter;
    private ProgressBar progressBar;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_breeds_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        progressBar = view.findViewById(R.id.progressBarBreeds);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewBreeds);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        breedAdapter = new BreedAdapter(
                breed -> {
                    // Navigate to BreedDetailsFragment with back-stack support
                    getParentFragmentManager().beginTransaction()
                            .setReorderingAllowed(true)
                            .replace(R.id.main_fragment_container, BreedDetailsFragment.newInstance(breed.getId()))
                            .addToBackStack("breed_details")
                            .commit();
                },
                breed -> {
                    if (mainViewModel != null) {
                        mainViewModel.toggleFavoriteBreed(breed);
                    }
                }
        );
        recyclerView.setAdapter(breedAdapter);

        mainViewModel = new ViewModelProvider(requireActivity()).get(MainViewModel.class);
        mainViewModel.getCatalogMediatorLiveData().observe(getViewLifecycleOwner(), breeds -> {
            if (breeds != null) {
                breedAdapter.setItems(breeds);
            }
        });
    }
}
