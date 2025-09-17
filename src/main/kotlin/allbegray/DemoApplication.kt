package allbegray

import allbegray.entity.Course
import allbegray.entity.Student
import allbegray.entity.Teacher
import allbegray.entity.Teacher.Subject
import allbegray.repository.CourseRepository
import allbegray.repository.StudentRepository
import allbegray.repository.TeacherRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DemoApplication(
    private val studentRepository: StudentRepository,
    private val teacherRepository: TeacherRepository,
    private val courseRepository: CourseRepository
) : CommandLineRunner {

    override fun run(vararg args: String?) {
        val student1 = Student(name = "홍길동")
        val student2 = Student(name = "이순신")
        val student3 = Student(name = "심사임당")

        studentRepository.saveAll(listOf(student1, student2, student3))

        val teacher1 = Teacher(name = "김국어", subject = Subject.KOREAN)
        val teacher2 = Teacher(name = "박수학", subject = Subject.MATH)
        val teacher3 = Teacher(name = "최영어", subject = Subject.ENGLISH)

        teacherRepository.saveAll(listOf(teacher1, teacher2, teacher3))

        val course1 = Course(name = "즐거운 한국어", teacher = teacher1, students = mutableListOf(student1, student2))
        val course2 = Course(name = "쉬운 영어", teacher = teacher3, students = mutableListOf(student2, student3))
        val course3 = Course(name = "간결한 수학", teacher = teacher2, students = mutableListOf(student1, student3))

        courseRepository.saveAll(listOf(course1, course2, course3))
    }
}

fun main(args: Array<String>) {
    runApplication<DemoApplication>(*args)
}
