package com.vinicius.goncalves

data class TrainerSet(val inputs: List<Int>, val label: Int)

fun main() {
  val andSet = listOf<TrainerSet>(
    TrainerSet(inputs = listOf(0, 0), label = -1),
    TrainerSet(inputs = listOf(0, 1), label = -1),
    TrainerSet(inputs = listOf(1, 0), label = -1),
    TrainerSet(inputs = listOf(1, 1), label = 1)
  );

  val perceptron = Perceptron(inputs = 2);

  generateSequence { andSet.random() }
    .take(100)
    .forEach { (inputs, label) -> perceptron.train(inputs = inputs, label = label) };

  perceptron.predict(listOf(0, 0)); // -1
  perceptron.predict(listOf(0, 1)); // -1
  perceptron.predict(listOf(1, 0)); // -1
  perceptron.predict(listOf(1, 1)); // 1
}