package gbcorp.c002.vertexhalo.pro.di

import androidx.room.Room
import gbcorp.c002.vertexhalo.pro.data.database.VRTXHDatabase
import org.koin.dsl.module

private const val DB_NAME = "vrtxhdb"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = VRTXHDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<VRTXHDatabase>().cartItemDao() }

    single { get<VRTXHDatabase>().orderDao() }
}