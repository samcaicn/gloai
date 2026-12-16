package com.google.android.gms.usagereporting;

import WV.AbstractC1147hG;
import WV.AbstractC2176xM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ConsentInformation extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class AccountConsentInformation extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = new Object();
        public final String a;
        public final byte[] b;
        public final ArrayList c;

        public AccountConsentInformation(String str, byte[] bArr, ArrayList arrayList) {
            ArrayList arrayList2;
            this.a = str;
            this.b = bArr;
            if (arrayList == null) {
                arrayList2 = new ArrayList(0);
            } else {
                arrayList2 = new ArrayList(arrayList);
            }
            this.c = arrayList2;
        }

        public final boolean equals(Object obj) {
            if (obj != this) {
                if (obj instanceof AccountConsentInformation) {
                    AccountConsentInformation accountConsentInformation = (AccountConsentInformation) obj;
                    if (AbstractC1147hG.a(this.a, accountConsentInformation.a) && AbstractC1147hG.a(this.b, accountConsentInformation.b) && AbstractC1147hG.a(this.c, accountConsentInformation.c)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int a = AbstractC2176xM.a(parcel, 20293);
            AbstractC2176xM.k(parcel, 1, this.a);
            AbstractC2176xM.d(parcel, 2, this.b);
            AbstractC2176xM.i(parcel, new ArrayList(this.c));
            AbstractC2176xM.b(parcel, a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, android.os.Parcelable$Creator] */
    static {
        new ConsentInformation(null, false, false);
        CREATOR = new Object();
    }

    public ConsentInformation(ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2;
        if (arrayList == null) {
            arrayList2 = new ArrayList(0);
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.a = arrayList2;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ConsentInformation) {
                ConsentInformation consentInformation = (ConsentInformation) obj;
                if (AbstractC1147hG.a(this.a, consentInformation.a) && AbstractC1147hG.a(Boolean.valueOf(this.b), Boolean.valueOf(consentInformation.b))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = AbstractC2176xM.a(parcel, 20293);
        AbstractC2176xM.n(parcel, 1, new ArrayList(this.a));
        AbstractC2176xM.f(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        AbstractC2176xM.f(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        AbstractC2176xM.b(parcel, a);
    }
}
