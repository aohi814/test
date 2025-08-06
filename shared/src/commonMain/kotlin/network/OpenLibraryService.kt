package network

import dev.drivemode.techtest.BookModel
import dev.drivemode.techtest.Works
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse


class OpenLibraryService (private val httpClient : HttpClient, val bookDatabase: BookDatabase) {

    private val baseUrl = ""



    suspend fun getBookBySubject(subject: String, page: Int): Works {

        }

}