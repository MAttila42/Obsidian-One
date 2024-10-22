#ifndef RATIONAL_HPP
#define RATIONAL_HPP

#include <cassert>

class rational
{
public:
  // invariant: _denominator != 0

  rational(int num, int denom = 1)
  {
    assert(denom != 0);
    _numerator = num;
    _denominator = denom;
  }

  // rational() {}
  // rational() = default; // C++ 11

  int getNumerator()
  {
    return _numerator;
  }

  int getDenominator()
  {
    return _denominator;
  }

private:
  int _numerator;
  int _denominator;
};

#endif
