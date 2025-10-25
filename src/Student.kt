class Student {
    var name: String = "Андрей"
    var age: Int = 18

    fun init(name: String, age: Int) {
        this.name = name
        this.age = age
    }

    fun introduce() {
        println("Меня зовут $name, мне $age лет")
    }

    fun haveBirthday() {
        age ++
        println("$name празднует день рождения! Теперь ему $age лет")
    }


}