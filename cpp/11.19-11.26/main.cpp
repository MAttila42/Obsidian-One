#include <iostream>

#include "vector.hpp"

void display_0(const vector &p)
{
  std::cout << p[0] << std::endl;
}

int main()
{
  vector w;
  vector v(21);
  vector v2(v);
  w = v;
  v = v;

  w.swap(v);
  display_0(v);
  v[0] = 31;
  std::cout << v[0] << std::endl;

  std::cout << std::endl;
  vector::iterator i = v.begin();
  for (vector::const_iterator i = v.begin(); i != v.end(); ++i)
  {
    std::cout << *i << std::endl;
  }

  // for (int n : v)
  // {
  //   std::cout << n << std::endl;
  // }
}
