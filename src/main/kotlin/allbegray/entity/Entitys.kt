package allbegray.entity

import jakarta.persistence.*

@Entity
class Student(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,

    @Column
    var name: String,

    @ManyToMany(mappedBy = "students", fetch = FetchType.LAZY)
    val courses: MutableList<Course> = mutableListOf()
)

@Entity
class Teacher(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,

    @Column
    var name: String,

    @Column
    var subject: Subject,

    @OneToMany(mappedBy = "teacher", fetch = FetchType.LAZY)
    val courses: MutableList<Course> = mutableListOf()
) {
    enum class Subject(val value: String) {
        KOREAN("국어"),
        ENGLISH("영어"),
        MATH("수학"),
        SCIENCE("과학"),
        HISTORY("역사")
    }
}

@Entity
class Course(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long? = null,

    @Column
    var name: String,

    @ManyToOne(fetch = FetchType.LAZY)
    var teacher: Teacher,

    @ManyToMany(fetch = FetchType.LAZY)
    val students: MutableList<Student> = mutableListOf()
)