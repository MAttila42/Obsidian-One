#ifndef RATIONAL_HPP
#define RATIONAL_HPP

#include <cassert>

class rational
{
private:
  int numerator = 0;
  int denominator = 1;

public:
  // invariant: _denominator != 0

  rational(int num = 0, int denom = 1)
      : numerator(num), denominator(denom)
  {
    assert(denom != 0);
  }

  // rational() {}
  // rational() = default; // C++ 11

  int getNumerator() const
  {
    return this->numerator;
  }

  int getDenominator() const
  {
    return this->denominator;
  }
};

#endif
