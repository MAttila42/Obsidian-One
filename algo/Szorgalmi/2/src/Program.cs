List<int> l = new() { 4, 3, 5, 9, 2, 7, 1 };

int n = l.Count;
int x = l[0];
int s = 0;

for (int i = 1; i < n; i++)
	if (l[i] < x)
	{
		l[s] = l[i];
		for (int j = i; j >= s + 2; j--)
			l[j] = l[j - 1];
		s++;
	}
l[s] = x;

Console.WriteLine($"<{string.Join(", ", l)}>");
