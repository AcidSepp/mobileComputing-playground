package com.example.mobilecomputingplayground.di

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
data class B @Inject constructor(
  val c: C,
  val d: D,
)

data class C(val name: String)

@Singleton
data class D @Inject constructor(val e: E)

data class E(val name: String)
