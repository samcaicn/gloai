package org.chromium.content.browser;

import J.N;
import WV.InterfaceC1803rX;
import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JavascriptInjectorImpl implements InterfaceC1803rX {
    public final Set a;
    public final HashMap b;
    public long c;

    public JavascriptInjectorImpl(WebContents webContents) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = new HashMap();
        this.c = N.JOOO(0, this, webContents, hashSet);
    }

    public final void a(Object obj, String str, Class cls) {
        if (obj != null && this.c != 0) {
            this.b.put(str, new Pair(obj, cls));
            N.VJOOOO(3, this.c, this, obj, str, cls);
        }
    }

    public final void onDestroy() {
        this.c = 0L;
    }
}
