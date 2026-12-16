package com.google.android.gms.clearcut;

import WV.AbstractC1147hG;
import WV.AbstractC2176xM;
import WV.C0108Ee;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.internal.DataCollectionIdentifierParcelable;
import com.google.android.gms.clearcut.internal.LogVerifierResultParcelable;
import com.google.android.gms.clearcut.internal.PlayLoggerContext;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.phenotype.ExperimentTokens;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class LogEventParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public static final String[] n = new String[0];
    public final PlayLoggerContext a;
    public final byte[] b;
    public final int[] c;
    public final String[] d;
    public final String[] e;
    public final int[] f;
    public final byte[][] g;
    public final ExperimentTokens[] h;
    public final boolean i;
    public LogVerifierResultParcelable j;
    public final int k;
    public final DataCollectionIdentifierParcelable l;
    public final C0108Ee m;

    public LogEventParcelable(PlayLoggerContext playLoggerContext, C0108Ee c0108Ee, byte[] bArr, boolean z, int i) {
        this.a = playLoggerContext;
        this.m = c0108Ee;
        this.b = bArr;
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = z;
        this.e = null;
        this.k = i;
        this.l = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LogEventParcelable) {
            LogEventParcelable logEventParcelable = (LogEventParcelable) obj;
            if (AbstractC1147hG.a(this.a, logEventParcelable.a) && Arrays.equals(this.b, logEventParcelable.b) && Arrays.equals(this.c, logEventParcelable.c) && Arrays.equals(this.d, logEventParcelable.d) && AbstractC1147hG.a(this.m, logEventParcelable.m) && Arrays.equals(this.f, logEventParcelable.f) && Arrays.deepEquals(this.g, logEventParcelable.g) && Arrays.equals(this.h, logEventParcelable.h) && Arrays.equals(this.e, logEventParcelable.e) && this.i == logEventParcelable.i && AbstractC1147hG.a(this.j, logEventParcelable.j) && this.k == logEventParcelable.k && AbstractC1147hG.a(this.l, logEventParcelable.l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.m, this.f, this.g, this.h, Boolean.valueOf(this.i), this.e, this.j, Integer.valueOf(this.k), this.l});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.a);
        sb.append(", LogEventBytes: ");
        String str2 = null;
        byte[] bArr = this.b;
        if (bArr == null) {
            str = null;
        } else {
            str = new String(bArr, StandardCharsets.UTF_8);
        }
        sb.append(str);
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.d));
        sb.append(", LogEvent: ");
        sb.append(this.m);
        sb.append(", , ExperimentIDs: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.deepToString(this.g));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", MendelPackagesToFilter: ");
        sb.append(Arrays.toString(this.e));
        sb.append("AddPhenotypeExperimentTokens: ");
        sb.append(this.i);
        sb.append(", LogVerifierResult: ");
        LogVerifierResultParcelable logVerifierResultParcelable = this.j;
        if (logVerifierResultParcelable != null) {
            str2 = logVerifierResultParcelable.toString();
        }
        sb.append(str2);
        sb.append("EventCode: ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.l);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.j(parcel, 2, this.a, i);
        AbstractC2176xM.d(parcel, 3, this.b);
        AbstractC2176xM.h(parcel, 4, this.c);
        AbstractC2176xM.l(parcel, 5, this.d);
        AbstractC2176xM.h(parcel, 6, this.f);
        AbstractC2176xM.e(parcel, 7, this.g);
        AbstractC2176xM.f(parcel, 8, 4);
        parcel.writeInt(this.i ? 1 : 0);
        AbstractC2176xM.m(parcel, 9, this.h, i);
        AbstractC2176xM.j(parcel, 11, this.j, i);
        String[] strArr = this.e;
        if (strArr == null) {
            strArr = n;
        }
        AbstractC2176xM.l(parcel, 12, strArr);
        AbstractC2176xM.f(parcel, 13, 4);
        parcel.writeInt(this.k);
        AbstractC2176xM.j(parcel, 14, this.l, i);
        AbstractC2176xM.b(parcel, a);
    }

    public LogEventParcelable(PlayLoggerContext playLoggerContext, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, ExperimentTokens[] experimentTokensArr, LogVerifierResultParcelable logVerifierResultParcelable, String[] strArr2, int i, DataCollectionIdentifierParcelable dataCollectionIdentifierParcelable) {
        this.a = playLoggerContext;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.f = iArr2;
        this.g = bArr2;
        this.i = z;
        this.h = experimentTokensArr;
        this.j = logVerifierResultParcelable;
        this.e = strArr2;
        this.k = i;
        this.m = null;
        this.l = dataCollectionIdentifierParcelable;
    }
}
