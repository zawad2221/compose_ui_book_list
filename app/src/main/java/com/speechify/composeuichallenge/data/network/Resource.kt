package com.speechify.composeuichallenge.data.network

sealed class Resource<T>(val data: T? = null) {
    class Success<T>(data: T? = null) : Resource<T>(data)
    class Loading<T>() : Resource<T>()
    class Error<T>(message: String? = null) : Resource<T>()
}