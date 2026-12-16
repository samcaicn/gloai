package f.g.a.j.m.f;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import f.g.a.j.k.o;
import f.g.a.j.k.s;
import f.g.a.p.i;

/* compiled from: DrawableResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class b<T extends Drawable> implements s<T>, o {
    public final T a;

    public b(T t) {
        i.d(t);
        this.a = t;
    }

    @Override // f.g.a.j.k.s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        if (constantState == null) {
            return this.a;
        }
        return (T) constantState.newDrawable();
    }

    @Override // f.g.a.j.k.o
    public void initialize() {
        GifDrawable gifDrawable = this.a;
        if (gifDrawable instanceof BitmapDrawable) {
            ((BitmapDrawable) gifDrawable).getBitmap().prepareToDraw();
        } else if (gifDrawable instanceof GifDrawable) {
            gifDrawable.e().prepareToDraw();
        }
    }
}
