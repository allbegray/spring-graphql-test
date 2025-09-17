package allbegray.resolver

import allbegray.entity.Course
import allbegray.entity.Student
import allbegray.entity.Teacher
import allbegray.repository.CourseRepository
import allbegray.repository.StudentRepository
import org.springframework.graphql.data.method.annotation.BatchMapping
import org.springframework.stereotype.Controller

@Controller
class StudentResolver(
    private val studyRepository: StudentRepository
) {

    @BatchMapping(typeName = "Student", field = "courses")
    fun courses(students: List<Student>): Map<Student, List<Course>> {
        val ids = students.mapNotNull { it.id }

        val coursesByIds = studyRepository.findAllWithCoursesByIds(ids)

        return coursesByIds.associateWith { it.courses }
    }
}

@Controller
class CourseResolver(
    private val courseRepository: CourseRepository
) {

    @BatchMapping(typeName = "Course", field = "teacher")
    fun teacher(courses: List<Course>): Map<Course, Teacher> {
        val ids = courses.mapNotNull { it.id }

        val teachersByIds = courseRepository.findAllWithCoursesByIds(ids)

        return teachersByIds.associateWith {
            it.teacher
        }
    }
}
