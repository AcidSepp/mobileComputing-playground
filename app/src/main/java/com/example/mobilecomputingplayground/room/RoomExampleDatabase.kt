package com.example.mobilecomputingplayground.room

import androidx.room3.ColumnInfo
import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Delete
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.PrimaryKey
import androidx.room3.Query
import androidx.room3.RoomDatabase
import kotlinx.coroutines.flow.Flow


@Entity(tableName = "example_user")
data class ExampleUser(
  @PrimaryKey val uid: Int,
  @ColumnInfo(name = "first_name") val firstName: String,
  @ColumnInfo(name = "last_name") val lastName: String,
)

@Dao
interface ExampleUserDao {
  @Query("SELECT * FROM example_user")
  fun getAll(): Flow<List<ExampleUser>>

  @Insert
  suspend fun insert(user: ExampleUser)

  @Delete
  suspend fun delete(user: ExampleUser)

}

@Database(
  entities = [ExampleUser::class],
  version = 1
)
abstract class RoomExampleDatabase : RoomDatabase() {
  abstract fun userDao(): ExampleUserDao
}
