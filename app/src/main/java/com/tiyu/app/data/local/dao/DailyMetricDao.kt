package com.tiyu.app.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.tiyu.app.data.local.entity.DailyMetricEntity

@Dao
interface DailyMetricDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: DailyMetricEntity)

    @Query("SELECT * FROM daily_metrics WHERE userId = :userId ORDER BY metricDate DESC LIMIT 1")
    fun observeLatestByUser(userId: Long): LiveData<DailyMetricEntity?>

    @Query("SELECT COUNT(*) FROM daily_metrics WHERE userId = :userId")
    suspend fun countByUser(userId: Long): Int

    @Query("SELECT * FROM daily_metrics WHERE userId = :userId AND metricDate = :date LIMIT 1")
    suspend fun getByUserAndDate(userId: Long, date: java.time.LocalDate): DailyMetricEntity?
}
