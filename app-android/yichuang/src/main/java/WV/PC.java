package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PC {
    public static final C0008Ai e = new C0008Ai(24, 0);
    public static final C0008Ai f = new C0008Ai(32, 1);
    public final C0008Ai a;
    public final int b;
    public final int c;
    public long d;

    public PC(int i) {
        this.a = e;
        this.b = i;
        this.c = 0;
        this.d = 0L;
    }

    public final boolean a(int i) {
        if ((this.c & i) == i) {
            return true;
        }
        return false;
    }

    public final boolean b(int i) {
        if ((this.c & 7) == i) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        boolean equals;
        if (obj == this) {
            return true;
        }
        if (obj == null || PC.class != obj.getClass()) {
            return false;
        }
        PC pc = (PC) obj;
        C0008Ai c0008Ai = this.a;
        C0008Ai c0008Ai2 = pc.a;
        if (c0008Ai == c0008Ai2) {
            equals = true;
        } else if (c0008Ai == null) {
            equals = false;
        } else {
            equals = c0008Ai.equals(c0008Ai2);
        }
        if (equals && this.c == pc.c && this.d == pc.d && this.b == pc.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        C0008Ai c0008Ai = this.a;
        if (c0008Ai == null) {
            hashCode = 0;
        } else {
            hashCode = c0008Ai.hashCode();
        }
        int i = (((hashCode + 31) * 31) + this.c) * 31;
        long j = this.d;
        return ((i + ((int) (j ^ (j >>> 32)))) * 31) + this.b;
    }

    public PC(int i, int i2, long j) {
        this.a = f;
        this.b = i;
        this.c = i2;
        this.d = j;
    }

    public PC(NC nc) {
        C0294Li c0294Li = new C0294Li(nc);
        C0008Ai f2 = c0294Li.f();
        this.a = f2;
        int i = f2.b;
        if (i >= 0) {
            int i2 = f2.a;
            if (i2 < 24) {
                throw new RuntimeException(AbstractC0657Zi.a(i2, "Incorrect message size, expecting at least 24, but got: "));
            }
            if (i == 0 && i2 != 24) {
                throw new RuntimeException(AbstractC0657Zi.a(i2, "Incorrect message size for a message with 0 fields, expecting 24, but got: "));
            }
            if (i == 1 && i2 != 32) {
                throw new RuntimeException(AbstractC0657Zi.a(i2, "Incorrect message size for a message with 1 fields, expecting 32, but got: "));
            }
            if (c0294Li.l(8) == 0) {
                this.b = c0294Li.l(12);
                int l = c0294Li.l(16);
                this.c = l;
                if ((l & 3) == 0) {
                    this.d = 0L;
                    return;
                } else {
                    if (i2 >= 32) {
                        this.d = c0294Li.o(24);
                        return;
                    }
                    throw new RuntimeException(AbstractC0657Zi.a(i2, "Incorrect message size, expecting at least 32 for a message with a request identifier, but got: "));
                }
            }
            throw new RuntimeException("Non-zero interface ID, expecting zero since associated interfaces are not yet supported.");
        }
        throw new RuntimeException(AbstractC0657Zi.a(i, "Incorrect number of fields, expecting at least 0, but got: "));
    }
}
