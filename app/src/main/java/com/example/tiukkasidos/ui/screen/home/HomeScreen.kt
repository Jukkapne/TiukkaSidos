import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    // Ei .value:a eikä collectAsState():a – uiState on suoraan käytettävissä!
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Tight Coupling Demo") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (state.isLoading) {
                CircularProgressIndicator()
            }

            Text(
                text = state.message,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            state.users.forEach { user ->
                Text(text = user)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(onClick = { viewModel.loadData() }) {
                Text("Hae dataa (API + DB)")
            }
        }
    }
}