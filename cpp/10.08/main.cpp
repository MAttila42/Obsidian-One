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
