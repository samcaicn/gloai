package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.internal.client.FrameMetadataParcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0795bq implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, com.google.android.gms.vision.internal.client.FrameMetadataParcel, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i5 = 65535 & readInt;
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 5) {
                            if (i5 != 6) {
                                AbstractC2112wM.s(parcel, readInt);
                            } else {
                                i2 = AbstractC2112wM.p(parcel, readInt);
                            }
                        } else {
                            j = AbstractC2112wM.q(parcel, readInt);
                        }
                    } else {
                        i4 = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    i3 = AbstractC2112wM.p(parcel, readInt);
                }
            } else {
                i = AbstractC2112wM.p(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = i;
        abstractSafeParcelable.b = i3;
        abstractSafeParcelable.c = i4;
        abstractSafeParcelable.d = j;
        abstractSafeParcelable.e = i2;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new FrameMetadataParcel[i];
    }
}
