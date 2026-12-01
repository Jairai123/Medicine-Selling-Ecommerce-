package com.ecommerce.config;

import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;

@Component
public class DataLoader implements CommandLineRunner {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataLoader(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        String[] categoryNames = {
            "Pain Relief",
            "Cold & Cough",
            "Fever",
            "Allergy",
            "Digestive Care",
            "Vitamins",
            "Diabetes Care",
            "Heart Care",
            "Skin Care",
            "Hair Care",
            "Baby Care",
            "First Aid",
            "Oral Care",
            "Eye Care",
            "Personal Care"
        };

        List<Category> categories = new ArrayList<>();
        for (String name : categoryNames) {
            Category category = categoryRepository.findAll().stream()
                    .filter(c -> c.getName().equalsIgnoreCase(name))
                    .findFirst().orElse(null);
            if (category == null) {
                category = new Category();
                category.setName(name);
                category = categoryRepository.save(category);
            }
            categories.add(category);
        }

        List<Product> products = new ArrayList<>();
        addProduct(products, "Pain Relief Tablet", categories.get(0), 42, 17,
                "Demo product for testing the medicine e-commerce application.", "sample_product_001.png");
        addProduct(products, "Muscle Relief Gel", categories.get(0), 59, 24,
                "Demo product for testing the medicine e-commerce application.", "sample_product_002.png");
        addProduct(products, "Headache Relief Tablet", categories.get(0), 76, 31,
                "Demo product for testing the medicine e-commerce application.", "sample_product_003.png");
        addProduct(products, "Joint Care Tablet", categories.get(0), 93, 38,
                "Demo product for testing the medicine e-commerce application.", "sample_product_004.png");
        addProduct(products, "Back Pain Relief Gel", categories.get(0), 110, 45,
                "Demo product for testing the medicine e-commerce application.", "sample_product_005.png");
        addProduct(products, "Body Pain Tablet", categories.get(0), 127, 52,
                "Demo product for testing the medicine e-commerce application.", "sample_product_006.png");
        addProduct(products, "Cooling Pain Balm", categories.get(0), 144, 59,
                "Demo product for testing the medicine e-commerce application.", "sample_product_007.png");
        addProduct(products, "Cough Syrup", categories.get(1), 161, 66,
                "Demo product for testing the medicine e-commerce application.", "sample_product_008.png");
        addProduct(products, "Cold Care Tablet", categories.get(1), 178, 73,
                "Demo product for testing the medicine e-commerce application.", "sample_product_009.png");
        addProduct(products, "Cough Lozenges", categories.get(1), 195, 80,
                "Demo product for testing the medicine e-commerce application.", "sample_product_010.png");
        addProduct(products, "Throat Relief Syrup", categories.get(1), 212, 87,
                "Demo product for testing the medicine e-commerce application.", "sample_product_011.png");
        addProduct(products, "Nasal Care Spray", categories.get(1), 229, 94,
                "Demo product for testing the medicine e-commerce application.", "sample_product_012.png");
        addProduct(products, "Cold Care Capsule", categories.get(1), 246, 101,
                "Demo product for testing the medicine e-commerce application.", "sample_product_013.png");
        addProduct(products, "Honey Cough Syrup", categories.get(1), 263, 108,
                "Demo product for testing the medicine e-commerce application.", "sample_product_014.png");
        addProduct(products, "Fever Relief Tablet", categories.get(2), 280, 115,
                "Demo product for testing the medicine e-commerce application.", "sample_product_015.png");
        addProduct(products, "Fever Care Syrup", categories.get(2), 297, 122,
                "Demo product for testing the medicine e-commerce application.", "sample_product_016.png");
        addProduct(products, "Fever Relief Capsule", categories.get(2), 39, 129,
                "Demo product for testing the medicine e-commerce application.", "sample_product_017.png");
        addProduct(products, "Temperature Care Tablet", categories.get(2), 56, 136,
                "Demo product for testing the medicine e-commerce application.", "sample_product_018.png");
        addProduct(products, "Fever Care Drops", categories.get(2), 73, 143,
                "Demo product for testing the medicine e-commerce application.", "sample_product_019.png");
        addProduct(products, "Fever Support Tablet", categories.get(2), 90, 150,
                "Demo product for testing the medicine e-commerce application.", "sample_product_020.png");
        addProduct(products, "Allergy Relief Tablet", categories.get(3), 107, 157,
                "Demo product for testing the medicine e-commerce application.", "sample_product_021.png");
        addProduct(products, "Antihistamine Sample Tablet", categories.get(3), 124, 164,
                "Demo product for testing the medicine e-commerce application.", "sample_product_022.png");
        addProduct(products, "Allergy Care Syrup", categories.get(3), 141, 171,
                "Demo product for testing the medicine e-commerce application.", "sample_product_023.png");
        addProduct(products, "Skin Allergy Care Tablet", categories.get(3), 158, 178,
                "Demo product for testing the medicine e-commerce application.", "sample_product_024.png");
        addProduct(products, "Seasonal Allergy Tablet", categories.get(3), 175, 185,
                "Demo product for testing the medicine e-commerce application.", "sample_product_025.png");
        addProduct(products, "Allergy Care Drops", categories.get(3), 192, 192,
                "Demo product for testing the medicine e-commerce application.", "sample_product_026.png");
        addProduct(products, "Digestive Care Tablet", categories.get(4), 209, 199,
                "Demo product for testing the medicine e-commerce application.", "sample_product_027.png");
        addProduct(products, "Antacid Sample Tablet", categories.get(4), 226, 206,
                "Demo product for testing the medicine e-commerce application.", "sample_product_028.png");
        addProduct(products, "Digestive Enzyme Tablet", categories.get(4), 243, 213,
                "Demo product for testing the medicine e-commerce application.", "sample_product_029.png");
        addProduct(products, "Gas Relief Tablet", categories.get(4), 260, 220,
                "Demo product for testing the medicine e-commerce application.", "sample_product_030.png");
        addProduct(products, "Acidity Care Syrup", categories.get(4), 277, 227,
                "Demo product for testing the medicine e-commerce application.", "sample_product_031.png");
        addProduct(products, "Digestive Support Capsule", categories.get(4), 294, 234,
                "Demo product for testing the medicine e-commerce application.", "sample_product_032.png");
        addProduct(products, "ORS Electrolyte Sachet", categories.get(4), 36, 241,
                "Demo product for testing the medicine e-commerce application.", "sample_product_033.png");
        addProduct(products, "Vitamin C Tablet", categories.get(5), 53, 248,
                "Demo product for testing the medicine e-commerce application.", "sample_product_034.png");
        addProduct(products, "Multivitamin Tablet", categories.get(5), 70, 15,
                "Demo product for testing the medicine e-commerce application.", "sample_product_035.png");
        addProduct(products, "Vitamin B Complex", categories.get(5), 87, 22,
                "Demo product for testing the medicine e-commerce application.", "sample_product_036.png");
        addProduct(products, "Calcium Tablet", categories.get(5), 104, 29,
                "Demo product for testing the medicine e-commerce application.", "sample_product_037.png");
        addProduct(products, "Vitamin D Tablet", categories.get(5), 121, 36,
                "Demo product for testing the medicine e-commerce application.", "sample_product_038.png");
        addProduct(products, "Iron Support Tablet", categories.get(5), 138, 43,
                "Demo product for testing the medicine e-commerce application.", "sample_product_039.png");
        addProduct(products, "Zinc Tablet", categories.get(5), 155, 50,
                "Demo product for testing the medicine e-commerce application.", "sample_product_040.png");
        addProduct(products, "Glucose Monitor Strips", categories.get(6), 172, 57,
                "Demo product for testing the medicine e-commerce application.", "sample_product_041.png");
        addProduct(products, "Diabetes Care Sample Tablet", categories.get(6), 189, 64,
                "Demo product for testing the medicine e-commerce application.", "sample_product_042.png");
        addProduct(products, "Sugar Check Lancets", categories.get(6), 206, 71,
                "Demo product for testing the medicine e-commerce application.", "sample_product_043.png");
        addProduct(products, "Diabetes Support Tablet", categories.get(6), 223, 78,
                "Demo product for testing the medicine e-commerce application.", "sample_product_044.png");
        addProduct(products, "Glucose Care Powder", categories.get(6), 240, 85,
                "Demo product for testing the medicine e-commerce application.", "sample_product_045.png");
        addProduct(products, "Diabetes Care Capsules", categories.get(6), 257, 92,
                "Demo product for testing the medicine e-commerce application.", "sample_product_046.png");
        addProduct(products, "Heart Care Sample Tablet", categories.get(7), 274, 99,
                "Demo product for testing the medicine e-commerce application.", "sample_product_047.png");
        addProduct(products, "Omega Support Capsule", categories.get(7), 291, 106,
                "Demo product for testing the medicine e-commerce application.", "sample_product_048.png");
        addProduct(products, "Heart Wellness Tablet", categories.get(7), 33, 113,
                "Demo product for testing the medicine e-commerce application.", "sample_product_049.png");
        addProduct(products, "CoQ Support Capsule", categories.get(7), 50, 120,
                "Demo product for testing the medicine e-commerce application.", "sample_product_050.png");
        addProduct(products, "Cardio Care Sample Tablet", categories.get(7), 67, 127,
                "Demo product for testing the medicine e-commerce application.", "sample_product_051.png");
        addProduct(products, "Skin Care Cream", categories.get(8), 84, 134,
                "Demo product for testing the medicine e-commerce application.", "sample_product_052.png");
        addProduct(products, "Moisturizing Lotion", categories.get(8), 101, 141,
                "Demo product for testing the medicine e-commerce application.", "sample_product_053.png");
        addProduct(products, "Antiseptic Skin Cream", categories.get(8), 118, 148,
                "Demo product for testing the medicine e-commerce application.", "sample_product_054.png");
        addProduct(products, "Aloe Skin Gel", categories.get(8), 135, 155,
                "Demo product for testing the medicine e-commerce application.", "sample_product_055.png");
        addProduct(products, "Daily Skin Lotion", categories.get(8), 152, 162,
                "Demo product for testing the medicine e-commerce application.", "sample_product_056.png");
        addProduct(products, "Skin Care Wash", categories.get(8), 169, 169,
                "Demo product for testing the medicine e-commerce application.", "sample_product_057.png");
        addProduct(products, "Sun Protection Lotion", categories.get(8), 186, 176,
                "Demo product for testing the medicine e-commerce application.", "sample_product_058.png");
        addProduct(products, "Hair Care Oil", categories.get(9), 203, 183,
                "Demo product for testing the medicine e-commerce application.", "sample_product_059.png");
        addProduct(products, "Anti-Dandruff Shampoo", categories.get(9), 220, 190,
                "Demo product for testing the medicine e-commerce application.", "sample_product_060.png");
        addProduct(products, "Hair Nourishing Oil", categories.get(9), 237, 197,
                "Demo product for testing the medicine e-commerce application.", "sample_product_061.png");
        addProduct(products, "Scalp Care Shampoo", categories.get(9), 254, 204,
                "Demo product for testing the medicine e-commerce application.", "sample_product_062.png");
        addProduct(products, "Hair Conditioner", categories.get(9), 271, 211,
                "Demo product for testing the medicine e-commerce application.", "sample_product_063.png");
        addProduct(products, "Hair Care Serum", categories.get(9), 288, 218,
                "Demo product for testing the medicine e-commerce application.", "sample_product_064.png");
        addProduct(products, "Baby Lotion", categories.get(10), 30, 225,
                "Demo product for testing the medicine e-commerce application.", "sample_product_065.png");
        addProduct(products, "Baby Shampoo", categories.get(10), 47, 232,
                "Demo product for testing the medicine e-commerce application.", "sample_product_066.png");
        addProduct(products, "Baby Wash", categories.get(10), 64, 239,
                "Demo product for testing the medicine e-commerce application.", "sample_product_067.png");
        addProduct(products, "Baby Cream", categories.get(10), 81, 246,
                "Demo product for testing the medicine e-commerce application.", "sample_product_068.png");
        addProduct(products, "Baby Massage Oil", categories.get(10), 98, 13,
                "Demo product for testing the medicine e-commerce application.", "sample_product_069.png");
        addProduct(products, "Baby Diaper Rash Cream", categories.get(10), 115, 20,
                "Demo product for testing the medicine e-commerce application.", "sample_product_070.png");
        addProduct(products, "Adhesive Bandage", categories.get(11), 132, 27,
                "Demo product for testing the medicine e-commerce application.", "sample_product_071.png");
        addProduct(products, "Cotton Roll", categories.get(11), 149, 34,
                "Demo product for testing the medicine e-commerce application.", "sample_product_072.png");
        addProduct(products, "Gauze Pad", categories.get(11), 166, 41,
                "Demo product for testing the medicine e-commerce application.", "sample_product_073.png");
        addProduct(products, "First Aid Tape", categories.get(11), 183, 48,
                "Demo product for testing the medicine e-commerce application.", "sample_product_074.png");
        addProduct(products, "Antiseptic Solution", categories.get(11), 200, 55,
                "Demo product for testing the medicine e-commerce application.", "sample_product_075.png");
        addProduct(products, "Digital Thermometer", categories.get(11), 217, 62,
                "Demo product for testing the medicine e-commerce application.", "sample_product_076.png");
        addProduct(products, "First Aid Dressing", categories.get(11), 234, 69,
                "Demo product for testing the medicine e-commerce application.", "sample_product_077.png");
        addProduct(products, "Mouthwash", categories.get(12), 251, 76,
                "Demo product for testing the medicine e-commerce application.", "sample_product_078.png");
        addProduct(products, "Toothpaste", categories.get(12), 268, 83,
                "Demo product for testing the medicine e-commerce application.", "sample_product_079.png");
        addProduct(products, "Toothbrush", categories.get(12), 285, 90,
                "Demo product for testing the medicine e-commerce application.", "sample_product_080.png");
        addProduct(products, "Gum Care Gel", categories.get(12), 27, 97,
                "Demo product for testing the medicine e-commerce application.", "sample_product_081.png");
        addProduct(products, "Dental Floss", categories.get(12), 44, 104,
                "Demo product for testing the medicine e-commerce application.", "sample_product_082.png");
        addProduct(products, "Oral Care Rinse", categories.get(12), 61, 111,
                "Demo product for testing the medicine e-commerce application.", "sample_product_083.png");
        addProduct(products, "Eye Care Drops", categories.get(13), 78, 118,
                "Demo product for testing the medicine e-commerce application.", "sample_product_084.png");
        addProduct(products, "Eye Comfort Drops", categories.get(13), 95, 125,
                "Demo product for testing the medicine e-commerce application.", "sample_product_085.png");
        addProduct(products, "Lens Cleaning Solution", categories.get(13), 112, 132,
                "Demo product for testing the medicine e-commerce application.", "sample_product_086.png");
        addProduct(products, "Eye Care Wash", categories.get(13), 129, 139,
                "Demo product for testing the medicine e-commerce application.", "sample_product_087.png");
        addProduct(products, "Dry Eye Sample Drops", categories.get(13), 146, 146,
                "Demo product for testing the medicine e-commerce application.", "sample_product_088.png");
        addProduct(products, "Hand Sanitizer", categories.get(14), 163, 153,
                "Demo product for testing the medicine e-commerce application.", "sample_product_089.png");
        addProduct(products, "Hand Wash", categories.get(14), 180, 160,
                "Demo product for testing the medicine e-commerce application.", "sample_product_090.png");
        addProduct(products, "Body Wash", categories.get(14), 197, 167,
                "Demo product for testing the medicine e-commerce application.", "sample_product_091.png");
        addProduct(products, "Face Wash", categories.get(14), 214, 174,
                "Demo product for testing the medicine e-commerce application.", "sample_product_092.png");
        addProduct(products, "Lip Balm", categories.get(14), 231, 181,
                "Demo product for testing the medicine e-commerce application.", "sample_product_093.png");
        addProduct(products, "Personal Hygiene Wash", categories.get(14), 248, 188,
                "Demo product for testing the medicine e-commerce application.", "sample_product_094.png");
        addProduct(products, "Moisturizing Cream", categories.get(14), 265, 195,
                "Demo product for testing the medicine e-commerce application.", "sample_product_095.png");
        addProduct(products, "Hydration Electrolyte Drink", categories.get(4), 282, 202,
                "Demo product for testing the medicine e-commerce application.", "sample_product_096.png");
        addProduct(products, "Daily Wellness Tablet", categories.get(5), 299, 209,
                "Demo product for testing the medicine e-commerce application.", "sample_product_097.png");
        addProduct(products, "Gentle Baby Powder", categories.get(10), 41, 216,
                "Demo product for testing the medicine e-commerce application.", "sample_product_098.png");
        addProduct(products, "Hand Moisturizing Cream", categories.get(14), 58, 223,
                "Demo product for testing the medicine e-commerce application.", "sample_product_099.png");
        addProduct(products, "Basic First Aid Kit", categories.get(11), 75, 230,
                "Demo product for testing the medicine e-commerce application.", "sample_product_100.png");

        productRepository.saveAll(products);
        System.out.println("100 demo products loaded successfully.");
    }

    private void addProduct(List<Product> products, String name, Category category,
                            double price, double weight, String description, String imageName) {
        Product product = new Product();
        product.setName(name);
        product.setCategory(category);
        product.setPrice(price);
        product.setWeight(weight);
        product.setDescription(description);
        product.setImageName(imageName);
        products.add(product);
    }
}