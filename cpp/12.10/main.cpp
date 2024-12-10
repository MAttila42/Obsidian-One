#include <iostream>
#include <vector>
#include <algorithm>

class greater_than_t
{
public:
  explicit greater_than_t(int n) : n(n) {}

  bool operator()(int x) const
  {
    return x > this->n;
  }

private:
  int n;
};

template <class InputIt, class Pred>
InputIt my_find_if(InputIt begin, InputIt end, Pred p)
{
  for (InputIt i = begin; i != end; ++i)
  {
    if (p(*i))
    {
      return i;
    }
  }
  return end;
}

int greater_than(const std::vector<int> &v, int n)
{
  // greater_than_t g(13);
  // g(5);
  // g.operator()(5);
  const std::vector<int>::const_iterator i = my_find_if(
      v.begin(),
      v.end(),
      greater_than_t(n));
  return i == v.end() ? -1 : *i;
}

int main()
{
  std::vector<int> nums;
  nums.push_back(3);
  nums.push_back(21);
  nums.push_back(1);
  nums.push_back(31);
  nums.push_back(7);

  std::cout << greater_than(nums, 10) << std::endl;
}
