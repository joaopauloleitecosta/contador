package com.example.contador

import android.content.Context
import kotlinx.coroutines.flow.Flow
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map


private val Context.dataStore by preferencesDataStore(name = "contador_prefs")

class DataStoreManager(private val context: Context) {

    private val HISTORICO_KEY = stringSetPreferencesKey("historico")

    val historico: Flow<Set<String>> = context.dataStore.data.map {
        prefs -> prefs[HISTORICO_KEY] ?: emptySet()
    }

    suspend fun salvarContagem(contagem: String) {
        context.dataStore.edit {
            prefs -> val atual = prefs[HISTORICO_KEY] ?: emptySet()
            prefs[HISTORICO_KEY] = atual + contagem
        }
    }

}