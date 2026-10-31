package ru.mirea.goncharov.catcare.data.storage.network;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.goncharov.catcare.data.models.BreedDataModel;

public class NetworkApi {

    public List<BreedDataModel> fetchBreedsFromJson() {
        List<BreedDataModel> breeds = new ArrayList<>();

        breeds.add(new BreedDataModel(
                "siam",
                "Сиамская кошка (Siamese)",
                "Активная, общительная, сообразительная, ласковая",
                "Таиланд",
                "Сиамская кошка — одна из самых известных и узнаваемых пород с выразительными сапфирово-синими глазами и контрастным окрасом колор-пойнт.",
                "12 - 15 лет",
                "https://cdn2.thecatapi.com/images/ai6loYioq.jpg"
        ));

        breeds.add(new BreedDataModel(
                "mcoo",
                "Мейн-кун (Maine Coon)",
                "Спокойный, дружелюбный, игривый, нежный гигант",
                "США",
                "Крупнейшая аборигенная порода кошек Северной Америки. Отличается мощным телосложением, пушистым воротником и кисточками на ушах.",
                "12 - 15 лет",
                "https://cdn2.thecatapi.com/images/O3btzLlsO.png"
        ));

        breeds.add(new BreedDataModel(
                "bsho",
                "Британская короткошерстная (British Shorthair)",
                "Сдержанная, терпеливая, преданная, независимая",
                "Великобритания",
                "Классическая британская плюшевая кошка с крепким костяком, круглыми янтарными глазами и плотным подшерстком.",
                "12 - 17 лет",
                "https://cdn2.thecatapi.com/images/s4wQfYoEk.jpg"
        ));

        breeds.add(new BreedDataModel(
                "beng",
                "Бенгальская кошка (Bengal)",
                "Энергичная, любознательная, ловкая, атлетичная",
                "США",
                "Гибридная порода, выведенная путем скрещивания домашней кошки с диким азиатским леопардовым котом. Имеет шелковистый леопардовый окрас.",
                "12 - 16 лет",
                "https://cdn2.thecatapi.com/images/O3btzLlsO.png"
        ));

        breeds.add(new BreedDataModel(
                "sibe",
                "Сибирская кошка (Siberian)",
                "Сильная, смелая, привязанная к семье, гипоаллергенная",
                "Россия",
                "Древняя естественная порода длинношерстных кошек из Сибири с великолепной водоотталкивающей шерстью и крепким сибирским здоровьем.",
                "15 - 18 лет",
                "https://cdn2.thecatapi.com/images/3bkZAjRh1.jpg"
        ));

        breeds.add(new BreedDataModel(
                "pers",
                "Персидская кошка (Persian)",
                "Тихая, спокойная, нежная, вальяжная",
                "Иран",
                "Одна из старейших и популярнейших пород с длинной струящейся шерстью и миловидной круглой мордочкой.",
                "10 - 15 лет",
                "https://cdn2.thecatapi.com/images/0XYvRd7oD.jpg"
        ));

        return breeds;
    }
}
