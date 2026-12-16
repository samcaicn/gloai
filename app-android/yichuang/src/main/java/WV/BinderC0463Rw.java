package WV;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.safebrowsing.SafeBrowsingResponse;
import com.google.android.gms.safebrowsing.SupportedThreatTypesResponse;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0463Rw extends AbstractBinderC0597Xa {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2183xT b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0463Rw(int i, C2183xT c2183xT) {
        super("com.google.android.gms.safebrowsing.internal.ISafeBrowsingCallbacks");
        this.a = i;
        switch (i) {
            case 1:
                this.b = c2183xT;
                super("com.google.android.gms.safebrowsing.internal.ISupportedThreatTypesCallbacks");
                return;
            default:
                this.b = c2183xT;
                return;
        }
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        switch (this.a) {
            case 0:
                C2183xT c2183xT = this.b;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    int readInt = parcel.readInt();
                    AbstractBinderC0597Xa.K(parcel);
                    c2183xT.a(M2.a(new Status(readInt, null, null, null)));
                    return true;
                }
                SafeBrowsingResponse safeBrowsingResponse = (SafeBrowsingResponse) AbstractC0367Oe.a(parcel, SafeBrowsingResponse.CREATOR);
                AbstractBinderC0597Xa.K(parcel);
                c2183xT.b(safeBrowsingResponse);
                return true;
            default:
                C2183xT c2183xT2 = this.b;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    SupportedThreatTypesResponse supportedThreatTypesResponse = (SupportedThreatTypesResponse) AbstractC0367Oe.a(parcel, SupportedThreatTypesResponse.CREATOR);
                    AbstractBinderC0597Xa.K(parcel);
                    c2183xT2.b(supportedThreatTypesResponse);
                    return true;
                }
                int readInt2 = parcel.readInt();
                AbstractBinderC0597Xa.K(parcel);
                c2183xT2.a(M2.a(new Status(readInt2, null, null, null)));
                return true;
        }
    }
}
