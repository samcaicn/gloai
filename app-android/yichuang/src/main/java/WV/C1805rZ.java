package WV;

import android.graphics.Bitmap;
import android.webkit.WebHistoryItem;
import org.chromium.content_public.browser.NavigationEntry;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1805rZ extends WebHistoryItem {
    public final GURL a;
    public final GURL b;
    public final String c;
    public final Bitmap d;

    public C1805rZ(NavigationEntry navigationEntry) {
        this.a = navigationEntry.a;
        this.b = navigationEntry.b;
        this.c = navigationEntry.c;
        this.d = navigationEntry.d;
    }

    @Override // android.webkit.WebHistoryItem
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final synchronized C1805rZ clone() {
        return new C1805rZ(this.a, this.b, this.c, this.d);
    }

    @Override // android.webkit.WebHistoryItem
    public final Bitmap getFavicon() {
        return this.d;
    }

    public final int getId() {
        return -1;
    }

    @Override // android.webkit.WebHistoryItem
    public final String getOriginalUrl() {
        return this.b.b();
    }

    @Override // android.webkit.WebHistoryItem
    public final String getTitle() {
        return this.c;
    }

    @Override // android.webkit.WebHistoryItem
    public final String getUrl() {
        return this.a.b();
    }

    public C1805rZ(GURL gurl, GURL gurl2, String str, Bitmap bitmap) {
        this.a = gurl;
        this.b = gurl2;
        this.c = str;
        this.d = bitmap;
    }
}
