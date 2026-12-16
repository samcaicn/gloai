package WV;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZP extends AbstractBinderC0597Xa {
    public final /* synthetic */ C2183xT a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZP(C2183xT c2183xT) {
        super("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
        this.a = c2183xT;
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Status status = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
            AbstractBinderC0597Xa.K(parcel);
            IT.a(status, null, this.a);
            return true;
        }
        return false;
    }
}
