package com.example.mobileapp.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mobileapp.repository.ListingRepository

//Factory creates the ListingViewModel with its required repository
class ListingViewModelFactory(private val repository: ListingRepository) : ViewModelProvider.Factory {
    //creates a new viewmodel instance
    override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {

        //checks whether the requested viewmodel is ListingViewModel
            if (modelClass.isAssignableFrom(ListingViewModel::class.java)) {
                //suppresses the unchecked cast warning
                @Suppress("UNCHECKED_CAST")
                //creates ListingViewModel and passes in the repository
                return ListingViewModel(repository) as T
            }
            //displays an error if an unknown viewmodel is requested
            throw IllegalArgumentException("Unknown ViewModel class")
        }

}