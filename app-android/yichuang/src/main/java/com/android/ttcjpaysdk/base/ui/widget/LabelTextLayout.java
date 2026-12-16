package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LabelTextLayout extends RelativeLayout implements View.OnClickListener {
    private OnCustomClickListener customClickListener;
    private ImageView leftImageView;
    private ImageView rightImageView;
    private TextView rightTextView;
    private RelativeLayout rootView;
    private TextView titleTextView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnCustomClickListener {
        void onClickListener(View view);
    }

    public LabelTextLayout(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public LabelTextLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LabelTextLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r2.iniView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.LabelTextLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void iniView(Context context) {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_common_titlebar_layout, "layout", "cj_pay_view_common_titlebar_layout"), this, true, "com.byted.broadcast.lite");
        this.leftImageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_back_view, "id", "cj_pay_back_view")), ImageView.class, "com.byted.broadcast.lite");
        this.rightImageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_right_view, "id", "cj_pay_right_view")), ImageView.class, "com.byted.broadcast.lite");
        this.titleTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_title_view, "id", "cj_pay_title_view")), TextView.class, "com.byted.broadcast.lite");
        this.rightTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_right_text_view, "id", "cj_pay_right_text_view")), TextView.class, "com.byted.broadcast.lite");
        this.rootView = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_titlebar_layout, "id", "cj_pay_titlebar_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
    }

    private void setVisible(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public void addViewClickListener(OnCustomClickListener onCustomClickListener) {
        OnCustomClickListener onCustomClickListener2 = (OnCustomClickListener) ZeusTransformUtils.wrapperContextForParams(onCustomClickListener, OnCustomClickListener.class, "com.byted.broadcast.lite");
        this.leftImageView.setOnClickListener(this);
        this.rightImageView.setOnClickListener(this);
        this.rightTextView.setOnClickListener(this);
        this.customClickListener = onCustomClickListener2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.customClickListener.onClickListener(view);
    }

    public ImageView getLeftImageView() {
        setVisible(this.leftImageView, true);
        return this.leftImageView;
    }

    public ImageView getRightImage() {
        return this.rightImageView;
    }

    public TextView getRightText() {
        return this.rightTextView;
    }

    public TextView gettitleText() {
        return this.titleTextView;
    }

    public void settitleText(String str) {
        if (str != null) {
            this.titleTextView.setText(str);
            this.titleTextView.setVisibility(0);
        }
    }

    public void setRightText(String str) {
        if (str != null) {
            this.rightTextView.setText(str);
        }
    }

    public void settitleTextColor(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            this.titleTextView.setTextColor(((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue());
        } else {
            this.titleTextView.setTextColor((ColorStateList) ZeusTransformUtils.preCheckCast(obj, ColorStateList.class, "com.byted.broadcast.lite"));
        }
    }

    public void setRightTextColor(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            this.rightTextView.setTextColor(((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue());
        } else {
            this.rightTextView.setTextColor((ColorStateList) ZeusTransformUtils.preCheckCast(obj, ColorStateList.class, "com.byted.broadcast.lite"));
        }
    }

    public void setLayoutBackground(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            this.rootView.setBackgroundColor(((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue());
        } else {
            this.rootView.setBackgroundColor(0);
        }
    }

    public void setLeftImageVisible(boolean z) {
        setVisible(this.leftImageView, z);
    }

    public void setRightImageVisible(boolean z) {
        setVisible(this.rightImageView, z);
    }

    public void setRightTextVisible(boolean z) {
        setVisible(this.rightTextView, z);
    }

    public static float sp2px(Context context, float f) {
        return TypedValue.applyDimension(2, f, ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics());
    }

    public static float dp2px(Context context, float f) {
        return TypedValue.applyDimension(1, f, ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics());
    }

    public static float px2dp(Context context, float f) {
        return f / ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics().density;
    }

    public void setLeftImageMarginRight(int i) {
        ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.leftImageView.getLayoutParams(), LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(0, 0, i, 0);
    }
}
