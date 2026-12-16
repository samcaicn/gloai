package com.google.android.gms.common.internal;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;

    public MethodInvocation(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.c);
        AbstractC2176xM.f(parcel, 4, 8);
        parcel.writeLong(this.d);
        AbstractC2176xM.f(parcel, 5, 8);
        parcel.writeLong(this.e);
        AbstractC2176xM.k(parcel, 6, this.f);
        AbstractC2176xM.k(parcel, 7, this.g);
        AbstractC2176xM.f(parcel, 8, 4);
        parcel.writeInt(this.h);
        AbstractC2176xM.f(parcel, 9, 4);
        parcel.writeInt(this.i);
        AbstractC2176xM.b(parcel, a);
    }
}
