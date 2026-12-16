package WV;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1432lj {
    public final int a;
    public final int b;
    public final Instant c;
    public final Instant d;
    public final ArrayList e;
    public final ArrayList f;

    public C1432lj(int i, int i2, Instant instant, Instant instant2, ArrayList arrayList, ArrayList arrayList2) {
        this.a = i;
        this.b = i2;
        this.c = instant;
        this.d = instant2;
        this.e = arrayList;
        this.f = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1432lj) {
                C1432lj c1432lj = (C1432lj) obj;
                if (this.a == c1432lj.a && new HashSet(this.e).equals(new HashSet(c1432lj.e)) && new HashSet(this.f).equals(new HashSet(c1432lj.f)) && AbstractC1190hx.a(this.c, c1432lj.c) && AbstractC1190hx.a(this.d, c1432lj.d) && this.b == c1432lj.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        if (this.a == 0) {
            str = "DELETION_MODE_ALL";
        } else {
            str = "DELETION_MODE_EXCLUDE_INTERNAL_DATA";
        }
        if (this.b == 0) {
            str2 = "MATCH_BEHAVIOR_DELETE";
        } else {
            str2 = "MATCH_BEHAVIOR_PRESERVE";
        }
        return "DeletionRequest { DeletionMode=" + str + ", MatchBehavior=" + str2 + ", Start=" + this.c + ", End=" + this.d + ", DomainUris=" + this.e + ", OriginUris=" + this.f + " }";
    }
}
