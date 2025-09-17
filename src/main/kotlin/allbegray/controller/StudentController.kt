package allbegray.controller

import allbegray.entity.Student
import allbegray.repository.StudentRepository
import org.springframework.graphql.data.method.annotation.Argument
import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*

@RestController
class StudentController(
    private val studentRepository: StudentRepository,
) {

    @QueryMapping
    fun student(@Argument id: Long): Optional<Student> {
        return studentRepository.findById(id)
    }

    @QueryMapping
    fun students(): List<Student> {
        return studentRepository.findAll()
    }
}