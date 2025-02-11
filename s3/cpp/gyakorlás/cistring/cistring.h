#ifndef CISTRING_H
#define CISTRING_H

#include <string>
#include <cctype>

template <class Char>
class case_insensitive_basic_string
{
public:
  typedef typename std::basic_string<Char>::size_type size_type;

  static const size_type npos = std::basic_string<Char>::npos;

  void push_back(Char c)
  {
    this->value.push_back(c);
  }

  size_type find(Char c) const
  {
    return lower(this->value).find(std::tolower(c));
  }

  size_type find(const std::basic_string<Char> &s) const
  {
    return lower(this->value).find(lower(s));
  }

  size_type rfind(const std::basic_string<Char> &s) const
  {
    return lower(this->value).rfind(lower(s));
  }

  size_type size() const
  {
    return this->value.size();
  }

  Char &operator[](size_type n)
  {
    return this->value[n];
  }

  Char operator[](size_type n) const
  {
    return this->value[n];
  }

  bool operator==(const std::basic_string<Char> &rhs) const
  {
    return lower(this->value) == lower(rhs);
  }

  bool operator==(const case_insensitive_basic_string<Char> &rhs) const
  {
    // return lower(this->value) == lower(rhs.value);
    return this->value == rhs.value;
  }

private:
  std::basic_string<Char> value;

  static std::basic_string<Char> lower(std::basic_string<Char> s)
  {
    for (
        typename std::basic_string<Char>::iterator i = s.begin();
        i != s.end();
        ++i)
    {
      *i = std::tolower(*i);
    }
    return s;
  }
};

template <class Char>
bool operator==(const std::basic_string<Char> &lhs,
                const case_insensitive_basic_string<Char> &rhs)
{
  return rhs == lhs;
}

typedef case_insensitive_basic_string<char> case_insensitive_string;

#endif
