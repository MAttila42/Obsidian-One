import {
  defineConfig,
  presetUno,
  presetTypography,
  presetWebFonts,
} from 'unocss'

export default defineConfig({
  cli: {
    entry: {
      patterns: [
        './*.php',
        './uno.config.ts',
      ],
      outFile: './style.css',
    },
  },
  preflights: [
    {
      getCSS: ({ theme }) => `
        * {
          margin: 0;
          padding: 0;
        }
        h1 {
          font-size: 1.5em;
        }
        h2 {
          font-size: 3em;
          color: ${theme.colors.foreground.DEFAULT};
        }
        a {
          color: inherit;
          text-decoration: none;
        }
      `,
    },
  ],
  presets: [
    presetUno(),
    presetTypography(),
    presetWebFonts({
      provider: 'google',
      fonts: {
        sans: 'Ubuntu',
      },
    }),
  ],
  shortcuts: {
    'button': 'button-disabled button-hover',
    'button-hover': 'hover:(bg-primary-variant transition-100 cursor-pointer)',
    'button-disabled': 'px-4 py-2 bg-primary color-primary-foreground rounded-full no-underline transition-300 border-none',
  },
  theme: {
    colors: {
      primary: {
        variant: '#C29C11',
        foreground: '#1F1F1F',
        DEFAULT: '#FACA16',
      },
      secondary: {
        variant: '#3D424B',
        DEFAULT: '#4C535E',
      },
      background: {
        variant: '#393939',
        DEFAULT: '#1F1F1F',
      },
      foreground: {
        variant: '#C9C9C9',
        DEFAULT: '#EFEFEF',
      },
    }
  }
})
