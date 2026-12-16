package org.chromium.content.browser;

import WV.C1211iF;
import WV.P00;
import android.app.Activity;
import android.util.SparseArray;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NfcHost implements P00 {
    public static final SparseArray d = new SparseArray();
    public final WebContents a;
    public final int b;
    public C1211iF c;

    public NfcHost(WebContents webContents, int i) {
        this.a = webContents;
        this.b = i;
        d.put(i, this);
    }

    public static void create(WebContents webContents, int i) {
        new NfcHost(webContents, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        Activity activity;
        if (windowAndroid != null) {
            activity = (Activity) windowAndroid.a().get();
        } else {
            activity = null;
        }
        this.c.a(activity);
    }
}
