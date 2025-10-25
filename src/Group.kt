class Group {

    var groupName: String = "Не указан"
    var students = mutableListOf<Student>()


    fun init(groupName: String) {
        this.groupName = groupName
        println("Создана новая группа")
    }

    fun addStudent(student: Student) {
        students.add(student)
        println("Студент ${student}, добавлен в группу ${groupName}")
    }

    fun listStudents() {
        println("Студенты группы ${groupName}:")
        for (student in students) {
            student.introduce()
        }
    }

    fun celebrateBirthdays() {
        println("В группе ${groupName} празднуют дни рождения!")
        for (student in students) {
            student.haveBirthday()
        }
    }
}