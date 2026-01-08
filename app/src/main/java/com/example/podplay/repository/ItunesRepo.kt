package com.example.podplay.repository

import com.example.podplay.service.ItunesService
import com.example.podplay.service.PodcastResponse
import retrofit2.Response

class ItunesRepo(
    private val itunesService: ItunesService
) {
    suspend fun searchByTerm(term: String): Response<PodcastResponse> =
        itunesService.searchPodcastByTerm(term)
}