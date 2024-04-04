import {
	defineConfig,
	presetUno,
	presetWebFonts,
} from 'unocss'

export default defineConfig({
	cli: {
		entry: {
			patterns: ['./*.html'],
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
				backgroundImage: 'url("/public/discordnetlogo.webp")'
			}
		]
	],
	shortcuts: {
		title: 'text-center'
	},
})
