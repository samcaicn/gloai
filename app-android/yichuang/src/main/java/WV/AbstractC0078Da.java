package WV;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Da, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0078Da {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ com.google.android.gms.common.internal.a c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ com.google.android.gms.common.internal.a f;

    public AbstractC0078Da(com.google.android.gms.common.internal.a aVar, int i, Bundle bundle) {
        this.f = aVar;
        Boolean bool = Boolean.TRUE;
        this.c = aVar;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract void a(ConnectionResult connectionResult);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.a = null;
        }
        synchronized (this.c.k) {
            this.c.k.remove(this);
        }
    }
}
