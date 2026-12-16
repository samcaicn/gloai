package com.android.ttcjpaysdk.base.theme.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayFingerPrintIconView extends FrameLayout {
    private int mBackgroundColor;
    private int mGrayCircleSize;
    private View mIconGrayCircleBgView;
    private int mIconSize;
    private ImageView mIconView;
    private boolean mWithGrayCircleBg;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFingerPrintIconView(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            r3.<init>(r4)
            java.lang.String r0 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r0)
            r3.mBackgroundColor = r0
            r0 = 0
            r3.mWithGrayCircleBg = r0
            android.content.Context r0 = r3.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r2 = 1118830592(0x42b00000, float:88.0)
            int r0 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r0, r2)
            r3.mGrayCircleSize = r0
            android.content.Context r0 = r3.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 1114636288(0x42700000, float:60.0)
            int r0 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r0, r1)
            r3.mIconSize = r0
            r0 = 0
            r3.initView(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayFingerPrintIconView.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFingerPrintIconView(android.content.Context r9, android.util.AttributeSet r10) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            android.content.Context r9 = (android.content.Context) r9
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.util.AttributeSet r10 = (android.util.AttributeSet) r10
            r8.<init>(r9, r10)
            java.lang.String r0 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r0)
            r8.mBackgroundColor = r0
            r0 = 0
            r8.mWithGrayCircleBg = r0
            android.content.Context r2 = r8.getContext()
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r1)
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            android.content.Context r2 = (android.content.Context) r2
            r3 = 1118830592(0x42b00000, float:88.0)
            int r2 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r2, r3)
            r8.mGrayCircleSize = r2
            android.content.Context r2 = r8.getContext()
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r1)
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            android.content.Context r2 = (android.content.Context) r2
            r4 = 1114636288(0x42700000, float:60.0)
            int r2 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r2, r4)
            r8.mIconSize = r2
            int[] r2 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView
            android.content.res.TypedArray r2 = r9.obtainStyledAttributes(r10, r2)
            int r5 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView_CJPayWithGrayCircleBg
            java.lang.String r6 = "styleable"
            java.lang.String r7 = "CJPayFingerprintIconView_CJPayWithGrayCircleBg"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r7)
            boolean r0 = r2.getBoolean(r5, r0)
            r8.mWithGrayCircleBg = r0
            int r0 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView_CJPayGrayCircleSize
            java.lang.String r5 = "CJPayFingerprintIconView_CJPayGrayCircleSize"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r6, r5)
            android.content.Context r5 = r8.getContext()
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r7, r1)
            android.content.Context r5 = (android.content.Context) r5
            int r3 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r5, r3)
            float r3 = (float) r3
            float r0 = r2.getDimension(r0, r3)
            int r0 = (int) r0
            r8.mGrayCircleSize = r0
            int r0 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView_CJPayIconSize
            java.lang.String r3 = "CJPayFingerprintIconView_CJPayIconSize"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r6, r3)
            boolean r3 = r8.mWithGrayCircleBg
            if (r3 == 0) goto Lae
            android.content.Context r3 = r8.getContext()
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.content.Context r1 = (android.content.Context) r1
            r3 = 1113063424(0x42580000, float:54.0)
            int r1 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r1, r3)
            goto Lc2
        Lae:
            android.content.Context r3 = r8.getContext()
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            android.content.Context r1 = (android.content.Context) r1
            int r1 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r1, r4)
        Lc2:
            float r1 = (float) r1
            float r0 = r2.getDimension(r0, r1)
            int r0 = (int) r0
            r8.mIconSize = r0
            r8.initView(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayFingerPrintIconView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFingerPrintIconView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.content.Context r8 = (android.content.Context) r8
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            android.util.AttributeSet r9 = (android.util.AttributeSet) r9
            r7.<init>(r8, r9, r10)
            java.lang.String r10 = "#FE2C55"
            int r10 = android.graphics.Color.parseColor(r10)
            r7.mBackgroundColor = r10
            r10 = 0
            r7.mWithGrayCircleBg = r10
            android.content.Context r0 = r7.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            r2 = 1118830592(0x42b00000, float:88.0)
            int r0 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r0, r2)
            r7.mGrayCircleSize = r0
            android.content.Context r0 = r7.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            android.content.Context r0 = (android.content.Context) r0
            r3 = 1114636288(0x42700000, float:60.0)
            int r0 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r0, r3)
            r7.mIconSize = r0
            int[] r0 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView
            android.content.res.TypedArray r0 = r8.obtainStyledAttributes(r9, r0)
            int r4 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView_CJPayWithGrayCircleBg
            java.lang.String r5 = "styleable"
            java.lang.String r6 = "CJPayFingerprintIconView_CJPayWithGrayCircleBg"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r6)
            boolean r10 = r0.getBoolean(r4, r10)
            r7.mWithGrayCircleBg = r10
            int r10 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView_CJPayGrayCircleSize
            java.lang.String r4 = "CJPayFingerprintIconView_CJPayGrayCircleSize"
            int r10 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r10, r5, r4)
            android.content.Context r4 = r7.getContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r6, r1)
            android.content.Context r4 = (android.content.Context) r4
            int r2 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r4, r2)
            float r2 = (float) r2
            float r10 = r0.getDimension(r10, r2)
            int r10 = (int) r10
            r7.mGrayCircleSize = r10
            int r10 = com.byted.broadcast.lite.R.styleable.CJPayFingerprintIconView_CJPayIconSize
            java.lang.String r2 = "CJPayFingerprintIconView_CJPayIconSize"
            int r10 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r10, r5, r2)
            boolean r2 = r7.mWithGrayCircleBg
            if (r2 == 0) goto Lae
            android.content.Context r2 = r7.getContext()
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r1)
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            android.content.Context r1 = (android.content.Context) r1
            r2 = 1113063424(0x42580000, float:54.0)
            int r1 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r1, r2)
            goto Lc2
        Lae:
            android.content.Context r2 = r7.getContext()
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r1)
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            android.content.Context r1 = (android.content.Context) r1
            int r1 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.dipToPX(r1, r3)
        Lc2:
            float r1 = (float) r1
            float r10 = r0.getDimension(r10, r1)
            int r10 = (int) r10
            r7.mIconSize = r10
            r7.initView(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayFingerPrintIconView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void initView(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_fingerprint_icon_layout, "layout", "cj_pay_view_fingerprint_icon_layout"), this, "com.byted.broadcast.lite");
        this.mIconGrayCircleBgView = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_fingerprint_icon_bg, "id", "cj_pay_fingerprint_icon_bg"));
        this.mIconView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_fingerprint_icon, "id", "cj_pay_fingerprint_icon")), ImageView.class, "com.byted.broadcast.lite");
        drawView();
    }

    public void updateViewAttributes(boolean z, int i, int i2) {
        this.mWithGrayCircleBg = z;
        this.mGrayCircleSize = i;
        this.mIconSize = i2;
        drawView();
    }

    private void drawView() {
        this.mIconView.getLayoutParams().width = this.mIconSize;
        this.mIconView.getLayoutParams().height = this.mIconSize;
        if (this.mWithGrayCircleBg) {
            this.mIconGrayCircleBgView.setVisibility(0);
            this.mIconGrayCircleBgView.getLayoutParams().height = this.mGrayCircleSize;
            this.mIconGrayCircleBgView.getLayoutParams().width = this.mGrayCircleSize;
            this.mIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_fingerprint_gray, "drawable", "cj_pay_icon_fingerprint_gray"));
        } else {
            this.mIconGrayCircleBgView.setVisibility(8);
            this.mIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_fingerprint_white, "drawable", "cj_pay_icon_fingerprint_white"));
        }
        try {
            this.mBackgroundColor = Color.parseColor(CJPayThemeManager.getInstance().getThemeInfo().buttonInfo.startBgColor);
        } catch (Exception unused) {
        }
        this.mIconView.setBackgroundColor(this.mBackgroundColor);
    }
}
