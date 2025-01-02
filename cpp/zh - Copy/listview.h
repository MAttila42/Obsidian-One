#ifndef LISTVIEW_H
#define LISTVIEW_H

#include <list>

template <class T, class Cont>
class array_view
{
public:
  /* implicit */ array_view(std::list<T> &list)
  {
    for (typename std::list<T>::iterator it = list.begin();
         it != list.end();
         ++it)
    {
      this->container.push_back(it);
    }
  }

  const T &at(int i) const
  {
    return *this->container.at(i);
  }

  T &at(int i)
  {
    return *this->container.at(i);
  }

  const T &operator[](int i) const
  {
    return *this->container[i];
  }

  T &operator[](int i)
  {
    return *this->container[i];
  }

protected:
  Cont container;
};

template <class T, class Cont>
class vector_view : public array_view<T, Cont>
{
public:
  /* implicit */ vector_view(std::list<T> &list)
      : array_view<T, Cont>(list), orig(list)
  {
  }

  void push_back(T item)
  {
    this->orig.push_back(item);
    this->container.push_back(--this->orig.end());
  }

private:
  std::list<T> &orig;
};

#endif
