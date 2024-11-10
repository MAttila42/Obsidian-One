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
      input {
        outline: none;
        border: none;
      }

      input[type=text] {
        background-image: url('./assets/ui/input.png');
        background-size: 100% 100%;
        background-position: center;
        background-repeat: no-repeat;
        background-color: transparent;
        border: none;
        padding: 10px 20px;
      }
    
      input[type=button], button {
        background-image: url('./assets/ui/button.png');
        background-size: 100% 100%;
        background-position: center;
        background-repeat: no-repeat;
        background-color: transparent;
        border: none;
        padding: 10px 20px;
        cursor: pointer;
      }

      #difficulty {
        background-image: url('./assets/ui/arrow.png');
        background-size: 100% 100%;
        background-position: center;
        background-repeat: no-repeat;
        transform: rotate(180deg);
      }
      
      input[type=button]:hover, button:hover {
        background-image: url('./assets/ui/button-hover.png');
      }

      input[type=button]:active, button:active {
        background-image: url('./assets/ui/button-active.png');
      }
    `,
  }],
  presets: [
    presetUno(),
    presetWebFonts({
      provider: 'google',
      fonts: {
        sans: 'Sour Gummy',
      },
    }),
  ],
})
