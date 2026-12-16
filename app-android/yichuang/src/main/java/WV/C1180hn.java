package WV;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1180hn extends com.google.android.gms.common.internal.a {
    public final String A;
    public final boolean B;
    public final String z;

    public C1180hn(String str, String str2, int i, Context context, Looper looper, C0264Ke c0264Ke, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        super(context, looper, i, c0264Ke, interfaceC0536Ur, interfaceC0562Vr);
        boolean z;
        if (i == 404) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        this.z = str;
        this.A = str2;
    }

    @Override // WV.A2
    public final int b() {
        if (this.B) {
            return 17895000;
        }
        return 16890000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface e(IBinder iBinder) {
        return new C1244in(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", this.A);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return this.z;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String o() {
        return this.A;
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean p() {
        return this.B;
    }
}
