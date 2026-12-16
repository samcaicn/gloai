package f.g.a.n.h;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import f.g.a.n.i.b;

/* compiled from: ImageViewTarget.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class e<Z> extends k<ImageView, Z> implements b.a {

    @Nullable
    public Animatable h;

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // f.g.a.n.h.j
    public void b(@NonNull Z z, @Nullable f.g.a.n.i.b<? super Z> bVar) {
        if (bVar != null && bVar.a(z, this)) {
            l(z);
        } else {
            o(z);
        }
    }

    @Override // f.g.a.n.h.a, f.g.a.n.h.j
    public void d(@Nullable Drawable drawable) {
        super.d(drawable);
        o(null);
        m(drawable);
    }

    @Override // f.g.a.n.h.k, f.g.a.n.h.a, f.g.a.n.h.j
    public void e(@Nullable Drawable drawable) {
        super.e(drawable);
        o(null);
        m(drawable);
    }

    @Override // f.g.a.n.h.k, f.g.a.n.h.a, f.g.a.n.h.j
    public void f(@Nullable Drawable drawable) {
        super.f(drawable);
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
        o(null);
        m(drawable);
    }

    public final void l(@Nullable Z z) {
        if (z instanceof Animatable) {
            Animatable animatable = (Animatable) z;
            this.h = animatable;
            animatable.start();
            return;
        }
        this.h = null;
    }

    public void m(Drawable drawable) {
        ((ImageView) this.b).setImageDrawable(drawable);
    }

    public abstract void n(@Nullable Z z);

    public final void o(@Nullable Z z) {
        n(z);
        l(z);
    }

    @Override // f.g.a.n.h.a, f.g.a.k.i
    public void onStart() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // f.g.a.n.h.a, f.g.a.k.i
    public void onStop() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
