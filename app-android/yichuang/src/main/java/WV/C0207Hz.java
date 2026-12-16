package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationAvailability;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0207Hz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 1000;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 4) {
                if (i2 != 6) {
                    AbstractC2112wM.s(parcel, readInt);
                } else {
                    AbstractC2112wM.m(parcel, readInt);
                }
            } else {
                i = AbstractC2112wM.p(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LocationAvailability(i);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LocationAvailability[i];
    }
}
