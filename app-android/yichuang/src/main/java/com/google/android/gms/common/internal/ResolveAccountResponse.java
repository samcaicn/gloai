package com.google.android.gms.common.internal;

import WV.AbstractBinderC1450m0;
import WV.AbstractC0467Sa;
import WV.AbstractC1147hG;
import WV.AbstractC2176xM;
import WV.InterfaceC0862ct;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final IBinder b;
    public final ConnectionResult c;
    public final boolean d;
    public final boolean e;

    public ResolveAccountResponse(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = connectionResult;
        this.d = z;
        this.e = z2;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [WV.ct, WV.Sa] */
    public final InterfaceC0862ct S() {
        IBinder iBinder = this.b;
        if (iBinder == null) {
            return null;
        }
        int i = AbstractBinderC1450m0.a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if (queryLocalInterface instanceof InterfaceC0862ct) {
            return (InterfaceC0862ct) queryLocalInterface;
        }
        return new AbstractC0467Sa(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        if (!this.c.equals(resolveAccountResponse.c) || !AbstractC1147hG.a(S(), resolveAccountResponse.S())) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.g(parcel, 2, this.b);
        AbstractC2176xM.j(parcel, 3, this.c, i);
        AbstractC2176xM.f(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC2176xM.f(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        AbstractC2176xM.b(parcel, a);
    }
}
