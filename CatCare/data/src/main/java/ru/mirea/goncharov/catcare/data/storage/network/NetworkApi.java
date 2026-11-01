package ru.mirea.goncharov.catcare.data.storage.network;

import android.util.Log;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.mirea.goncharov.catcare.data.models.BreedDataModel;

public class NetworkApi {

    private static final String TAG = "CatCareNetworkApi";
    public static final String BASE_URL = "https://api.thecatapi.com/";

    private final TheCatApiService catApiService;

    public NetworkApi() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        this.catApiService = retrofit.create(TheCatApiService.class);
    }

    public List<BreedDataModel> fetchBreedsFromJson() {
        try {
            Call<List<TheCatApiBreedDto>> call = catApiService.getBreeds(10);
            Response<List<TheCatApiBreedDto>> response = call.execute();

            if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                Log.d(TAG, "Retrofit API request successful: HTTP " + response.code() + ", breeds: " + response.body().size());
                List<BreedDataModel> result = new ArrayList<>();
                for (TheCatApiBreedDto dto : response.body()) {
                    String imgUrl = (dto.getImage() != null && dto.getImage().getUrl() != null)
                            ? dto.getImage().getUrl()
                            : "https://cdn2.thecatapi.com/images/ai6loYioq.jpg";

                    result.add(new BreedDataModel(
                            dto.getId() != null ? dto.getId() : "cat_" + System.currentTimeMillis(),
                            dto.getName() != null ? dto.getName() : "Порода кошек",
                            dto.getTemperament() != null ? dto.getTemperament() : "Дружелюбная, игривая",
                            dto.getOrigin() != null ? dto.getOrigin() : "Планета Земля",
                            dto.getDescription() != null ? dto.getDescription() : "Описание породы",
                            dto.getLifeSpan() != null ? dto.getLifeSpan() + " лет" : "12-15 лет",
                            imgUrl
                    ));
                }
                return result;
            } else {
                Log.w(TAG, "Retrofit response unsuccessful: HTTP " + response.code() + ", using fallback catalog");
            }
        } catch (IOException | RuntimeException e) {
            Log.e(TAG, "Network request failed: " + e.getMessage() + ". Activating offline fallback catalog.", e);
        }

        // Offline / error fallback catalog
        return getFallbackBreeds();
    }

    private List<BreedDataModel> getFallbackBreeds() {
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
