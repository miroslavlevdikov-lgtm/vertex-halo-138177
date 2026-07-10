package gbcorp.c002.vertexhalo.pro.data.repository

import gbcorp.c002.vertexhalo.pro.data.datastore.VRTXHOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class VRTXHOnboardingRepo(
    private val vrtxhOnboardingStoreManager: VRTXHOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return vrtxhOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            vrtxhOnboardingStoreManager.setOnboardedState(state)
        }
    }
}