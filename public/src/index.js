import { getAssetFromKV } from '@cloudflare/kv-asset-handler';

// This special import is understood by Wrangler. It will be replaced
// with the manifest JSON during the build process.
import manifestJSON from '__STATIC_CONTENT_MANIFEST';
const assetManifest = JSON.parse(manifestJSON);

export default {
  async fetch(request, env, ctx) {
    try {
      return await getAssetFromKV(
        {
          request,
          waitUntil: ctx.waitUntil.bind(ctx),
        },
        {
          // Pass the manifest we imported and parsed
          ASSET_MANIFEST: assetManifest,
          // Pass the KV namespace binding
          ASSET_NAMESPACE: env.__STATIC_CONTENT,
        },
      );
    } catch (e) {
      // Handle cases where the file doesn't exist
      const pathname = new URL(request.url).pathname;
      return new Response(`File not found: ${pathname}`, { status: 404 });
    }
  },
};