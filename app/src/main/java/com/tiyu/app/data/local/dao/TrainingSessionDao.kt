package com.tiyu.app.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.tiyu.app.data.local.entity.TrainingSessionEntity

@Dao
interface TrainingSessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<TrainingSessionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: TrainingSessionEntity): Long

    @Query("SELECT * FROM training_sessions WHERE userId = :userId ORDER BY activityDate DESC, id DESC")
    fun observeRecentByUser(userId: Long): LiveData<List<TrainingSessionEntity>>

    @Query("SELECT COUNT(*) FROM training_sessions WHERE userId = :userId")
    suspend fun countByUser(userId: Long): Int

    @Query(
        "SELECT * FROM training_sessions WHERE userId = :userId AND activityDate = :date ORDER BY startTimeEpochMs ASC, id ASC"
    )
    suspend fun getByUserAndDate(userId: Long, date: java.time.LocalDate): List<TrainingSessionEntity>
}
