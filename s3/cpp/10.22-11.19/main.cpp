#include <iostream>

#include "rational.hpp"

class one_rational
{
public:
  one_rational() : the_rational(1, 2) {}

  rational the_rational;
};

int main()
{
  const rational one_third(1, 3);

  // rational one = one_third * rational(3, 1);
  rational one = one_third * 3;

  std::cout << one << std::endl;
}

void testOperators()
{
  one_rational r;

  const rational one_third(1, 3);
  const rational three(3);
  std::cout << one_third << std::endl;
  std::cout << three << std::endl;

  rational one = one_third * three;
  std::cout << one << std::endl;

  one *= three;
  std::cout << one << std::endl;

  ++one;
  std::cout << one << std::endl;

  std::cout << one++ << std::endl;
  std::cout << one << std::endl;
}

void display(const rational &r)
{
  std::cout << r.getNumerator() << '/' << r.getDenominator();
}

const rational &two() // singleton
{
  static const rational result(2);
  return result;
}
