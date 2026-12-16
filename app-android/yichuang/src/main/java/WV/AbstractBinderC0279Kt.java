package WV;

import android.os.Parcel;
import com.google.android.gms.location.internal.FusedLocationProviderResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kt, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractBinderC0279Kt extends AbstractBinderC0597Xa implements InterfaceC0304Lt {
    public static final /* synthetic */ int a = 0;

    public AbstractBinderC0279Kt() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            m();
            return true;
        }
        FusedLocationProviderResult fusedLocationProviderResult = (FusedLocationProviderResult) AbstractC0367Oe.a(parcel, FusedLocationProviderResult.CREATOR);
        AbstractBinderC0597Xa.K(parcel);
        C(fusedLocationProviderResult);
        return true;
    }
}
