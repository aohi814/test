package dev.drivemode.techtest


import database.AppDatabase
import database.BookDatabase
import database.DatabaseDriverFactory


class SearchViewModel (private var driverFactory:DatabaseDriverFactory) {

    private val httpClient = HttpClientFactory().create()

    suspend fun searchBySubject(token: String): Works {
        val response = openLibraryService.getBookBySubject(token, page)
        return response
    }
}
