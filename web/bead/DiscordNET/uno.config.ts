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
	preflights: [{
		getCSS: ({ theme }) => `
			a {
				color: #003e7b;
			}
			a:visited {
				color: #506885;
			}
			table, th, td {
				border: 2px solid black;
				text-align: center;
			}
			table {
				border-collapse: collapse;
			}
			td, th {
				padding: 0.25rem;
			}
			th {
				background-color: black;
				color: white;
			}
			h2, p {
				margin: 0;
				padding: 0;
			}
			h2 {
				margin-top: 1rem;
			}
			p {
				margin-top: 0.5rem;
			}
			aside a,
			nav a,
			nav a:visited {
				color: white;
			}
			aside a:visited {
				color: ${theme.colors.gray};
			}
			img {
				width: 100%;
			}
			.contrast,
			.contrast header nav div a,
			.contrast header nav div button {
				font-size: 2rem !important;
			}
			.contrast main div table tr td.bg-gray {
				background-color: white !important;
			}
		`
	}],
	presets: [
		presetUno(),
		presetWebFonts({
			provider: 'google',
			fonts: {
				sans: 'Ubuntu',
			},
		}),
	],
	rules: [[
		'discord-net-logo', {
			'background-image': 'url("./public/discordnetlogo.webp")',
			'background-size': 'contain',
			'background-repeat': 'no-repeat',
			'background-position': 'center',
		}
	]],
	shortcuts: {
		title: 'text-center w-full',
		jumpToContent: 'sr-only focus:not-sr-only',
	},
	theme: {
		colors: {
			gray: '#888',
		},
	},
})
