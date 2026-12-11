//package frc.robot.clockworklib.math;

/**
 * 
 * Utility class for getting the average value of a changing value over time
 * 
 */
public class AverageStat {
  private double[] samples;
  private int maxSamples;
  private int numSamples = 0;
  private int nextIndex = 0;
  private double runningTotal = 0;

  /** @param maxSamples - the max amount of samples the average will be taken from */
  public AverageStat(int maxSamples) {
    this.maxSamples = maxSamples;
    samples = new double[maxSamples];
  }

  /** Add a sample
   * @param sample - the sample
   */
  public void addSample(double sample) {
    if (numSamples < maxSamples) {
      samples[nextIndex] = sample;
      runningTotal += sample;
      numSamples++;
    } else {
      runningTotal -= samples[nextIndex];
      samples[nextIndex] = sample;
      runningTotal += sample;
    }
    nextIndex = (nextIndex + 1) % maxSamples;
  }

  /** Get the average 😐 */
  public double getAverage() {
    if (numSamples == 0) {
      return 0;
    }
    return runningTotal / numSamples;
  }
}
