package gbcorp.c002.vertexhalo.pro.data.repository

import gbcorp.c002.vertexhalo.pro.data.model.Product
import gbcorp.c002.vertexhalo.pro.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Birch Curve Accent Chair",
            description = "Sculpted bentwood accent chair in pale birch with a bouclé wool seat cushion. Tapered legs finished in matte black steel. Weight capacity 120kg, fully assembled on arrival.",
            category = ProductCategory.LIVING,
            price = 389.00,
            imageUrl = "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=800"
        ),
        Product(
            id = 2,
            title = "Walnut Slat Console",
            description = "Low-profile console table in solid walnut with a slatted front for open storage. Brass cap feet raise it 32cm for a floating look. Ideal for entryways or media walls.",
            category = ProductCategory.LIVING,
            price = 459.00,
            imageUrl = "https://images.unsplash.com/photo-1567538096630-e0c55bd6374c?w=800"
        ),
        Product(
            id = 3,
            title = "Matte Stoneware Kettle",
            description = "Stovetop-safe stoneware kettle with a matte charcoal glaze and beechwood handle. 1.5L capacity, whistle-free spout. Hand wash recommended to preserve the finish.",
            category = ProductCategory.KITCHEN,
            price = 64.00,
            imageUrl = "https://images.unsplash.com/photo-1493663284031-b7e3aefcae8e?w=800"
        ),
        Product(
            id = 4,
            title = "Olive Wood Serving Set",
            description = "Five-piece serving set hand-carved from olive wood, including salad servers, a spatula and two spreaders. Each piece is uniquely grained. Oil finish included for upkeep.",
            category = ProductCategory.KITCHEN,
            price = 58.50,
            imageUrl = "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?w=800"
        ),
        Product(
            id = 5,
            title = "Rattan Weave Pendant",
            description = "Hand-woven rattan pendant shade casting warm dappled light. Fits standard E27 fittings, hardwired or plug-in cord kit included. 40cm diameter.",
            category = ProductCategory.LIGHTING,
            price = 129.00,
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800"
        ),
        Product(
            id = 6,
            title = "Arc Floor Lamp, Brushed Steel",
            description = "Sweeping arc floor lamp in brushed steel with a linen drum shade. Foot-pedal switch and weighted marble base for stability. Reaches over sofas and reading chairs.",
            category = ProductCategory.LIGHTING,
            price = 219.00,
            imageUrl = "https://images.unsplash.com/photo-1571508601891-ca5e7a713859?w=800"
        ),
        Product(
            id = 7,
            title = "Halo Robotic Vacuum Mini",
            description = "Compact robotic vacuum with laser mapping and app scheduling. 2200Pa suction handles rugs and hardwood alike. Self-empties into a 45-day dust bag.",
            category = ProductCategory.SMART_HOME,
            price = 329.00,
            imageUrl = "https://images.unsplash.com/photo-1595515106969-1ce29566ff1c?w=800"
        ),
        Product(
            id = 8,
            title = "Halo Aroma Diffuser",
            description = "Ultrasonic diffuser with adjustable mist output and a seven-colour ambient light ring. Auto shut-off when water runs low. Covers rooms up to 30 m².",
            category = ProductCategory.SMART_HOME,
            price = 45.00,
            imageUrl = "https://images.unsplash.com/photo-1608228088998-57828365d486?w=800"
        ),
        Product(
            id = 9,
            title = "Twin-Zone Induction Cooktop",
            description = "Portable twin-zone induction cooktop with independent power controls and child lock. Slim tempered-glass surface wipes clean in seconds. Compatible with all induction-ready cookware.",
            category = ProductCategory.SMART_HOME,
            price = 189.00,
            imageUrl = "https://images.unsplash.com/photo-1556910103-1c02745aae4d?w=800"
        ),
        Product(
            id = 10,
            title = "Sheepskin Accent Rug",
            description = "Genuine sheepskin rug in natural ivory, approximately 90×60 cm. Adds softness underfoot beside a bed or reading nook. Shake clean, spot treat as needed.",
            category = ProductCategory.ACCENTS,
            price = 99.00,
            imageUrl = "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=800"
        ),
        Product(
            id = 11,
            title = "Chunky Knit Lambswool Throw",
            description = "Oversized lambswool throw in a chunky cable knit, 150×180 cm. Woven in small batches with a soft, breathable finish. Machine washable on a wool cycle.",
            category = ProductCategory.ACCENTS,
            price = 89.00,
            imageUrl = "https://images.unsplash.com/photo-1583847268964-b28dc8f51f92?w=800"
        ),
        Product(
            id = 12,
            title = "Speckled Stoneware Vase Trio",
            description = "Three hand-thrown stoneware vases with a reactive speckled glaze, heights 12–24 cm. Watertight and food safe, sold as a set. Each piece varies slightly in tone.",
            category = ProductCategory.ACCENTS,
            price = 54.00,
            imageUrl = "https://images.unsplash.com/photo-1584589167171-541ce45f1eea?w=800"
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}
