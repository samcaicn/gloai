package glide.b_.a.r;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import glide.b_.a.s.h;
import glide.b_.a.v.d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FontAssetManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    public final AssetManager f717d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public glide.b_.a.a f718e;
    public final h<String> a = new h<>();
    public final Map<h<String>, Typeface> b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, Typeface> f716c = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public String f719f = ".ttf";

    public a(Drawable.Callback callback, @Nullable glide.b_.a.a aVar) {
        if (!(callback instanceof View)) {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f717d = null;
        } else {
            this.f717d = ((View) callback).getContext().getAssets();
        }
    }

    public final Typeface a(String str) {
        Typeface typeface = this.f716c.get(str);
        if (typeface != null) {
            return typeface;
        }
        glide.b_.a.a aVar = this.f718e;
        if (aVar != null) {
            aVar.a(str);
            throw null;
        }
        if (aVar != null) {
            aVar.b(str);
            throw null;
        }
        Typeface createFromAsset = Typeface.createFromAsset(this.f717d, "fonts/" + str + this.f719f);
        this.f716c.put(str, createFromAsset);
        return createFromAsset;
    }

    public Typeface b(String str, String str2) {
        this.a.b(str, str2);
        Typeface typeface = this.b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface d2 = d(a(str), str2);
        this.b.put(this.a, d2);
        return d2;
    }

    public void c(@Nullable glide.b_.a.a aVar) {
    }

    public final Typeface d(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i = (contains && contains2) ? 3 : contains ? 2 : contains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
