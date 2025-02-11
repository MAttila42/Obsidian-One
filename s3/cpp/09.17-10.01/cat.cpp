#include <iostream>
#include <algorithm>
#include <iterator>

int main()
{
  std::cin >> std::noskipws;
  for (char c; std::cin >> c;)
    std::cout << c;
  std::cout << std::endl;

  // std::cin >> std::noskipws;
  // std::copy(
  //     std::istream_iterator<char>(std::cin),
  //     std::istream_iterator<char>(),
  //     std::ostream_iterator<char>(std::cout));
}
