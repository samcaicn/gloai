package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.usagereporting.ConsentInformation;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.n0, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1514n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        byte[] bArr = null;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        AbstractC2112wM.s(parcel, readInt);
                    } else {
                        arrayList = AbstractC2112wM.e(parcel, readInt);
                    }
                } else {
                    bArr = AbstractC2112wM.b(parcel, readInt);
                }
            } else {
                str = AbstractC2112wM.g(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new ConsentInformation.AccountConsentInformation(str, bArr, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ConsentInformation.AccountConsentInformation[i];
    }
}
