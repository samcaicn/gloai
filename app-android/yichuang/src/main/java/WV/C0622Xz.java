package WV;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.internal.LocationReceiver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0622Xz implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        String str = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 6) {
                                AbstractC2112wM.s(parcel, readInt);
                            } else {
                                str = AbstractC2112wM.g(parcel, readInt);
                            }
                        } else {
                            pendingIntent = (PendingIntent) AbstractC2112wM.f(parcel, readInt, PendingIntent.CREATOR);
                        }
                    } else {
                        iBinder2 = AbstractC2112wM.o(parcel, readInt);
                    }
                } else {
                    iBinder = AbstractC2112wM.o(parcel, readInt);
                }
            } else {
                i = AbstractC2112wM.p(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        return new LocationReceiver(i, iBinder, iBinder2, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LocationReceiver[i];
    }
}
