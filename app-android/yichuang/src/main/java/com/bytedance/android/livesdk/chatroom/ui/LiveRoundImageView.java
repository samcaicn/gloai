package com.bytedance.android.livesdk.chatroom.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveRoundImageView extends AppCompatImageView {
    private int a;
    private int b;
    private int c;
    private int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveRoundImageView(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r4.<init>(r5, r6)
            if (r6 == 0) goto L7d
            int[] r0 = com.byted.broadcast.lite.R.styleable.ttlive_LiveRoundImageView
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r0)
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_LiveRoundImageView_ttlive_radius
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "ttlive_LiveRoundImageView_ttlive_radius"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r1 = 0
            int r6 = r5.getDimensionPixelOffset(r6, r1)
            int r2 = com.byted.broadcast.lite.R.styleable.ttlive_LiveRoundImageView_ttlive_radius_top_left
            java.lang.String r3 = "ttlive_LiveRoundImageView_ttlive_radius_top_left"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            int r2 = r5.getDimensionPixelOffset(r2, r1)
            r4.a = r2
            int r2 = com.byted.broadcast.lite.R.styleable.ttlive_LiveRoundImageView_ttlive_radius_top_right
            java.lang.String r3 = "ttlive_LiveRoundImageView_ttlive_radius_top_right"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            int r2 = r5.getDimensionPixelOffset(r2, r1)
            r4.b = r2
            int r2 = com.byted.broadcast.lite.R.styleable.ttlive_LiveRoundImageView_ttlive_radius_bottom_left
            java.lang.String r3 = "ttlive_LiveRoundImageView_ttlive_radius_bottom_left"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            int r2 = r5.getDimensionPixelOffset(r2, r1)
            r4.c = r2
            int r2 = com.byted.broadcast.lite.R.styleable.ttlive_LiveRoundImageView_ttlive_radius_bottom_right
            java.lang.String r3 = "ttlive_LiveRoundImageView_ttlive_radius_bottom_right"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            int r0 = r5.getDimensionPixelOffset(r0, r1)
            r4.d = r0
            int r1 = r4.a
            if (r1 != 0) goto L6a
            r4.a = r6
        L6a:
            int r1 = r4.b
            if (r1 != 0) goto L70
            r4.b = r6
        L70:
            int r1 = r4.c
            if (r1 != 0) goto L76
            r4.c = r6
        L76:
            if (r0 != 0) goto L7a
            r4.d = r6
        L7a:
            r5.recycle()
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(this.a, this.c) + Math.max(this.b, this.d);
        int max2 = Math.max(this.a, this.b) + Math.max(this.c, this.d);
        if (width >= max && height > max2) {
            Path path = new Path();
            path.moveTo(this.a, 0.0f);
            path.lineTo(width - this.b, 0.0f);
            float f = width;
            path.quadTo(f, 0.0f, f, this.b);
            path.lineTo(f, height - this.d);
            float f2 = height;
            path.quadTo(f, f2, width - this.d, f2);
            path.lineTo(this.c, f2);
            path.quadTo(0.0f, f2, 0.0f, height - this.c);
            path.lineTo(0.0f, this.a);
            path.quadTo(0.0f, 0.0f, this.a, 0.0f);
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }
}
