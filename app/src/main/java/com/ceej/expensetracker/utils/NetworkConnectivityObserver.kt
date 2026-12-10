
package com.ceej.expensetracker.utils

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.util.Log
import com.ceej.common.network.ConnectivityObserver
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged

class NetworkConnectivityObserver(
    context: Context
) : ConnectivityObserver {

    private val TAG = "NetworkObserver"
    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    @SuppressLint("MissingPermission")
    override fun observe(): Flow<ConnectivityObserver.Status> = callbackFlow {

        fun checkNetwork(
            capabilities: NetworkCapabilities?
        ) {
            val isAvailable =
                capabilities?.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_INTERNET
                ) == true &&
                        capabilities.hasCapability(
                            NetworkCapabilities.NET_CAPABILITY_VALIDATED
                        )

            trySend(
                if (isAvailable) {
                    ConnectivityObserver.Status.Available
                } else {
                    ConnectivityObserver.Status.Unavailable
                }
            )
        }

        fun checkActiveNetwork() {
            val activeNetwork = connectivityManager.activeNetwork
            val capabilities =
                connectivityManager.getNetworkCapabilities(activeNetwork)

            checkNetwork(capabilities)
        }

        val callback = object : ConnectivityManager.NetworkCallback() {

            override fun onAvailable(network: Network) {
                Log.d(TAG, "Network available: $network")
            }

            override fun onCapabilitiesChanged(
                network: Network,
                networkCapabilities: NetworkCapabilities
            ) {
                val hasInternet = networkCapabilities.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_INTERNET
                )

                val isValidated = networkCapabilities.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_VALIDATED
                )

                Log.d(
                    TAG,
                    "Capabilities changed | Network: $network | " +
                            "Internet: $hasInternet | Validated: $isValidated"
                )

                checkNetwork(networkCapabilities)
            }

            override fun onLost(network: Network) {
                Log.w(TAG, "Network lost: $network")
                trySend(ConnectivityObserver.Status.Unavailable)
            }

            override fun onUnavailable() {
                Log.w(TAG, "Network unavailable")
                trySend(ConnectivityObserver.Status.Unavailable)
            }
        }

        connectivityManager.registerDefaultNetworkCallback(callback)

        // Check the current connection immediately.
        checkActiveNetwork()

        awaitClose {
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }.distinctUntilChanged()
}
