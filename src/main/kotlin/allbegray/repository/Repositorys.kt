package allbegray.repository

import allbegray.entity.Course
import allbegray.entity.Student
import allbegray.entity.Teacher
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface StudentRepository : JpaRepository<Student, Long> {

    @Query("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.courses WHERE s.id IN :ids")
    fun findAllWithCoursesByIds(@Param("ids") ids: List<Long>): List<Student>
}

interface TeacherRepository : JpaRepository<Teacher, Long> {


}

interface CourseRepository : JpaRepository<Course, Long> {
    @Query("SELECT DISTINCT c FROM Course c LEFT JOIN FETCH c.teacher WHERE c.id IN :ids")
    fun findAllWithCoursesByIds(ids: List<Long>): List<Course>
}