package com.example.podplay.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.podplay.repository.ItunesRepo
import com.example.podplay.util.DateUtils

class SearchViewModel(application: Application) : AndroidViewModel(application) {
    lateinit var repo: ItunesRepo

    suspend fun search(term: String): List<PodcastSummaryViewData> {
        val response = repo.searchByTerm(term)
        if (response.isSuccessful) {
            return response.body()?.results?.map {
                PodcastSummaryViewData(
                    it.collectionCensoredName,
                    DateUtils.jsonDateToShortDate(it.releaseDate),
                    it.artworkUrl100,
                    it.feedUrl
                )
            } ?: emptyList()
        }
        return emptyList()
    }
}