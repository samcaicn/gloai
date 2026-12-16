package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ForegroundLinearLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends LinearLayoutCompat {
    protected boolean a;
    boolean b;
    private Drawable c;
    private final Rect d;
    private final Rect e;
    private int f;

    public e(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            r2 = r9
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Class<android.util.AttributeSet> r9 = android.util.AttributeSet.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r9, r1)
            r3 = r9
            android.util.AttributeSet r3 = (android.util.AttributeSet) r3
            r8.<init>(r2, r3, r11)
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            r8.d = r9
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            r8.e = r9
            r9 = 119(0x77, float:1.67E-43)
            r8.f = r9
            r9 = 1
            r8.a = r9
            r10 = 0
            r8.b = r10
            int[] r4 = com.byted.broadcast.lite.R.styleable.ForegroundLinearLayout
            int[] r7 = new int[r10]
            r6 = 0
            r5 = r11
            android.content.res.TypedArray r10 = com.google.android.material.internal.g.a(r2, r3, r4, r5, r6, r7)
            int r11 = com.byted.broadcast.lite.R.styleable.ForegroundLinearLayout_android_foregroundGravity
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "ForegroundLinearLayout_android_foregroundGravity"
            int r11 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r11, r0, r1)
            int r1 = r8.f
            int r11 = r10.getInt(r11, r1)
            r8.f = r11
            int r11 = com.byted.broadcast.lite.R.styleable.ForegroundLinearLayout_android_foreground
            java.lang.String r1 = "ForegroundLinearLayout_android_foreground"
            int r11 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r11, r0, r1)
            android.graphics.drawable.Drawable r11 = r10.getDrawable(r11)
            if (r11 == 0) goto L5c
            r8.setForeground(r11)
        L5c:
            int r11 = com.byted.broadcast.lite.R.styleable.ForegroundLinearLayout_foregroundInsidePadding
            java.lang.String r1 = "ForegroundLinearLayout_foregroundInsidePadding"
            int r11 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r11, r0, r1)
            boolean r9 = r10.getBoolean(r11, r9)
            r8.a = r9
            r10.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.e.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public int getForegroundGravity() {
        return this.f;
    }

    public void setForegroundGravity(int i) {
        if (this.f != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f = i;
            if (i == 119 && this.c != null) {
                this.c.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.c;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.c;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.c.setState(getDrawableState());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.c;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.c);
            }
            this.c = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    public Drawable getForeground() {
        return this.c;
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b = z | this.b;
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = true;
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.c;
        if (drawable != null) {
            if (this.b) {
                this.b = false;
                Rect rect = this.d;
                Rect rect2 = this.e;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.a) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }
}
