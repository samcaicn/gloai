package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.vision.text.internal.client.BoundingBoxParcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ib, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0209Ib implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i5 = 65535 & readInt;
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 5) {
                            if (i5 != 6) {
                                AbstractC2112wM.s(parcel, readInt);
                            } else {
                                f = AbstractC2112wM.n(parcel, readInt);
                            }
                        } else {
                            i4 = AbstractC2112wM.p(parcel, readInt);
                        }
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
        return new BoundingBoxParcel(i, i2, i3, i4, f);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new BoundingBoxParcel[i];
    }
}
