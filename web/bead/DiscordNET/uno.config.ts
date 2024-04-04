import {
	defineConfig,
	presetUno,
} from 'unocss'

export default defineConfig({
	cli: {
		entry: {
			patterns: ['*.html'],
			outFile: 'style.css',
		},
	},
	theme: {
		colors: {
			// ...
		}
	},
	presets: [
		presetUno(),
	],
})
