package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.safetynet.HarmfulAppsData;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Js, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0252Js implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        int i = 0;
        byte[] bArr = null;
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
                    bArr = AbstractC2112wM.b(parcel, readInt);
                }
            } else {
                str = AbstractC2112wM.g(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new HarmfulAppsData(str, bArr, i);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new HarmfulAppsData[i];
    }
}
