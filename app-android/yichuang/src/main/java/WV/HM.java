package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.usagereporting.SafetyOptions;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HM implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.usagereporting.SafetyOptions] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        AbstractC2112wM.s(parcel, readInt);
                    } else {
                        i = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    z2 = AbstractC2112wM.m(parcel, readInt);
                }
            } else {
                z = AbstractC2112wM.m(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = z;
        abstractSafeParcelable.b = z2;
        abstractSafeParcelable.c = i;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SafetyOptions[i];
    }
}
