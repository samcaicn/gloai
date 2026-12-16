package WV;

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0362Nz extends AbstractBinderC0597Xa implements InterfaceC0927du {
    public static final /* synthetic */ int b = 0;
    public final C0333Mw a;

    public BinderC0362Nz(C0333Mw c0333Mw) {
        super("com.google.android.gms.location.ILocationCallback");
        this.a = c0333Mw;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [WV.tz, java.lang.Object] */
    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        C0333Mw c0333Mw = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                L();
                return true;
            }
            AbstractBinderC0597Xa.K(parcel);
            C2023uz a = c0333Mw.a();
            a.a.execute(new RunnableC1831rz(a, new Object()));
            return true;
        }
        LocationResult locationResult = (LocationResult) AbstractC0367Oe.a(parcel, LocationResult.CREATOR);
        AbstractBinderC0597Xa.K(parcel);
        C2023uz a2 = c0333Mw.a();
        a2.a.execute(new RunnableC1831rz(a2, new C0310Lz(0, locationResult)));
        return true;
    }

    public final void L() {
        C2023uz a = this.a.a();
        a.a.execute(new RunnableC1831rz(a, new C0310Lz(1, this)));
    }
}
