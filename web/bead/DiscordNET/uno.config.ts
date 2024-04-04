import {
	defineConfig,
	presetUno,
} from 'unocss'

export default defineConfig({
	cli: {
		entry: {
			patterns: ['*.html'],
			outFile: 'styles.css',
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
