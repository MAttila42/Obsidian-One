#include <iostream>
#include <vector>

#include "div.hpp"
#include "div.hpp"

void display(const std::vector<int> &numbers)
{
	// for (
	// 	std::vector<int>::const_iterator i = numbers.begin();
	// 	i != numbers.end();
	// 	++i)
	// {
	// 	std::cout << divide(*i, 2) << std::endl;
	// }

	// C++ 11
	for (int number : numbers)
	{
		std::cout << divide(number, 2) << std::endl;
	}
}

void do_stuff(std::vector<int> &numbers) {}
void do_other_stuff(const std::vector<int> &numbers)
{
	do_stuff(const_cast<std::vector<int> &>(numbers));
}

int main()
{
	std::vector<int> numbers;
	for (int number; std::cin >> number;)
	{
		numbers.push_back(number);
	}

	display(numbers);

	if (!std::cin.eof())
	{
		std::cerr << "Invalid number\n";
		return EXIT_FAILURE;
	}

	const std::vector<int> other_numbers = {1, 2, 3, 4, 5}; // C++ 11
	display(other_numbers);

	return EXIT_SUCCESS;
}

void testDivide()
{
	std::cout << divide(12, 3) << "\n"; // Inlinosítás után: std::cout << "4\n";
	// std::cout << pi << "\n";

	std::cout << "Please give me your two favorite numbers! ";
	int a, b;
	std::cin >> a >> b;
	std::cout << divide(a, b) << std::endl;
}

int ub(int *p)
{
	if (p == nullptr)
	{
		// Undefined behavior "nem lehet", ezért ez a kódrészlet le se lesz lefordítva, pedig technikailag át tudunk adni nullpointert
		std::cout << "hello\n";
	}
	return *p;
}
