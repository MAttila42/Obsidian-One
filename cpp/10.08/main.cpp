#include <iostream>
#include <vector>

int main()
{
  std::vector<int> v;
  v.reserve(128);
  for (int i = 0; i != 128; ++i)
  {
    v.push_back(i);
    std::cout << v.size() << ", " << v.capacity() << std::endl;
  }
}

// Házi:
// Csináljunk egy listát és egy vektort
// Olvassunk be inputról elemeket és push_back-eljük (10 millió elemet)
// Miután mindent beolvastunk, menjünk végig a listán és a vektoron és írjuk ki az elemek összegét
// Melyik a gyorsabb? (time parancs)
