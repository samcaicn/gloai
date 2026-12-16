package com.google.android.gms.location.internal;

import WV.AbstractBinderC0279Kt;
import WV.AbstractBinderC1057fu;
import WV.AbstractC0467Sa;
import WV.AbstractC2176xM;
import WV.BinderC0362Nz;
import WV.InterfaceC0304Lt;
import WV.InterfaceC0927du;
import WV.InterfaceC1122gu;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class LocationRequestUpdateData extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final LocationRequestInternal b;
    public final InterfaceC1122gu c;
    public final InterfaceC0927du d;
    public final PendingIntent e;
    public final InterfaceC0304Lt f;
    public final String g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [WV.Sa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [WV.Sa] */
    /* JADX WARN: Type inference failed for: r5v5, types: [WV.Sa] */
    public LocationRequestUpdateData(int i, LocationRequestInternal locationRequestInternal, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        InterfaceC1122gu interfaceC1122gu;
        InterfaceC0927du interfaceC0927du;
        InterfaceC0304Lt interfaceC0304Lt;
        this.a = i;
        this.b = locationRequestInternal;
        InterfaceC0304Lt interfaceC0304Lt2 = null;
        if (iBinder != null) {
            int i2 = AbstractBinderC1057fu.a;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            if (queryLocalInterface instanceof InterfaceC1122gu) {
                interfaceC1122gu = (InterfaceC1122gu) queryLocalInterface;
            } else {
                interfaceC1122gu = new AbstractC0467Sa(iBinder, "com.google.android.gms.location.ILocationListener");
            }
        } else {
            interfaceC1122gu = null;
        }
        this.c = interfaceC1122gu;
        this.e = pendingIntent;
        if (iBinder2 != null) {
            int i3 = BinderC0362Nz.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            if (queryLocalInterface2 instanceof InterfaceC0927du) {
                interfaceC0927du = (InterfaceC0927du) queryLocalInterface2;
            } else {
                interfaceC0927du = new AbstractC0467Sa(iBinder2, "com.google.android.gms.location.ILocationCallback");
            }
        } else {
            interfaceC0927du = null;
        }
        this.d = interfaceC0927du;
        if (iBinder3 != null) {
            int i4 = AbstractBinderC0279Kt.a;
            IInterface queryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (queryLocalInterface3 instanceof InterfaceC0304Lt) {
                interfaceC0304Lt = (InterfaceC0304Lt) queryLocalInterface3;
            } else {
                interfaceC0304Lt = new AbstractC0467Sa(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            }
            interfaceC0304Lt2 = interfaceC0304Lt;
        }
        this.f = interfaceC0304Lt2;
        this.g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        IBinder asBinder;
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.j(parcel, 2, this.b, i);
        IBinder iBinder2 = null;
        IInterface iInterface = this.c;
        if (iInterface == null) {
            iBinder = null;
        } else {
            iBinder = ((AbstractC0467Sa) iInterface).a;
        }
        AbstractC2176xM.g(parcel, 3, iBinder);
        AbstractC2176xM.j(parcel, 4, this.e, i);
        InterfaceC0927du interfaceC0927du = this.d;
        if (interfaceC0927du == null) {
            asBinder = null;
        } else {
            asBinder = interfaceC0927du.asBinder();
        }
        AbstractC2176xM.g(parcel, 5, asBinder);
        InterfaceC0304Lt interfaceC0304Lt = this.f;
        if (interfaceC0304Lt != null) {
            iBinder2 = interfaceC0304Lt.asBinder();
        }
        AbstractC2176xM.g(parcel, 6, iBinder2);
        AbstractC2176xM.k(parcel, 8, this.g);
        AbstractC2176xM.b(parcel, a);
    }
}
