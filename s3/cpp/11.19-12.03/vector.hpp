#ifndef VECTOR_HPP
#define VECTOR_HPP

#include <algorithm>
#include <iterator>

template <class Item>
class iterator
{
public:
  typedef std::input_iterator_tag iterator_category;
  typedef Item value_type;
  typedef std::ptrdiff_t difference_type;
  typedef value_type *pointer;
  typedef value_type &reference;

  explicit iterator(value_type *at) : at_(at) {}

  reference operator*()
  {
    return *at_;
  }

  iterator &operator++()
  {
    ++at_;
    return *this;
  }

  bool operator==(const iterator<Item> &rhs) const
  {
    return at_ == rhs.at_;
  }

  bool operator!=(const iterator<Item> &rhs) const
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

template <class Item>
class const_iterator
{
public:
  typedef std::input_iterator_tag iterator_category;
  typedef const Item value_type;
  typedef std::ptrdiff_t difference_type;
  typedef value_type *pointer;
  typedef value_type &reference;

  explicit const_iterator(value_type *at) : at_(at) {}

  /* implicit */ const_iterator(iterator<Item> i) : at_(i.at())
  {
  }

  reference operator*()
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

template <class Item>
class vector
{
public:
  typedef ::iterator<Item> iterator;
  typedef ::const_iterator<Item> const_iterator;

  explicit vector(int len = 0, Item val = 0)
      : size_(len), items_(len == 0 ? 0 : new Item[len])
  {
    for (int i = 0; i < size_; ++i)
    {
      items_[i] = val;
    }
  }

  vector(const vector &v)
      : size_(v.size_), items_(size_ == 0 ? 0 : new int[size_])
  {
    std::copy(v.items_, v.items_ + size_, items_);
  }

  vector &operator=(vector rhs)
  {
    swap(rhs);

    return *this;
  }

  ~vector()
  {
    delete[] items_;
  }

  void swap(vector &v)
  {
    std::swap(size_, v.size_);
    std::swap(items_, v.items_);
  }

  const int &operator[](int n) const
  {
    return items_[n];
  }

  int &operator[](int n)
  {
    return items_[n];
  }

  iterator begin()
  {
    return iterator(items_);
  }

  const_iterator begin() const
  {
    return const_iterator(items_);
  }

  iterator end()
  {
    return iterator(items_ ? items_ + size_ : 0);
  }

  const_iterator end() const
  {
    return const_iterator(items_ ? items_ + size_ : 0);
  }

  Item min_value() const
  {
    Item result = items_[0];
    for (const Item &i : *this)
    {
      if (i < result)
      {
        result = i;
      }
    }
    return result;
  }

private:
  int size_;
  Item *items_;
};

template <>
class vector<bool>
{
};

template <class Pointee>
class vector<Pointee *>
{
};

#endif
