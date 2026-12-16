package com.google.android.gms.common.internal;

import WV.AbstractC2176xM;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ConnectionInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public Bundle a;
    public Feature[] b;
    public int c;
    public ConnectionTelemetryConfiguration d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.c(parcel, 1, this.a);
        AbstractC2176xM.m(parcel, 2, this.b, i);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.c);
        AbstractC2176xM.j(parcel, 4, this.d, i);
        AbstractC2176xM.b(parcel, a);
    }
}
