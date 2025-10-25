class GeometryCalculator {

    fun rectangleInfo(a: Int, b: Int) {
        println("Прямоугольник ${a} x ${b}:")
        val P = (a + b) * 2
        val S = a * b
        println("Периметр: ${P}\n" +
                "Площадь: ${S}")
    }

    fun triangleInfo(a: Int, b: Int, c: Int) {
        println("Треугольник со сторонами: ${a}, ${b}, ${c}")
        if (a * a == b * b + c * c || a * a + b * b == c * c || a * a + c * c == b * b) {
            println("Это прямоугольный треугольник!")
        }
        else println("Это не прямоугольный треугольник!")
        val P = a + b + c
        println("Периметр: ${P}")
    }

    fun circleInfo(r: Int) {
        println("Окружность с радиусом: ${r}:")
        val C = 2 * 3.14 * r
        val S = 3.14 * r * r
        println("Длина окружности: ${C}")
        println("Площадь круга: ${S}")
    }
}