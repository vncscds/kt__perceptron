package com.vinicius.goncalves

import kotlin.math.exp

data class Perceptron(val inputs: Int) {
  val initializer: (Int) -> Double = { _: Int -> Math.random() }
  val weights: Array<Double> = Array(size = inputs, init = initializer)
  var bias: Double = 0.0;

  private fun active(x: Double): Int {
    val sigmoid: Double = 1 / (1 + exp(-x));
    return if(sigmoid >= 0.5) 1 else -1;
  }

  public fun predict(inputs: List<Int>): Int {
    val values: Array<Double> = Array(inputs.size) { 0.0 };

    for(idx in 0..<inputs.size) {
      values[idx] = inputs[idx] * this.weights[idx];
    }

    val sum = values.fold(this.bias) { acc, element ->  acc + element }

    return this.active(sum);
  }

  public fun train(inputs: List<Int>, label: Int, lr: Double = 0.1): Unit {
    val prediction: Int = this.predict(inputs);
    val error: Int = label - prediction;

    for(idx in 0..<inputs.size) {
      this.weights[idx] += error * lr * inputs[idx];
    }

    this.bias += error * lr;
  }
}
