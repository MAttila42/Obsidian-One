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

  rational operator*=(const rational &rhs)
  {
    this->numerator *= rhs.numerator;
    this->denominator *= rhs.denominator;
    return *this;
  }

  rational operator*(const rational &rhs) const
  {
    rational result = *this;
    return result *= rhs;
  }
  rational &operator++()
  {
    this->numerator += this->denominator;
    return *this;
  }

  rational operator++(int)
  {
    rational result = *this;
    ++*this;
    return result;
  }

  bool operator==(const rational &rhs) const
  {
    return this->getNumerator() == rhs.getNumerator() &&
           this->getDenominator() == rhs.getDenominator();
  }
};

#endif
