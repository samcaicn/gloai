package com.google.android.gms.libs.identity;

import WV.AbstractC0125Ev;
import WV.AbstractC1190hx;
import WV.AbstractC2176xM;
import WV.C0047Bv;
import WV.LK;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ClientIdentity extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final AbstractC0125Ev f;
    public final ClientIdentity g;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, android.os.Parcelable$Creator] */
    static {
        Process.myUid();
        Process.myPid();
    }

    public ClientIdentity(int i, String str, String str2, String str3, ArrayList arrayList, ClientIdentity clientIdentity) {
        Integer num;
        if (clientIdentity != null && clientIdentity.g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.a = i;
        this.b = str;
        this.c = str2;
        if (str3 == null) {
            if (clientIdentity != null) {
                str3 = clientIdentity.d;
            } else {
                str3 = null;
            }
        }
        this.d = str3;
        if (clientIdentity != null) {
            num = clientIdentity.e;
        } else {
            num = null;
        }
        this.e = num;
        AbstractCollection abstractCollection = arrayList;
        if (arrayList == null) {
            AbstractCollection abstractCollection2 = clientIdentity != null ? clientIdentity.f : null;
            abstractCollection = abstractCollection2;
            if (abstractCollection2 == null) {
                C0047Bv c0047Bv = AbstractC0125Ev.b;
                abstractCollection = LK.e;
            }
        }
        this.f = AbstractC0125Ev.l(abstractCollection);
        this.g = clientIdentity;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ClientIdentity) {
            ClientIdentity clientIdentity = (ClientIdentity) obj;
            if (this.a == clientIdentity.a && AbstractC1190hx.a(this.b, clientIdentity.b) && AbstractC1190hx.a(this.c, clientIdentity.c) && AbstractC1190hx.a(this.d, clientIdentity.d) && AbstractC1190hx.a(this.g, clientIdentity.g) && AbstractC1190hx.a(this.f, clientIdentity.f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d, this.g});
    }

    public final String toString() {
        int i;
        String str = this.b;
        int length = str.length() + 18;
        String str2 = this.c;
        if (str2 != null) {
            i = str2.length();
        } else {
            i = 0;
        }
        StringBuilder sb = new StringBuilder(length + i);
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (str2.startsWith(str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.d;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.f(parcel, 1, 4);
        parcel.writeInt(this.a);
        AbstractC2176xM.k(parcel, 3, this.b);
        AbstractC2176xM.k(parcel, 4, this.c);
        AbstractC2176xM.k(parcel, 6, this.d);
        AbstractC2176xM.j(parcel, 7, this.g, i);
        AbstractC2176xM.n(parcel, 8, this.f);
        AbstractC2176xM.b(parcel, a);
    }
}
