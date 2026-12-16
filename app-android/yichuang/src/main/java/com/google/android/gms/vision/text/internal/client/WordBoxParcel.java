package com.google.android.gms.vision.text.internal.client;

import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WordBoxParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final SymbolBoxParcel[] a;
    public final BoundingBoxParcel b;
    public final BoundingBoxParcel c;
    public final String d;
    public final float e;
    public final String f;
    public final boolean g;

    public WordBoxParcel(SymbolBoxParcel[] symbolBoxParcelArr, BoundingBoxParcel boundingBoxParcel, BoundingBoxParcel boundingBoxParcel2, String str, float f, String str2, boolean z) {
        this.a = symbolBoxParcelArr;
        this.b = boundingBoxParcel;
        this.c = boundingBoxParcel2;
        this.d = str;
        this.e = f;
        this.f = str2;
        this.g = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.m(parcel, 2, this.a, i);
        AbstractC2176xM.j(parcel, 3, this.b, i);
        AbstractC2176xM.j(parcel, 4, this.c, i);
        AbstractC2176xM.k(parcel, 5, this.d);
        AbstractC2176xM.f(parcel, 6, 4);
        parcel.writeFloat(this.e);
        AbstractC2176xM.k(parcel, 7, this.f);
        AbstractC2176xM.f(parcel, 8, 4);
        parcel.writeInt(this.g ? 1 : 0);
        AbstractC2176xM.b(parcel, a);
    }
}
