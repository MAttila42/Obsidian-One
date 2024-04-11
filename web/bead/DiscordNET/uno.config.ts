import {
	defineConfig,
	presetUno,
	presetWebFonts,
} from 'unocss'

export default defineConfig({
	cli: {
		entry: {
			patterns: [
				'./*.html',
				'./uno.config.ts'
			],
			outFile: './style.css',
		},
	},
	presets: [
		presetUno(),
		presetWebFonts({
			provider: 'google',
			fonts: {
				sans: 'Ubuntu',
			},
		}),
	],
	rules: [
		[
			'discord-net-logo', {
				'background-image': 'url("/public/discordnetlogo.webp")',
				'background-size': 'contain',
				'background-repeat': 'no-repeat',
				'background-position': 'center',
			}
		]
	],
	shortcuts: {
		title: 'text-center w-full'
	},
	theme: {
		colors: {
			darkGray: '#333',
		},
	},
})
