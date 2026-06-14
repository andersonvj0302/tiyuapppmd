package com.tiyu.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.tiyu.app.data.local.dao.DailyMetricDao
import com.tiyu.app.data.local.dao.TrainingSessionDao
import com.tiyu.app.data.local.dao.UserDao
import com.tiyu.app.data.local.entity.DailyMetricEntity
import com.tiyu.app.data.local.entity.TrainingSessionEntity
import com.tiyu.app.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class, TrainingSessionEntity::class, DailyMetricEntity::class],
    version = 3,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TiyuDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun trainingSessionDao(): TrainingSessionDao
    abstract fun dailyMetricDao(): DailyMetricDao

    companion object {
        @Volatile
        private var INSTANCE: TiyuDatabase? = null

        fun getInstance(context: Context): TiyuDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    TiyuDatabase::class.java,
                    "tiyu.db"
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
        }
    }
}
