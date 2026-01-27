package ru.fefu.quiztrainercompose.data

object QuizRepository {
    fun getQuizQuestions(): List<Question> = listOf(
        Question(
            id = 1,
            question = "Что можно получить у бога смерти в обмен на половину оставшегося срока жизни?",
            options = listOf("Тетрадь смерти", "Глаза бога смерти", "Чтение мыслей", "Невидимость"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 2,
            question = "Кто главный герой аниме 'Класс превосходства'?",
            options = listOf("Аянокодзи", "Хори", "Миямура", "Сакура"),
            correctAnswerIndex = 0
        ),
        Question(
            id = 3,
            question = "Как называется аниме про девушку, которая слышит мысли?",
            options = listOf("Торадора!", "Котоура-сан", "Хоримия", "Несносный незнакомец"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 4,
            question = "Какой жанр аниме в последнее время набирает популярность?",
            options = listOf("Сёдзе", "Фантасика", "Исекай", "Экшн"),
            correctAnswerIndex = 2
        ),
        Question(
            id = 5,
            question = "Как зовут главного героя аниме 'Блю лок'?",
            options = listOf("Исаги", "Нарухая", "Бачира", "Нико"),
            correctAnswerIndex = 0
        ),
        Question(
            id = 6,
            question = "Как зовут главную героиню аниме 'Монолог фармацевта'?",
            options = listOf("Айрис", "Мэй", "Сато", "МаоМао"),
            correctAnswerIndex = 3
        ),
        Question(
            id = 7,
            question = "Фильм какого аниме вышел в 2025 году и назывался 'Бесконечная крепость'?",
            options = listOf("Клинок рассекающий демонов", "Красноволосая принцесса белоснежка", "Человек-бензопила", "Наруто"),
            correctAnswerIndex = 0
        ),
        Question(
            id = 8,
            question = "В каком аниме говорится: 'Здоровая душа означает здоровый дух в здоровом теле'?",
            options = listOf("Синий экзорцист", "Атака титанов", "Берсерк", "Пожиратель душ"),
            correctAnswerIndex = 3
        ),
        Question(
            id = 9,
            question = "Кто говорил 'ЛУННАЯ ПРИЗМА, ДАЙ МНЕ СИЛУ!'?",
            options = listOf("Риричио Широкин", "Сейлор Мун", "Люси Хартфилия", "Сакура"),
            correctAnswerIndex = 1
        ),
        Question(
            id = 10,
            question = "Какой главный закон в 'Стальном алхимике'?",
            options = listOf("Закон чистого сознания ", "Закон расщепления", "Закон равноценного обмена", "Закон эволюции"),
            correctAnswerIndex = 2
        ),
    )}
