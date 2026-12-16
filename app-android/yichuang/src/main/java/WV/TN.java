package WV;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TN {
    public final int a;
    public final CharSequence b;
    public int c;
    public int d;
    public Drawable e;
    public Character f;
    public int g;
    public int h;
    public final CharSequence i;
    public View.OnClickListener j;
    public Intent k;
    public boolean l;
    public boolean m;

    public TN(CharSequence charSequence) {
        this.b = charSequence;
        this.a = 0;
        this.c = 0;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.g = 0;
        this.h = 0;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = true;
        this.m = false;
    }

    public final void a(int i) {
        if (i >= 0) {
            this.g = i;
            return;
        }
        throw new IllegalArgumentException("Invalid order in category. Must be >= 0");
    }

    public TN(int i) {
        this.a = i;
        this.b = null;
        this.c = 0;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.g = 0;
        this.h = 0;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = true;
        this.m = false;
    }
}
