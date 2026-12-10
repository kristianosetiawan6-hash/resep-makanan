package com.example.tugass.data

import com.example.tugass.model.CookingStep
import com.example.tugass.model.Ingredient
import com.example.tugass.model.Nutrition
import com.example.tugass.model.Recipe

object RecipeRepository {
    val categories = listOf("Semua", "Tradisional", "Sehat", "Cepat & Praktis", "Dessert", "Minuman")

    val recipes = listOf(
        Recipe(
            id = "1",
            title = "Nasi Goreng Spesial Nusantara",
            category = "Tradisional",
            description = "Nasi goreng harum dengan bumbu rempah pilihan, suwiran ayam gurih, telur mata sapi, dan acar segar. Favorit sepanjang masa!",
            prepTimeMinutes = 15,
            cookTimeMinutes = 20,
            baseServings = 2,
            rating = 4.9,
            reviewCount = 128,
            author = "Chef Budi Santoso",
            imageUrl = "https://images.unsplash.com/photo-1603133872878-684f208fb84b?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 520, protein = 22, carbs = 64, fat = 18),
            ingredients = listOf(
                Ingredient("Nasi Putih Dingin", 400.0, "gram"),
                Ingredient("Dada Ayam (rebus & suwir)", 100.0, "gram"),
                Ingredient("Telur Ayam", 2.0, "butir"),
                Ingredient("Bawang Merah", 5.0, "siung"),
                Ingredient("Bawang Putih", 3.0, "siung"),
                Ingredient("Cabai Merah Besar", 2.0, "buah"),
                Ingredient("Kecap Manis", 2.0, "sdm"),
                Ingredient("Saus Patis/Ikan", 1.0, "sdm"),
                Ingredient("Minyak Goreng", 3.0, "sdm"),
                Ingredient("Garam & Merica", 1.0, "sdt")
            ),
            steps = listOf(
                CookingStep(1, "Haluskan Bumbu", "Ulek atau blender bawang merah, bawang putih, dan cabai merah hingga halus merata."),
                CookingStep(2, "Orak-arik Telur", "Panaskan 1 sdm minyak di wajan. Masukkan telur, buat orak-arik matang, lalu sisihkan di pinggir wajan."),
                CookingStep(3, "Tumis Bumbu", "Tambahkan sisa minyak, tumis bumbu halus hingga harum dan matang sempurna beraroma khas."),
                CookingStep(4, "Masukkan Nasi", "Besarkan api sedikit, masukkan nasi putih dingin. Aduk cepat agar bumbu tercampur rata tanpa menggumpal."),
                CookingStep(5, "Bumbui & Sajikan", "Masukkan kecap manis, garam, merica, dan suwiran ayam. Aduk hingga tanak, angkat dan sajikan hangat.")
            ),
            isFeatured = true
        ),
        Recipe(
            id = "2",
            title = "Rendang Daging Sapi Minang",
            category = "Tradisional",
            description = "Mahakarya kuliner Minangkabau dengan daging empuk yang dimasak perlahan dalam santan kelapa dan rempah kaya bumbu.",
            prepTimeMinutes = 30,
            cookTimeMinutes = 180,
            baseServings = 4,
            rating = 5.0,
            reviewCount = 310,
            author = "Bunda Siti",
            imageUrl = "https://images.unsplash.com/photo-1615870216519-2f9fa575fa5c?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 680, protein = 38, carbs = 12, fat = 54),
            ingredients = listOf(
                Ingredient("Daging Sapi (Gandik/Sengkel)", 500.0, "gram"),
                Ingredient("Santan Kental (dari 2 butir kelapa)", 1000.0, "ml"),
                Ingredient("Batang Serai (memarkan)", 2.0, "batang"),
                Ingredient("Daun Lembaran Jeruk", 4.0, "lembar"),
                Ingredient("Asam Kandis", 2.0, "buah"),
                Ingredient("Bawang Merah", 10.0, "siung"),
                Ingredient("Bawang Putih", 5.0, "siung"),
                Ingredient("Cabai Merah Keriting", 100.0, "gram"),
                Ingredient("Jahe & Lengkuas", 3.0, "cm")
            ),
            steps = listOf(
                CookingStep(1, "Siapkan Bumbu Halus", "Blender bawang merah, bawang putih, cabai merah, jahe, lengkuas, dan kunyit hingga halus."),
                CookingStep(2, "Rebus Santan & Rempah", "Didihkan santan bersama serai, daun jeruk, dan bumbu halus di wajan besar dengan api sedang sambil diaduk."),
                CookingStep(3, "Masukkan Daging", "Setelah santan mengeluarkan minyak (kalio), masukkan potongan daging sapi. Aduk perlahan."),
                CookingStep(4, "Masak Perlahan (Karamelisasi)", "Kecilkan api, masak terus selama 2-3 jam sambil sesekali diaduk hingga kuah mengering, berwarna gelap kecoklatan, dan berminyak.")
            ),
            isFeatured = true
        ),
        Recipe(
            id = "3",
            title = "Sate Ayam Madura Bumbu Kacang",
            category = "Tradisional",
            description = "Sate ayam empuk berbalut saus kacang gurih manis khas Madura, disajikan dengan lontong, irisan bawang merah, dan jeruk limau.",
            prepTimeMinutes = 40,
            cookTimeMinutes = 20,
            baseServings = 3,
            rating = 4.8,
            reviewCount = 95,
            author = "Chef Juna",
            imageUrl = "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 450, protein = 32, carbs = 28, fat = 24),
            ingredients = listOf(
                Ingredient("Daging Fillet Dada/Paha Ayam", 500.0, "gram"),
                Ingredient("Kacang Tanah Goreng", 200.0, "gram"),
                Ingredient("Bawang Putih", 4.0, "siung"),
                Ingredient("Kecap Manis", 4.0, "sdm"),
                Ingredient("Gula Merah", 2.0, "sdm"),
                Ingredient("Tusuk Sate", 20.0, "buah"),
                Ingredient("Jeruk Limau", 2.0, "buah")
            ),
            steps = listOf(
                CookingStep(1, "Potong Daging", "Potong daging ayam berbentuk dadu kecil agar mudah ditusuk dan cepat matang saat dibakar."),
                CookingStep(2, "Buat Saus Kacang", "Haluskan kacang tanah, bawang putih, dan cabai. Masak dengan air, gula merah, dan garam hingga mengental berminyak."),
                CookingStep(3, "Bakar Sate", "Tusuk daging pada tusuk sate. Bakar di atas bara api sambil diolesi kecap manis dan sisa bumbu kacang hingga kecoklatan matang.")
            ),
            isFeatured = false
        ),
        Recipe(
            id = "4",
            title = "Salad Alpukat Quinoa Sehat",
            category = "Sehat",
            description = "Salad segar kaya protein dan lemak baik dengan alpukat mentega, quinoa organik, tomat ceri, dan dressing lemon zaitun.",
            prepTimeMinutes = 15,
            cookTimeMinutes = 15,
            baseServings = 2,
            rating = 4.7,
            reviewCount = 64,
            author = "Coach HealthyFit",
            imageUrl = "https://images.unsplash.com/photo-1540420773420-3366772f4999?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 310, protein = 10, carbs = 34, fat = 16),
            ingredients = listOf(
                Ingredient("Quinoa (matang)", 1.0, "cangkir"),
                Ingredient("Alpukat Matang (potong)", 1.0, "buah"),
                Ingredient("Tomat Ceri (belah 2)", 10.0, "butir"),
                Ingredient("Daun Bayam Baby", 50.0, "gram"),
                Ingredient("Minyak Zaitun (Olive Oil)", 2.0, "sdm"),
                Ingredient("Perasan Air Lemon", 1.0, "sdm")
            ),
            steps = listOf(
                CookingStep(1, "Masak Quinoa", "Rebus quinoa dengan air mendidih perbandingan 1:2 selama 15 menit hingga empuk dan tiriskan."),
                CookingStep(2, "Campur Bahan", "Dalam mangkuk besar, campurkan bayam baby, quinoa, tomat ceri, dan potongan alpukat dengan lembut."),
                CookingStep(3, "Beri Dressing", "Siram dengan minyak zaitun, air lemon, garam laut, dan lada hitam bubuk. Aduk perlahan dan sajikan dingin.")
            ),
            isFeatured = true
        ),
        Recipe(
            id = "5",
            title = "Smoothie Bowl Buah Naga & Pisang",
            category = "Sehat",
            description = "Sarapan kaya antioksidan bertekstur creamy dari buah naga merah dan pisang, dipinggirkan granola renyah dan chia seeds.",
            prepTimeMinutes = 10,
            cookTimeMinutes = 0,
            baseServings = 1,
            rating = 4.9,
            reviewCount = 82,
            author = "NutriChef Rina",
            imageUrl = "https://images.unsplash.com/photo-1590301157890-4810ed352733?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 280, protein = 8, carbs = 58, fat = 4),
            ingredients = listOf(
                Ingredient("Buah Naga Merah (beku)", 1.0, "buah"),
                Ingredient("Pisang Cavendish (beku)", 1.0, "buah"),
                Ingredient("Susu Almond / Susu Sapi", 100.0, "ml"),
                Ingredient("Granola", 3.0, "sdm"),
                Ingredient("Biji Chia (Chia Seeds)", 1.0, "sdm")
            ),
            steps = listOf(
                CookingStep(1, "Blender Buah", "Masukkan buah naga beku, pisang beku, dan susu almond ke dalam blender berkecepatan tinggi."),
                CookingStep(2, "Tekstur Kental", "Blender hingga teksturnya mengental seperti es krim lembut (smoothie thick)."),
                CookingStep(3, "Topping", "Tuang ke mangkuk, hiasi atasnya dengan granola, irisan pisang segar, dan taburan chia seeds.")
            ),
            isFeatured = false
        ),
        Recipe(
            id = "6",
            title = "Es Campur Segar Nusantara",
            category = "Minuman",
            description = "Minuman penutup legendaris berisi alpukat, nangka, cincau hitam, kolang-kaling, sirup merah manis, dan susu kental manis.",
            prepTimeMinutes = 20,
            cookTimeMinutes = 0,
            baseServings = 4,
            rating = 4.9,
            reviewCount = 145,
            author = "Warung Legendaris",
            imageUrl = "https://images.unsplash.com/photo-1556679343-c7306c1976bc?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 340, protein = 5, carbs = 72, fat = 6),
            ingredients = listOf(
                Ingredient("Alpukat Matang", 2.0, "buah"),
                Ingredient("Nangka (potong dadu)", 100.0, "gram"),
                Ingredient("Cincau Hitam", 150.0, "gram"),
                Ingredient("Kolang-kaling", 100.0, "gram"),
                Ingredient("Es Serut", 4.0, "mangkuk"),
                Ingredient("Susu Kental Manis Putih", 4.0, "sdm"),
                Ingredient("Sirup Merah Coco Pandan", 4.0, "sdm")
            ),
            steps = listOf(
                CookingStep(1, "Siapkan Mangkok", "Tata cincau hitam, kolang-kaling, dan potongan nangka di dasar mangkuk saji."),
                CookingStep(2, "Keruk Alpukat", "Keruk daging buah alpukat segar di atasnya sesuai selera."),
                CookingStep(3, "Tambahkan Es & Sirup", "Timpa dengan es serut menggunung, lalu siram dengan sirup merah dan susu kental manis di atasnya.")
            ),
            isFeatured = false
        ),
        Recipe(
            id = "7",
            title = "Brownies Kukus Cokelat Lembut",
            category = "Dessert",
            description = "Kue brownies cokelat kukus bertekstur sangat lembut dan fudgy, berpadu lelehan cokelat mewah di setiap gigitannya.",
            prepTimeMinutes = 25,
            cookTimeMinutes = 35,
            baseServings = 6,
            rating = 4.9,
            reviewCount = 203,
            author = "Pastry Chef Maya",
            imageUrl = "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?auto=format&fit=crop&w=800&q=80",
            nutrition = Nutrition(calories = 420, protein = 6, carbs = 54, fat = 21),
            ingredients = listOf(
                Ingredient("Tepung Terigu Protein Sedang", 120.0, "gram"),
                Ingredient("Cokelat Bubuk", 40.0, "gram"),
                Ingredient("Gula Pasir", 150.0, "gram"),
                Ingredient("Telur Ayam", 3.0, "butir"),
                Ingredient("Dark Cooking Chocolate (leleh)", 100.0, "gram"),
                Ingredient("Minyak Sayur", 100.0, "ml"),
                Ingredient("Susu Kental Manis Cokelat", 50.0, "ml")
            ),
            steps = listOf(
                CookingStep(1, "Kocok Telur & Gula", "Mixer telur dan gula pasir dengan kecepatan tinggi hingga mengembang kental berjejak."),
                CookingStep(2, "Campur Bahan Kering", "Ayak tepung terigu dan cokelat bubuk, lalu masukkan secara bertahap ke adonan telur sambil diaduk perlahan."),
                CookingStep(3, "Masukkan Cokelat Leleh", "Tuangkan dark chocolate leleh dan minyak sayur. Aduk balik (folding) hingga tercampur rata."),
                CookingStep(4, "Kukus Matang", "Tuang ke loyang yang telah diolesi minyak. Kukus dalam kukusan panas beruap air selama 35 menit hingga matang.")
            ),
            isFeatured = true
        )
    )
}
