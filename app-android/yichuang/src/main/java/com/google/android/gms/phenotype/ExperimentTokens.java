package com.google.android.gms.phenotype;

import WV.AbstractC1915tH;
import WV.AbstractC2176xM;
import WV.IO;
import WV.LH;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ExperimentTokens extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final String a;
    public final byte[] b;
    public final byte[][] c;
    public final byte[][] d;
    public final byte[][] e;
    public final byte[][] f;
    public final int[] g;
    public final byte[][] h;
    public final int[] i;
    public final byte[][] j;

    public ExperimentTokens(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
        this.d = bArr3;
        this.e = bArr4;
        this.f = bArr5;
        this.g = iArr;
        this.h = bArr6;
        this.i = iArr2;
        this.j = bArr7;
    }

    public static Set T(int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            HashSet a = IO.a(iArr.length);
            for (int i : iArr) {
                a.add(Integer.valueOf(i));
            }
            return a;
        }
        return Collections.EMPTY_SET;
    }

    public static Set U(byte[][] bArr) {
        if (bArr != null && bArr.length != 0) {
            HashSet a = IO.a(bArr.length);
            for (byte[] bArr2 : bArr) {
                a.add(Base64.encodeToString(bArr2, 3));
            }
            return a;
        }
        return Collections.EMPTY_SET;
    }

    public static List V(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length / 2);
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new GenericDimension(iArr[i], iArr[i + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static void W(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append("(");
        int length = bArr.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            byte[] bArr2 = bArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append("'");
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append("'");
            i++;
            z = false;
        }
        sb.append(")");
    }

    public final Set S() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.h;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.b;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return U((byte[][]) arrayList.toArray(new byte[0]));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ExperimentTokens) {
            ExperimentTokens experimentTokens = (ExperimentTokens) obj;
            if (LH.a(this.a, experimentTokens.a) && LH.a(S(), experimentTokens.S()) && LH.a(U(this.c), U(experimentTokens.c)) && LH.a(U(this.d), U(experimentTokens.d)) && LH.a(U(this.e), U(experimentTokens.e)) && LH.a(U(this.f), U(experimentTokens.f)) && LH.a(T(this.g), T(experimentTokens.g)) && LH.a(V(this.i), V(experimentTokens.i)) && LH.a(U(this.j), U(experimentTokens.j))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String a;
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.a;
        if (str == null) {
            a = "null";
        } else {
            a = AbstractC1915tH.a("'", str, "'");
        }
        sb.append(a);
        sb.append(", direct==");
        byte[] bArr = this.b;
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        W(sb, "GAIA=", this.c);
        sb.append(", ");
        W(sb, "PSEUDO=", this.d);
        sb.append(", ");
        W(sb, "ALWAYS=", this.e);
        sb.append(", ");
        W(sb, "OTHER=", this.f);
        sb.append(", ");
        sb.append("weak=");
        sb.append(Arrays.toString(this.g));
        sb.append(", ");
        W(sb, "directs=", this.h);
        sb.append(", ");
        sb.append("genDims=");
        sb.append(Arrays.toString(V(this.i).toArray()));
        sb.append(", ");
        W(sb, "external=", this.j);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.k(parcel, 2, this.a);
        AbstractC2176xM.d(parcel, 3, this.b);
        AbstractC2176xM.e(parcel, 4, this.c);
        AbstractC2176xM.e(parcel, 5, this.d);
        AbstractC2176xM.e(parcel, 6, this.e);
        AbstractC2176xM.e(parcel, 7, this.f);
        AbstractC2176xM.h(parcel, 8, this.g);
        AbstractC2176xM.e(parcel, 9, this.h);
        AbstractC2176xM.h(parcel, 10, this.i);
        AbstractC2176xM.e(parcel, 11, this.j);
        AbstractC2176xM.b(parcel, a);
    }
}
