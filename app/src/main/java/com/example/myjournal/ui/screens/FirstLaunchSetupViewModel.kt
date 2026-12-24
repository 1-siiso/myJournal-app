package com.example.myjournal.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myjournal.domain.repository.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FirstLaunchSetupViewModel @Inject constructor(
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    fun completeSetup(username: String, pin: String, pinLength: Int, onComplete: () -> Unit) {
        viewModelScope.launch {
            preferencesRepository.completeSetup(username.trim(), pin, pinLength)
            onComplete()
        }
    }
}
