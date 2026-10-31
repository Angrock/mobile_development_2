package ru.mirea.goncharov.catcare.data.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class BreedRepositoryImpl implements BreedRepository {
    private final List<Breed> mockBreeds;
    private final List<Breed> mockFavorites;

    public BreedRepositoryImpl() {
        mockBreeds = new ArrayList<>();
        mockFavorites = new ArrayList<>();

        mockBreeds.add(new Breed(
                "siam",
                "Сиамская кошка (Siamese)",
                "Активная, общительная, умная, ласковая",
                "Таиланд",
                "Сиамская кошка — одна из самых известных и узнаваемых пород короткошерстных кошек с выразительными голубыми глазами и контрастными поинтами.",
                "12 - 15 лет",
                "https://cdn2.thecatapi.com/images/ai6loYioq.jpg",
                false
        ));

        mockBreeds.add(new Breed(
                "mcoo",
                "Мейн-кун (Maine Coon)",
                "Спокойный, дружелюбный, игривый, нежный гигант",
                "США",
                "Крупнейшая аборигенная порода кошек Северной Америки. Отличается густой шерстью, кисточками на ушах и внушительными размерами.",
                "12 - 15 лет",
                "https://cdn2.thecatapi.com/images/O3btzLlsO.png",
                false
        ));

        mockBreeds.add(new Breed(
                "bsho",
                "Британская короткошерстная (British Shorthair)",
                "Сдержанная, терпеливая, преданная, независимая",
                "Великобритания",
                "Классическая британская плюшевая кошка с мощным телосложением, круглыми янтарными глазами и плотным подшерстком.",
                "12 - 17 лет",
                "https://cdn2.thecatapi.com/images/s4wQfYoEk.jpg",
                false
        ));

        mockBreeds.add(new Breed(
                "beng",
                "Бенгальская кошка (Bengal)",
                "Энергичная, любознательная, ловкая, атлетичная",
                "США",
                "Порода, выведенная путем скрещивания домашней кошки с диким азиатским леопардовым котом. Отличается роскошным леопардовым узором.",
                "12 - 16 лет",
                "https://cdn2.thecatapi.com/images/O3btzLlsO.png",
                false
        ));

        mockBreeds.add(new Breed(
                "sibe",
                "Сибирская кошка (Siberian)",
                "Сильная, смелая, привязанная к семье, гипоаллергенная шерсть",
                "Россия",
                "Древняя аборигенная порода длинношерстных кошек из Сибири с великолепной водоотталкивающей шерстью и крепким здоровьем.",
                "15 - 18 лет",
                "https://cdn2.thecatapi.com/images/3bkZAjRh1.jpg",
                false
        ));
    }

    @Override
    public List<Breed> getBreeds() {
        return new ArrayList<>(mockBreeds);
    }

    @Override
    public Breed getBreedDetails(String breedId) {
        for (Breed b : mockBreeds) {
            if (b.getId().equalsIgnoreCase(breedId)) {
                return b;
            }
        }
        return mockBreeds.get(0);
    }

    @Override
    public boolean saveFavorite(Breed breed) {
        if (breed == null) {
            return false;
        }
        for (Breed b : mockFavorites) {
            if (b.getId().equalsIgnoreCase(breed.getId())) {
                return true;
            }
        }
        mockFavorites.add(breed);
        return true;
    }

    @Override
    public List<Breed> getFavorites() {
        return new ArrayList<>(mockFavorites);
    }

    @Override
    public boolean removeFavorite(String breedId) {
        return mockFavorites.removeIf(b -> b.getId().equalsIgnoreCase(breedId));
    }
}
