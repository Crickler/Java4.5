package com.example.lr2_java;

public class Service
{
  public double[] v1(double x, int n, double e)
  {
    double result = 0;
    double resultSum = 0;
    double powTemp;
    int nSum = 0;

    if (n > 0)
    {
      result = 1.0;
      powTemp = -x * x;
    }
    else
    {
      powTemp = 1.0;
    }

    for (int i = 1; i < n; i++)
    {
      result += powTemp / factorial(2 * i + 1);
      powTemp *= -x * x;
    }

    powTemp = -x * x;
    double currentTerm = 1.0;
    int iTerm = 1;

    if (Math.abs(currentTerm) > e)
    {
      resultSum += currentTerm;
    }

    while (true) {
      currentTerm = powTemp / factorial(2 * iTerm + 1);
      if (Math.abs(currentTerm) <= e)
      {
        break;
      }
      resultSum += currentTerm;
      powTemp *= -x * x;
      iTerm++;
      nSum++;
    }

    double fx = Math.sin(x) / x;

    return new double[] { result, resultSum, nSum, fx };
  }

  public double factorial(int k)
  {
    double f = 1.0;
    for (int i = 2; i <= k; i++)
    {
      f *= i;
    }
    return f;
  }

  public double v2(double x)
  {
    return Math.tan(x) / Math.log(x);
  }

  public int countStep(double start, double finish, double step)
  {
    return (int) ((finish - start) / step) + 1;
  }

  public double[] generateXArray(double start, double finish, double step)
  {
    int n = countStep(start, finish, step);
    double[] xArray = new double[n];

    for (int i = 0; i < n; i++)
    {
      xArray[i] = start + i * step;
    }
    return xArray;
  }

  public double[] generateYArray(double[] xArray)
  {
    double[] yArray = new double[xArray.length];

    for (int i = 0; i < xArray.length; i++)
    {
      yArray[i] = v2(xArray[i]);
    }
    return yArray;
  }
}