package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.ColorUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserEnterLevelView extends FrameLayout implements com.bytedance.android.livesdk.gift.effect.a.a {
    private b a;
    private Bitmap b;
    private float c;
    private Matrix d;
    private Shader e;
    private RectF f;
    private Shader g;
    private Shader h;
    private ComposeShader i;
    private Bitmap j;
    private Canvas k;
    private Matrix l;
    private float m;
    private Matrix n;
    private Paint o;
    private Paint p;
    private Paint q;
    private float r;
    private float s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private boolean y;
    private boolean z;

    public UserEnterLevelView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UserEnterLevelView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r4 = 0
            r2.t = r4
            r2.u = r4
            r2.v = r4
            r2.w = r4
            r4 = 1
            r2.y = r4
            r2.z = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.effect.entry.view.UserEnterLevelView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setEnableShader(boolean z) {
        this.y = z;
    }

    public void setEnableBitmap(boolean z) {
        this.z = z;
    }

    private void a(Context context) {
        b bVar = new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.a = bVar;
        bVar.setDrawingCacheListener(this);
        this.b = com.bytedance.android.livesdk.gift.effect.c.a.a.a(this.a);
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.p = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.q = paint3;
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Matrix matrix = new Matrix();
        this.n = matrix;
        matrix.setTranslate(1.0f, 0.0f);
        setWillNotDraw(false);
    }

    public void setUI(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        this.x = aVar.i();
        this.a.setUI(aVar);
        this.b = com.bytedance.android.livesdk.gift.effect.c.a.a.a(this.a);
        this.r = this.a.getWidth();
        this.s = this.a.getHeight();
        invalidate();
    }

    public void a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar, int i, int i2, CharSequence charSequence, int i3, int i4) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (aVar == null || this.a == null) {
            return;
        }
        this.x = aVar.i();
        this.a.a(aVar, i, i2, charSequence2, i3, i4);
        this.b = com.bytedance.android.livesdk.gift.effect.c.a.a.a(this.a);
        this.r = this.a.getWidth();
        this.s = this.a.getHeight();
        invalidate();
    }

    public void a(CharSequence charSequence, ImageModel imageModel, ImageModel imageModel2) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (this.a == null || TextUtils.isEmpty(charSequence2) || imageModel2 == null) {
            return;
        }
        this.a.a(charSequence2, imageModel, imageModel2);
        this.b = com.bytedance.android.livesdk.gift.effect.c.a.a.a(this.a);
        this.r = this.a.getWidth();
        this.s = this.a.getHeight();
        addView(this.a);
    }

    public void a() {
        if (this.x == 2) {
            a(this.r, this.s);
        } else {
            c();
        }
        invalidate();
    }

    private void a(float f, float f2) {
        if (this.v) {
            return;
        }
        this.v = true;
        this.d = new Matrix();
        this.c = (this.t ? f : -f) * 3.0f;
        int color = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_gold, "color", "ttlive_user_enter_text_color_gold"));
        this.f = new RectF(0.0f, 0.0f, f, f2);
        float f3 = f * 4.0f;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f3, 0.0f, ColorUtils.setAlphaComponent(color, NormalGiftView.ALPHA_180), ColorUtils.setAlphaComponent(color, NormalGiftView.ALPHA_180), Shader.TileMode.CLAMP);
        Bitmap createBitmap = Bitmap.createBitmap((int) f3, (int) f2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.e = new BitmapShader(createBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        float f4 = f / 4.0f;
        float f5 = f2 / 4.0f;
        float dimension = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_line_width, "dimen", "ttlive_user_enter_line_width"));
        float dimension2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_line_height, "dimen", "ttlive_user_enter_line_height"));
        float f6 = f4 * 2.0f;
        float f7 = f5 * 2.0f;
        float f8 = f6 + dimension;
        float f9 = f4 * 1.0f;
        float f10 = f5 * 3.0f;
        float f11 = 0.0f * f4;
        float f12 = f11 + dimension;
        float f13 = f4 * 3.0f;
        float f14 = f5 * 1.0f;
        float f15 = dimension + f13;
        float f16 = f * 2.0f;
        float f17 = f * 3.0f;
        canvas.drawPaint(this.q);
        this.p.setShader(linearGradient);
        this.p.setStrokeWidth(dimension2);
        canvas.drawLines(new float[]{f6, f7, f8, f7, f9, f10, f9 + dimension, f10, f11 + f, f7, f12 + f, f7, f6 + f, f10, f8 + f, f10, f13 + f, f14, f15 + f, f14, f11 + f16, f10, f12 + f16, f10, f13 + f16, f14, f16 + f15, f14, f11 + f17, f10, f12 + f17, f10, f13 + f17, f14, f15 + f17, f14}, this.p);
        this.e.setLocalMatrix(this.n);
    }

    private void c() {
        if (this.w) {
            return;
        }
        this.w = true;
        int color = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_light_white, "color", "ttlive_user_enter_light_white"));
        int color2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_mask_alpha_ff, "color", "ttlive_user_enter_mask_alpha_ff"));
        int color3 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_mask_alpha_00, "color", "ttlive_user_enter_mask_alpha_00"));
        this.l = new Matrix();
        this.m = this.t ? this.r : 0.0f;
        this.f = new RectF(0.0f, 0.0f, this.r, this.s);
        this.g = new LinearGradient(0.0f, 0.0f, this.r, this.s, color, color, Shader.TileMode.CLAMP);
        this.h = new LinearGradient(0.0f, 0.0f, 30.0f, 7.0f, new int[]{color3, color2, color3}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.i = new ComposeShader(this.g, this.h, PorterDuff.Mode.DST_ATOP);
        this.j = Bitmap.createBitmap((int) this.r, (int) this.s, Bitmap.Config.ARGB_8888);
        this.k = new Canvas(this.j);
        this.g.setLocalMatrix(this.n);
        this.h.setLocalMatrix(this.n);
        this.i.setLocalMatrix(this.n);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.r = this.a.getWidth();
        float height = this.a.getHeight();
        this.s = height;
        setMeasuredDimension((int) this.r, (int) height);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.u || !this.z) {
            return;
        }
        this.o.reset();
        canvas.drawBitmap(this.b, 0.0f, 0.0f, this.o);
        if (this.y) {
            try {
                if (this.v) {
                    a(canvas);
                } else if (this.w) {
                    b(canvas);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void a(Canvas canvas) {
        if (this.t) {
            this.c -= 60.0f;
        } else {
            this.c += 60.0f;
        }
        this.d.setTranslate(this.c, 0.0f);
        this.e.setLocalMatrix(this.d);
        this.o.setAlpha(240);
        this.o.setShader(this.e);
        canvas.drawRoundRect(this.f, 10.0f, 10.0f, this.o);
        float f = this.c;
        float f2 = this.r;
        if (f >= f2 * 4.0f) {
            this.v = false;
            this.c = -f2;
        }
        if (!this.v || this.c > f2 * 4.0f) {
            return;
        }
        postInvalidateDelayed(20L);
    }

    private void b(Canvas canvas) {
        this.k.drawPaint(this.q);
        if (this.t) {
            this.m -= 30.0f;
        } else {
            this.m += 30.0f;
        }
        this.l.setTranslate(this.m, 0.0f);
        this.h.setLocalMatrix(this.l);
        ComposeShader composeShader = new ComposeShader(this.g, this.h, PorterDuff.Mode.DST_ATOP);
        this.i = composeShader;
        composeShader.setLocalMatrix(this.n);
        this.o.setShader(this.i);
        this.k.drawRoundRect(this.f, 10.0f, 10.0f, this.o);
        this.o.setAlpha(128);
        canvas.drawBitmap(this.j, 0.0f, 0.0f, this.o);
        float f = this.m;
        float f2 = this.r;
        if (f >= f2 * 1.5f) {
            this.w = false;
            this.m = (-f2) / 2.0f;
        }
        if (!this.w || this.m > f2 * 1.5f) {
            return;
        }
        postInvalidateDelayed(20L);
    }

    public void b() {
        this.u = true;
    }

    @Override // com.bytedance.android.livesdk.gift.effect.a.a
    public void updateDrawingCache(View view) {
        this.b = com.bytedance.android.livesdk.gift.effect.c.a.a.a(view);
        requestLayout();
        invalidate();
    }
}
