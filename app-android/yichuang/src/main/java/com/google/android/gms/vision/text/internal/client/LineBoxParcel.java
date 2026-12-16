package com.google.android.gms.vision.text.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class LineBoxParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final WordBoxParcel[] a;
    public final BoundingBoxParcel b;
    public final BoundingBoxParcel c;
    public final BoundingBoxParcel d;
    public final String e;
    public final float f;
    public final String g;
    public final int h;
    public final boolean i;
    public final int j;
    public final int k;

    public LineBoxParcel(WordBoxParcel[] wordBoxParcelArr, BoundingBoxParcel boundingBoxParcel, BoundingBoxParcel boundingBoxParcel2, BoundingBoxParcel boundingBoxParcel3, String str, float f, String str2, int i, boolean z, int i2, int i3) {
        this.a = wordBoxParcelArr;
        this.b = boundingBoxParcel;
        this.c = boundingBoxParcel2;
        this.d = boundingBoxParcel3;
        this.e = str;
        this.f = f;
        this.g = str2;
        this.h = i;
        this.i = z;
        this.j = i2;
        this.k = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.m(parcel, 2, this.a, i);
        AbstractC2176xM.j(parcel, 3, this.b, i);
        AbstractC2176xM.j(parcel, 4, this.c, i);
        AbstractC2176xM.j(parcel, 5, this.d, i);
        AbstractC2176xM.k(parcel, 6, this.e);
        AbstractC2176xM.f(parcel, 7, 4);
        parcel.writeFloat(this.f);
        AbstractC2176xM.k(parcel, 8, this.g);
        AbstractC2176xM.f(parcel, 9, 4);
        parcel.writeInt(this.h);
        AbstractC2176xM.f(parcel, 10, 4);
        parcel.writeInt(this.i ? 1 : 0);
        AbstractC2176xM.f(parcel, 11, 4);
        parcel.writeInt(this.j);
        AbstractC2176xM.f(parcel, 12, 4);
        parcel.writeInt(this.k);
        AbstractC2176xM.b(parcel, a);
    }
}
