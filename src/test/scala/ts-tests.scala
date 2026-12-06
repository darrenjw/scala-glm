/*
ts-tests.scala

Test code for time series utilities

 */

package scalaglm

import breeze.linalg._
import breeze.numerics._

import org.scalatest._
import flatspec._
import matchers._

class TimeSeriesSpec extends AnyFlatSpec {

  import TimeSeries._

  val x = DenseMatrix(
    (1.0, 2.0, 0.5),
    (1.5, 2.5, 0.1),
    (0.7, 3.1, 0.9),
    (2.2, 1.9, 0.3),
    (1.1, 2.8, 0.8)
  )

  "correlationMat" should "have unit diagonal and be symmetric" in {
    val c = correlationMat(x)
    assert(c.rows == 3 && c.cols == 3)
    assert(norm(diag(c) - DenseVector.ones[Double](3)) < 1e-10)
    assert(max(abs(c - c.t)) < 1e-10)
  }

  it should "give the same as R" in {
    val R = org.ddahl.rscala.RClient()
    R.eval("x = %-", Utils.bdm2aa(x))
    val rCor = Utils.aa2bdm(R.evalD2("cor(x)"))
    assert(max(abs(correlationMat(x) - rCor)) < 1e-8)
  }

}

// eof
