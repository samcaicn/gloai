package com.bytedance.android.live.liveinteract.widget.widget;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.live.liveinteract.pk.utils.RoundRectBuilder;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.an;
import com.bytedance.android.livesdk.model.PkAtmosphereSupportConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class PKProgressBar extends View {
    public boolean a;
    private int b;
    private int c;
    private float d;
    private final Paint e;
    private int f;
    private int g;
    private int h;
    private int i;
    private RectF j;
    private RectF k;
    private int l;
    private int m;
    private int n;
    private int o;
    private ValueAnimator p;
    private a q;
    private boolean r;
    private boolean s;
    private com.bytedance.android.live.linkpk.c t;
    private boolean u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(float f);

        void a(int i, int i2);

        void b(float f);
    }

    public void setOnProgressChangeListner(a aVar) {
        this.q = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void setIsAnchor(boolean z) {
        this.r = z;
    }

    public PKProgressBar(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), R.attr.seekBarStyle);
    }

    public PKProgressBar(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.s = true;
        this.u = b();
        this.b = Color.parseColor("#FB6844");
        this.c = Color.parseColor("#359FF2");
        this.f = Color.parseColor("#7D0044");
        this.g = Color.parseColor("#0A1276");
        this.i = 0;
        this.h = 0;
        this.d = 0.5f;
        this.l = Color.parseColor("#fd2d55");
        this.m = Color.parseColor("#ff3ce3");
        this.n = Color.parseColor("#7ddeff");
        this.o = Color.parseColor("#606bff");
        Paint paint = new Paint();
        this.e = paint;
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setStyle(Paint.Style.FILL);
        paint.setDither(true);
        paint.setAntiAlias(true);
        this.j = new RectF(0.0f, 0.0f, this.d * getWidth(), getHeight());
        this.k = new RectF(this.d * getWidth(), 0.0f, getWidth(), getHeight());
        this.t = com.bytedance.android.live.linkpk.c.h();
    }

    private Path getClipPath() {
        float leftPaddingOffset = getLeftPaddingOffset();
        float topPaddingOffset = getTopPaddingOffset();
        float rightPaddingOffset = getRightPaddingOffset();
        float width = (getWidth() - leftPaddingOffset) - rightPaddingOffset;
        float height = (getHeight() - topPaddingOffset) - getBottomPaddingOffset();
        Path path = new Path();
        path.moveTo(leftPaddingOffset, topPaddingOffset);
        float f = width + leftPaddingOffset;
        path.lineTo(f, topPaddingOffset);
        float f2 = height + topPaddingOffset;
        path.lineTo(f, f2);
        path.lineTo(leftPaddingOffset, f2);
        path.lineTo(leftPaddingOffset, topPaddingOffset);
        path.close();
        return path;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float width;
        an anVar;
        super.onDraw(canvas);
        if (this.u) {
            width = (this.d * (getWidth() - com.bytedance.android.live.core.utils.an.a(60.0f))) + com.bytedance.android.live.core.utils.an.a(30.0f);
        } else {
            width = this.d * getWidth();
        }
        this.j.right = width;
        this.j.bottom = getHeight();
        this.k.left = width;
        this.k.bottom = getHeight();
        this.k.right = getWidth();
        long j = this.t.q;
        if (j != 0 && LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue() != null && ((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey(Long.valueOf(j)) && (anVar = (an) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE.getValue(), Map.class, "com.byted.broadcast.lite")).get(Long.valueOf(j)), an.class, "com.byted.broadcast.lite")) != null) {
            if (anVar.h != null && !TextUtils.isEmpty(anVar.h)) {
                try {
                    this.l = Color.parseColor(anVar.h);
                } catch (Exception unused) {
                }
            }
            if (anVar.i != null && !TextUtils.isEmpty(anVar.i)) {
                try {
                    this.m = Color.parseColor(anVar.i);
                } catch (Exception unused2) {
                }
            }
            if (anVar.l != null && !TextUtils.isEmpty(anVar.l)) {
                try {
                    this.f = Color.parseColor(anVar.l);
                } catch (Exception unused3) {
                }
            }
            if (anVar.j != null && !TextUtils.isEmpty(anVar.j)) {
                try {
                    this.n = Color.parseColor(anVar.j);
                } catch (Exception unused4) {
                }
            }
            if (anVar.k != null && !TextUtils.isEmpty(anVar.k)) {
                try {
                    this.o = Color.parseColor(anVar.k);
                } catch (Exception unused5) {
                }
            }
            if (anVar.m != null && !TextUtils.isEmpty(anVar.m)) {
                try {
                    this.g = Color.parseColor(anVar.m);
                } catch (Exception unused6) {
                }
            }
        }
        canvas.clipPath(getClipPath());
        c(canvas, width, (float) j);
        this.q.a(this.f, this.g);
    }

    private void a(Canvas canvas, float f, float f2) {
        this.e.setShader(new LinearGradient(this.j.left, this.j.top, this.j.right, getHeight(), this.l, this.m, Shader.TileMode.MIRROR));
        canvas.drawRect(this.j, this.e);
        this.e.setShader(new LinearGradient(this.k.left, this.k.top, this.k.right, getHeight(), this.n, this.o, Shader.TileMode.MIRROR));
        canvas.drawRect(this.k, this.e);
        this.e.setShader(null);
    }

    private void b(Canvas canvas, float f, float f2) {
        if (this.s) {
            this.e.setShader(new LinearGradient(this.j.left, this.j.top, this.j.right, getHeight(), this.l, this.m, Shader.TileMode.MIRROR));
            canvas.drawRect(this.j, this.e);
            this.e.setShader(new LinearGradient(this.k.left, this.k.top, this.k.right, getHeight(), this.n, this.o, Shader.TileMode.MIRROR));
            canvas.drawRect(this.k, this.e);
            this.e.setShader(null);
            return;
        }
        if (this.a) {
            this.e.setShader(new LinearGradient(this.k.left, this.k.top, this.k.right, getHeight(), this.n, this.o, Shader.TileMode.MIRROR));
            canvas.drawRect(this.k, this.e);
            this.e.setShader(new LinearGradient(this.j.left, this.j.top, this.j.right, getHeight(), this.l, this.m, Shader.TileMode.MIRROR));
            canvas.drawPath(RoundRectBuilder.a.a(0.0f, 0.0f, f + com.bytedance.android.live.core.utils.an.a(7.0f), getHeight(), 24.0f, 24.0f, false, true, true, false), this.e);
        } else {
            this.e.setShader(new LinearGradient(this.j.left, this.j.top, this.j.right, getHeight(), this.l, this.m, Shader.TileMode.MIRROR));
            canvas.drawRect(this.j, this.e);
            this.e.setShader(new LinearGradient(this.k.left, this.k.top, this.k.right, getHeight(), this.n, this.o, Shader.TileMode.MIRROR));
            canvas.drawPath(RoundRectBuilder.a.a(f - com.bytedance.android.live.core.utils.an.a(7.0f), 0.0f, getWidth(), getHeight(), 15.0f, 15.0f, true, false, false, true), this.e);
        }
        this.e.setShader(null);
    }

    private void c(Canvas canvas, float f, float f2) {
        if (this.u) {
            b(canvas, f, f2);
        } else {
            a(canvas, f, f2);
        }
    }

    private boolean b() {
        return (!this.r && ((PkAtmosphereSupportConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_SUPPORT_ATMOSPHERE.getValue(), PkAtmosphereSupportConfig.class, "com.byted.broadcast.lite")).getA()) || (this.r && ((PkAtmosphereSupportConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_SUPPORT_ATMOSPHERE.getValue(), PkAtmosphereSupportConfig.class, "com.byted.broadcast.lite")).getB());
    }

    public void setLeftValue(int i) {
        this.s = false;
        this.h = i;
        if (this.i + i == 0) {
            this.s = true;
            setProgress(0.5f);
        } else {
            setProgress(i / (i + r0));
        }
    }

    public void setRightValue(int i) {
        this.s = false;
        this.i = i;
        int i2 = this.h;
        if (i + i2 == 0) {
            this.s = true;
            setProgress(0.5f);
        } else {
            setProgress(i2 / (i2 + i));
        }
    }

    private void setProgress(float f) {
        this.q.a(f);
        float f2 = this.d;
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.p.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.p = ofFloat;
        ofFloat.setDuration(300L);
        this.p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.liveinteract.widget.widget.-$$Lambda$PKProgressBar$Fk9pGZkChEBR11xIuEcCkBjsc9I
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                PKProgressBar.this.a(valueAnimator2);
            }
        });
        this.p.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        this.d = floatValue;
        a aVar = this.q;
        if (aVar != null) {
            aVar.b(floatValue);
        }
        invalidate();
    }

    public int getLeftValue() {
        return this.h;
    }

    public int getRightValue() {
        return this.i;
    }

    public void a() {
        this.h = 0;
        this.i = 0;
        this.d = 0.5f;
        this.s = true;
        invalidate();
    }
}
