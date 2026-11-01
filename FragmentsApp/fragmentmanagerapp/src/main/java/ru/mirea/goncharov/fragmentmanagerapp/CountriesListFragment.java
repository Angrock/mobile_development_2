package ru.mirea.goncharov.fragmentmanagerapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CountriesListFragment extends Fragment {

    private ShareViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_countries_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ShareViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewCountries);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        List<Country> countries = getSampleCountries();
        CountryAdapter adapter = new CountryAdapter(countries, country -> {
            viewModel.selectCountry(country);

            // Navigate to DetailsFragment adding to back stack
            getParentFragmentManager().beginTransaction()
                    .setReorderingAllowed(true)
                    .replace(R.id.fragment_container_manager, new CountryDetailsFragment())
                    .addToBackStack("country_details")
                    .commit();
        });

        recyclerView.setAdapter(adapter);
    }

    private List<Country> getSampleCountries() {
        List<Country> list = new ArrayList<>();
        list.add(new Country("Россия", "Москва", "146 млн", "17 098 246 кв. км", "Российский рубль (RUB)", "🇷🇺",
                "Крупнейшее государство мира, расположенное на востоке Европы и севере Азии. Богато природными ресурсами, научным и культурным наследием."));
        list.add(new Country("Китай", "Пекин", "1.41 млрд", "9 596 961 кв. км", "Китайский юань (CNY)", "🇨🇳",
                "Древнейшая непрерывная цивилизация и одна из ведущих мировых экономик с передовой индустрией высоких технологий."));
        list.add(new Country("Германия", "Берлин", "84 млн", "357 022 кв. км", "Евро (EUR)", "🇩🇪",
                "Крупнейшая экономика Европейского союза, мировой лидер в машиностроении, автоматизации и точной инженерии."));
        list.add(new Country("Бразилия", "Бразилиа", "214 млн", "8 515 767 кв. км", "Бразильский реал (BRL)", "🇧🇷",
                "Крупнейшая страна Южной Америки с уникальной экосистемой бассейна реки Амазонки и богатыми аграрными ресурсами."));
        list.add(new Country("Япония", "Токио", "125 млн", "377 975 кв. км", "Японская иена (JPY)", "🇯🇵",
                "Островное государство Восточной Азии, мировой технологический флагман в робототехнике, электронике и автомобилестроении."));
        return list;
    }
}
