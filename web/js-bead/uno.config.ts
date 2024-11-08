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
        './uno.config.ts',
      ],
      outFile: './style.css',
    },
  },
  preflights: [{
    getCSS: () => `
    `,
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
  theme: {
    colors: {
    },
  },
})
