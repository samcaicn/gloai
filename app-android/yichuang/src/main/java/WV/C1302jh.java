package WV;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.vision.face.internal.client.ContourParcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1302jh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        PointF[] pointFArr = null;
        int i = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 2) {
                if (i2 != 3) {
                    AbstractC2112wM.s(parcel, readInt);
                } else {
                    i = AbstractC2112wM.p(parcel, readInt);
                }
            } else {
                pointFArr = (PointF[]) AbstractC2112wM.i(parcel, readInt, PointF.CREATOR);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new ContourParcel(pointFArr, i);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ContourParcel[i];
    }
}
