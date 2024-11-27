#ifndef VECTOR_HPP
#define VECTOR_HPP

#include <algorithm>
#include <iterator>

class vector
{
public:
  class iterator
  {
  public:
    typedef std::input_iterator_tag iterator_category;
    typedef int value_type;
    typedef std::ptrdiff_t difference_type;
    typedef value_type *pointer;
    typedef value_type &reference;

    explicit iterator(value_type *at) : at_(at) {}

    reference operator*() const
    {
      return *at_;
    }

    iterator &operator++()
    {
      ++at_;
      return *this;
    }

    bool operator==(const iterator &rhs) const
    {
      return at_ == rhs.at_;
    }

    bool operator!=(const iterator &rhs) const
    {
      return !(*this == rhs);
    }

    value_type *at() const
    {
      return at_;
    }

  private:
    value_type *at_;
  };

  class const_iterator
  {
  public:
    typedef std::input_iterator_tag iterator_category;
    typedef const int value_type;
    typedef std::ptrdiff_t difference_type;
    typedef value_type *pointer;
    typedef value_type &reference;

    explicit const_iterator(value_type *at) : at_(at) {}

    /* implicit */ const_iterator(iterator it) : at_(it.at_()) {}

    reference operator*() const
    {
      return *at_;
    }

    const_iterator &operator++()
    {
      ++at_;
      return *this;
    }

    bool operator==(const const_iterator &rhs) const
    {
      return at_ == rhs.at_;
    }

    bool operator!=(const const_iterator &rhs) const
    {
      return !(*this == rhs);
    }

  private:
    value_type *at_;
  };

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

  vector &operator=(vector rhs)
  {
    // if (this != &rhs)
    // {
    //   delete[] this->items;
    //   this->size = rhs.size;
    //   this->items = size == 0 ? 0 : new int[size];
    //   std::copy(rhs.items, rhs.items + rhs.size, this->items);
    // }

    swap(rhs);
    return *this;
  }

  const int &operator[](int n) const
  {
    return this->items[n];
  }

  int &operator[](int n)
  {
    return this->items[n];
  }

  void swap(vector &v)
  {
    // int tmp_size = this->size;
    // this->size = v.size;
    // v.size = tmp_size;
    // ...

    std::swap(this->size, v.size);
    std::swap(this->items, v.items);
  }

  iterator begin()
  {
    return iterator(this->items);
  }

  iterator begin() const
  {
    return const_iterator(this->items);
  }

  iterator end()
  {
    return iterator(this->items == 0 this->items + this->size);
  }

  iterator end() const
  {
    return const_iterator(this->items + this->size);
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