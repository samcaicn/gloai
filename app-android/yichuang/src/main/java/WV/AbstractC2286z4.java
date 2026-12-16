package WV;

import android.media.AudioManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.z4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2286z4 {
    public final C2222y4 a;
    public final C2094w4 b;
    public final AudioManager c;

    public AbstractC2286z4(AudioManager audioManager) {
        C2222y4 c2222y4 = new C2222y4(this);
        this.a = c2222y4;
        this.c = audioManager;
        this.b = new C2094w4(c2222y4);
    }

    public abstract void a();

    public abstract boolean[] b();

    public abstract void c();

    public abstract boolean d();

    public abstract boolean e();

    public final void f() {
        int i;
        C2222y4 c2222y4 = this.a;
        synchronized (c2222y4.a) {
            try {
                if (c2222y4.b == -1) {
                    i = -1;
                } else {
                    boolean[] b = c2222y4.c.b();
                    i = c2222y4.b;
                    if (i != -2 && b[i]) {
                    }
                    i = 1;
                    if (!b[1]) {
                        i = 4;
                        if (!b[4]) {
                            i = 3;
                            if (!b[3]) {
                                i = 0;
                            }
                        }
                    }
                }
            } finally {
            }
        }
        if (i == -1) {
            return;
        }
        g(i);
    }

    public abstract void g(int i);

    public abstract void h(boolean z);

    public abstract void j(boolean z);

    public void i(int i, boolean z) {
    }
}
