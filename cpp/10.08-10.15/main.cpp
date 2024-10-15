#include <iostream>
#include <map>
#include <set>
#include <vector>
#include <string>

int main()
{
  std::map<int, std::string> numbers;
  numbers.insert(std::make_pair(3, "three"));
  numbers.insert(std::make_pair(21, "twenty-one"));
  numbers.insert({3, "three2"}); // C++ 11
  numbers.emplace(3, "three3");  // C++ 11

  for (const std::pair<const int, std::string> &num : numbers)
  {
    std::cout << num.first << ": " << num.second << std::endl;
  }

  for (const auto &[key, value] : numbers) // C++ 17
  {
    std::cout << key << ": " << value << std::endl;
  }

  std::map<std::string, int> numbers2;
  numbers2["three"] = 3;
}

void testSet()
{
  std::set<int> numbers;
  numbers.insert(3);
  numbers.insert(21);
  numbers.insert(3);

  if (numbers.find(21) != numbers.end())
  {
    std::cout << "21 is in the set" << std::endl;
  }

  for (int num : numbers)
  {
    std::cout << num << " ";
  }
  std::cout << std::endl;
}

void testVectorAlloc()
{
  std::vector<int> v;
  v.reserve(128);
  for (int i = 0; i != 128; ++i)
  {
    v.push_back(i);
    std::cout << v.size() << ", " << v.capacity() << std::endl;
  }
}
