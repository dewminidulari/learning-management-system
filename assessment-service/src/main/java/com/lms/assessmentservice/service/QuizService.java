package com.lms.assessmentservice.service;


import com.lms.assessmentservice.entity.Quiz;
import com.lms.assessmentservice.entity.Question;
import com.lms.assessmentservice.repository.QuizRepository;
import com.lms.assessmentservice.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    // Create quiz
    public Quiz createQuiz(Quiz quiz) {
        Quiz savedQuiz = quizRepository.save(quiz);

        // Save questions if any
        return savedQuiz;
    }

    // Get all quizzes
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    // Get quiz by ID
    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    // Get quizzes by course
    public List<Quiz> getQuizzesByCourse(Long courseId) {
        return quizRepository.findByCourseId(courseId);
    }

    // Update quiz
    public Quiz updateQuiz(Long id, Quiz quizDetails) {
        Quiz quiz = getQuizById(id);
        quiz.setTitle(quizDetails.getTitle());
        quiz.setDescription(quizDetails.getDescription());
        quiz.setDuration(quizDetails.getDuration());
        quiz.setTotalPoints(quizDetails.getTotalPoints());
        quiz.setDueDate(quizDetails.getDueDate());
        return quizRepository.save(quiz);
    }

    // Publish quiz
    public Quiz publishQuiz(Long id) {
        Quiz quiz = getQuizById(id);
        quiz.setPublished(true);
        return quizRepository.save(quiz);
    }

    // Delete quiz
    public void deleteQuiz(Long id) {
        // Delete all questions first
        List<Question> questions = questionRepository.findByQuizId(id);
        questionRepository.deleteAll(questions);
        quizRepository.deleteById(id);
    }

    // Add question to quiz
    public Question addQuestion(Long quizId, Question question) {
        question.setQuizId(quizId);
        return questionRepository.save(question);
    }

    // Get questions for quiz
    public List<Question> getQuestionsByQuiz(Long quizId) {
        return questionRepository.findByQuizId(quizId);
    }
}
