package matching

import org.apache.spark.sql.SparkSession

object ReadStudentsFromMongo {
  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("cd \"C:\\Users\\JC\\OneDrive\\Desktop\\first semester\\kafka-proccess\"")
      .master("local[*]")
      .config(
        "spark.mongodb.read.connection.uri",
        "mongodb+srv://adminUser:BigData123456@cluster0.ifgofp1.mongodb.net/bigdata_project.students_raw"
      )
      .getOrCreate()

    val df = spark.read
      .format("mongodb")
      .load()

    df.printSchema()
    df.show(20, truncate = false)

    spark.stop()
  }
}
