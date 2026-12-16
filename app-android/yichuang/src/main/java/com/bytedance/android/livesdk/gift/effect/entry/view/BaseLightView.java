package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BaseLightView extends View {
    private boolean a;
    private boolean b;
    private Matrix c;
    private float d;
    private Shader e;
    private Shader f;
    private ComposeShader g;
    private Matrix h;
    private Paint i;
    private Paint j;
    private Canvas k;
    private RectF l;
    private Bitmap m;
    private float n;
    private float o;

    public BaseLightView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public BaseLightView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        b();
    }

    private void b() {
        Paint paint = new Paint();
        this.i = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.j = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.c = new Matrix();
        Matrix matrix = new Matrix();
        this.h = matrix;
        matrix.setTranslate(1.0f, 0.0f);
        this.n = getWidth();
        this.o = getHeight();
        this.l = new RectF(0.0f, 0.0f, this.n, this.o);
    }

    private void c() {
        int color = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_light_white, "color", "ttlive_user_enter_light_white"));
        int color2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_mask_alpha_ff, "color", "ttlive_user_enter_mask_alpha_ff"));
        int color3 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_mask_alpha_00, "color", "ttlive_user_enter_mask_alpha_00"));
        this.l = new RectF(0.0f, 0.0f, this.n, this.o);
        this.c = new Matrix();
        this.d = this.n;
        this.e = new LinearGradient(0.0f, 0.0f, this.n, this.o, color, color, Shader.TileMode.CLAMP);
        this.f = new LinearGradient(0.0f, 0.0f, 60.0f, 14.0f, new int[]{color3, color2, color2, color3}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        this.g = new ComposeShader(this.e, this.f, PorterDuff.Mode.DST_ATOP);
        this.m = Bitmap.createBitmap((int) this.n, (int) this.o, Bitmap.Config.ARGB_8888);
        this.k = new Canvas(this.m);
        this.e.setLocalMatrix(this.h);
        this.f.setLocalMatrix(this.h);
        this.g.setLocalMatrix(this.h);
    }

    public void a() {
        this.b = true;
        c();
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.n = View.MeasureSpec.getSize(i);
        this.o = View.MeasureSpec.getSize(i2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.a && this.b) {
            a(canvas);
        }
    }

    private void a(Canvas canvas) {
        this.k.drawPaint(this.j);
        float f = this.d - 30.0f;
        this.d = f;
        this.c.setTranslate(f, 0.0f);
        this.f.setLocalMatrix(this.c);
        ComposeShader composeShader = new ComposeShader(this.e, this.f, PorterDuff.Mode.DST_ATOP);
        this.g = composeShader;
        composeShader.setLocalMatrix(this.h);
        this.i.setShader(this.g);
        this.k.drawRoundRect(this.l, 10.0f, 10.0f, this.i);
        this.i.setAlpha(128);
        canvas.drawBitmap(this.m, 0.0f, 0.0f, this.i);
        float f2 = this.d;
        float f3 = this.n;
        if (f2 <= (-f3) / 2.0f) {
            this.b = false;
        }
        if (f2 > (-f3) / 2.0f) {
            postInvalidateDelayed(20L);
        }
    }
}
