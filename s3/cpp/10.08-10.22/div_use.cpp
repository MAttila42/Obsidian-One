#include "div.hpp"
#include <iostream>

namespace foo // 1
{
  namespace x = math::math;
}

using math::math::divide; // 2

namespace y // 3
{
  using math::math::divide;
}

using namespace math::math; // 4

namespace z // 5
{
  using namespace math::math;
}

int main()
{
  std::cout << math::math::divide(12, 4) << std::endl;

  std::cout << foo::x::divide(12, 4) << std::endl; // 1
  std::cout << divide(12, 4) << std::endl;         // 2
  std::cout << y::divide(12, 4) << std::endl;      // 3
  std::cout << divide(12, 4) << std::endl;         // 4
  std::cout << z::divide(12, 4) << std::endl;      // 5
}
