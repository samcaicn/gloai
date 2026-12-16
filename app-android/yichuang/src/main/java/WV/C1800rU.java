package WV;

import android.text.TextUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1800rU {
    public final String a;
    public final C1151hK b;
    public final C1151hK c;
    public final boolean d;
    public final boolean e;

    public C1800rU(String str, C1151hK c1151hK, C1151hK c1151hK2, boolean z, boolean z2) {
        int length = str.length();
        c1151hK.a = Math.min(Math.max(c1151hK.a, 0), length);
        c1151hK.b = Math.max(Math.min(c1151hK.b, length), 0);
        if (c1151hK2.a != -1 || c1151hK2.b != -1) {
            int length2 = str.length();
            c1151hK2.a = Math.min(Math.max(c1151hK2.a, 0), length2);
            c1151hK2.b = Math.max(Math.min(c1151hK2.b, length2), 0);
        }
        this.a = str;
        this.b = c1151hK;
        this.c = c1151hK2;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1800rU) {
            C1800rU c1800rU = (C1800rU) obj;
            if (c1800rU != this) {
                if (TextUtils.equals(this.a, c1800rU.a) && this.b.equals(c1800rU.b) && this.c.equals(c1800rU.c) && this.d == c1800rU.d && this.e == c1800rU.e) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.c.hashCode() * 13) + (this.b.hashCode() * 11) + (this.a.hashCode() * 7);
        int i2 = 0;
        if (this.d) {
            i = 19;
        } else {
            i = 0;
        }
        int i3 = hashCode + i;
        if (this.e) {
            i2 = 23;
        }
        return i3 + i2;
    }

    public final String toString() {
        String str;
        String str2;
        if (this.d) {
            str = "SIN";
        } else {
            str = "MUL";
        }
        if (this.e) {
            str2 = " ReplyToRequest";
        } else {
            str2 = "";
        }
        return "TextInputState {[" + this.a + "] SEL" + this.b + " COM" + this.c + " " + str + str2 + "}";
    }
}
