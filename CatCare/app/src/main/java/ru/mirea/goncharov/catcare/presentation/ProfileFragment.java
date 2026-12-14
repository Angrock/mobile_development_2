package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.goncharov.catcare.databinding.FragmentProfileBinding;
import ru.mirea.goncharov.catcare.presentation.viewmodels.AuthViewModel;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private AuthViewModel authViewModel;
    private MainViewModel mainViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        CatCareViewModelFactory factory = new CatCareViewModelFactory(requireContext());
        authViewModel = new ViewModelProvider(requireActivity(), factory).get(AuthViewModel.class);
        mainViewModel = new ViewModelProvider(requireActivity(), factory).get(MainViewModel.class);

        authViewModel.getCurrentUser().observe(getViewLifecycleOwner(), currentUser -> {
            if (currentUser != null) {
                binding.textProfileEmail.setText(currentUser.getEmail());
                binding.textProfileUid.setText(String.format("UID: %s", currentUser.getId()));
                binding.textProfileStatus.setText(currentUser.isGuest() ? "● Гостевой доступ" : "● Авторизованный аккаунт");
            } else {
                binding.textProfileEmail.setText("andrey.goncharov@mirea.ru");
                binding.textProfileUid.setText("UID: local_mirea_user_id");
                binding.textProfileStatus.setText("● Локальная сессия");
            }
        });

        mainViewModel.getFavoritesListLiveData().observe(getViewLifecycleOwner(), favorites -> {
            int count = favorites != null ? favorites.size() : 0;
            binding.textFavoritesCount.setText(String.format("Избранных пород в Room SQLite: %d", count));
        });

        binding.buttonSignOut.setOnClickListener(v -> {
            authViewModel.signOut();
            Intent intent = new Intent(requireActivity(), LoginActivity.class);
            startActivity(intent);
            requireActivity().finish();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
