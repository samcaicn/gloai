package WV;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.ConnectionInfo;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ug, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2004ug implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.gms.common.internal.ConnectionInfo, java.lang.Object, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        Bundle bundle = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int i = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            AbstractC2112wM.s(parcel, readInt);
                        } else {
                            connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) AbstractC2112wM.f(parcel, readInt, ConnectionTelemetryConfiguration.CREATOR);
                        }
                    } else {
                        i = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    featureArr = (Feature[]) AbstractC2112wM.i(parcel, readInt, Feature.CREATOR);
                }
            } else {
                bundle = AbstractC2112wM.a(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = bundle;
        abstractSafeParcelable.b = featureArr;
        abstractSafeParcelable.c = i;
        abstractSafeParcelable.d = connectionTelemetryConfiguration;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ConnectionInfo[i];
    }
}
