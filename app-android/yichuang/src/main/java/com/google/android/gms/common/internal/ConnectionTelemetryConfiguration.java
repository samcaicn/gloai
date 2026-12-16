package com.google.android.gms.common.internal;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final RootTelemetryConfiguration a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = rootTelemetryConfiguration;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.j(parcel, 1, this.a, i);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        AbstractC2176xM.h(parcel, 4, this.d);
        AbstractC2176xM.f(parcel, 5, 4);
        parcel.writeInt(this.e);
        AbstractC2176xM.h(parcel, 6, this.f);
        AbstractC2176xM.b(parcel, a);
    }
}
