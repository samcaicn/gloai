package WV;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0902dU extends com.google.android.gms.common.internal.a {
    public final C0966eU z;

    public C0902dU(Context context, Looper looper, C0264Ke c0264Ke, C0966eU c0966eU, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        super(context, looper, 270, c0264Ke, interfaceC0536Ur, interfaceC0562Vr);
        this.z = c0966eU;
    }

    @Override // WV.A2
    public final int b() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface e(IBinder iBinder) {
        int i = AbstractBinderC1506mt.a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof InterfaceC1570nt) {
            return (InterfaceC1570nt) queryLocalInterface;
        }
        return new AbstractC0467Sa(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] h() {
        return AbstractC0531Um.b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle j() {
        this.z.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String o() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean p() {
        return true;
    }
}
