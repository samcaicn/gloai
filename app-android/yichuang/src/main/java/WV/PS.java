package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.safebrowsing.SupportedThreatTypesResponse;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PS implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int[] iArr = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            if ((65535 & readInt) != 1) {
                AbstractC2112wM.s(parcel, readInt);
            } else {
                iArr = AbstractC2112wM.d(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new SupportedThreatTypesResponse(iArr);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SupportedThreatTypesResponse[i];
    }
}
