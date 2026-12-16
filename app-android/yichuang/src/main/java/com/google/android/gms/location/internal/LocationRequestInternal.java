package com.google.android.gms.location.internal;

import WV.AbstractC1147hG;
import WV.AbstractC2176xM;
import WV.u10;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.libs.identity.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class LocationRequestInternal extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final LocationRequest a;

    public LocationRequestInternal(LocationRequest locationRequest, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        long j2;
        long j3;
        WorkSource workSource;
        int i;
        int i2;
        boolean z5;
        ArrayList arrayList2 = arrayList;
        int i3 = locationRequest.a;
        long j4 = locationRequest.b;
        long j5 = locationRequest.c;
        long j6 = 0;
        if (j5 != -1) {
            int i4 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
        }
        long j7 = locationRequest.i;
        if (j7 != -1) {
            int i5 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
        }
        ClientIdentity clientIdentity = locationRequest.n;
        if (clientIdentity != null) {
            ClientIdentity clientIdentity2 = clientIdentity.g;
        }
        if (arrayList2 != null) {
            if (arrayList2.isEmpty()) {
                workSource = null;
                j2 = -1;
            } else {
                j2 = -1;
                WorkSource workSource2 = new WorkSource();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    int i7 = i6 + 1;
                    com.google.android.gms.common.internal.ClientIdentity clientIdentity3 = (com.google.android.gms.common.internal.ClientIdentity) arrayList2.get(i6);
                    long j8 = j6;
                    int i8 = clientIdentity3.a;
                    Method method = u10.b;
                    int i9 = size;
                    if (method != null) {
                        String str = clientIdentity3.b;
                        try {
                            method.invoke(workSource2, Integer.valueOf(i8), str == null ? "" : str);
                        } catch (Exception e) {
                            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                        }
                    } else {
                        Method method2 = u10.a;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource2, Integer.valueOf(i8));
                            } catch (Exception e2) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                            }
                        }
                    }
                    arrayList2 = arrayList;
                    size = i9;
                    i6 = i7;
                    j6 = j8;
                }
                workSource = workSource2;
            }
            j3 = j6;
        } else {
            j2 = -1;
            j3 = 0;
            workSource = locationRequest.m;
        }
        if (z) {
            i = 1;
        } else {
            i = locationRequest.j;
        }
        if (z2) {
            i2 = 2;
        } else {
            i2 = locationRequest.k;
        }
        int i10 = i2;
        if (z3) {
            z5 = true;
        } else {
            z5 = locationRequest.l;
        }
        boolean z6 = z4 ? true : locationRequest.h;
        if (j != Long.MAX_VALUE) {
            if (j != j2) {
                int i11 = (j > j3 ? 1 : (j == j3 ? 0 : -1));
            }
            j7 = j;
        }
        if (j5 == -1) {
            j5 = j4;
        } else if (i3 != 105) {
            j5 = Math.min(j5, j4);
        }
        this.a = new LocationRequest(i3, j4, j5, Math.max(locationRequest.d, j4), Long.MAX_VALUE, locationRequest.e, locationRequest.f, locationRequest.g, z6, j7 == j2 ? j4 : j7, i, i10, z5, new WorkSource(workSource), clientIdentity);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequestInternal) {
            return AbstractC1147hG.a(this.a, ((LocationRequestInternal) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.j(parcel, 1, this.a, i);
        AbstractC2176xM.b(parcel, a);
    }
}
