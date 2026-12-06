/*
glm-tests.scala

Test code for GLMs

 */

package scalaglm

import breeze.linalg._
import breeze.numerics._

import org.scalatest._
import flatspec._
import matchers._

class GlmSpec extends AnyFlatSpec {

  "Glm" should "fit a simple logistic regression model (without intercept)" in {
    val y = DenseVector(1.0, 1.0, 0.0, 0.0, 1.0)
    val x =
      DenseMatrix((1.0, 2.0), (1.5, 4.0), (1.0, 2.0), (3.0, 2.5), (2.5, 3.0))
    val mod = Glm(y, x, List("Intercept", "x"), LogisticGlm, false, its = 1000)
    assert(mod.coefficients.length == 2)
  }

  it should "fit a simple logistic regression model (without intercept or names)" in {
    val y = DenseVector(1.0, 1.0, 0.0, 0.0, 1.0)
    val x =
      DenseMatrix((1.0, 2.0), (1.5, 4.0), (1.0, 2.0), (3.0, 2.5), (2.5, 3.0))
    val mod = Glm(y, x, LogisticGlm, false, its = 1000)
    assert(mod.coefficients.length == 2)
  }

  it should "fit a simple logistic regression model (with intercept)" in {
    val y = DenseVector(1.0, 1.0, 0.0, 0.0)
    val x = DenseMatrix((1.0, 2.0), (2.5, 4.0), (3.0, 2.0), (2.0, 3.5))
    val mod = Glm(y, x, List("V1", "V2"), LogisticGlm, its = 1000)
    assert(mod.coefficients.length == 3)
  }

  it should "fit a simple logistic regression model (with intercept and without names)" in {
    val y = DenseVector(1.0, 1.0, 0.0, 0.0)
    val x = DenseMatrix((1.0, 2.0), (2.5, 4.0), (3.0, 2.0), (2.0, 3.5))
    val mod = Glm(y, x, LogisticGlm, its = 1000)
    assert(mod.coefficients.length == 3)
  }

  it should "fit a simple Poisson regression model (without intercept)" in {
    val y = DenseVector(1.0, 2.0, 3.0, 2.0)
    val x = DenseMatrix((1.0, 2.0), (1.0, 4.5), (3.0, 5.0), (2.5, 3.0))
    val mod = Glm(y, x, List("Intercept", "x"), PoissonGlm, false, its = 1000)
    assert(mod.coefficients.length == 2)
  }

