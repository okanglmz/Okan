package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.Grade
import com.example.data.model.VocabWord

object CurriculumRepository {

    val grades: List<Grade> = listOf(
        Grade(2, "2. Sınıf", "1. Kitap (10 Ünite) & 2. Kitap (6 Tema)", "🌱", isPrimary = true, totalUnits = 10),
        Grade(3, "3. Sınıf", "1. Kitap (10 Ünite) & 2. Kitap (6 Tema)", "⭐", isPrimary = true, totalUnits = 10),
        Grade(4, "4. Sınıf", "İlkokul İngilizce (Tam Müfredat)", "🚀", isPrimary = true, totalUnits = 10),
        Grade(5, "5. Sınıf", "1. Kitap (10 Ünite) & 2. Kitap (8 Tema)", "🎯", isPrimary = false, totalUnits = 10),
        Grade(6, "6. Sınıf", "1. Kitap (10 Ünite) & 2. Kitap (8 Tema)", "⚡", isPrimary = false, totalUnits = 10),
        Grade(7, "7. Sınıf", "Ortaokul İngilizce", "🏆", isPrimary = false, totalUnits = 10),
        Grade(8, "8. Sınıf", "LGS Hazırlık", "🎓", isPrimary = false, totalUnits = 10),
        Grade(9, "9. Sınıf", "Maarif Modeli • B1.1 (8 Tema)", "🏫", isPrimary = false, totalUnits = 8),
        Grade(10, "10. Sınıf", "Maarif Modeli • B1.2 (8 Tema)", "📚", isPrimary = false, totalUnits = 8),
        Grade(11, "11. Sınıf", "1. Kitap (Maarif Modeli B1.3) & 2. Kitap (Akademik & YDS)", "🏛️", isPrimary = false, totalUnits = 8),
        Grade(12, "12. Sınıf", "1. Kitap (MEB Müfredatı B2.1) & 2. Kitap (YKS Çıkmış Sorular)", "📜", isPrimary = false, totalUnits = 10),
    )

    fun getAvailableBooksForGrade(gradeId: Int): List<Int> {
        return when (gradeId) {
            2, 3, 5, 6, 11, 12 -> listOf(1, 2)
            else -> listOf(1)
        }
    }

    fun getUnitsForGrade(gradeId: Int, book: Int = 1): List<EnglishUnit> {
        if (gradeId == 11) {
            return if (book == 1) {
                com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(11)
            } else {
                Grade12AndYdsCurriculum.getUnitsForGrade11()
            }
        }
        if (gradeId == 12) {
            return if (book == 1) {
                com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(12).filter { it.id.startsWith("g12_theme_") }
            } else {
                Grade12TestsRepository.getGrade12TestUnits()
            }
        }
        if (gradeId in 9..10) {
            return com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(gradeId)
        }
        if (gradeId == 110) {
            return Grade12TestsRepository.getLevel10TestUnits()
        }
        if (gradeId == 109) {
            return Grade12AndYdsCurriculum.getUnitsForLevel9()
        }
        if (gradeId in 101..105) {
            return ExtracurricularCurriculum.getUnitsForLevel(gradeId - 100)
        }
        return when (gradeId) {
            2 -> if (book == 2) Grade2Curriculum.book2Units else Grade2Curriculum.book1Units
            3 -> if (book == 2) Grade3Curriculum.book2Units else Grade3Curriculum.book1Units
            4 -> Grade4Curriculum.book1Units
            5 -> if (book == 2) Grade5Book2CurriculumPart2.book2Units else Grade5Curriculum.units
            6 -> if (book == 2) Grade6Book2CurriculumPart2.book2Units else Grade6Curriculum.units
            7 -> Grade7Curriculum.units
            8 -> Grade8Curriculum.units
            else -> Grade3Curriculum.book1Units
        }
    }

    fun getAllCurriculumUnits(): List<EnglishUnit> {
        return Grade2Curriculum.book1Units +
               Grade2Curriculum.book2Units +
               Grade3Curriculum.book1Units +
               Grade3Curriculum.book2Units +
               Grade4Curriculum.book1Units +
               Grade5Curriculum.units +
               Grade5Book2CurriculumPart2.book2Units +
               Grade6Curriculum.units +
               Grade6Book2CurriculumPart2.book2Units +
               Grade7Curriculum.units +
               Grade8Curriculum.units +
               com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(9) +
               com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(10) +
               com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(11) +
               com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(12).filter { it.id.startsWith("g12_theme_") } +
               Grade12AndYdsCurriculum.getUnitsForGrade11() +
               Grade12TestsRepository.getGrade12TestUnits() +
               ExtracurricularCurriculum.allUnits +
               com.example.data.cefr.CefrRepository.getAllAsEnglishUnits()
    }

