import androidx.compose.runtime.Immutable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tightcouplingdemo.data.FakeApiService
import com.example.tightcouplingdemo.data.FakeDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    // Tight coupling: luodaan oliot suoraan täällä (opetuksellinen, huono käytäntö)
    private val fakeApi = FakeApiService()
    private val fakeDb = FakeDatabase()


    var uiState by mutableStateOf(HomeUiState())
        private set   // estää ulkopuolisen suoran muutoksen (hyvä käytäntö)

    fun loadData() {
        viewModelScope.launch {

            uiState = uiState.copy(isLoading = true) // copy() luo uuden instanssin → Compose huomaa muutoksen ja triggaa recompositionin

            try {
                val dataFromApi = fakeApi.fetchUsers()
                println("API:stä saatiin: $dataFromApi")   // tai Log.d

                fakeDb.saveUsers(dataFromApi)
                println("Tallennettu feikki-DB:hen")

                val fromDb = fakeDb.getAllUsers()
                println("DB:stä luettu: $fromDb")

                uiState = uiState.copy(
                    isLoading = false,
                    users = fromDb,
                    message = "Data haettu ja tallennettu (tight coupling demo)"
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = "Virhe: ${e.localizedMessage}"
                )
            }
        }
    }
}

// data class pysyy samana
@Immutable
data class HomeUiState(
    val isLoading: Boolean = false,
    val users: List<String> = emptyList(),
    val message: String = "Paina nappia ladataksesi dataa"
)