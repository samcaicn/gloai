package com.google.android.gms.location;

import WV.AbstractC1147hG;
import WV.AbstractC1227iV;
import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.libs.identity.ClientIdentity;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public int a;
    public long b;
    public long c;
    public final long d;
    public final long e;
    public final int f;
    public final float g;
    public final boolean h;
    public long i;
    public final int j;
    public final int k;
    public final boolean l;
    public final WorkSource m;
    public final ClientIdentity n;

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }

    public static String S(long j) {
        String sb;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = AbstractC1227iV.b;
        synchronized (sb2) {
            sb2.setLength(0);
            sb = AbstractC1227iV.a(j, sb2).toString();
        }
        return sb;
    }

    public final boolean T() {
        long j = this.d;
        if (j > 0 && j / 2 >= this.b) {
            return true;
        }
        return false;
    }

    public final void U(long j) {
        long j2 = this.c;
        long j3 = this.b;
        if (j2 == j3 / 6) {
            this.c = j / 6;
        }
        if (this.i == j3) {
            this.i = j;
        }
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            boolean T = T();
            int i = this.a;
            if (i == locationRequest.a) {
                if ((i == 105 || this.b == locationRequest.b) && this.c == locationRequest.c && T == locationRequest.T()) {
                    if ((!T || this.d == locationRequest.d) && this.e == locationRequest.e && this.f == locationRequest.f && this.g == locationRequest.g && this.h == locationRequest.h && this.j == locationRequest.j && this.k == locationRequest.k && this.l == locationRequest.l && this.m.equals(locationRequest.m) && AbstractC1147hG.a(this.n, locationRequest.n)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.m});
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.LocationRequest.toString():java.lang.String");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        int i2 = this.a;
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(i2);
        long j = this.b;
        AbstractC2176xM.f(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.c;
        AbstractC2176xM.f(parcel, 3, 8);
        parcel.writeLong(j2);
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeInt(this.f);
        AbstractC2176xM.f(parcel, 7, 4);
        parcel.writeFloat(this.g);
        AbstractC2176xM.f(parcel, 8, 8);
        parcel.writeLong(this.d);
        AbstractC2176xM.f(parcel, 9, 4);
        parcel.writeInt(this.h ? 1 : 0);
        AbstractC2176xM.f(parcel, 10, 8);
        parcel.writeLong(this.e);
        long j3 = this.i;
        AbstractC2176xM.f(parcel, 11, 8);
        parcel.writeLong(j3);
        AbstractC2176xM.f(parcel, 12, 4);
        parcel.writeInt(this.j);
        AbstractC2176xM.f(parcel, 13, 4);
        parcel.writeInt(this.k);
        AbstractC2176xM.f(parcel, 15, 4);
        parcel.writeInt(this.l ? 1 : 0);
        AbstractC2176xM.j(parcel, 16, this.m, i);
        AbstractC2176xM.j(parcel, 17, this.n, i);
        AbstractC2176xM.b(parcel, a);
    }

    public LocationRequest(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, boolean z2, WorkSource workSource, ClientIdentity clientIdentity) {
        this.a = i;
        if (i == 105) {
            this.b = Long.MAX_VALUE;
        } else {
            this.b = j;
        }
        this.c = j2;
        this.d = j3;
        this.e = j4 == Long.MAX_VALUE ? j5 : Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j5);
        this.f = i2;
        this.g = f;
        this.h = z;
        this.i = j6 != -1 ? j6 : j;
        this.j = i3;
        this.k = i4;
        this.l = z2;
        this.m = workSource;
        this.n = clientIdentity;
    }
}
