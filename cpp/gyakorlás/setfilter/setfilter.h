#ifndef SETFLITER_HPP
#define SETFLITER_HPP

template <typename T>
class set_filtering
{
public:
  set_filtering(std::set<T> &orig)
      : orig(orig)
  {
  }

  void filter(const T &item)
  {
    replace(this->orig, this->deleted, item);
  }

  void unfilter(const T &item)
  {
    replace(this->deleted, this->orig, item);
  }

  void inverse()
  {
    this->orig.swap(this->deleted);
  }

  ~set_filtering()
  {
    this->orig.insert(this->deleted.begin(), this->deleted.end());
  }

private:
  void replace(std::set<T> &from, std::set<T> &to, const T &item)
  {
    typename std::set<T>::iterator it = from.find(item);
    if (it != from.end())
    {
      to.insert(*it);
      from.erase(it);
    }
  }

  std::set<T> &orig;
  std::set<T> deleted;
};

#endif