package org.chromium.gfx.mojom;

import WV.AbstractC1925tR;
import WV.C0008Ai;
import WV.C0167Gl;
import WV.C0294Li;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Rect extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public int b;
    public int c;
    public int d;
    public int e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    public Rect() {
        super(24);
    }

    public static Rect d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            Rect rect = new Rect();
            rect.b = c0294Li.l(8);
            rect.c = c0294Li.l(12);
            rect.d = c0294Li.l(16);
            rect.e = c0294Li.l(20);
            return rect;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.b(this.b, 8);
        r.b(this.c, 12);
        r.b(this.d, 16);
        r.b(this.e, 20);
    }
}
