class Weapon {

    val name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"

    fun showInfo() {
        println("Имя: $name | Урон: $damage | Долговечность: $durability | Тип: $type")
    }

    fun use() {
        durability -= 10
        println("Оружие искользовано!")
        if (durability <= 0) println("Оружие сломано!")
    }

    fun upgrade(bonus: Int) {
        damage += bonus
        println("Урон оружия увеличен на $bonus")
    }

}

