import androidx.lifecycle.ViewModelProvider
import com.example.calculator.domain.usecase.LoadThemeUseCase
import com.example.calculator.domain.usecase.SaveThemeUseCase
import com.example.calculator.presentation.ThemeViewModel

class ThemeViewModelFactory(
    private val loadThemeUC: LoadThemeUseCase,
    private val saveThemeUC: SaveThemeUseCase
) : ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ThemeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ThemeViewModel(loadThemeUC, saveThemeUC) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}