  it should "fit a simple Poisson regression model and get the same as R" in {
    val y = DenseVector(1.0, 2.0, 3.0, 2.0)
    val x = DenseMatrix((2.0), (4.0), (5.0), (2.5))
    val mod = Glm(y, x, List("Covariate"), PoissonGlm, its = 1000)
    // mod.summary
    val R = org.ddahl.rscala.RClient()
    R.eval("y = %-", y.toArray)
    R.eval("x = %-", x(::, 0).toDenseVector.toArray)
    R.eval("mod = glm(y~x,family=poisson())")
    val rCoef = DenseVector[Double](R.evalD1("mod$coefficients"))
    assert(norm(mod.coefficients - rCoef) <= 0.000001)
    val rSe = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,2]"))
    assert(norm(mod.se - rSe) <= 0.000001)
    val rZ = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,3]"))
    assert(norm(mod.z - rZ) <= 0.000001)
    val rP = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,4]"))
    assert(norm(mod.p - rP) <= 0.000001)
  }

  it should "fit a simple logistic regression model and get the same as R" in {
    val y = DenseVector(1.0, 1.0, 0.0, 0.0)
    val x = DenseMatrix((1.0), (2.5), (3.0), (2.0))
    val mod = Glm(y, x, List("Covariate"), LogisticGlm, its = 1000)
    // mod.summary
    val R = org.ddahl.rscala.RClient()
    R.eval("y = %-", y.toArray)
    R.eval("x = %-", x(::, 0).toDenseVector.toArray)
    R.eval("mod = glm(y~x,family=binomial())")
    val rCoef = DenseVector[Double](R.evalD1("mod$coefficients"))
    assert(norm(mod.coefficients - rCoef) <= 0.00001)
    val rSe = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,2]"))
    assert(norm(mod.se - rSe) <= 0.00001)
    val rZ = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,3]"))
    assert(norm(mod.z - rZ) <= 0.00001)
    val rP = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,4]"))
    assert(norm(mod.p - rP) <= 0.00001)
  }

  it should "fit a simple logistic regression model with 2 covariates and get the same as R" in {
    val y = DenseVector(1.0, 1.0, 0.0, 0.0)
    val x = DenseMatrix((1.0, 2.0), (2.5, 4.0), (3.0, 2.0), (2.0, 3.5))
    val mod = Glm(y, x, List("V1", "V2"), LogisticGlm, its = 1000)
    val R = org.ddahl.rscala.RClient()
    R.eval("y = %-", y.toArray)
    R.eval("x = %-", Utils.bdm2aa(x))
    R.eval("mod = glm(y~x,family=binomial())")
    val rCoef = DenseVector[Double](R.evalD1("mod$coefficients"))
    assert(norm(mod.coefficients - rCoef) <= 0.00001)
    val rSe = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,2]"))
    assert(norm(mod.se - rSe) <= 0.001)
    val rZ = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,3]"))
    assert(norm(mod.z - rZ) <= 0.001)
    val rP = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,4]"))
    assert(norm(mod.p - rP) <= 0.0001)
    val rF = DenseVector[Double](R.evalD1("mod$fitted.values"))
    assert(norm(mod.fitted - rF) <= 0.0001)
    val rPred = DenseVector[Double](R.evalD1("predict(mod)"))
    assert(norm(mod.predict().fitted - rPred) <= 0.0001)
    val rPredResp =
      DenseVector[Double](R.evalD1("predict(mod,type=\"response\")"))
    assert(norm(mod.predict(response = true).fitted - rPredResp) <= 0.0001)
  }

  it should "fit a simple Poisson regression model with 2 covariates and get the same as R" in {
    val y = DenseVector(1.0, 4.0, 0.0, 3.0)
    val x = DenseMatrix((1.0, 2.0), (2.5, 4.0), (3.0, 2.0), (2.0, 3.5))
    val mod = Glm(y, x, List("V1", "V2"), PoissonGlm, its = 1000)
    val R = org.ddahl.rscala.RClient()
    R.eval("y = %-", y.toArray)
    R.eval("x = %-", Utils.bdm2aa(x))
    R.eval("mod = glm(y~x,family=poisson())")
    val rCoef = DenseVector[Double](R.evalD1("mod$coefficients"))
    assert(norm(mod.coefficients - rCoef) <= 0.00001)
    val rSe = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,2]"))
    assert(norm(mod.se - rSe) <= 0.0001)
    val rZ = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,3]"))
    assert(norm(mod.z - rZ) <= 0.0001)
    val rP = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,4]"))
    assert(norm(mod.p - rP) <= 0.0001)
    val rF = DenseVector[Double](R.evalD1("mod$fitted.values"))
    assert(norm(mod.fitted - rF) <= 0.0001)
    val rPred = DenseVector[Double](R.evalD1("predict(mod)"))
    assert(norm(mod.predict().fitted - rPred) <= 0.0001)
    val rPredResp =
      DenseVector[Double](R.evalD1("predict(mod,type=\"response\")"))
    assert(norm(mod.predict(response = true).fitted - rPredResp) <= 0.0001)
    val rPredSe =
      DenseVector[Double](R.evalD1("predict(mod,se.fit=TRUE)$se.fit"))
    assert(norm(mod.predict().se - rPredSe) <= 0.001)
    val rPredRespSe = DenseVector[Double](
      R.evalD1("predict(mod,type=\"response\",se.fit=TRUE)$se.fit")
    )
    assert(norm(mod.predict(response = true).se - rPredRespSe) <= 0.001)
  }

  it should "give small p-values accurately, matching R" in {
    val x = DenseVector.tabulate(40)(i => i.toDouble / 10.0)
    val y = DenseVector.tabulate(40)(i =>
      math
        .round(math.exp(1.0 + 0.5 * x(i)) * (1.0 + 0.3 * math.sin(7.0 * i)))
        .toDouble
    )
    val mod = Glm(y, x.toDenseMatrix.t, List("x"), PoissonGlm)
    val R = org.ddahl.rscala.RClient()
    R.eval("y = %-", y.toArray)
    R.eval("x = %-", x.toArray)
    R.eval("mod = glm(y~x,family=poisson())")
    val rP = DenseVector[Double](R.evalD1("summary(mod)$coefficients[,4]"))
    assert(rP(1) > 0.0 && rP(1) < 1e-20)
    assert(max(abs(log(mod.p) - log(rP))) < 1e-4)
  }

}

// eof
