package WV;

import android.util.LruCache;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.c6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0813c6 extends LruCache {
    public int a;

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        if (z) {
            int i = this.a + 1;
            this.a = i;
            AbstractC1663pK.e(i, "Android.WebView.MediaIntegrity.TokenProviderCacheEvictionsCumulativeV2");
        }
    }
}
