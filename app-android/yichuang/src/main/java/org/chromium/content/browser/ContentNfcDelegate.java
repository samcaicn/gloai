package org.chromium.content.browser;

import WV.C1211iF;
import WV.Q00;
import android.app.Activity;
import android.util.SparseArray;
import org.chromium.content_public.browser.WebContents;
import org.chromium.device.nfc.NfcDelegate;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ContentNfcDelegate implements NfcDelegate {
    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.content.browser.ContentNfcDelegate, java.lang.Object] */
    public static ContentNfcDelegate create() {
        return new Object();
    }

    @Override // org.chromium.device.nfc.NfcDelegate
    public final void a(int i) {
        SparseArray sparseArray = NfcHost.d;
        NfcHost nfcHost = (NfcHost) sparseArray.get(i);
        nfcHost.c = null;
        Q00 c = Q00.c(nfcHost.a);
        if (c != null) {
            c.a.c(nfcHost);
        }
        sparseArray.remove(nfcHost.b);
    }

    @Override // org.chromium.device.nfc.NfcDelegate
    public final void b(int i, C1211iF c1211iF) {
        Activity activity;
        NfcHost nfcHost = (NfcHost) NfcHost.d.get(i);
        nfcHost.c = c1211iF;
        WebContents webContents = nfcHost.a;
        Q00 c = Q00.c(webContents);
        if (c != null) {
            c.a(nfcHost);
        }
        WindowAndroid O = webContents.O();
        if (O != null) {
            activity = (Activity) O.a().get();
        } else {
            activity = null;
        }
        c1211iF.a(activity);
    }
}
