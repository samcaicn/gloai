package WV;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DQ implements Iterator {
    public String b;
    public final String c;
    public final C0417Qc d;
    public final boolean e;
    public int g;
    public final /* synthetic */ C0391Pc h;
    public int a = 2;
    public int f = 0;

    public DQ(GQ gq, String str, C0391Pc c0391Pc) {
        this.h = c0391Pc;
        this.d = gq.a;
        this.e = gq.b;
        this.g = gq.d;
        this.c = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        String str;
        String str2;
        C0417Qc c0417Qc;
        boolean z;
        int c = AbstractC2244yQ.c(this.a);
        if (c == 0) {
            return true;
        }
        if (c != 2) {
            this.a = 4;
            int i2 = this.f;
            while (true) {
                i = this.f;
                if (i != -1) {
                    C0391Pc c0391Pc = this.h;
                    String str3 = this.c;
                    int length = str3.length();
                    while (true) {
                        if (i < length) {
                            if (str3.charAt(i) == c0391Pc.a) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                break;
                            }
                            i++;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    str2 = this.c;
                    if (i == -1) {
                        i = str2.length();
                        this.f = -1;
                    } else {
                        this.f = i + 1;
                    }
                    int i3 = this.f;
                    if (i3 == i2) {
                        int i4 = i3 + 1;
                        this.f = i4;
                        if (i4 > str2.length()) {
                            this.f = -1;
                        }
                    } else {
                        c0417Qc = this.d;
                        if (i2 < i) {
                            str2.charAt(i2);
                            c0417Qc.getClass();
                        }
                        if (i > i2) {
                            str2.charAt(i - 1);
                            c0417Qc.getClass();
                        }
                        if (!this.e || i2 != i) {
                            break;
                        }
                        i2 = this.f;
                    }
                } else {
                    this.a = 3;
                    str = null;
                    break;
                }
            }
            int i5 = this.g;
            if (i5 == 1) {
                i = str2.length();
                this.f = -1;
                if (i > i2) {
                    str2.charAt(i - 1);
                    c0417Qc.getClass();
                }
            } else {
                this.g = i5 - 1;
            }
            str = str2.subSequence(i2, i).toString();
            this.b = str;
            if (this.a != 3) {
                this.a = 1;
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.a = 2;
            String str = this.b;
            this.b = null;
            return str;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
