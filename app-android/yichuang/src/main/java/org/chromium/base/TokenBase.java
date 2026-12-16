package org.chromium.base;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class TokenBase {
    public final long a;
    public final long b;

    public TokenBase(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            TokenBase tokenBase = (TokenBase) obj;
            if (tokenBase.a == this.a && tokenBase.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final long getHighForSerialization() {
        return this.a;
    }

    public final long getLowForSerialization() {
        return this.b;
    }

    public final int hashCode() {
        long j = this.b;
        long j2 = this.a;
        return (((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }
}
