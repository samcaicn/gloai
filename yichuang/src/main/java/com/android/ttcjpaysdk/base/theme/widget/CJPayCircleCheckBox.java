package com.android.ttcjpaysdk.base.theme.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayCircleCheckBox extends FrameLayout {
    private Drawable enableBgDrawable;
    private int mBackgroundColor;
    private CheckBox mCheckBox;
    private boolean mIsChecked;
    private boolean mIsIESNewStyle;
    private CompoundButton.OnCheckedChangeListener mOnCheckedChangeListener;
    private View mRootView;
    private Drawable unenableBgDrawable;
    private boolean withCircleWhenUnchecked;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCircleCheckBox(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            java.lang.String r0 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r0)
            r2.mBackgroundColor = r0
            r0 = 0
            r2.withCircleWhenUnchecked = r0
            r2.mIsIESNewStyle = r0
            r2.mIsChecked = r0
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayCircleCheckBox.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCircleCheckBox(android.content.Context r5, android.util.AttributeSet r6) {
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
            java.lang.String r0 = "#FE2C55"
            int r0 = android.graphics.Color.parseColor(r0)
            r4.mBackgroundColor = r0
            r0 = 0
            r4.withCircleWhenUnchecked = r0
            r4.mIsIESNewStyle = r0
            r4.mIsChecked = r0
            int[] r1 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r6, r1)
            int r1 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox_CJPayEnableBgDrawable
            java.lang.String r2 = "styleable"
            java.lang.String r3 = "CJPayCircleCheckBox_CJPayEnableBgDrawable"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            android.graphics.drawable.Drawable r1 = r6.getDrawable(r1)
            r4.enableBgDrawable = r1
            int r1 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox_CJPayUnenbleBgDrawable
            java.lang.String r3 = "CJPayCircleCheckBox_CJPayUnenbleBgDrawable"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            android.graphics.drawable.Drawable r1 = r6.getDrawable(r1)
            r4.unenableBgDrawable = r1
            int r1 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox_CJPayWithCircleWhenUnchecked
            java.lang.String r3 = "CJPayCircleCheckBox_CJPayWithCircleWhenUnchecked"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            boolean r6 = r6.getBoolean(r1, r0)
            r4.withCircleWhenUnchecked = r6
            r4.initView(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayCircleCheckBox.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCircleCheckBox(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            r3.<init>(r4, r5, r6)
            java.lang.String r6 = "#FE2C55"
            int r6 = android.graphics.Color.parseColor(r6)
            r3.mBackgroundColor = r6
            r6 = 0
            r3.withCircleWhenUnchecked = r6
            r3.mIsIESNewStyle = r6
            r3.mIsChecked = r6
            int[] r0 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r0)
            int r0 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox_CJPayEnableBgDrawable
            java.lang.String r1 = "styleable"
            java.lang.String r2 = "CJPayCircleCheckBox_CJPayEnableBgDrawable"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            android.graphics.drawable.Drawable r0 = r5.getDrawable(r0)
            r3.enableBgDrawable = r0
            int r0 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox_CJPayUnenbleBgDrawable
            java.lang.String r2 = "CJPayCircleCheckBox_CJPayUnenbleBgDrawable"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            android.graphics.drawable.Drawable r0 = r5.getDrawable(r0)
            r3.unenableBgDrawable = r0
            int r0 = com.byted.broadcast.lite.R.styleable.CJPayCircleCheckBox_CJPayWithCircleWhenUnchecked
            java.lang.String r2 = "CJPayCircleCheckBox_CJPayWithCircleWhenUnchecked"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            boolean r5 = r5.getBoolean(r0, r6)
            r3.withCircleWhenUnchecked = r5
            r3.initView(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPayCircleCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void initView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            this.mBackgroundColor = Color.parseColor(CJPayThemeManager.getInstance().getThemeInfo().checkBoxInfo.bgColor);
        } catch (Exception unused) {
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.cj_pay_custom_circle_checkbox_layout, "layout", "cj_pay_custom_circle_checkbox_layout"), this, "com.byted.broadcast.lite");
        this.mRootView = inflate;
        CheckBox checkBox = (CheckBox) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_custom_checkbox, "id", "cj_pay_custom_checkbox")), CheckBox.class, "com.byted.broadcast.lite");
        this.mCheckBox = checkBox;
        checkBox.setClickable(false);
        this.mRootView.setBackgroundColor(this.mBackgroundColor);
        setChecked(true);
    }

    public void setChecked(boolean z) {
        this.mCheckBox.setChecked(z);
        if (z) {
            this.mRootView.setBackgroundColor(this.mBackgroundColor);
            if (this.withCircleWhenUnchecked) {
                Drawable drawable = this.enableBgDrawable;
                if (drawable != null) {
                    this.mCheckBox.setBackgroundDrawable(drawable);
                    return;
                } else if (this.mIsIESNewStyle) {
                    this.mCheckBox.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_check_box_pressed2, "drawable", "cj_pay_icon_check_box_pressed2"));
                    return;
                } else {
                    this.mCheckBox.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_check_box_pressed, "drawable", "cj_pay_icon_check_box_pressed"));
                    return;
                }
            }
            return;
        }
        if (this.withCircleWhenUnchecked) {
            Drawable drawable2 = this.unenableBgDrawable;
            if (drawable2 != null) {
                this.mCheckBox.setBackgroundDrawable(drawable2);
            } else if (this.mIsIESNewStyle) {
                this.mCheckBox.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_check_box_normal2, "drawable", "cj_pay_icon_check_box_normal2"));
            } else {
                this.mCheckBox.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_check_box_normal, "drawable", "cj_pay_icon_check_box_normal"));
            }
        }
        this.mRootView.setBackgroundColor(Color.parseColor("#00000000"));
    }

    public CheckBox getCheckBox() {
        return this.mCheckBox;
    }

    public void setWithCircleWhenUnchecked(boolean z) {
        this.withCircleWhenUnchecked = z;
    }

    public void setIESNewStyle(boolean z) {
        this.mIsIESNewStyle = z;
    }

    public void changeCheckStatus() {
        if (this.mCheckBox.isChecked()) {
            setChecked(false);
        } else {
            setChecked(true);
        }
    }
}
