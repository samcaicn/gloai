package glide.q_.b.g;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.lansosdk.svga.SVGAVideoEntity;
import com.lansosdk.svga.entities.SVGAVideoShapeEntity;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.q_.b.g.a;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import l.i.i;
import l.m.b.f;
import l.p.l;

/* compiled from: SVGACanvasDrawer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b extends glide.q_.b.g.a {
    public final C0168b d;
    public final HashMap<String, Bitmap> e;

    /* renamed from: f, reason: collision with root package name */
    public final a f344f;
    public Boolean[] g;
    public Boolean[] h;
    public final float[] i;
    public final glide.q_.b.h.b j;

    /* compiled from: SVGACanvasDrawer.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a {
        public int a;
        public int b;
        public final HashMap<SVGAVideoShapeEntity, Path> c = new HashMap<>();

        public final Path a(SVGAVideoShapeEntity sVGAVideoShapeEntity) {
            glide.f(sVGAVideoShapeEntity, "shape");
            if (!this.c.containsKey(sVGAVideoShapeEntity)) {
                Path path = new Path();
                Path f2 = sVGAVideoShapeEntity.f();
                if (f2 == null) {
                    glide.k();
                    throw null;
                }
                path.set(f2);
                this.c.put(sVGAVideoShapeEntity, path);
            }
            Path path2 = this.c.get(sVGAVideoShapeEntity);
            if (path2 != null) {
                return path2;
            }
            glide.k();
            throw null;
        }

        public final void b(Canvas canvas) {
            glide.f(canvas, "canvas");
            if (this.a != canvas.getWidth() || this.b != canvas.getHeight()) {
                this.c.clear();
            }
            this.a = canvas.getWidth();
            this.b = canvas.getHeight();
        }
    }

    /* compiled from: SVGACanvasDrawer.kt */
    /* renamed from: glide.q_.b.g.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class C0168b {
        public final Paint a = new Paint();
        public final Path b = new Path();
        public final Path c = new Path();
        public final Matrix d = new Matrix();
        public final Matrix e = new Matrix();

        /* renamed from: f, reason: collision with root package name */
        public final Paint f345f = new Paint();
        public Canvas g;
        public Bitmap h;

        public final Canvas a(int i, int i2) {
            if (this.g == null) {
                this.h = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
            }
            Bitmap bitmap = this.h;
            if (bitmap != null) {
                return new Canvas(bitmap);
            }
            glide.k();
            throw null;
        }

        public final Paint b() {
            this.f345f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.f345f;
        }

        public final Matrix c() {
            this.d.reset();
            return this.d;
        }

        public final Matrix d() {
            this.e.reset();
            return this.e;
        }

        public final Bitmap e() {
            Bitmap bitmap = this.h;
            if (bitmap != null) {
                return bitmap;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        public final Paint f() {
            this.a.reset();
            return this.a;
        }

        public final Path g() {
            this.b.reset();
            return this.b;
        }

        public final Path h() {
            this.c.reset();
            return this.c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SVGAVideoEntity sVGAVideoEntity, glide.q_.b.h.b bVar) {
        super(sVGAVideoEntity);
        glide.f(sVGAVideoEntity, "videoItem");
        glide.f(bVar, "dynamicItem");
        this.j = bVar;
        this.d = new C0168b();
        this.e = new HashMap<>();
        this.f344f = new a();
        this.i = new float[16];
    }

    @Override // glide.q_.b.g.a
    public void a(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        a.C0167a c0167a;
        int i2;
        int i3;
        a.C0167a c0167a2;
        int i4 = Build.VERSION.SDK_INT;
        glide.f(canvas, "canvas");
        glide.f(scaleType, "scaleType");
        super.a(canvas, i, scaleType);
        this.f344f.b(canvas);
        List<a.C0167a> e = e(i);
        if (e.size() <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = null;
        this.g = null;
        this.h = null;
        boolean z = false;
        String b = e.get(0).b();
        int i5 = 2;
        boolean c = b != null ? l.c(b, ".matte", false, 2, (Object) null) : false;
        int i6 = -1;
        int i7 = 0;
        for (Object obj2 : e) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                i.g();
                throw null;
            }
            a.C0167a c0167a3 = (a.C0167a) obj2;
            String b2 = c0167a3.b();
            if (b2 != null) {
                if (!c || i4 < 21) {
                    i(c0167a3, canvas, i);
                } else if (l.c(b2, ".matte", z, i5, obj)) {
                    linkedHashMap.put(b2, c0167a3);
                }
                i7 = i8;
            }
            if (!k(i7, e)) {
                c0167a = c0167a3;
                i2 = i7;
                i3 = -1;
            } else if (i4 >= 21) {
                c0167a = c0167a3;
                i2 = i7;
                i3 = -1;
                i6 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
            } else {
                c0167a = c0167a3;
                i2 = i7;
                i3 = -1;
                canvas.save();
            }
            i(c0167a, canvas, i);
            if (l(i2, e) && (c0167a2 = (a.C0167a) linkedHashMap.get(c0167a.c())) != null) {
                i(c0167a2, this.d.a(canvas.getWidth(), canvas.getHeight()), i);
                canvas.drawBitmap(this.d.e(), 0.0f, 0.0f, this.d.b());
                if (i6 != i3) {
                    canvas.restoreToCount(i6);
                } else {
                    canvas.restore();
                }
            }
            i7 = i8;
            obj = null;
            z = false;
            i5 = 2;
        }
        d(e);
    }

    public final void f(a.C0167a c0167a, Canvas canvas, int i) {
        String b = c0167a.b();
        if (b != null) {
            l.m.a.b<Canvas, Integer, Boolean> bVar = this.j.b().get(b);
            if (bVar != null) {
                Matrix n = n(c0167a.a().e());
                canvas.save();
                canvas.concat(n);
                bVar.invoke(canvas, Integer.valueOf(i));
                canvas.restore();
            }
            l.m.a.c<Canvas, Integer, Integer, Integer, Boolean> cVar = this.j.c().get(b);
            if (cVar != null) {
                Matrix n2 = n(c0167a.a().e());
                canvas.save();
                canvas.concat(n2);
                cVar.a(canvas, Integer.valueOf(i), Integer.valueOf((int) c0167a.a().b().b()), Integer.valueOf((int) c0167a.a().b().a()));
                canvas.restore();
            }
        }
    }

    public final void g(a.C0167a c0167a, Canvas canvas) {
        String str;
        String b = c0167a.b();
        if (b == null || glide.a(this.j.d().get(b), Boolean.TRUE)) {
            return;
        }
        if (l.c(b, ".matte", false, 2, (Object) null)) {
            int length = b.length() - 6;
            if (b == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            str = b.substring(0, length);
            glide.b(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        } else {
            str = b;
        }
        Bitmap bitmap = this.j.f().get(str);
        if (bitmap == null) {
            bitmap = c().m().get(str);
        }
        Bitmap bitmap2 = bitmap;
        if (bitmap2 != null) {
            Matrix n = n(c0167a.a().e());
            Paint f2 = this.d.f();
            f2.setAntiAlias(c().j());
            f2.setFilterBitmap(c().j());
            f2.setAlpha((int) (c0167a.a().a() * NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL));
            if (c0167a.a().c() != null) {
                glide.q_.b.h.c c = c0167a.a().c();
                if (c == null) {
                    return;
                }
                canvas.save();
                Path g = this.d.g();
                c.a(g);
                g.transform(n);
                canvas.clipPath(g);
                n.preScale((float) (c0167a.a().b().b() / bitmap2.getWidth()), (float) (c0167a.a().b().a() / bitmap2.getHeight()));
                if (!bitmap2.isRecycled()) {
                    canvas.drawBitmap(bitmap2, n, f2);
                }
                canvas.restore();
            } else {
                n.preScale((float) (c0167a.a().b().b() / bitmap2.getWidth()), (float) (c0167a.a().b().a() / bitmap2.getHeight()));
                if (!bitmap2.isRecycled()) {
                    canvas.drawBitmap(bitmap2, n, f2);
                }
            }
            glide.q_.b.a aVar = this.j.e().get(b);
            if (aVar != null) {
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                n.getValues(fArr);
                aVar.a(b, (int) fArr[2], (int) fArr[5], (int) ((bitmap2.getWidth() * fArr[0]) + fArr[2]), (int) ((bitmap2.getHeight() * fArr[4]) + fArr[5]));
            }
            j(canvas, bitmap2, c0167a, n);
        }
    }

    public final void h(a.C0167a c0167a, Canvas canvas) {
        float[] c;
        String d;
        String b;
        int a2;
        Matrix n = n(c0167a.a().e());
        for (SVGAVideoShapeEntity sVGAVideoShapeEntity : c0167a.a().d()) {
            sVGAVideoShapeEntity.a();
            if (sVGAVideoShapeEntity.f() != null) {
                Paint f2 = this.d.f();
                f2.reset();
                f2.setAntiAlias(c().j());
                double a3 = c0167a.a().a();
                double d2 = NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
                f2.setAlpha((int) (a3 * d2));
                Path g = this.d.g();
                g.reset();
                g.addPath(this.f344f.a(sVGAVideoShapeEntity));
                Matrix d3 = this.d.d();
                d3.reset();
                Matrix h = sVGAVideoShapeEntity.h();
                if (h != null) {
                    d3.postConcat(h);
                }
                d3.postConcat(n);
                g.transform(d3);
                SVGAVideoShapeEntity.a g2 = sVGAVideoShapeEntity.g();
                if (g2 != null && (a2 = g2.a()) != 0) {
                    f2.setStyle(Paint.Style.FILL);
                    f2.setColor(a2);
                    int min = Math.min(NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, Math.max(0, (int) (c0167a.a().a() * d2)));
                    if (min != 255) {
                        f2.setAlpha(min);
                    }
                    if (c0167a.a().c() != null) {
                        canvas.save();
                    }
                    glide.q_.b.h.c c2 = c0167a.a().c();
                    if (c2 != null) {
                        Path h2 = this.d.h();
                        c2.a(h2);
                        h2.transform(n);
                        canvas.clipPath(h2);
                    }
                    canvas.drawPath(g, f2);
                    if (c0167a.a().c() != null) {
                        canvas.restore();
                    }
                }
                SVGAVideoShapeEntity.a g3 = sVGAVideoShapeEntity.g();
                if (g3 != null) {
                    float f3 = 0;
                    if (g3.g() > f3) {
                        f2.setAlpha((int) (c0167a.a().a() * d2));
                        f2.setStyle(Paint.Style.STROKE);
                        SVGAVideoShapeEntity.a g4 = sVGAVideoShapeEntity.g();
                        if (g4 != null) {
                            f2.setColor(g4.f());
                            int min2 = Math.min(NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, Math.max(0, (int) (c0167a.a().a() * d2)));
                            if (min2 != 255) {
                                f2.setAlpha(min2);
                            }
                        }
                        float m = m(n);
                        SVGAVideoShapeEntity.a g5 = sVGAVideoShapeEntity.g();
                        if (g5 != null) {
                            f2.setStrokeWidth(g5.g() * m);
                        }
                        SVGAVideoShapeEntity.a g6 = sVGAVideoShapeEntity.g();
                        if (g6 != null && (b = g6.b()) != null) {
                            if (l.d(b, "butt", true)) {
                                f2.setStrokeCap(Paint.Cap.BUTT);
                            } else if (l.d(b, "round", true)) {
                                f2.setStrokeCap(Paint.Cap.ROUND);
                            } else if (l.d(b, "square", true)) {
                                f2.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        SVGAVideoShapeEntity.a g7 = sVGAVideoShapeEntity.g();
                        if (g7 != null && (d = g7.d()) != null) {
                            if (l.d(d, "miter", true)) {
                                f2.setStrokeJoin(Paint.Join.MITER);
                            } else if (l.d(d, "round", true)) {
                                f2.setStrokeJoin(Paint.Join.ROUND);
                            } else if (l.d(d, "bevel", true)) {
                                f2.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        if (sVGAVideoShapeEntity.g() != null) {
                            f2.setStrokeMiter(r6.e() * m);
                        }
                        SVGAVideoShapeEntity.a g8 = sVGAVideoShapeEntity.g();
                        if (g8 != null && (c = g8.c()) != null && c.length == 3 && (c[0] > f3 || c[1] > f3)) {
                            float[] fArr = new float[2];
                            fArr[0] = (c[0] >= 1.0f ? c[0] : 1.0f) * m;
                            fArr[1] = (c[1] >= 0.1f ? c[1] : 0.1f) * m;
                            f2.setPathEffect(new DashPathEffect(fArr, c[2] * m));
                        }
                        if (c0167a.a().c() != null) {
                            canvas.save();
                        }
                        glide.q_.b.h.c c3 = c0167a.a().c();
                        if (c3 != null) {
                            Path h3 = this.d.h();
                            c3.a(h3);
                            h3.transform(n);
                            canvas.clipPath(h3);
                        }
                        canvas.drawPath(g, f2);
                        if (c0167a.a().c() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    public final void i(a.C0167a c0167a, Canvas canvas, int i) {
        g(c0167a, canvas);
        h(c0167a, canvas);
        f(c0167a, canvas, i);
    }

    public final void j(Canvas canvas, Bitmap bitmap, a.C0167a c0167a, Matrix matrix) {
        Bitmap bitmap2;
        int i;
        StaticLayout build;
        TextPaint textPaint;
        if (this.j.j()) {
            this.e.clear();
            this.j.k(false);
        }
        String b = c0167a.b();
        if (b != null) {
            String str = this.j.h().get(b);
            if (str == null || (textPaint = this.j.i().get(b)) == null) {
                bitmap2 = null;
            } else {
                bitmap2 = this.e.get(b);
                if (bitmap2 == null) {
                    bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    if (bitmap2 == null) {
                        glide.k();
                        throw null;
                    }
                    Canvas canvas2 = new Canvas(bitmap2);
                    glide.b(textPaint, "drawingTextPaint");
                    textPaint.setAntiAlias(true);
                    Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                    float f2 = 2;
                    canvas2.drawText(str, rect.centerX(), (rect.centerY() - (fontMetrics.top / f2)) - (fontMetrics.bottom / f2), textPaint);
                    HashMap<String, Bitmap> hashMap = this.e;
                    if (bitmap2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                    hashMap.put(b, bitmap2);
                }
            }
            BoringLayout boringLayout = this.j.a().get(b);
            if (boringLayout != null && (bitmap2 = this.e.get(b)) == null) {
                glide.b(boringLayout, "it");
                TextPaint paint = boringLayout.getPaint();
                glide.b(paint, "it.paint");
                paint.setAntiAlias(true);
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (bitmap2 == null) {
                    glide.k();
                    throw null;
                }
                Canvas canvas3 = new Canvas(bitmap2);
                canvas3.translate(0.0f, (bitmap.getHeight() - boringLayout.getHeight()) / 2);
                boringLayout.draw(canvas3);
                HashMap<String, Bitmap> hashMap2 = this.e;
                if (bitmap2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
                hashMap2.put(b, bitmap2);
            }
            StaticLayout staticLayout = this.j.g().get(b);
            if (staticLayout != null && (bitmap2 = this.e.get(b)) == null) {
                glide.b(staticLayout, "it");
                TextPaint paint2 = staticLayout.getPaint();
                glide.b(paint2, "it.paint");
                paint2.setAntiAlias(true);
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                        glide.b(declaredField, "field");
                        declaredField.setAccessible(true);
                        i = declaredField.getInt(staticLayout);
                    } catch (Exception unused) {
                        i = Integer.MAX_VALUE;
                    }
                    build = StaticLayout.Builder.obtain(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth()).setAlignment(staticLayout.getAlignment()).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).build();
                } else {
                    build = new StaticLayout(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth(), staticLayout.getAlignment(), staticLayout.getSpacingMultiplier(), staticLayout.getSpacingAdd(), false);
                }
                glide.b(build, "if (Build.VERSION.SDK_IN… false)\n                }");
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (createBitmap == null) {
                    glide.k();
                    throw null;
                }
                Canvas canvas4 = new Canvas(createBitmap);
                canvas4.translate(0.0f, (bitmap.getHeight() - build.getHeight()) / 2);
                build.draw(canvas4);
                HashMap<String, Bitmap> hashMap3 = this.e;
                if (createBitmap == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
                hashMap3.put(b, createBitmap);
                bitmap2 = createBitmap;
            }
            if (bitmap2 != null) {
                Paint f3 = this.d.f();
                f3.setAntiAlias(c().j());
                f3.setAlpha((int) (c0167a.a().a() * NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL));
                if (c0167a.a().c() == null) {
                    f3.setFilterBitmap(c().j());
                    canvas.drawBitmap(bitmap2, matrix, f3);
                    return;
                }
                glide.q_.b.h.c c = c0167a.a().c();
                if (c != null) {
                    canvas.save();
                    canvas.concat(matrix);
                    canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                    f3.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
                    Path g = this.d.g();
                    c.a(g);
                    canvas.drawPath(g, f3);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean k(int i, List<a.C0167a> list) {
        Boolean bool;
        String c;
        a.C0167a c0167a;
        Boolean bool2 = Boolean.TRUE;
        if (this.g == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = Boolean.FALSE;
            }
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    i.g();
                    throw null;
                }
                a.C0167a c0167a2 = (a.C0167a) obj;
                String b = c0167a2.b();
                if ((b == null || !l.c(b, ".matte", false, 2, (Object) null)) && (c = c0167a2.c()) != null && c.length() > 0 && (c0167a = list.get(i3 - 1)) != null) {
                    String c2 = c0167a.c();
                    if (c2 == null || c2.length() == 0) {
                        boolArr[i3] = bool2;
                    } else if (!glide.a(c0167a.c(), c0167a2.c())) {
                        boolArr[i3] = bool2;
                    }
                }
                i3 = i4;
            }
            this.g = boolArr;
        }
        Boolean[] boolArr2 = this.g;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean l(int i, List<a.C0167a> list) {
        Boolean bool;
        String c;
        Boolean bool2 = Boolean.TRUE;
        if (this.h == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = Boolean.FALSE;
            }
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    i.g();
                    throw null;
                }
                a.C0167a c0167a = (a.C0167a) obj;
                String b = c0167a.b();
                if ((b == null || !l.c(b, ".matte", false, 2, (Object) null)) && (c = c0167a.c()) != null && c.length() > 0) {
                    if (i3 == list.size() - 1) {
                        boolArr[i3] = bool2;
                    } else {
                        a.C0167a c0167a2 = list.get(i4);
                        if (c0167a2 != null) {
                            String c2 = c0167a2.c();
                            if (c2 == null || c2.length() == 0) {
                                boolArr[i3] = bool2;
                            } else if (!glide.a(c0167a2.c(), c0167a.c())) {
                                boolArr[i3] = bool2;
                            }
                        }
                    }
                }
                i3 = i4;
            }
            this.h = boolArr;
        }
        Boolean[] boolArr2 = this.h;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final float m(Matrix matrix) {
        matrix.getValues(this.i);
        float[] fArr = this.i;
        if (fArr[0] == 0.0f) {
            return 0.0f;
        }
        double d = fArr[0];
        double d2 = fArr[3];
        double d3 = fArr[1];
        double d4 = fArr[4];
        if (d * d4 == d2 * d3) {
            return 0.0f;
        }
        double sqrt = Math.sqrt((d * d) + (d2 * d2));
        double d5 = d / sqrt;
        double d6 = d2 / sqrt;
        double d7 = (d5 * d3) + (d6 * d4);
        double d8 = d3 - (d5 * d7);
        double d9 = d4 - (d7 * d6);
        double sqrt2 = Math.sqrt((d8 * d8) + (d9 * d9));
        if (d5 * (d9 / sqrt2) < d6 * (d8 / sqrt2)) {
            sqrt = -sqrt;
        }
        return Math.abs(b().a() ? (float) sqrt : (float) sqrt2);
    }

    public final Matrix n(Matrix matrix) {
        Matrix c = this.d.c();
        c.postScale(b().b(), b().c());
        c.postTranslate(b().d(), b().e());
        c.preConcat(matrix);
        return c;
    }
}
