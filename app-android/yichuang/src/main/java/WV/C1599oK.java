package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.signin.internal.RecordConsentByConsentResultResponse;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1599oK implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        ArrayList<String> arrayList = null;
        String str = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i != 1) {
                if (i != 2) {
                    AbstractC2112wM.s(parcel, readInt);
                } else {
                    str = AbstractC2112wM.g(parcel, readInt);
                }
            } else {
                int r = AbstractC2112wM.r(parcel, readInt);
                int dataPosition = parcel.dataPosition();
                if (r == 0) {
                    arrayList = null;
                } else {
                    ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                    parcel.setDataPosition(dataPosition + r);
                    arrayList = createStringArrayList;
                }
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new RecordConsentByConsentResultResponse(arrayList, str);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new RecordConsentByConsentResultResponse[i];
    }
}
