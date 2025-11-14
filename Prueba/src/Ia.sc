case class Student(name : String, age: Int)

val Students:List[Student] = List(Student("Juan",20), Student("Pedro",24))

Students.map(_.age).sum
