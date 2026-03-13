package codeberg.bmonty.scorecat.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.usecases.GetStagesUseCase
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class StageListState(
    val stages: List<Stage>
)

class StageListViewModel @Inject constructor(
    private val getStagesUseCase: GetStagesUseCase
) : ViewModel() {

    val state: StateFlow<StageListState> = getStagesUseCase()
        .map { StageListState(it) }
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.Eager,
            initialValue = StageListState(emptyList())
        )
}