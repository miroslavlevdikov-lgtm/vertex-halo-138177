package gbcorp.c002.vertexhalo.pro.data.model

import androidx.annotation.StringRes
import gbcorp.c002.vertexhalo.pro.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    LIVING(R.string.category_living),
    KITCHEN(R.string.category_kitchen),
    LIGHTING(R.string.category_lighting),
    SMART_HOME(R.string.category_smart_home),
    ACCENTS(R.string.category_accents),
}
