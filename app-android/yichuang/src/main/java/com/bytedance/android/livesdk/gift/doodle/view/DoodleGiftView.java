package com.bytedance.android.livesdk.gift.doodle.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.doodle.d_.b;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DoodleGiftView extends View {
    private float A;
    private float B;
    private int C;
    private Matrix D;
    private Bitmap E;
    private long F;
    private int G;
    private float a;
    private float b;
    private b c;
    private List<com.bytedance.android.livesdk.gift.doodle.d_.a> d;
    private a e;
    private HashMap<String, Bitmap> f;
    private Paint g;
    private float h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private long n;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;
    private com.bytedance.android.livesdk.gift.doodle.c_.a t;
    private boolean u;
    private boolean v;
    private int w;
    private float x;
    private float y;
    private float z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        play,
        draw;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DoodleGiftView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r4 = 0
            r2.u = r4
            r2.v = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.doodle.view.DoodleGiftView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.d = new ArrayList();
        this.f = new HashMap<>();
        this.e = a.draw;
        this.D = new Matrix();
        this.g = new Paint();
        this.b = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_doodle_gift_normal_size, "dimen", "ttlive_doodle_gift_normal_size"));
        this.G = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration().orientation;
    }

    public DoodleGiftView a(a aVar) {
        this.e = aVar;
        return this;
    }

    public DoodleGiftView a(b bVar) {
        if (bVar == null) {
            return this;
        }
        this.c = bVar;
        e();
        return this;
    }

    public DoodleGiftView a(com.bytedance.android.livesdk.gift.doodle.c_.a aVar) {
        this.t = (com.bytedance.android.livesdk.gift.doodle.c_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.gift.doodle.c_.a.class, "com.byted.broadcast.lite");
        return this;
    }

    public int getDrawPointNum() {
        return this.d.size();
    }

    private void e() {
        int b = an.b();
        int a2 = an.a();
        this.l = this.c.e();
        this.m = this.c.f();
        float c = this.c.c();
        float d = this.c.d();
        float f = b;
        float a3 = this.c.a() / f;
        float f2 = c / a3;
        this.h = f2;
        float f3 = d / a3;
        this.i = f3;
        float f4 = this.G == 1 ? 0.8f : 0.5f;
        this.a = f4;
        float f5 = f2 / f3;
        if (f2 > f * f4) {
            float f6 = f * f4;
            this.h = f6;
            this.i = f6 / f5;
        }
        float f7 = a2;
        if (this.i > f7 * f4) {
            float f8 = f4 * f7;
            this.i = f8;
            this.h = f8 * f5;
        }
        this.j = (f - this.h) / 2.0f;
        this.k = (f7 - this.i) / 2.0f;
        if (this.c.b().size() > 30) {
            this.o = 1500 / this.c.b().size();
        } else {
            this.o = 64L;
        }
        this.n = 1200L;
        long size = (this.o * this.c.b().size()) + 60;
        this.q = size;
        long j = this.n;
        this.r = size + j;
        this.p = size + j + 300;
        for (int i = 0; i < this.c.b().size(); i++) {
            ((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(this.c.b().get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).a(i * this.o);
            a(((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(this.c.b().get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).c());
        }
    }

    private void a(String str) {
        Bitmap decodeFile;
        if (this.f.containsKey(str) || (decodeFile = BitmapFactory.decodeFile(str)) == null) {
            return;
        }
        this.f.put(str, Bitmap.createBitmap(decodeFile));
    }

    public void a() {
        if (this.e != a.play) {
            return;
        }
        this.u = false;
        this.v = false;
        this.s = 0L;
        com.bytedance.android.livesdk.gift.doodle.c_.a aVar = this.t;
        if (aVar != null) {
            aVar.a(300L, this.k);
        }
        invalidate();
    }

    public void a(int i, int i2, String str) {
        if (this.e == a.draw && str != null) {
            this.d.add(new com.bytedance.android.livesdk.gift.doodle.d_.a(i, i2, str));
            a(str);
            invalidate();
        }
    }

    public void b() {
        if (this.e == a.draw && !this.d.isEmpty()) {
            this.d.remove(getDrawPointNum() - 1);
            invalidate();
        }
    }

    public void c() {
        if (this.e == a.draw && !this.d.isEmpty()) {
            this.d.clear();
            invalidate();
        }
    }

    /* renamed from: com.bytedance.android.livesdk.gift.doodle.view.DoodleGiftView$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            a = iArr;
            try {
                iArr[a.play.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.draw.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = AnonymousClass1.a[this.e.ordinal()];
        if (i == 1) {
            a(canvas);
        } else {
            if (i != 2) {
                return;
            }
            b(canvas);
        }
    }

    private void a(Canvas canvas) {
        b bVar;
        if (this.u || (bVar = this.c) == null || bVar.b().isEmpty()) {
            return;
        }
        List<com.bytedance.android.livesdk.gift.doodle.d_.a> b = this.c.b();
        if (this.s <= this.r) {
            a(canvas, b);
        } else {
            b(canvas, b);
        }
        long j = this.s + 20;
        this.s = j;
        if (j < this.p) {
            postInvalidateDelayed(20L);
        } else {
            this.u = true;
            f();
        }
    }

    private void a(Canvas canvas, List<com.bytedance.android.livesdk.gift.doodle.d_.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.w = list2.size();
        for (int i = 0; i < this.w; i++) {
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.f.get(((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).c()), Bitmap.class, "com.byted.broadcast.lite");
            this.E = bitmap;
            if (bitmap != null) {
                if (((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).d() > this.s) {
                    return;
                }
                this.x = ((this.h * (((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).a() - this.l)) / this.c.c()) + this.j;
                this.y = ((this.i * (((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).b() - this.m)) / this.c.d()) + this.k;
                this.z = this.x - (this.E.getWidth() / 2);
                this.A = this.y - (this.E.getHeight() / 2);
                this.B = a(this.E.getWidth(), this.E.getHeight()) * 0.9f;
                this.C = NormalGiftView.ALPHA_255;
                if (!((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).e()) {
                    long d = this.s - ((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).d();
                    this.F = d;
                    if (d > 60) {
                        ((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).a(true);
                    } else {
                        this.B = (((float) d) / 60.0f) * this.B;
                        this.C = (int) ((((float) d) / 60.0f) * 255.0f);
                    }
                }
                Matrix matrix = this.D;
                float f = this.B;
                matrix.setScale(f, f, this.E.getWidth() / 2, this.E.getHeight() / 2);
                this.D.postTranslate(this.z, this.A);
                this.g.setAlpha(this.C);
                canvas.drawBitmap(this.E, this.D, this.g);
            }
        }
    }

    private void b(Canvas canvas, List<com.bytedance.android.livesdk.gift.doodle.d_.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.doodle.c_.a aVar = this.t;
        if (aVar != null && !this.v) {
            aVar.a(300L);
            this.v = true;
        }
        this.w = list2.size();
        for (int i = 0; i < this.w; i++) {
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.f.get(((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).c()), Bitmap.class, "com.byted.broadcast.lite");
            this.E = bitmap;
            if (bitmap != null) {
                this.x = ((this.h * (((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).a() - this.l)) / this.c.c()) + this.j;
                this.y = ((this.i * (((com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite")).b() - this.m)) / this.c.d()) + this.k;
                this.z = this.x - (this.E.getWidth() / 2);
                this.A = this.y - (this.E.getHeight() / 2);
                this.F = this.p - this.s;
                float a2 = a(this.E.getWidth(), this.E.getHeight()) * 0.9f;
                this.B = a2;
                long j = this.F;
                float f = a2 + ((1.0f - (((float) j) / 300.0f)) * 0.5f);
                this.B = f;
                this.C = (int) ((((float) j) / 300.0f) * 255.0f);
                this.D.setScale(f, f, this.E.getWidth() / 2, this.E.getHeight() / 2);
                this.D.postTranslate(this.z, this.A);
                this.g.setAlpha(this.C);
                canvas.drawBitmap(this.E, this.D, this.g);
            }
        }
    }

    private void b(Canvas canvas) {
        if (this.d.isEmpty()) {
            return;
        }
        int drawPointNum = getDrawPointNum();
        for (int i = 0; i < drawPointNum; i++) {
            com.bytedance.android.livesdk.gift.doodle.d_.a aVar = (com.bytedance.android.livesdk.gift.doodle.d_.a) ZeusTransformUtils.preCheckCast(this.d.get(i), com.bytedance.android.livesdk.gift.doodle.d_.a.class, "com.byted.broadcast.lite");
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.f.get(aVar.c()), Bitmap.class, "com.byted.broadcast.lite");
            if (bitmap != null) {
                int a2 = aVar.a() - (bitmap.getWidth() / 2);
                int b = aVar.b() - (bitmap.getHeight() / 2);
                float a3 = a(bitmap.getWidth(), bitmap.getHeight()) * 0.9f;
                this.B = a3;
                this.D.setScale(a3, a3, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
                this.D.postTranslate(a2, b);
                canvas.drawBitmap(bitmap, this.D, this.g);
            }
        }
    }

    public void d() {
        this.u = true;
    }

    private void f() {
        this.c = null;
        com.bytedance.android.livesdk.gift.doodle.c_.a aVar = this.t;
        if (aVar != null) {
            aVar.a();
        }
    }

    private float a(int i, int i2) {
        return this.b / Math.max(i, i2);
    }
}
