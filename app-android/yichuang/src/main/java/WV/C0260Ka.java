package WV;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ka, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0260Ka extends AbstractC0078Da {
    public final /* synthetic */ com.google.android.gms.common.internal.a g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0260Ka(com.google.android.gms.common.internal.a aVar, int i, Bundle bundle) {
        super(aVar, i, bundle);
        this.g = aVar;
    }

    @Override // WV.AbstractC0078Da
    public final void a(ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.a aVar = this.g;
        aVar.getClass();
        aVar.i.a(connectionResult);
        System.currentTimeMillis();
    }

    @Override // WV.AbstractC0078Da
    public final boolean b() {
        this.g.i.a(ConnectionResult.e);
        return true;
    }
}
