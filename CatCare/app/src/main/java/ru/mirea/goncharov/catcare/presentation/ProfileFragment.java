package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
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

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.presentation.viewmodels.AuthViewModel;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class ProfileFragment extends Fragment {

    private AuthViewModel authViewModel;
    private MainViewModel mainViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textEmail = view.findViewById(R.id.textProfileEmail);
        TextView textUid = view.findViewById(R.id.textProfileUid);
        TextView textStatus = view.findViewById(R.id.textProfileStatus);
        TextView textFavorites = view.findViewById(R.id.textFavoritesCount);
        Button buttonSignOut = view.findViewById(R.id.buttonSignOut);

        authViewModel = new ViewModelProvider(requireActivity()).get(AuthViewModel.class);
        mainViewModel = new ViewModelProvider(requireActivity()).get(MainViewModel.class);

        authViewModel.getCurrentUser().observe(getViewLifecycleOwner(), currentUser -> {
            if (currentUser != null) {
                textEmail.setText(currentUser.getEmail());
                textUid.setText(String.format("UID: %s", currentUser.getId()));
                textStatus.setText(currentUser.isGuest() ? "● Гостевой доступ" : "● Авторизованный аккаунт");
            } else {
                textEmail.setText("andrey.goncharov@mirea.ru");
                textUid.setText("UID: local_mirea_user_id");
                textStatus.setText("● Локальная сессия");
            }
        });

        mainViewModel.getFavoritesListLiveData().observe(getViewLifecycleOwner(), favorites -> {
            int count = favorites != null ? favorites.size() : 0;
            textFavorites.setText(String.format("Избранных пород в Room SQLite: %d", count));
        });

        buttonSignOut.setOnClickListener(v -> {
            authViewModel.signOut();
            Intent intent = new Intent(requireActivity(), LoginActivity.class);
            startActivity(intent);
            requireActivity().finish();
        });
    }
}
