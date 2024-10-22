// Házi:
// Csináljunk egy listát és egy vektort
// Olvassunk be inputról elemeket és push_back-eljük (10 millió elemet)
// Miután mindent beolvastunk, menjünk végig a listán és a vektoron és írjuk ki az elemek összegét
// Melyik a gyorsabb? (time parancs)

#include <iostream>
#include <vector>

int main()
{
  std::vector<int> v;
  while (true)
  {
    int i;
    std::cin >> i;
    if (std::cin.eof())
    {
      break;
    }
    v.push_back(i);
  }

  int sum = 0;
  for (
      auto it = v.begin();
      it != v.end();
      ++it)
  {
    sum += *it;
  }

  std::cout << sum << std::endl;
}
