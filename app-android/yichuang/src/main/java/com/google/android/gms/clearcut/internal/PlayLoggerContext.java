package com.google.android.gms.clearcut.internal;

import WV.AbstractC1147hG;
import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class PlayLoggerContext extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final boolean e;
    public final String f;
    public final boolean g;
    public final int h;
    public final Integer i;
    public final boolean j;
    public final int k;

    public PlayLoggerContext(String str, int i, int i2, String str2, boolean z, String str3, boolean z2, int i3, Integer num, boolean z3, int i4) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = z2;
        this.h = i3;
        this.i = num;
        this.j = z3;
        this.k = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayLoggerContext) {
            PlayLoggerContext playLoggerContext = (PlayLoggerContext) obj;
            if (AbstractC1147hG.a(this.a, playLoggerContext.a) && this.b == playLoggerContext.b && this.c == playLoggerContext.c && AbstractC1147hG.a(this.f, playLoggerContext.f) && AbstractC1147hG.a(this.d, playLoggerContext.d) && this.e == playLoggerContext.e && this.g == playLoggerContext.g && this.h == playLoggerContext.h && AbstractC1147hG.a(this.i, playLoggerContext.i) && this.j == playLoggerContext.j && this.k == playLoggerContext.k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), this.f, this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.g), Integer.valueOf(this.h), this.i, Boolean.valueOf(this.j), Integer.valueOf(this.k)});
    }

    public final String toString() {
        return "PlayLoggerContext[package=" + this.a + ",packageVersionCode=" + this.b + ",logSource=" + this.c + ",logSourceName=" + this.f + ",uploadAccount=" + this.d + ",logAndroidId=" + this.e + ",isAnonymous=" + this.g + ",qosTier=" + this.h + ",appMobilespecId=" + this.i + ",scrubMccMnc=" + this.j + "piiLevelset=" + this.k + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.k(parcel, 2, this.a);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.b);
        AbstractC2176xM.f(parcel, 4, 4);
        parcel.writeInt(this.c);
        AbstractC2176xM.k(parcel, 5, this.d);
        AbstractC2176xM.f(parcel, 7, 4);
        parcel.writeInt(this.e ? 1 : 0);
        AbstractC2176xM.k(parcel, 8, this.f);
        AbstractC2176xM.f(parcel, 9, 4);
        parcel.writeInt(this.g ? 1 : 0);
        AbstractC2176xM.f(parcel, 10, 4);
        parcel.writeInt(this.h);
        Integer num = this.i;
        if (num != null) {
            AbstractC2176xM.f(parcel, 11, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC2176xM.f(parcel, 12, 4);
        parcel.writeInt(this.j ? 1 : 0);
        AbstractC2176xM.f(parcel, 13, 4);
        parcel.writeInt(this.k);
        AbstractC2176xM.b(parcel, a);
    }
}
