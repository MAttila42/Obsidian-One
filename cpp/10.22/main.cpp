#include <iostream>

#include "rational.hpp"

void display(rational r)
{
  std::cout << r.getNumerator() << '/' << r.getDenominator();
}

int main()
{
  rational one_third(1, 3);
  rational three(3);

  display(one_third);
  std::cout << std::endl;
  display(three);
  std::cout << std::endl;
}