    fun getUnit(gradeId: Int, unitNumber: Int, book: Int = 1): EnglishUnit? {
        if (gradeId in 201..206) {
            return com.example.data.cefr.CefrRepository.getAllAsEnglishUnits().find { it.grade == gradeId && it.unitNumber == unitNumber }
        }
        if (gradeId == 11) {
            return if (book == 1) {
                com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(11).find { it.unitNumber == unitNumber }
            } else {
                Grade12AndYdsCurriculum.getUnitsForGrade11().find { it.unitNumber == unitNumber }
            }
        }
        if (gradeId == 12) {
            return if (book == 1) {
                com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(12).filter { it.id.startsWith("g12_theme_") }.find { it.unitNumber == unitNumber }
            } else {
                Grade12TestsRepository.getGrade12TestUnits().find { it.unitNumber == unitNumber }
            }
        }
        if (gradeId in 9..10) {
            return com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(gradeId).find { it.unitNumber == unitNumber }
        }
        if (gradeId == 110) {
            return Grade12TestsRepository.getLevel10TestUnits().find { it.unitNumber == unitNumber }
        }
        if (gradeId == 109) {
            return Grade12AndYdsCurriculum.getUnitsForLevel9().find { it.unitNumber == unitNumber }
        }
        if (gradeId in 101..105) {
            return ExtracurricularCurriculum.getUnitByTopicNumber(topicNumber = unitNumber)
                ?: getUnitsForGrade(gradeId, book).find { it.unitNumber == unitNumber }
        }
        return getUnitsForGrade(gradeId, book).find { it.unitNumber == unitNumber }
    }

    /**
     * Strict Curriculum Boundary: Gathers vocabulary words strictly from:
     * 1. The current unit first.
     * 2. Previous units in the current book/grade.
     * 3. Previous books/grades.
     * Under NO circumstances are words from upcoming units or higher grades included.
     */
    fun getAvailableWordsUpTo(gradeId: Int, book: Int, unitNumber: Int): List<VocabWord> {
        if (gradeId in 201..206) {
            val cefrUnits = com.example.data.cefr.CefrRepository.getAllAsEnglishUnits().filter { it.grade == gradeId }
            val words = mutableListOf<VocabWord>()
            cefrUnits.filter { it.unitNumber <= unitNumber }.forEach { words.addAll(it.words) }
            return words.distinctBy { it.english.lowercase() }
        }
        if (gradeId == 11) {
            if (book == 2) {
                return Grade12AndYdsCurriculum.getAvailableWordsUpToTheme(unitNumber)
            }
            val highSchoolUnits = com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(11)
            val words = mutableListOf<VocabWord>()
            highSchoolUnits.filter { it.unitNumber <= unitNumber }.forEach { words.addAll(it.words) }
            if (words.isEmpty()) {
                return Grade12AndYdsCurriculum.getAvailableWordsUpToTheme(unitNumber)
            }
            return words.distinctBy { it.english.lowercase().trim() }
        }
        if (gradeId == 12) {
            if (book == 2) {
                return Grade12AndYdsCurriculum.getAvailableWordsUpToTheme(unitNumber)
            }
            val highSchoolUnits = com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(12).filter { it.id.startsWith("g12_theme_") }
            val words = mutableListOf<VocabWord>()
            highSchoolUnits.filter { it.unitNumber <= unitNumber }.forEach { words.addAll(it.words) }
            return words.distinctBy { it.english.lowercase().trim() }
        }
        if (gradeId in 9..10) {
            val highSchoolUnits = com.example.data.highschool.HighSchoolCurriculumRepository.getUnitsForGrade(gradeId)
            val words = mutableListOf<VocabWord>()
            highSchoolUnits.filter { it.unitNumber <= unitNumber }.forEach { words.addAll(it.words) }
            return words.distinctBy { it.english.lowercase().trim() }
        }
        if (gradeId == 109 || gradeId == 110) {
            return Grade12AndYdsCurriculum.getAvailableWordsUpToTheme(unitNumber)
        }
        if (gradeId in 101..105) {
            return ExtracurricularCurriculum.getAvailableWordsUpToTopic(unitNumber)
        }

        val words = mutableListOf<VocabWord>()

        // 1. Lower grades
        for (g in 2 until gradeId) {
            val books = getAvailableBooksForGrade(g)
            for (b in books) {
                getUnitsForGrade(g, b).forEach { u ->
                    words.addAll(u.words)
                }
            }
        }

        // 2. Current grade, earlier books
        if (book > 1) {
            for (b in 1 until book) {
                getUnitsForGrade(gradeId, b).forEach { u ->
                    words.addAll(u.words)
                }
            }
        }

        // 3. Current grade, current book, up to current unitNumber
        getUnitsForGrade(gradeId, book)
            .filter { it.unitNumber <= unitNumber }
            .sortedBy { it.unitNumber }
            .forEach { u ->
                words.addAll(u.words)
            }

        return words.distinctBy { it.english.lowercase().trim() }
    }
}
