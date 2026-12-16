package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.safetynet.HarmfulAppsData;
import com.google.android.gms.safetynet.HarmfulAppsInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ks, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0278Ks implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        long j = 0;
        HarmfulAppsData[] harmfulAppsDataArr = null;
        int i = 0;
        boolean z = false;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            AbstractC2112wM.s(parcel, readInt);
                        } else {
                            z = AbstractC2112wM.m(parcel, readInt);
                        }
                    } else {
                        i = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    harmfulAppsDataArr = (HarmfulAppsData[]) AbstractC2112wM.i(parcel, readInt, HarmfulAppsData.CREATOR);
                }
            } else {
                j = AbstractC2112wM.q(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new HarmfulAppsInfo(j, harmfulAppsDataArr, i, z);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new HarmfulAppsInfo[i];
    }
}
