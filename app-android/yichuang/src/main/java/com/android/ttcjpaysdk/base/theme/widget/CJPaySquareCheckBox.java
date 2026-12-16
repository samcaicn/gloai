package com.android.ttcjpaysdk.base.theme.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPaySquareCheckBox extends FrameLayout {
    private boolean isChecked;
    private int mBackgroundColor;
    private CheckBox mCheckBox;
    private FrameLayout mCheckBoxLayout;
    private OnCheckedChangeListener mOnCheckedChangeListener;
    private View mRootView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnCheckedChangeListener {
        void onCheckedChanged(boolean z);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPaySquareCheckBox(android.content.Context r3) {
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
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPaySquareCheckBox.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPaySquareCheckBox(android.content.Context r3, android.util.AttributeSet r4) {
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
            int r4 = android.graphics.Color.parseColor(r4)
            r2.mBackgroundColor = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPaySquareCheckBox.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPaySquareCheckBox(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            int r4 = android.graphics.Color.parseColor(r4)
            r2.mBackgroundColor = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.theme.widget.CJPaySquareCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void initView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            this.mBackgroundColor = Color.parseColor(CJPayThemeManager.getInstance().getThemeInfo().checkBoxInfo.bgColor);
        } catch (Exception unused) {
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.cj_pay_custom_square_checkbox_layout, "layout", "cj_pay_custom_square_checkbox_layout"), this, "com.byted.broadcast.lite");
        this.mRootView = inflate;
        this.mCheckBox = (CheckBox) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_custom_checkbox, "id", "cj_pay_custom_checkbox")), CheckBox.class, "com.byted.broadcast.lite");
        this.mCheckBoxLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_custom_checkbox_layout, "id", "cj_pay_custom_checkbox_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        this.mRootView.setOnClickListener(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.theme.widget.CJPaySquareCheckBox.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CJPaySquareCheckBox.this.mOnCheckedChangeListener != null) {
                    CJPaySquareCheckBox.this.mOnCheckedChangeListener.onCheckedChanged(!CJPaySquareCheckBox.this.isChecked);
                }
                CJPaySquareCheckBox.this.setChecked(!r2.isChecked);
            }
        });
        int dipToPX = CJPayBasicUtils.dipToPX(context2, 8.0f);
        this.mRootView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.mRootView.setPadding(dipToPX, dipToPX, dipToPX, dipToPX);
        setChecked(false);
    }

    public void setChecked(boolean z) {
        this.mCheckBox.setChecked(z);
        if (z) {
            this.mCheckBoxLayout.setBackgroundColor(this.mBackgroundColor);
        } else {
            this.mCheckBoxLayout.setBackgroundColor(Color.parseColor("#00000000"));
        }
        this.isChecked = z;
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.mOnCheckedChangeListener = (OnCheckedChangeListener) ZeusTransformUtils.wrapperContextForParams(onCheckedChangeListener, OnCheckedChangeListener.class, "com.byted.broadcast.lite");
    }

    public boolean isChecked() {
        return this.isChecked;
    }
}
