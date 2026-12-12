package com.example.mobilecomputingplayground.cookies

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CookieModel @Inject constructor(private val userDao: UserDao) {

  suspend fun getUserScoreFlow(userId: Int): Flow<Int> {
    userDao.insertIfMissing(userId)
    return userDao.getById(userId)
  }

  suspend fun incrementScoreForUser(userId: Int) {
    userDao.increment(userId)
  }

}
