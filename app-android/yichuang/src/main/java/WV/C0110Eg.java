package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.usagereporting.ConsentInformation;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Eg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0110Eg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        ArrayList arrayList = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        AbstractC2112wM.s(parcel, readInt);
                    } else {
                        z2 = AbstractC2112wM.m(parcel, readInt);
                    }
                } else {
                    z = AbstractC2112wM.m(parcel, readInt);
                }
            } else {
                arrayList = AbstractC2112wM.j(parcel, readInt, ConsentInformation.AccountConsentInformation.CREATOR);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new ConsentInformation(arrayList, z, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ConsentInformation[i];
    }
}
