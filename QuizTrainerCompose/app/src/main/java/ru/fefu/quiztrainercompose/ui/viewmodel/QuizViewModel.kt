package ru.fefu.quiztrainercompose.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import ru.fefu.quiztrainercompose.data.Question
import ru.fefu.quiztrainercompose.data.QuizRepository

class QuizViewModel(
    private val quizRepository: QuizRepository = QuizRepository
) : ViewModel() {

    var uiState by mutableStateOf(QuizUiState())
        private set

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        val questions = quizRepository.getQuizQuestions()
        uiState = uiState.copy(
            questions = questions,
            totalQuestions = questions.size
        )
    }

    fun onEvent(event: QuizEvent) {
        when (event) {
            QuizEvent.StartQuiz -> {
                uiState = uiState.copy(
                    currentScreen = Screen.QUESTION,
                    currentQuestionIndex = 0,
                    selectedAnswerIndex = null,
                    isNextButtonEnabled = false
                )
            }

            is QuizEvent.SelectAnswer -> {
                uiState = uiState.copy(
                    selectedAnswerIndex = event.index,
                    isNextButtonEnabled = true
                )
            }

            QuizEvent.NextQuestion -> {
                val currentState = uiState

                if (currentState.questions.isEmpty() ||
                    currentState.currentQuestionIndex >= currentState.questions.size) {
                    return
                }

                val currentQuestion = currentState.questions[currentState.currentQuestionIndex]
                val isCorrect = currentState.selectedAnswerIndex == currentQuestion.correctAnswerIndex

                val newCorrectAnswers = if (isCorrect) currentState.correctAnswers + 1
                else currentState.correctAnswers

                val isLastQuestion = currentState.currentQuestionIndex == currentState.questions.size - 1

                if (isLastQuestion) {
                    uiState = uiState.copy(
                        correctAnswers = newCorrectAnswers,
                        currentScreen = Screen.RESULT,
                        selectedAnswerIndex = null,
                        isNextButtonEnabled = false
                    )
                } else {
                    uiState = uiState.copy(
                        correctAnswers = newCorrectAnswers,
                        currentQuestionIndex = currentState.currentQuestionIndex + 1,
                        selectedAnswerIndex = null,
                        isNextButtonEnabled = false
                    )
                }
            }

            QuizEvent.RestartQuiz -> {
                uiState = uiState.copy(
                    currentScreen = Screen.WELCOME,
                    currentQuestionIndex = 0,
                    selectedAnswerIndex = null,
                    correctAnswers = 0,
                    isNextButtonEnabled = false
                )
            }
        }
    }
}

data class QuizUiState(
    val currentScreen: Screen = Screen.WELCOME,
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val totalQuestions: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val correctAnswers: Int = 0,
    val isNextButtonEnabled: Boolean = false
)

sealed class QuizEvent {
    object StartQuiz : QuizEvent()
    data class SelectAnswer(val index: Int) : QuizEvent()
    object NextQuestion : QuizEvent()
    object RestartQuiz : QuizEvent()
}

enum class Screen {
    WELCOME, QUESTION, RESULT
}