#include <iostream>
#include <list>
#include <string>

#include "vector.hpp"

template <int A>
int add(int b)
{
  return A + b;
}

int add(std::list<double>) { return 0; }

template <class T>
T min(T a, T b)
{
  return a < b ? a : b;
}

template <class Container>
void display(const Container &);

template <class Container>
void display(const Container &items)
{
  for (typename Container::const_iterator i = items.begin(); i != items.end(); ++i)
  {
    std::cout << *i << " ";
  }
}

class person
{
public:
private:
  std::string name;
  int birth_year_;
};

int main()
{
  vector<int> w;
  vector<int> v(21);

  vector<int> v2(v);

  w = v;
  v = v;

  w.swap(v);

  v[0] = 31;
  std::cout << "v[0]" << std::endl;
  std::cout << v[0] << std::endl;

  std::cout << std::endl;
  // vector::iterator i = v.begin();
  // for (vector::const_iterator i = v.begin(); i != v.end(); ++i)
  // {
  //   std::cout << *i << std::endl;
  // }

  // for (int n : v)
  // {
  //   std::cout << n << std::endl;
  // }

  std::cout << "display" << std::endl;
  // display<vector<int>::const_iterator>(v.begin(), v.end());
  // std::cout << std::endl;
  display(v);
  std::cout << std::endl;

  std::list<int> l;
  l.push_back(3);
  l.push_back(21);
  display(l);
  std::cout << std::endl;
  std::cout << std::endl;

  std::cout << "add" << std::endl;
  std::cout << add<1>(2) << std::endl;
  std::cout << add<1>(20) << std::endl;
  std::cout << std::endl;

  std::cout << "min" << std::endl;
  std::cout << min(1, 31) << std::endl;
  std::cout << v.min_value() << std::endl;

  vector<person> students(0, person());

  return 0;
}