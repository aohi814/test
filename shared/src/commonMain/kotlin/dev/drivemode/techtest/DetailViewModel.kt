package dev.drivemode.techtest

import database.AppDatabase
import database.BookDatabase
import database.DatabaseDriverFactory
import network.HttpClientFactory
import network.OpenLibraryService

class DetailViewModel(private var driverFactory:DatabaseDriverFactory) {

    private val httpClient = HttpClientFactory().create()
    private val database = AppDatabase(driverFactory.createDriver())
    private val bookDatabase = BookDatabase(database.bookQueries)
    private val openLibraryService = OpenLibraryService(httpClient, bookDatabase)
    
    suspend fun getDetails(key: String, online: Boolean = true): DetailModel {

        val descriptionFromNetwork = openLibraryService.getDetailByBook(key)

        bookDatabase.addDetails(key, descriptionFromNetwork)

        return DetailModel(
            book = localDetail.book, // Assuming book and publishDate are already in local DB or fetched elsewhere
            publishDate = localDetail.publishDate,
            description = descriptionFromNetwork
        )

    }
}
