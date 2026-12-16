package org.chromium.android_webview.permission;

import J.N;
import WV.C1747qe;
import WV.F8;
import android.net.Uri;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwPermissionRequest {
    public final Uri a;
    public final long b;
    public boolean c;
    public long d;
    public C1747qe e;

    public AwPermissionRequest(long j, Uri uri, long j2) {
        this.d = j;
        this.a = uri;
        this.b = j2;
        this.e = new C1747qe(this, new F8(this.d));
    }

    public static AwPermissionRequest create(long j, String str, long j2) {
        if (j == 0) {
            return null;
        }
        return new AwPermissionRequest(j, Uri.parse(str), j2);
    }

    public final void a() {
        if (ThreadUtils.f()) {
            if (!this.c) {
                long j = this.d;
                if (j != 0) {
                    N.VJOZ(5, j, this, false);
                    destroyNative();
                }
                this.c = true;
                return;
            }
            throw new IllegalStateException("Either grant() or deny() has been already called.");
        }
        throw new IllegalStateException("Either grant() or deny() should be called on UI thread");
    }

    public final void destroyNative() {
        this.e.a(2);
        this.e = null;
        this.d = 0L;
    }
}
