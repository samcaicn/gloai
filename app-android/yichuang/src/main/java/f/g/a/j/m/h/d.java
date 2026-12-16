package f.g.a.j.m.h;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import f.g.a.j.k.o;

/* compiled from: GifDrawableResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends f.g.a.j.m.f.b<GifDrawable> implements o {
    public d(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // f.g.a.j.k.s
    public void a() {
        this.a.stop();
        this.a.k();
    }

    @Override // f.g.a.j.k.s
    @NonNull
    public Class<GifDrawable> c() {
        return GifDrawable.class;
    }

    @Override // f.g.a.j.k.s
    public int getSize() {
        return this.a.i();
    }

    @Override // f.g.a.j.m.f.b, f.g.a.j.k.o
    public void initialize() {
        this.a.e().prepareToDraw();
    }
}
