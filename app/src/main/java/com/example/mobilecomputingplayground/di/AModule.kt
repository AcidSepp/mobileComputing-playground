package com.example.mobilecomputingplayground.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class AModule {
  @Provides
  fun provideC(): C {
    return C("C")
  }

  @Provides
  fun provideE(): E {
    return E("E")
  }
}
