#ifndef DIV_HPP
#define DIV_HPP

namespace math
{
	int divide(int, int);

	extern const double pi;

	inline int divide(int a, int b)
	{
		return a / b;
	}

	inline void f()
	{
		divide(1, 2); // nem kell a math:: prefix
	}
}

#endif
