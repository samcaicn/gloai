package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.barcode.Barcode;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.el, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0983el implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.gms.vision.barcode.Barcode$Email, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            AbstractC2112wM.s(parcel, readInt);
                        } else {
                            str3 = AbstractC2112wM.g(parcel, readInt);
                        }
                    } else {
                        str2 = AbstractC2112wM.g(parcel, readInt);
                    }
                } else {
                    str = AbstractC2112wM.g(parcel, readInt);
                }
            } else {
                i = AbstractC2112wM.p(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = i;
        abstractSafeParcelable.b = str;
        abstractSafeParcelable.c = str2;
        abstractSafeParcelable.d = str3;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Barcode.Email[i];
    }
}
