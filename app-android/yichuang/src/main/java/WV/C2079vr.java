package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2079vr implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.android.gms.vision.barcode.Barcode$GeoPoint, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        double d = 0.0d;
        double d2 = 0.0d;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i != 2) {
                if (i != 3) {
                    AbstractC2112wM.s(parcel, readInt);
                } else {
                    AbstractC2112wM.l(parcel, readInt, 8);
                    d2 = parcel.readDouble();
                }
            } else {
                AbstractC2112wM.l(parcel, readInt, 8);
                d = parcel.readDouble();
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = d;
        abstractSafeParcelable.b = d2;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode.GeoPoint[i];
    }
}
