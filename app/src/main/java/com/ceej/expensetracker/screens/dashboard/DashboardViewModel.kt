package com.ceej.expensetracker.screens.dashboard

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DashboardViewModel : ViewModel() {

    private val _state = MutableStateFlow(DashboardState())
    val state : StateFlow<DashboardState> = _state.asStateFlow()

    fun onEvent(event: DashboardEvent) {
        _state.update { currentState ->
            when(event) {

                DashboardEvent.LeftDrawerToggled -> currentState.copy(
                    isLeftDrawerOpen = !currentState.isLeftDrawerOpen,
                    isRightDrawerOpen = false
                )

                DashboardEvent.RightDrawerToggled -> currentState.copy(
                    isLeftDrawerOpen = false,
                    isRightDrawerOpen = !currentState.isRightDrawerOpen
                )

                DashboardEvent.DrawerDismissed -> currentState.copy(
                    isLeftDrawerOpen = false,
                    isRightDrawerOpen = false
                )

                is DashboardEvent.DestinationSelected -> currentState.copy(
                    selectedDestination = event.destination,
                    isLeftDrawerOpen = false,
                    isRightDrawerOpen = false
                )
            }
        }
    }
}