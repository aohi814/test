package dev.drivemode.techtest

import database.AppDatabase
import database.BookDatabase
import database.DatabaseDriverFactory
import network.Connectivity
import network.HttpClientFactory
import network.OpenLibraryService




class SearchViewModel(private var driverFactory:DatabaseDriverFactory) {
    private val httpClient = HttpClientFactory().create()
    private val database = AppDatabase(driverFactory.createDriver())
    private val bookDatabase = BookDatabase(database.bookQueries)
    private val openLibraryService = OpenLibraryService(httpClient, bookDatabase)

 
    suspend fun searchBySubject(token: String, page: Int): Works {

            val response = openLibraryService.getBookBySubject(token, page)
            return response
        }



}
