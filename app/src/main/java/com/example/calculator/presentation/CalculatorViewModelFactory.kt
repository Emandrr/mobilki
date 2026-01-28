import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.calculator.domain.usecase.CalculateUseCase
import com.example.calculator.domain.usecase.LoadHistoryUseCase
import com.example.calculator.domain.usecase.LoadThemeUseCase
import com.example.calculator.domain.usecase.SaveHistoryUseCase
import com.example.calculator.domain.usecase.SaveThemeUseCase
import com.example.calculator.presentation.CalculatorViewModel

class CalculatorViewModelFactory(
    private val calculateUseCase: CalculateUseCase,
    private val saveHistoryUseCase: SaveHistoryUseCase,
    private val loadHistoryUseCase: LoadHistoryUseCase,
    private val saveThemeUseCase: SaveThemeUseCase,
    private val loadThemeUseCase: LoadThemeUseCase,
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalculatorViewModel::class.java)) {
            return CalculatorViewModel(
                calculateUseCase,
                saveHistoryUseCase,
                loadHistoryUseCase,
                saveThemeUseCase,
                loadThemeUseCase,
                context
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
