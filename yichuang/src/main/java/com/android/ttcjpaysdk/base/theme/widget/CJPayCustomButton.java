package com.android.ttcjpaysdk.base.theme.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayFakeBoldUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayCustomButton extends AppCompatTextView {
    private Context mContext;
    private int mCorner;
    private float mDisableAlpha;
    private int mDisableEndBgColor;
    private int mDisableStartBgColor;
    private int mDisableTextColor;
    private int mEndBackgroundColor;
    private GradientDrawable mGradientDrawable;
    private int mStartBackgroundColor;
    private int mTextColor;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCustomButton(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            java.lang.String r0 = "#FE2C55"
            int r1 = android.graphics.Color.parseColor(r0)
            r2.mStartBackgroundColor = r1
            int r0 = android.graphics.Color.parseColor(r0)
            r2.mEndBackgroundColor = r0
            java.lang.String r0 = "#ffffff"
            int r1 = android.graphics.Color.parseColor(r0)
            r2.mTextColor = r1
            int r0 = android.graphics.Color.parseColor(r0)
            r2.mDisableTextColor = r0
            r0 = 5
            r2.mCorner = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r2.mDisableAlpha = r0
            r0 = -1
            r2.mDisableStartBgColor = r0
            r2.mDisableEndBgColor = r0
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCustomButton(android.content.Context r3, android.util.AttributeSet r4) {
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
            java.lang.String r4 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r4)
            r2.mStartBackgroundColor = r0
            int r4 = android.graphics.Color.parseColor(r4)
            r2.mEndBackgroundColor = r4
            java.lang.String r4 = "#ffffff"
            int r0 = android.graphics.Color.parseColor(r4)
            r2.mTextColor = r0
            int r4 = android.graphics.Color.parseColor(r4)
            r2.mDisableTextColor = r4
            r4 = 5
            r2.mCorner = r4
            r4 = 1056964608(0x3f000000, float:0.5)
            r2.mDisableAlpha = r4
            r4 = -1
            r2.mDisableStartBgColor = r4
            r2.mDisableEndBgColor = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCustomButton(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            java.lang.String r4 = "#FE2C55"
            int r5 = android.graphics.Color.parseColor(r4)
            r2.mStartBackgroundColor = r5
            int r4 = android.graphics.Color.parseColor(r4)
            r2.mEndBackgroundColor = r4
            java.lang.String r4 = "#ffffff"
            int r5 = android.graphics.Color.parseColor(r4)
            r2.mTextColor = r5
            int r4 = android.graphics.Color.parseColor(r4)
            r2.mDisableTextColor = r4
            r4 = 5
            r2.mCorner = r4
            r4 = 1056964608(0x3f000000, float:0.5)
            r2.mDisableAlpha = r4
            r4 = -1
            r2.mDisableStartBgColor = r4
            r2.mDisableEndBgColor = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void initColor() {
        try {
            CJPayThemeManager.ButtonInfo buttonInfo = CJPayThemeManager.getInstance().getThemeInfo().buttonInfo;
            this.mStartBackgroundColor = Color.parseColor(buttonInfo.startBgColor);
            this.mEndBackgroundColor = Color.parseColor(buttonInfo.endBgColor);
        } catch (Exception unused) {
        }
        try {
            this.mTextColor = Color.parseColor(CJPayThemeManager.getInstance().getThemeInfo().buttonInfo.textColor);
        } catch (Exception unused2) {
        }
        try {
            this.mCorner = Integer.parseInt(CJPayThemeManager.getInstance().getThemeInfo().buttonInfo.corner);
        } catch (Exception unused3) {
        }
        try {
            CJPayThemeManager.ButtonInfo buttonInfo2 = CJPayThemeManager.getInstance().getThemeInfo().buttonInfo;
            this.mDisableStartBgColor = Color.parseColor(buttonInfo2.disableStartBgColor);
            this.mDisableEndBgColor = Color.parseColor(buttonInfo2.disableEndBgColor);
        } catch (Exception unused4) {
        }
        try {
            this.mDisableAlpha = (float) CJPayThemeManager.getInstance().getThemeInfo().buttonInfo.disableAlpha;
        } catch (Exception unused5) {
        }
        try {
            this.mDisableTextColor = getColorWithAlpha(this.mDisableAlpha, this.mTextColor);
        } catch (Exception unused6) {
        }
    }

    private void initView(Context context) {
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        initColor();
        setTextColor(this.mTextColor);
        this.mGradientDrawable = createDrawable(this.mStartBackgroundColor, this.mEndBackgroundColor, this.mCorner);
        if (Build.VERSION.SDK_INT < 16) {
            setBackgroundDrawable(this.mGradientDrawable);
        } else {
            setBackground(this.mGradientDrawable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        CJPayFakeBoldUtils.fakeBold(this, 0.75f);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            this.mGradientDrawable = createDrawable(this.mStartBackgroundColor, this.mEndBackgroundColor, this.mCorner);
            setTextColor(this.mTextColor);
        } else {
            setTextColor(this.mDisableTextColor);
            int i = this.mDisableStartBgColor;
            if (i == -1 && this.mDisableEndBgColor == -1) {
                this.mGradientDrawable = createDrawable(getColorWithAlpha(this.mDisableAlpha, this.mStartBackgroundColor), getColorWithAlpha(this.mDisableAlpha, this.mEndBackgroundColor), this.mCorner);
            } else {
                this.mGradientDrawable = createDrawable(i, this.mDisableEndBgColor, this.mCorner);
            }
        }
        if (Build.VERSION.SDK_INT < 16) {
            setBackgroundDrawable(this.mGradientDrawable);
        } else {
            setBackground(this.mGradientDrawable);
        }
    }

    private int getColorWithAlpha(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255.0f))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }

    private GradientDrawable createDrawable(int i, int i2, int i3) {
        float dipToPX = CJPayBasicUtils.dipToPX(this.mContext, i3);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{i, i2});
        gradientDrawable.setCornerRadii(new float[]{dipToPX, dipToPX, dipToPX, dipToPX, dipToPX, dipToPX, dipToPX, dipToPX});
        return gradientDrawable;
    }
}
