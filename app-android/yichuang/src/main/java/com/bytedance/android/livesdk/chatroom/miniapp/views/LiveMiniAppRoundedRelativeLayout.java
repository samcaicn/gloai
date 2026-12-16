package com.bytedance.android.livesdk.chatroom.miniapp.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveMiniAppRoundedRelativeLayout extends RelativeLayout {
    private Path a;
    private int b;

    public LiveMiniAppRoundedRelativeLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveMiniAppRoundedRelativeLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r0 = 0
            r2.b = r0
            android.content.res.Resources$Theme r3 = r3.getTheme()
            int[] r1 = com.byted.broadcast.lite.R.styleable.microapp_m_RoundedView
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r1, r5, r0)
            int r4 = com.byted.broadcast.lite.R.styleable.microapp_m_RoundedView_rounded_radius
            java.lang.String r5 = "styleable"
            java.lang.String r1 = "microapp_m_RoundedView_rounded_radius"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r1)
            boolean r4 = r3.hasValue(r4)
            if (r4 == 0) goto L3e
            int r4 = com.byted.broadcast.lite.R.styleable.microapp_m_RoundedView_rounded_radius
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r1)
            int r4 = r3.getDimensionPixelOffset(r4, r0)
            r2.b = r4
        L3e:
            r3.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.miniapp.views.LiveMiniAppRoundedRelativeLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(int i, int i2) {
        if (this.b <= 0 || Build.VERSION.SDK_INT < 21) {
            return;
        }
        setClipToOutline(true);
        setOutlineProvider(new a(this.b, i, i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.b == 0 || Build.VERSION.SDK_INT >= 21) {
            a(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.b == 0 || Build.VERSION.SDK_INT >= 21) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.a == null && this.b > 0) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                Path path = new Path();
                this.a = path;
                RectF rectF = new RectF(0.0f, 0.0f, width, height);
                int i = this.b;
                path.addRoundRect(rectF, new float[]{i, i, i, i, i, i, i, i}, Path.Direction.CW);
            }
        }
        Path path2 = this.a;
        if (path2 != null) {
            canvas.clipPath(path2);
        }
        super.dispatchDraw(canvas);
    }

    public void setBorderRadius(int i) {
        this.b = i;
        invalidate();
    }
}
