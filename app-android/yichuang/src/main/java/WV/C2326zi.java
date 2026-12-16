package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.internal.DataCollectionIdentifierParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2326zi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i4 = 65535 & readInt;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        AbstractC2112wM.s(parcel, readInt);
                    } else {
                        i3 = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    i2 = AbstractC2112wM.p(parcel, readInt);
                }
            } else {
                i = AbstractC2112wM.p(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new DataCollectionIdentifierParcelable(i, i2, i3);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new DataCollectionIdentifierParcelable[i];
    }
}
