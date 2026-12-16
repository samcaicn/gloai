package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.internal.LogErrorParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1525nA implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        AbstractC2112wM.s(parcel, readInt);
                    } else {
                        i2 = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    i = AbstractC2112wM.p(parcel, readInt);
                }
            } else {
                str = AbstractC2112wM.g(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LogErrorParcelable(i, i2, str);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LogErrorParcelable[i];
    }
}
