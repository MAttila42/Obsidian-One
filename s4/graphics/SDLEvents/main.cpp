#include <SDL2/SDL.h>
#include <SDL2/SDL_opengl.h>

#include <iostream>
#include <sstream>
#include <array>
#include <vector>
#include <utility>

void drawPolygon(SDL_Renderer* ren, int cx, int cy, int r, int n)
{
	int lastX = cx + r;
	int lastY = cy;
	for (int i = 1; i <= n; ++i) {
		int newX = cx + cos(2.0 * M_PI / n * i) * r;
		int newY = cy + sin(2.0 * M_PI / n * i) * r;

		SDL_RenderDrawLine(ren,
			lastX, lastY,
			newX, newY);

		lastX = newX;
		lastY = newY;
	}
}

int main(int argc, char* args[])
{
	SDL_LogSetPriority(SDL_LOG_CATEGORY_ERROR, SDL_LOG_PRIORITY_ERROR);
	if (SDL_Init(SDL_INIT_VIDEO) == -1) {
		SDL_LogError(SDL_LOG_CATEGORY_ERROR, "[SDL initialization] Error during the SDL initialization: %s", SDL_GetError());
		return 1;
	}

	std::atexit(SDL_Quit);

	const int WindowW = 800, WindowH = 600;
	SDL_Window* win = nullptr;
	win = SDL_CreateWindow("SDL EVENTS!",
		100,
		100,
		WindowW,
		WindowH,
		SDL_WINDOW_SHOWN);

	if (win == nullptr) {
		SDL_LogError(SDL_LOG_CATEGORY_ERROR, "[Window creation] Error during the SDL initialization: %s", SDL_GetError());
		return 1;
	}

	SDL_Renderer* ren = nullptr;
	ren = SDL_CreateRenderer(win,
		-1,
		SDL_RENDERER_ACCELERATED | SDL_RENDERER_PRESENTVSYNC);
	if (ren == nullptr) {
		SDL_LogError(SDL_LOG_CATEGORY_ERROR, "[Renderer creation] Error during the creation of an SDL renderer: %s", SDL_GetError());
		SDL_DestroyWindow(win);
		return 1;
	}

	bool quit = false;
	SDL_Event ev;

	Sint32 mouseX = 0, mouseY = 0;
	bool isRed = true;

	std::vector<std::pair<int, int>> coords;

	while (!quit) {
		while (SDL_PollEvent(&ev)) {
			switch (ev.type) {
			case SDL_QUIT:
				quit = true;
				break;
			case SDL_KEYDOWN:
				if (ev.key.keysym.sym == SDLK_ESCAPE) quit = true;
				break;
			case SDL_MOUSEMOTION:
				mouseX = ev.motion.x;
				mouseY = ev.motion.y;
				break;
			case SDL_MOUSEBUTTONUP:
				if (ev.button.button == SDL_BUTTON_LEFT) {
					std::pair<int, int> coord(mouseX, mouseY);
					coords.push_back(coord);
					isRed = true;
				}
				else if (ev.button.button == SDL_BUTTON_RIGHT)
					isRed = false;
				break;
			}
		}

		SDL_SetRenderDrawColor(ren, 255, 255, 255, 255);
		SDL_RenderClear(ren);

		SDL_SetRenderDrawColor(ren,
			0,
			255,
			0,
			255);

		SDL_RenderDrawLine(ren,
			0, 0,
			mouseX, mouseY);

		int size = (sinf(SDL_GetTicks() / 100.f) + 2) * 20;
		SDL_Rect cursor_rect;
		cursor_rect.x = mouseX - size / 2.f;
		cursor_rect.y = mouseY - size / 2.f;
		cursor_rect.w = size;
		cursor_rect.h = size;
		SDL_SetRenderDrawColor(ren, isRed ? 255 : 0, 0, !isRed ? 255 : 0, 255);
		SDL_RenderFillRect(ren, &cursor_rect);

		int n = 3;
		for each (auto coord in coords) {
			drawPolygon(ren, coord.first, coord.second, 80, n++);
		}
		
		SDL_RenderPresent(ren);
	}

	SDL_DestroyRenderer(ren);
	SDL_DestroyWindow(win);

	return 0;
}
