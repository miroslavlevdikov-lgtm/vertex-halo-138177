package gbcorp.c002.vertexhalo.pro.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c002.vertexhalo.pro.data.dao.CartItemDao
import gbcorp.c002.vertexhalo.pro.data.dao.OrderDao
import gbcorp.c002.vertexhalo.pro.data.database.converter.Converters
import gbcorp.c002.vertexhalo.pro.data.entity.CartItemEntity
import gbcorp.c002.vertexhalo.pro.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class VRTXHDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}