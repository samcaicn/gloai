package WV;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.safetynet.SafeBrowsingData;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XL implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.android.gms.safetynet.SafeBrowsingData, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        String str = null;
        byte[] bArr = null;
        long j = 0;
        DataHolder dataHolder = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i = 65535 & readInt;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                AbstractC2112wM.s(parcel, readInt);
                            } else {
                                bArr = AbstractC2112wM.b(parcel, readInt);
                            }
                        } else {
                            j = AbstractC2112wM.q(parcel, readInt);
                        }
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) AbstractC2112wM.f(parcel, readInt, ParcelFileDescriptor.CREATOR);
                    }
                } else {
                    dataHolder = (DataHolder) AbstractC2112wM.f(parcel, readInt, DataHolder.CREATOR);
                }
            } else {
                str = AbstractC2112wM.g(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = str;
        abstractSafeParcelable.b = dataHolder;
        abstractSafeParcelable.c = parcelFileDescriptor;
        abstractSafeParcelable.d = j;
        abstractSafeParcelable.e = bArr;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SafeBrowsingData[i];
    }
}
