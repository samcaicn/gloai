package WV;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class U2 {
    public final int[] a = {VJ.Q, VJ.O, VJ.a};
    public final int[] b = {VJ.n, VJ.A, VJ.s, VJ.o, VJ.p, VJ.r, VJ.q};
    public final int[] c = {VJ.N, VJ.P, VJ.k, VJ.f1J, VJ.K, VJ.L, VJ.M};
    public final int[] d = {VJ.v, VJ.i, VJ.u};
    public final int[] e = {VJ.I, VJ.R};
    public final int[] f = {VJ.c, VJ.g, VJ.d, VJ.h};

    public static boolean a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i) {
        int c = AbstractC2248yU.c(context, SJ.l);
        int b = AbstractC2248yU.b(context, SJ.j);
        int[] iArr = AbstractC2248yU.b;
        int[] iArr2 = AbstractC2248yU.d;
        int c2 = AbstractC0005Af.c(c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC2248yU.c, AbstractC2248yU.f}, new int[]{b, c2, AbstractC0005Af.c(c, i), i});
    }

    public static LayerDrawable c(C1728qL c1728qL, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable c = c1728qL.c(context, VJ.E);
        Drawable c2 = c1728qL.c(context, VJ.F);
        boolean z = c instanceof BitmapDrawable;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        if (z && c.getIntrinsicWidth() == dimensionPixelSize && c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, config);
            Canvas canvas = new Canvas(createBitmap);
            c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c2 instanceof BitmapDrawable) && c2.getIntrinsicWidth() == dimensionPixelSize && c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, config);
            Canvas canvas2 = new Canvas(createBitmap2);
            c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static void e(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter e;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = V2.b;
        }
        synchronized (V2.class) {
            e = C1728qL.e(i, mode);
        }
        mutate.setColorFilter(e);
    }

    public final ColorStateList d(Context context, int i) {
        if (i == VJ.m) {
            return AbstractC0810c3.a(context, TJ.c);
        }
        if (i == VJ.H) {
            return AbstractC0810c3.a(context, TJ.f);
        }
        if (i == VJ.G) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = AbstractC2248yU.d(context, SJ.n);
            if (d != null && d.isStateful()) {
                int[] iArr3 = AbstractC2248yU.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = AbstractC2248yU.e;
                iArr2[1] = AbstractC2248yU.c(context, SJ.k);
                iArr[2] = AbstractC2248yU.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = AbstractC2248yU.b;
                iArr2[0] = AbstractC2248yU.b(context, SJ.n);
                iArr[1] = AbstractC2248yU.e;
                iArr2[1] = AbstractC2248yU.c(context, SJ.k);
                iArr[2] = AbstractC2248yU.f;
                iArr2[2] = AbstractC2248yU.c(context, SJ.n);
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i == VJ.f) {
            return b(context, AbstractC2248yU.c(context, SJ.j));
        }
        if (i == VJ.b) {
            return b(context, 0);
        }
        if (i == VJ.e) {
            return b(context, AbstractC2248yU.c(context, SJ.i));
        }
        if (i != VJ.C && i != VJ.D) {
            if (a(this.b, i)) {
                return AbstractC2248yU.d(context, SJ.m);
            }
            if (a(this.e, i)) {
                return AbstractC0810c3.a(context, TJ.b);
            }
            if (a(this.f, i)) {
                return AbstractC0810c3.a(context, TJ.a);
            }
            if (i == VJ.z) {
                return AbstractC0810c3.a(context, TJ.d);
            }
            return null;
        }
        return AbstractC0810c3.a(context, TJ.e);
    }
}
