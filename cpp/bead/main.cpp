#include <iostream>
#include <map>

bool is_valid(std::map<char, int> &);

int main()
{
  std::map<char, int> data;

  for (char c; std::cin >> c;)
    if (data.find(c) != data.end())
      data[c]++;
    else
      data[c] = 1;
  std::cout << std::endl;

  if (is_valid(data))
  {
    std::cout << "Valid" << std::endl;
    return EXIT_SUCCESS;
  }
  else
  {
    for (
        std::map<char, int>::iterator it = data.begin();
        it != data.end();
        ++it)
    {
      it->second--;
      if (is_valid(data))
      {
        std::cout << "Valid" << std::endl;
        return EXIT_SUCCESS;
      }
      it->second++;
    }
  }

  std::cout << "Invalid" << std::endl;
  return EXIT_SUCCESS;
}

bool is_valid(std::map<char, int> &data)
{
  int first = data.begin()->second;
  for (
      std::map<char, int>::const_iterator it = ++data.begin();
      it != data.end();
      ++it)
    if (it->second != first)
      return false;
  return true;
}
