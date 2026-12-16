package WV;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HandlerC0432Qr extends HandlerC0710aW {
    public final Context a;
    public final /* synthetic */ C0458Rr b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HandlerC0432Qr(WV.C0458Rr r1, android.content.Context r2) {
        /*
            r0 = this;
            r0.b = r1
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r1 != 0) goto Ld
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            goto L11
        Ld:
            android.os.Looper r1 = android.os.Looper.myLooper()
        L11:
            r0.<init>(r1)
            android.content.Context r1 = r2.getApplicationContext()
            r0.a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.HandlerC0432Qr.<init>(WV.Rr, android.content.Context):void");
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        PendingIntent activity;
        int i = message.what;
        boolean z = true;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = C0510Tr.a;
        C0458Rr c0458Rr = this.b;
        Context context = this.a;
        int b = c0458Rr.b(context, i2);
        int i3 = AbstractC1569ns.c;
        if (b != 1 && b != 2 && b != 3 && b != 9) {
            z = false;
        }
        if (z) {
            Intent a = c0458Rr.a(b, context, "n");
            if (a == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(context, 0, a, 201326592);
            }
            c0458Rr.g(context, b, activity);
        }
    }
}
