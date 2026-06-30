import breeze.linalg._
import scala.util.Random

object MatrixTranspose {
  def main(args: Array[String]): Unit = {

    val rows = 4
    val cols = 4

    // Generate a 4x4 DenseMatrix of random integers (1 to 20)
    val randData = Array.fill(rows * cols)(Random.nextInt(20) + 1)
    val randMatrix = new DenseMatrix(rows, cols, randData)

    println(s"Random Integer Matrix:\n$randMatrix")

    // Transpose
    val transposed = randMatrix.t
    println(s"\nTransposed Matrix:\n$transposed")

    // Convert to Double for determinant calculation
    val doubleMatrix = randMatrix.map(_.toDouble)
    val determinant = det(doubleMatrix)
    println(f"\nDeterminant: $determinant%.2f")
  }
}
