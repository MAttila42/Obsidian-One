import { defineConfig } from 'astro/config';
import tailwind from '@astrojs/tailwind';
import react from '@astrojs/react';
import sitemap from '@astrojs/sitemap';

// https://astro.build/config
export default defineConfig({
  integrations: [tailwind(), react(), sitemap()],
  output: 'static',
  site: 'https://borokahaus.example.com',
  base: '/',
  build: {
    assets: '_astro',
    format: 'directory'
  },
  vite: {
    css: {
      preprocessorOptions: {
        scss: {
          additionalData: `@import "./src/styles/variables.scss";`
        }
      }
    },
    optimizeDeps: {
      include: ['@astrojs/react/client.js']
    }
  },
  server: {
    port: 3000,
    host: true
  },
  experimental: {
    assets: true
  }
});