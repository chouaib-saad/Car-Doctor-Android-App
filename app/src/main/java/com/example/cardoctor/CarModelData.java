package com.example.cardoctor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CarModelData {
    // Map to store car manufacturers and their models
    private static final Map<String, List<String>> carModels = new HashMap<>();

    // Initialize the data
    static {
        // Volkswagen models
        List<String> volkswagenModels = new ArrayList<>();
        volkswagenModels.add("Golf");
        volkswagenModels.add("Passat");
        volkswagenModels.add("Tiguan");
        volkswagenModels.add("Jetta");
        volkswagenModels.add("Atlas");
        volkswagenModels.add("Arteon");
        volkswagenModels.add("Taos");
        volkswagenModels.add("Touareg");
        volkswagenModels.add("Amarok (Pickup Truck)");
        volkswagenModels.add("Up! (City Car)");
        volkswagenModels.add("Scirocco (Sports Car)");
        volkswagenModels.add("Sharan (Minivan)");
        carModels.put("Volkswagen", volkswagenModels);

        // Hyundai models
        List<String> hyundaiModels = new ArrayList<>();
        hyundaiModels.add("Sonata");
        hyundaiModels.add("Elantra");
        hyundaiModels.add("Tucson");
        hyundaiModels.add("Santa Fe");
        hyundaiModels.add("Palisade");
        hyundaiModels.add("Accent (Sedan)");
        hyundaiModels.add("Veloster (Sports Car)");
        hyundaiModels.add("Kona (Compact SUV)");
        hyundaiModels.add("Venue (Subcompact SUV)");
        hyundaiModels.add("Nexo (Hydrogen Fuel Cell SUV)");
        hyundaiModels.add("Ioniq (Electric Vehicle)");
        hyundaiModels.add("Genesis (Luxury Sedan)");
        carModels.put("Hyundai", hyundaiModels);

        // Toyota models
        List<String> toyotaModels = new ArrayList<>();
        toyotaModels.add("Camry");
        toyotaModels.add("Corolla");
        toyotaModels.add("RAV4");
        toyotaModels.add("Highlander");
        toyotaModels.add("Tacoma");
        toyotaModels.add("Sienna (Minivan)");
        toyotaModels.add("Tundra (Pickup Truck)");
        toyotaModels.add("4Runner (SUV)");
        toyotaModels.add("86 (Sports Car)");
        toyotaModels.add("Prius (Hybrid)");
        toyotaModels.add("Mirai (Hydrogen Fuel Cell)");
        toyotaModels.add("Lexus (Luxury Brand)");
        carModels.put("Toyota", toyotaModels);

        // BMW models
        List<String> bmwModels = new ArrayList<>();
        bmwModels.add("3 Series (Sedan)");
        bmwModels.add("5 Series (Sedan)");
        bmwModels.add("X3 (SUV)");
        bmwModels.add("X5 (SUV)");
        bmwModels.add("X7 (SUV)");
        bmwModels.add("2 Series (Coupe/Gran Coupe)");
        bmwModels.add("4 Series (Gran Coupe/Convertible)");
        bmwModels.add("6 Series (Gran Turismo)");
        bmwModels.add("7 Series (Sedan)");
        bmwModels.add("8 Series (Coupe/Gran Coupe/Convertible)");
        bmwModels.add("i3 (Electric Vehicle)");
        bmwModels.add("i4 (Electric Vehicle)");
        bmwModels.add("iX (Electric SUV)");
        bmwModels.add("Z4 (Roadster)");
        bmwModels.add("M Series (Performance Models)");
        carModels.put("BMW", bmwModels);

        // Nissan models
        List<String> nissanModels = new ArrayList<>();
        nissanModels.add("Sentra");
        nissanModels.add("Altima");
        nissanModels.add("Rogue");
        nissanModels.add("Pathfinder");
        nissanModels.add("Armada");
        nissanModels.add("Versa (Sedan)");
        nissanModels.add("Kicks (Subcompact SUV)");
        nissanModels.add("Murano (Mid-Size SUV)");
        nissanModels.add("Frontier (Mid-Size Pickup Truck)");
        nissanModels.add("Titan (Full-Size Pickup Truck)");
        nissanModels.add("LEAF (Electric Vehicle)");
        nissanModels.add("Z (Sports Car)");
        nissanModels.add("Infiniti (Luxury Brand)");
        carModels.put("Nissan", nissanModels);

        // Ford models
        List<String> fordModels = new ArrayList<>();
        fordModels.add("F-Series (Super Duty Trucks)");
        fordModels.add("Mustang (Sports Car)");
        fordModels.add("Escape (Compact SUV)");
        fordModels.add("Explorer (Mid-Size SUV)");
        fordModels.add("Expedition (Full-Size SUV)");
        fordModels.add("Bronco (Off-Road SUV)");
        fordModels.add("Maverick (Compact Pickup Truck)");
        fordModels.add("Ranger (Mid-Size Pickup Truck)");
        fordModels.add("Edge (Mid-Size Crossover)");
        fordModels.add("Fiesta (Subcompact Car)");
        fordModels.add("Focus (Compact Car)");
        fordModels.add("Fusion (Mid-Size Sedan)");
        fordModels.add("Taurus (Full-Size Sedan)");
        fordModels.add("EcoSport (Subcompact SUV)");
        fordModels.add("Mach-E (Electric SUV)");
        carModels.put("Ford", fordModels);

        // Skoda models
        List<String> skodaModels = new ArrayList<>();
        skodaModels.add("Octavia (Sedan)");
        skodaModels.add("Karoq (Compact SUV)");
        skodaModels.add("Kodiaq (Mid-Size SUV)");
        skodaModels.add("Superb (Large Sedan)");
        skodaModels.add("Enyaq (Electric SUV)");
        skodaModels.add("Scala (Hatchback)");
        skodaModels.add("Kamiq (City SUV)");
        skodaModels.add("Fabia (Subcompact Car)");
        carModels.put("Skoda", skodaModels);

        // Porsche models
        List<String> porscheModels = new ArrayList<>();
        porscheModels.add("911 (Sports Car)");
        porscheModels.add("Macan (Compact SUV)");
        porscheModels.add("Cayenne (Mid-Size SUV)");
        porscheModels.add("Taycan (Electric Sedan)");
        porscheModels.add("Panamera (Luxury Gran Turismo)");
        porscheModels.add("718 (Sports Car)");
        carModels.put("Porsche", porscheModels);

        // Kia models
        List<String> kiaModels = new ArrayList<>();
        kiaModels.add("Rio (Subcompact Car)");
        kiaModels.add("Sorento (Mid-Size SUV)");
        kiaModels.add("Sportage (Compact SUV)");
        kiaModels.add("Telluride (Full-Size SUV)");
        kiaModels.add("Seltos (Compact SUV)");
        kiaModels.add("Soul (Boxy Crossover)");
        kiaModels.add("Niro (Hybrid/Electric Crossover)");
        kiaModels.add("Stinger (Sports Sedan)");
        kiaModels.add("K5 (Mid-Size Sedan)");
        kiaModels.add("Forte (Compact Sedan)");
        carModels.put("Kia", kiaModels);

        // Land Rover models
        List<String> landRoverModels = new ArrayList<>();
        landRoverModels.add("Range Rover (Luxury SUV)");
        landRoverModels.add("Discovery (Mid-Size SUV)");
        landRoverModels.add("Defender (Off-Road SUV)");
        landRoverModels.add("Evoque (Compact SUV)");
        landRoverModels.add("Velar (Mid-Size SUV)");
        carModels.put("Land Rover", landRoverModels);

        // Mercedes-Benz models
        List<String> mercedesBenzModels = new ArrayList<>();
        mercedesBenzModels.add("A-Class (Compact Car)");
        mercedesBenzModels.add("B-Class (Compact MPV)");
        mercedesBenzModels.add("C-Class (Sedan)");
        mercedesBenzModels.add("E-Class (Sedan)");
        mercedesBenzModels.add("S-Class (Luxury Sedan)");
        mercedesBenzModels.add("GLA-Class (Compact SUV)");
        mercedesBenzModels.add("GLC-Class (Compact SUV)");
        mercedesBenzModels.add("GLE-Class (Mid-Size SUV)");
        mercedesBenzModels.add("GLS-Class (Full-Size SUV)");
        mercedesBenzModels.add("G-Class (Luxury Off-Road SUV)");
        mercedesBenzModels.add("CLA-Class (Compact Sedan)");
        mercedesBenzModels.add("CLS-Class (Luxury Sedan)");
        mercedesBenzModels.add("AMG-Series (Performance Models)");
        mercedesBenzModels.add("Maybach (Ultra-Luxury Brand)");
        carModels.put("Mercedes-Benz", mercedesBenzModels);

        // Isuzu models
        List<String> isuzuModels = new ArrayList<>();
        isuzuModels.add("D-Max (Pickup Truck)");
        isuzuModels.add("MU-X (Mid-Size SUV)");
        isuzuModels.add("NPR (Light Duty Truck)");
        isuzuModels.add("NRR (Medium Duty Truck)");
        isuzuModels.add("NLR (Low-Cab Forward Truck)");
        isuzuModels.add("Reach (School Bus)");
        carModels.put("Isuzu", isuzuModels);

        // GMC models
        List<String> gmcModels = new ArrayList<>();
        gmcModels.add("Canyon (Mid-Size Pickup Truck)");
        gmcModels.add("Sierra (Full-Size Pickup Truck)");
        gmcModels.add("Acadia (Mid-Size SUV)");
        gmcModels.add("Yukon (Full-Size SUV)");
        gmcModels.add("Terrain (Compact SUV)");
        gmcModels.add("Canyon (Mid-Size Truck)");
        gmcModels.add("Savana (Cargo Van)");
        carModels.put("GMC", gmcModels);

        // Jaguar models
        List<String> jaguarModels = new ArrayList<>();
        jaguarModels.add("F-Type (Sports Car)");
        jaguarModels.add("XE (Sport Sedan)");
        jaguarModels.add("XF (Luxury Sedan)");
        jaguarModels.add("E-Pace (Compact SUV)");
        jaguarModels.add("F-Pace (Mid-Size SUV)");
        jaguarModels.add("I-Pace (Electric SUV)");
        carModels.put("Jaguar", jaguarModels);

        // Mazda models
        List<String> mazdaModels = new ArrayList<>();
        mazdaModels.add("3 (Compact Car)");
        mazdaModels.add("CX-5 (Compact SUV)");
        mazdaModels.add("MX-5 Miata (Sports Car)");
        mazdaModels.add("CX-9 (Mid-Size SUV)");
        mazdaModels.add("6 (Mid-Size Sedan)");
        mazdaModels.add("2 (Sports Car)");
        mazdaModels.add("CX-30 (Subcompact SUV)");
        mazdaModels.add("BT-50 (Pickup Truck)");
        carModels.put("Mazda", mazdaModels);

        // Chevrolet models
        List<String> chevroletModels = new ArrayList<>();
        chevroletModels.add("Silverado (Full-Size Pickup Truck)");
        chevroletModels.add("Camaro (Sports Car)");
        chevroletModels.add("Tahoe (Full-Size SUV)");
        chevroletModels.add("Equinox (Compact SUV)");
        chevroletModels.add("Malibu (Mid-Size Sedan)");
        chevroletModels.add("Spark (Subcompact Car)");
        chevroletModels.add("Colorado (Mid-Size Pickup Truck)");
        chevroletModels.add("Blazer (Mid-Size SUV)");
        chevroletModels.add("Bolt EV (Electric Vehicle)");
        chevroletModels.add("Corvette (Sports Car)");
        chevroletModels.add("Traverse (Mid-Size SUV)");
        carModels.put("Chevrolet", chevroletModels);

        // Chrysler models
        List<String> chryslerModels = new ArrayList<>();
        chryslerModels.add("Pacifica (Minivan)");
        chryslerModels.add("300 (Full-Size Sedan)");
        chryslerModels.add("Voyager (Minivan)");
        chryslerModels.add("Pacifica Hybrid (Plug-In Hybrid Minivan)");
        carModels.put("Chrysler", chryslerModels);


        // Geely models
        List<String> geelyModels = new ArrayList<>();
        geelyModels.add("Geely Emgrand (Compact Sedan)");
        geelyModels.add("Geely Emgrand L (Compact Sedan)");
        geelyModels.add("Geely Binrui (Compact Sedan)");
        geelyModels.add("Geely Xingrui (Mid-Size Sedan)");
        geelyModels.add("Geely Boyue L (Compact SUV)");
        geelyModels.add("Geely Boyue Cool (Compact SUV)");
        geelyModels.add("Geely Binyue (Subcompact SUV)");
        geelyModels.add("Geely Xingyue (Compact Coupe SUV)");
        geelyModels.add("Geely Xingyue L (Mid-Size SUV)");
        geelyModels.add("Geely Haoyue L (Mid-Size SUV)");
        carModels.put("Geely", geelyModels);



        // Mitsubishi models
        List<String> mitsubishiModels = new ArrayList<>();
        mitsubishiModels.add("Mirage G4");
        mitsubishiModels.add("Mirage");
        mitsubishiModels.add("Eclipse Cross");
        mitsubishiModels.add("Outlander");
        mitsubishiModels.add("Outlander Sport (ASX in some regions)");
        mitsubishiModels.add("Mighty Max (discontinued)");
        mitsubishiModels.add("Raider (discontinued)");
        mitsubishiModels.add("Chariot (discontinued)");
        mitsubishiModels.add("Dion (discontinued)");
        mitsubishiModels.add("Grandis (discontinued)");
        mitsubishiModels.add("Eclipse (discontinued)");
        mitsubishiModels.add("3000GT (discontinued)");
        mitsubishiModels.add("i-MiEV");
        carModels.put("Mitsubishi", mitsubishiModels);



        // Lexus models
        List<String> lexusModels = new ArrayList<>();
        lexusModels.add("Lexus ES (Sedan)");
        lexusModels.add("Lexus IS (Sedan)");
        lexusModels.add("Lexus GS (Sedan) (Discontinued)");
        lexusModels.add("Lexus LS (Sedan)");
        lexusModels.add("Lexus RC (Coupe)");
        lexusModels.add("Lexus LC (Coupe)");
        lexusModels.add("Lexus UX (Compact SUV)");
        lexusModels.add("Lexus NX (Compact SUV)");
        lexusModels.add("Lexus RX (Mid-Size SUV)");
        lexusModels.add("Lexus GX (Mid-Size SUV)");
        lexusModels.add("Lexus LX (Full-Size SUV)");
        lexusModels.add("Lexus CT (Hatchback) (Discontinued)");
        lexusModels.add("Lexus RC F (Performance Coupe)");
        lexusModels.add("Lexus LC F (Performance Coupe)");
        lexusModels.add("Lexus GS F (Performance Sedan) (Discontinued)");
        lexusModels.add("Lexus LFA (Supercar) (Discontinued)");
        carModels.put("Lexus", lexusModels);


        // Dodge models
        List<String> dodgeModels = new ArrayList<>();
        dodgeModels.add("Charger (Muscle Car)");
        dodgeModels.add("Challenger (Muscle Car)");
        dodgeModels.add("Durango (Full-Size SUV)");
        dodgeModels.add("RAM (Pickup Truck Line)");
        dodgeModels.add("Journey (Mid-Size SUV)");
        dodgeModels.add("Avenger (Mid-Size Sedan)");
        dodgeModels.add("Caliber (Compact Car)");
        dodgeModels.add("Nitro (Mid-Size SUV)");
        carModels.put("Dodge", dodgeModels);

        // Cadillac models
        List<String> cadillacModels = new ArrayList<>();
        cadillacModels.add("Escalade (Full-Size SUV)");
        cadillacModels.add("CT4 (Luxury Compact Sedan)");
        cadillacModels.add("XT5 (Compact SUV)");
        cadillacModels.add("CT5-V (Performance Sedan)");
        cadillacModels.add("XT6 (Mid-Size SUV)");
        cadillacModels.add("CT6 (Luxury Sedan)");
        cadillacModels.add("XT4 (Compact Luxury SUV)");
        cadillacModels.add("Escalade-V (Performance SUV)");
        carModels.put("Cadillac", cadillacModels);

        // Infiniti models
        List<String> infinitiModels = new ArrayList<>();
        infinitiModels.add("QX80 (Full-Size SUV)");
        infinitiModels.add("Q50 (Sport Sedan)");
        infinitiModels.add("QX55 (Mid-Size SUV)");
        infinitiModels.add("QX60 (Mid-Size SUV)");
        infinitiModels.add("G37 (Luxury Coupe/Sedan)");
        infinitiModels.add("Q Inspiration (Electric Sedan Concept)");
        infinitiModels.add("QX Inspiration (Electric SUV Concept)");
        carModels.put("Infiniti", infinitiModels);

        // Renault models
        List<String> renaultModels = new ArrayList<>();
        renaultModels.add("Megane (Compact Car)");
        renaultModels.add("Clio (Subcompact Car)");
        renaultModels.add("Captur (Subcompact SUV)");
        renaultModels.add("Koleos (Mid-Size SUV)");
        renaultModels.add("Kadjar (Compact SUV)");
        renaultModels.add("Twingo (City Car)");
        renaultModels.add("Arkana (Compact Crossover)");
        renaultModels.add("Scenic (Minivan)");
        carModels.put("Renault", renaultModels);

        // Audi models
        List<String> audiModels = new ArrayList<>();
        audiModels.add("A4 (Luxury Sedan)");
        audiModels.add("A3 (Compact Sedan)");
        audiModels.add("Q5 (Compact SUV)");
        audiModels.add("Q7 (Mid-Size SUV)");
        audiModels.add("A6 (Mid-Size Sedan)");
        audiModels.add("TT (Sports Car)");
        audiModels.add("Q3 (Subcompact SUV)");
        audiModels.add("A5 (Coupe/Sportback)");
        audiModels.add("S/RS Series (Performance Models)");
        audiModels.add("e-tron (Electric SUV)");
        carModels.put("Audi", audiModels);

        // Mercury models
        List<String> mercuryModels = new ArrayList<>();
        mercuryModels.add("Grand Marquis (Full-Size Sedan)");
        mercuryModels.add("Milan (Mid-Size Sedan)");
        mercuryModels.add("Mariner (Mid-Size SUV)");
        mercuryModels.add("Mountaineer (Mid-Size SUV)");
        mercuryModels.add("Sable (Mid-Size Sedan)");
        carModels.put("Mercury", mercuryModels);
    }

    // Method to get the list of models for a given manufacturer
    public static List<String> getModelsForManufacturer(String manufacturer) {
        return carModels.get(manufacturer);
    }
}
