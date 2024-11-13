#include <iostream>

#include "rational.hpp"

const rational &two() // singleton
{
  static const rational result(2);
  return result;
}

void display(const rational &r)
{
  std::cout << r.getNumerator() << '/' << r.getDenominator();
}

class one_rational
{
public:
  one_rational() : the_rational(1, 2) {}

  rational the_rational;
};

int main()
{
  one_rational r;

  const rational one_third(1, 3);
  const rational three(3);
  display(one_third);
  std::cout << std::endl;
  display(three);
  std::cout << std::endl;

  rational one = one_third * three;
  display(one);
  std::cout << std::endl;

  one *= three;
  display(one);
  std::cout << std::endl;

  ++one;
  display(one);
  std::cout << std::endl;

  display(one++);
  std::cout << std::endl;
  display(one);
  std::cout << std::endl;
}
