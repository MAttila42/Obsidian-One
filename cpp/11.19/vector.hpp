#ifndef VECTOR_HPP
#define VECTOR_HPP

#include <algorithm>

class vector
{
public:
  explicit vector(int length = 0, int value = 0)
      : size(length), items(length == 0 ? 0 : new int[length])
  {
    for (int i = 0; i < length; i++)
      this->items[i] = value;
  }

  vector(const vector &v)
      : size(v.size), items(size == 0 ? 0 : new int[size])
  {
    std::copy(v.items, v.items + v.size, this->items);
  }

  vector &operator=(const vector &rhs)
  {
    if (this != &rhs)
    {
      delete[] this->items;
      this->size = rhs.size;
      this->items = size == 0 ? 0 : new int[size];
      std::copy(rhs.items, rhs.items + rhs.size, this->items);
    }
    return *this;
  }

  ~vector()
  {
    delete[] this->items;
  }

private:
  int size;
  int *items;
};

#endif