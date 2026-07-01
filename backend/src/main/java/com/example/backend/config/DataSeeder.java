package com.example.backend.config;

import com.example.backend.entity.Car;
import com.example.backend.repository.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner loadData(CarRepository carRepository) {
        return args -> {
            if (carRepository.count() == 0) {
                carRepository.saveAll(List.of(
                    createCar("Hyundai", "Creta", "SX", 1500000.0, "PETROL", 16.8, 4, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Hyundai/Creta/10495/1705465218824/front-left-side-47.jpg"),
                    createCar("Kia", "Seltos", "HTX", 1520000.0, "DIESEL", 19.1, 3, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Kia/Seltos/10470/1688452404374/front-left-side-47.jpg"),
                    createCar("Tata", "Nexon", "Creative", 1150000.0, "PETROL", 17.4, 5, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Tata/Nexon/11104/1697697223126/front-left-side-47.jpg"),
                    createCar("Maruti", "Brezza", "ZXI", 1100000.0, "PETROL", 19.8, 4, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Maruti/Brezza/8679/1675858641974/front-left-side-47.jpg"),
                    createCar("Honda", "City", "V", 1200000.0, "PETROL", 17.8, 4, "SEDAN", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Honda/City/9710/1677914238515/front-left-side-47.jpg"),
                    createCar("Mahindra", "XUV700", "AX7", 2000000.0, "DIESEL", 15.0, 5, "SUV", 7, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Mahindra/XUV700/8627/1628766155940/front-left-side-47.jpg"),
                    createCar("Toyota", "Hyryder", "G Hybrid", 1800000.0, "HYBRID", 27.9, 4, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Toyota/Urban-Cruiser-Hyryder/9130/1665042457850/front-left-side-47.jpg"),
                    createCar("MG", "Astor", "Smart", 1400000.0, "PETROL", 14.5, 4, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/MG/Astor/8615/1633590059530/front-left-side-47.jpg"),
                    createCar("Hyundai", "i20", "Asta", 900000.0, "PETROL", 20.0, 3, "HATCHBACK", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Hyundai/i20/10850/1694154944598/front-left-side-47.jpg"),
                    createCar("Maruti", "Swift", "ZXI", 800000.0, "PETROL", 22.3, 2, "HATCHBACK", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Maruti/Swift/11494/1715243176043/front-left-side-47.jpg"),
                    createCar("Tata", "Punch", "Accomplished", 750000.0, "PETROL", 20.0, 5, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Tata/Punch/11516/1714457636166/front-left-side-47.jpg"),
                    createCar("Mahindra", "Scorpio-N", "Z8", 1900000.0, "DIESEL", 14.0, 5, "SUV", 7, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Mahindra/Scorpio-N/8966/1656336338549/front-left-side-47.jpg"),
                    createCar("Kia", "Carens", "Luxury", 1600000.0, "PETROL", 16.2, 3, "MUV", 7, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Kia/Carens/10364/1680517595701/front-left-side-47.jpg"),
                    createCar("Toyota", "Innova Crysta", "GX", 2000000.0, "DIESEL", 15.6, 5, "MUV", 7, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Toyota/Innova-Crysta/10188/1681285223075/front-left-side-47.jpg"),
                    createCar("Tata", "Tiago EV", "XZ+", 1000000.0, "EV", 315.0, 4, "HATCHBACK", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Tata/Tiago-EV/9324/1664364175376/front-left-side-47.jpg"),
                    // Adding more detailed cars directly from Cardekho for better suggestions
                    createCar("Mahindra", "Thar", "LX 4-Str Hard Top", 1550000.0, "DIESEL", 15.2, 4, "SUV", 4, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Mahindra/Thar/11644/1712217688226/front-left-side-47.jpg"),
                    createCar("Hyundai", "Verna", "SX", 1600000.0, "PETROL", 20.6, 5, "SEDAN", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Hyundai/Verna/9418/1679469796016/front-left-side-47.jpg"),
                    createCar("Tata", "Safari", "Accomplished", 2200000.0, "DIESEL", 16.3, 5, "SUV", 7, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Tata/Safari/11105/1697525381657/front-left-side-47.jpg"),
                    createCar("Maruti", "Grand Vitara", "Alpha Plus Hybrid", 1900000.0, "HYBRID", 27.97, 4, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Maruti/Grand-Vitara/9174/1664278453479/front-left-side-47.jpg"),
                    createCar("Kia", "Sonet", "HTX", 1250000.0, "PETROL", 18.4, 3, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Kia/Sonet/11099/1703223048924/front-left-side-47.jpg"),
                    createCar("Toyota", "Fortuner", "Legender", 4300000.0, "DIESEL", 10.0, 5, "SUV", 7, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Toyota/Fortuner/8241/1609921660871/front-left-side-47.jpg"),
                    createCar("Mahindra", "XUV300", "W8", 1200000.0, "PETROL", 17.0, 5, "SUV", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Mahindra/XUV300/10571/1689658742138/front-left-side-47.jpg"),
                    createCar("Honda", "Amaze", "VX", 950000.0, "PETROL", 18.6, 4, "SEDAN", 5, "https://stimg.cardekho.com/images/carexteriorimages/630x420/Honda/Amaze/10502/1689759368383/front-left-side-47.jpg")
                ));
            }
        };
    }

    private Car createCar(String make, String model, String variant, Double price, String fuel, Double mileage, Integer safety, String body, Integer seats, String image) {
        Car car = new Car();
        car.setMake(make);
        car.setModel(model);
        car.setVariantName(variant);
        car.setPrice(price);
        car.setFuelType(fuel);
        car.setMileage(mileage);
        car.setSafetyRating(safety);
        car.setBodyType(body);
        car.setSeatCount(seats);
        car.setImageUrl(image);
        car.setYear(2023); // Default year to avoid null values
        return car;
    }
}
