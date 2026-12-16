package WV;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XP extends com.google.android.gms.common.internal.a {
    public XP(Context context, Looper looper, C0264Ke c0264Ke, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        super(context, looper, 126, c0264Ke, interfaceC0536Ur, interfaceC0562Vr);
    }

    @Override // WV.A2
    public final int b() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface e(IBinder iBinder) {
        int i = AbstractBinderC0591Wu.a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        if (queryLocalInterface instanceof InterfaceC0617Xu) {
            return (InterfaceC0617Xu) queryLocalInterface;
        }
        return new AbstractC0467Sa(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] h() {
        return AbstractC0635Ym.c;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String o() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }
}
