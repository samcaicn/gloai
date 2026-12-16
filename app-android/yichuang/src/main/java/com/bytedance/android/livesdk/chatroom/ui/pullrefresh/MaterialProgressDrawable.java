package com.bytedance.android.livesdk.chatroom.ui.pullrefresh;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class MaterialProgressDrawable extends Drawable implements Animatable {
    float b;
    boolean c;
    private final ArrayList<Animation> f;
    private final a g;
    private float h;
    private Resources i;
    private View j;
    private Animation k;
    private double l;
    private double m;
    private final Drawable.Callback n;
    private static final Interpolator d = new LinearInterpolator();
    static final Interpolator a = new FastOutSlowInInterpolator();
    private static final int[] e = {-16777216};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public @interface ProgressDrawableSize {
    }

    private int a(float f, int i, int i2) {
        return ((((i >> 24) & NormalGiftView.ALPHA_255) + ((int) ((((i2 >> 24) & NormalGiftView.ALPHA_255) - r0) * f))) << 24) | ((((i >> 16) & NormalGiftView.ALPHA_255) + ((int) ((((i2 >> 16) & NormalGiftView.ALPHA_255) - r1) * f))) << 16) | ((((i >> 8) & NormalGiftView.ALPHA_255) + ((int) ((((i2 >> 8) & NormalGiftView.ALPHA_255) - r2) * f))) << 8) | ((i & NormalGiftView.ALPHA_255) + ((int) (f * ((i2 & NormalGiftView.ALPHA_255) - r8))));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MaterialProgressDrawable(Context context, View view) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f = new ArrayList<>();
        Drawable.Callback callback = new Drawable.Callback() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.MaterialProgressDrawable.3
            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                MaterialProgressDrawable.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                MaterialProgressDrawable.this.scheduleSelf((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), j);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                MaterialProgressDrawable.this.unscheduleSelf((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
            }
        };
        this.n = callback;
        this.j = view;
        this.i = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        a aVar = new a(callback);
        this.g = aVar;
        aVar.a(e);
        a(1);
        a();
    }

    private void a(double d2, double d3, double d4, double d5, float f, float f2) {
        a aVar = this.g;
        float f3 = this.i.getDisplayMetrics().density;
        double d6 = f3;
        this.l = d2 * d6;
        this.m = d3 * d6;
        aVar.a(((float) d5) * f3);
        aVar.a(d4 * d6);
        aVar.c(0);
        aVar.a(f * f3, f2 * f3);
        aVar.a((int) this.l, (int) this.m);
    }

    public void a(int i) {
        if (i == 0) {
            a(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            a(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }

    public void a(boolean z) {
        this.g.a(z);
    }

    public void a(float f) {
        this.g.e(f);
    }

    public void a(float f, float f2) {
        this.g.b(f);
        this.g.c(f2);
    }

    public void b(float f) {
        this.g.d(f);
    }

    public void b(int i) {
        this.g.a(i);
    }

    public void a(int... iArr) {
        this.g.a(iArr);
        this.g.c(0);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.l;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.h, bounds.exactCenterX(), bounds.exactCenterY());
        this.g.a(canvas, bounds);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.g.d(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.g.c();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.g.a(colorFilter);
    }

    void c(float f) {
        this.h = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ArrayList<Animation> arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animation animation = (Animation) ZeusTransformUtils.preCheckCast(arrayList.get(i), Animation.class, "com.byted.broadcast.lite");
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.k.reset();
        this.g.l();
        if (this.g.i() != this.g.e()) {
            this.c = true;
            this.k.setDuration(666L);
            this.j.startAnimation(this.k);
        } else {
            this.g.c(0);
            this.g.m();
            this.k.setDuration(1332L);
            this.j.startAnimation(this.k);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.j.clearAnimation();
        c(0.0f);
        this.g.a(false);
        this.g.c(0);
        this.g.m();
    }

    float a(a aVar) {
        return (float) Math.toRadians(aVar.d() / (aVar.j() * 6.283185307179586d));
    }

    void a(float f, a aVar) {
        if (f > 0.75f) {
            aVar.b(a((f - 0.75f) / 0.25f, aVar.h(), aVar.a()));
        }
    }

    void b(float f, a aVar) {
        a(f, aVar);
        float floor = (float) (Math.floor(aVar.k() / 0.8f) + 1.0d);
        aVar.b(aVar.f() + (((aVar.g() - a(aVar)) - aVar.f()) * f));
        aVar.c(aVar.g());
        aVar.d(aVar.k() + ((floor - aVar.k()) * f));
    }

    private void a() {
        final a aVar = this.g;
        Animation animation = new Animation() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.MaterialProgressDrawable.1
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                if (MaterialProgressDrawable.this.c) {
                    MaterialProgressDrawable.this.b(f, aVar);
                    return;
                }
                float a2 = MaterialProgressDrawable.this.a(aVar);
                float g = aVar.g();
                float f2 = aVar.f();
                float k = aVar.k();
                MaterialProgressDrawable.this.a(f, aVar);
                if (f <= 0.5f) {
                    aVar.b(f2 + ((0.8f - a2) * MaterialProgressDrawable.a.getInterpolation(f / 0.5f)));
                }
                if (f > 0.5f) {
                    aVar.c(g + ((0.8f - a2) * MaterialProgressDrawable.a.getInterpolation((f - 0.5f) / 0.5f)));
                }
                aVar.d(k + (0.25f * f));
                MaterialProgressDrawable.this.c((f * 216.0f) + ((MaterialProgressDrawable.this.b / 5.0f) * 1080.0f));
            }
        };
        animation.setRepeatCount(-1);
        animation.setRepeatMode(1);
        animation.setInterpolator(d);
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.MaterialProgressDrawable.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
                MaterialProgressDrawable.this.b = 0.0f;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
                aVar.l();
                aVar.b();
                a aVar2 = aVar;
                aVar2.b(aVar2.i());
                if (MaterialProgressDrawable.this.c) {
                    MaterialProgressDrawable.this.c = false;
                    animation2.setDuration(1332L);
                    aVar.a(false);
                } else {
                    MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
                    materialProgressDrawable.b = (materialProgressDrawable.b + 1.0f) % 5.0f;
                }
            }
        });
        this.k = animation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private final RectF a;
        private final Paint b;
        private final Paint c;
        private final Drawable.Callback d;
        private float e;
        private float f;
        private float g;
        private float h;
        private float i;
        private int[] j;
        private int k;
        private float l;
        private float m;
        private float n;
        private boolean o;
        private Path p;
        private float q;
        private double r;
        private int s;
        private int t;
        private int u;
        private final Paint v;
        private int w;
        private int x;

        a(Drawable.Callback callback) {
            Drawable.Callback callback2 = (Drawable.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Drawable.Callback.class, "com.byted.broadcast.lite");
            this.a = new RectF();
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 5.0f;
            this.i = 2.5f;
            this.v = new Paint(1);
            this.d = callback2;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        public void a(int i) {
            this.w = i;
        }

        public void a(float f, float f2) {
            this.s = (int) f;
            this.t = (int) f2;
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.a;
            rectF.set(rect);
            float f = this.i;
            rectF.inset(f, f);
            float f2 = this.e;
            float f3 = this.g;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f + f3) * 360.0f) - f4;
            this.b.setColor(this.x);
            canvas.drawArc(rectF, f4, f5, false, this.b);
            a(canvas, f4, f5, rect);
            if (this.u < 255) {
                this.v.setColor(this.w);
                this.v.setAlpha(NormalGiftView.ALPHA_255 - this.u);
                canvas.drawCircle(rect.exactCenterX(), rect.exactCenterY(), rect.width() / 2, this.v);
            }
        }

        private void a(Canvas canvas, float f, float f2, Rect rect) {
            if (this.o) {
                Path path = this.p;
                if (path == null) {
                    Path path2 = new Path();
                    this.p = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.i) / 2) * this.q;
                float cos = (float) ((this.r * Math.cos(0.0d)) + rect.exactCenterX());
                float sin = (float) ((this.r * Math.sin(0.0d)) + rect.exactCenterY());
                this.p.moveTo(0.0f, 0.0f);
                this.p.lineTo(this.s * this.q, 0.0f);
                Path path3 = this.p;
                float f4 = this.s;
                float f5 = this.q;
                path3.lineTo((f4 * f5) / 2.0f, this.t * f5);
                this.p.offset(cos - f3, sin);
                this.p.close();
                this.c.setColor(this.x);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.p, this.c);
            }
        }

        public void a(int[] iArr) {
            this.j = iArr;
            c(0);
        }

        public void b(int i) {
            this.x = i;
        }

        public void c(int i) {
            this.k = i;
            this.x = this.j[i];
        }

        public int a() {
            return this.j[n()];
        }

        private int n() {
            return (this.k + 1) % this.j.length;
        }

        public void b() {
            c(n());
        }

        public void a(ColorFilter colorFilter) {
            this.b.setColorFilter(colorFilter);
            o();
        }

        public void d(int i) {
            this.u = i;
        }

        public int c() {
            return this.u;
        }

        public void a(float f) {
            this.h = f;
            this.b.setStrokeWidth(f);
            o();
        }

        public float d() {
            return this.h;
        }

        public void b(float f) {
            this.e = f;
            o();
        }

        public float e() {
            return this.e;
        }

        public float f() {
            return this.l;
        }

        public float g() {
            return this.m;
        }

        public int h() {
            return this.j[this.k];
        }

        public void c(float f) {
            this.f = f;
            o();
        }

        public float i() {
            return this.f;
        }

        public void d(float f) {
            this.g = f;
            o();
        }

        public void a(int i, int i2) {
            float min = Math.min(i, i2);
            double d = this.r;
            this.i = (float) ((d <= 0.0d || min < 0.0f) ? Math.ceil(this.h / 2.0f) : (min / 2.0f) - d);
        }

        public void a(double d) {
            this.r = d;
        }

        public double j() {
            return this.r;
        }

        public void a(boolean z) {
            if (this.o != z) {
                this.o = z;
                o();
            }
        }

        public void e(float f) {
            if (f != this.q) {
                this.q = f;
                o();
            }
        }

        public float k() {
            return this.n;
        }

        public void l() {
            this.l = this.e;
            this.m = this.f;
            this.n = this.g;
        }

        public void m() {
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = 0.0f;
            b(0.0f);
            c(0.0f);
            d(0.0f);
        }

        private void o() {
            this.d.invalidateDrawable(null);
        }
    }
}
