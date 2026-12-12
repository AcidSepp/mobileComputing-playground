package com.example.mobilecomputingplayground

import androidx.room3.concurrent.AtomicInt
import com.example.mobilecomputingplayground.cookies.CookieModel
import com.example.mobilecomputingplayground.cookies.CookieViewModel
import com.example.mobilecomputingplayground.cookies.UserDao
import kotlinx.coroutines.flow.Flow
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {

    val atomicInt = AtomicInt(0)


    val mockUserDao = object : UserDao {
      override fun getById(uid: Int): Flow<Int> {
        TODO("Not yet implemented")
      }

      override suspend fun insertIfMissing(uid: Int) {
        TODO("Not yet implemented")
      }

      override suspend fun increment(uid: Int) {
        atomicInt.incrementAndGet()
      }
    }

    val mockCookieModel = CookieModel(mockUserDao)

    val classToTest = CookieViewModel(mockCookieModel)
    classToTest.increment()

    assertEquals(
      1,
      atomicInt.get()
    )
  }
}
