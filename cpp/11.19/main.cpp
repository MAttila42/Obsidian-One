#include <iostream>

#include "vector.hpp"

int main()
{
  vector w;
  vector v(21);
  vector v2(v);
  w = v;
  v = v;
}
