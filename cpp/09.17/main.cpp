#include <iostream>

#include "div.hpp"

int main() {
	// std::cout << divide(12, 3) << "\n"; // Inlinosítás: std::cout << "4\n";
	// std::cout << pi << "\n";

	std::cout << "Please give me your two favorite numbers! ";
	int a, b;
	std::cin >> a >> b;
	std::cout << divide(a, b) << std::endl;
}

int ub(int* p) {
	if (p == nullptr) { // Undefined behavior "nem lehet", ezért ez a kódrészlet le se lesz lefordítva, pedig technikailag át tudunk adni nullpointert
		std::cout << "hello\n";
	}
	return *p;
}
