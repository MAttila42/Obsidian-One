#ifndef DIV_HPP
#define DIV_HPP

namespace math
{
	namespace math
	{
		int divide(int, int);

		inline int divide(int a, int b)
		{
			return a / b;
		}
	}

	extern const double pi;

	inline void f()
	{
		math::divide(1, 2); // nem kell a math:: prefix
	}
}

#endif
