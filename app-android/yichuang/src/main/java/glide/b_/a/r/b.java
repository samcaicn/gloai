package glide.b_.a.r;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import glide.b_.a.g;
import glide.b_.a.v.d;
import glide.b_.a.v.h;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ImageAssetManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f720e = new Object();
    public final Context a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    public glide.b_.a.b f721c;

    /* renamed from: d, reason: collision with root package name */
    public final Map<String, g> f722d;

    public b(Drawable.Callback callback, String str, glide.b_.a.b bVar, Map<String, g> map) {
        this.b = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.b.charAt(r4.length() - 1) != '/') {
                this.b += '/';
            }
        }
        if (!(callback instanceof View)) {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f722d = new HashMap();
            this.a = null;
        } else {
            this.a = ((View) callback).getContext();
            this.f722d = map;
            d(bVar);
        }
    }

    @Nullable
    public Bitmap a(String str) {
        g gVar = this.f722d.get(str);
        if (gVar == null) {
            return null;
        }
        Bitmap a = gVar.a();
        if (a != null) {
            return a;
        }
        glide.b_.a.b bVar = this.f721c;
        if (bVar != null) {
            Bitmap a2 = bVar.a(gVar);
            if (a2 != null) {
                c(str, a2);
            }
            return a2;
        }
        String b = gVar.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (b.startsWith("data:") && b.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(b.substring(b.indexOf(44) + 1), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                c(str, decodeByteArray);
                return decodeByteArray;
            } catch (IllegalArgumentException e2) {
                d.d("data URL did not have correct base64 format.", e2);
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.b)) {
                Bitmap l = h.l(BitmapFactory.decodeStream(this.a.getAssets().open(this.b + b), null, options), gVar.e(), gVar.c());
                c(str, l);
                return l;
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException e3) {
            d.d("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean b(Context context) {
        return (context == null && this.a == null) || this.a.equals(context);
    }

    public final Bitmap c(String str, @Nullable Bitmap bitmap) {
        synchronized (f720e) {
            this.f722d.get(str).f(bitmap);
        }
        return bitmap;
    }

    public void d(@Nullable glide.b_.a.b bVar) {
        this.f721c = bVar;
    }
}
