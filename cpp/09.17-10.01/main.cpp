#include <iostream>
#include <vector>
#include <list>
#include <algorithm>
#include <iterator>

#include "div.hpp"
#include "div.hpp"

void display2(
		const std::list<int>::const_iterator &begin,
		const std::list<int>::const_iterator &end)
{
	for (std::list<int>::const_iterator i = begin; i != end; ++i)
	{
		std::cout << *i << std::endl;
	}
}

bool is_odd(int number)
{
	return number % 2 == 1;
}

int main()
{
	std::vector<int> numbers;
	std::copy(
			std::istream_iterator<int>(std::cin),
			std::istream_iterator<int>(),
			std::back_inserter(numbers));

	std::list<int> other_numbers(numbers.begin(), numbers.end());

	std::cout << std::endl;
	display2(other_numbers.begin(), other_numbers.end());

	return EXIT_SUCCESS;
}

// Archive
void testCopy()
{
	std::vector<int> numbers;
	for (int number; std::cin >> number;)
	{
		numbers.push_back(number);
	}

	std::list<int> other_numbers(numbers.size());
	std::copy(
			numbers.begin(),
			numbers.end(),
			other_numbers.begin());

	std::list<int> other_numbers2(numbers.begin(), numbers.end());

	std::cout << std::endl;
	display2(other_numbers.begin(), other_numbers.end());
	std::cout << std::endl;
	display2(other_numbers2.begin(), other_numbers2.end());
}

void testRemove()
{
	std::list<int> numbers;
	for (int number; std::cin >> number;)
	{
		numbers.push_back(number);
	}

	numbers.erase(
			std::remove_if(numbers.begin(), numbers.end(), is_odd),
			numbers.end());

	std::cout << std::endl;
	display2(numbers.begin(), numbers.end());
}

void testFind()
{
	std::list<int> numbers;
	for (int number; std::cin >> number;)
	{
		numbers.push_back(number);
	}

	std::cout << std::endl;
	display2(
			std::find(numbers.begin(), numbers.end(), 5),
			numbers.end());
	std::cout << std::endl;
	display2(
			std::find_if(numbers.begin(), numbers.end(), is_odd),
			numbers.end());
	std::cout << std::endl;
	display2(
			std::find_if(
					numbers.begin(),
					numbers.end(),
					[](int number)
					{ return number % 2 == 1; }), // C++ 11
			numbers.end());
}

std::list<int>::const_iterator myFind(
		const std::list<int>::const_iterator &begin,
		const std::list<int>::const_iterator &end,
		int item)
{
	std::list<int>::const_iterator i = begin;
	while (i != end && *i != item)
	{
		++i;
	}
	return i;
}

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

void testDisplay()
{
	std::vector<int> numbers;
	std::list<int> numbers2;
	display(numbers);

	if (!std::cin.eof())
	{
		std::cerr << "Invalid number\n";
		return;
	}

	const std::vector<int> other_numbers = {1, 2, 3, 4, 5}; // C++ 11
	display(other_numbers);

	std::cout << "\nList" << std::endl;
	display2(numbers2.begin(), numbers2.end());
}

void do_stuff(std::vector<int> &numbers) {}
void do_other_stuff(const std::vector<int> &numbers)
{
	do_stuff(const_cast<std::vector<int> &>(numbers));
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
