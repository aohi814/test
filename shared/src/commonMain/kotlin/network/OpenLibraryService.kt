package network

import dev.drivemode.techtest.BookModel
import dev.drivemode.techtest.Works
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse


class OpenLibraryService (private val httpClient : HttpClient, val bookDatabase: BookDatabase) {

    private val baseUrl = "https://openlibrary.org"
    



    suspend fun getBookBySubject(subject: String): Works {

        val httpResponse: HttpResponse = httpClient.get("$baseUrl/subjects/$subject.json?limit=10&offset=${page*10}")
        val response: ApiResponse = httpResponse.body()

        }

    return response.works ?: Works(emptyList())
    }
}