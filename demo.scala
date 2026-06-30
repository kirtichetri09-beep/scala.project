object Statistics {
  def main(args: Array[String]): Unit = {

    val numbers = List(12, 14, 16, 18, 20, 22, 24)

    // Mean
    val mean = numbers.sum.toDouble / numbers.size

    // Median
    val sorted = numbers.sorted
    val median =
      if (sorted.size % 2 == 0)
        (sorted(sorted.size/2 - 1) + sorted(sorted.size/2)).toDouble / 2
      else
        sorted(sorted.size/2)

    // Mode
    val mode = numbers
      .groupBy(identity)
      .maxBy(_._2.size)._1

    println(s"Numbers: $numbers")
    println(f"Mean: $mean%.2f")
    println(f"Median: $median%.2f")
    println(s"Mode: $mode")
  }
}
