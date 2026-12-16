package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTextLoadingView extends FrameLayout {
    private boolean isShow;
    private TTCJPayLoadingAdapter mAdapter;
    private Object mAdapterView;
    private View mDefaultLoadingLayout;
    private TextView mDefaultLoadingText;
    private View mDefaultLoadingView;
    private String messageInfo;

    public CJPayTextLoadingView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public CJPayTextLoadingView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayTextLoadingView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            java.lang.String r5 = ""
            r2.messageInfo = r5
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayTextLoadingView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void init(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        TTCJPayLoadingAdapter loadingAdapter = CJPayCallBackCenter.getInstance().getLoadingAdapter();
        this.mAdapter = loadingAdapter;
        if (loadingAdapter != null) {
            Object initLoadingView = loadingAdapter.initLoadingView(context2, context2.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_h5_loading_tip, "string", "cj_pay_h5_loading_tip")));
            this.mAdapterView = initLoadingView;
            if (ZeusTransformUtils.instanceOf(initLoadingView, View.class)) {
                addView((View) ZeusTransformUtils.preCheckCast(this.mAdapterView, View.class, "com.byted.broadcast.lite"), generateLayoutParams(attributeSet2));
                return;
            }
            return;
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_text_loading_layout, "layout", "cj_pay_view_text_loading_layout"), this, "com.byted.broadcast.lite");
        this.mDefaultLoadingView = inflate;
        if (inflate != null) {
            this.mDefaultLoadingLayout = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_text_loading_layout, "id", "cj_pay_text_loading_layout"));
            this.mDefaultLoadingText = (TextView) ZeusTransformUtils.preCheckCast(this.mDefaultLoadingView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_loading_text, "id", "tv_loading_text")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    public void show() {
        this.isShow = true;
        if (this.mAdapter != null && this.mAdapterView != null) {
            if (!TextUtils.isEmpty(this.messageInfo) && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                Object initLoadingView = this.mAdapter.initLoadingView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), !TextUtils.isEmpty(this.messageInfo) ? this.messageInfo : ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.cj_pay_h5_loading_tip, "string", "cj_pay_h5_loading_tip")));
                this.mAdapterView = initLoadingView;
                try {
                    LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(((FrameLayout) ZeusTransformUtils.preCheckCast(((RelativeLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(initLoadingView, View.class, "com.byted.broadcast.lite")).getRootView(), RelativeLayout.class, "com.byted.broadcast.lite")).getChildAt(0), FrameLayout.class, "com.byted.broadcast.lite")).getChildAt(0), LinearLayout.class, "com.byted.broadcast.lite");
                    linearLayout.setMinimumWidth(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 85.0f));
                    linearLayout.setMinimumHeight(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 85.0f));
                    linearLayout.setGravity(17);
                    linearLayout.setPadding(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f), 0, CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f), 0);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(linearLayout.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    layoutParams.width = -2;
                    layoutParams.height = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 85.0f);
                    removeAllViews();
                    if (ZeusTransformUtils.instanceOf(this.mAdapterView, View.class)) {
                        addView((View) ZeusTransformUtils.preCheckCast(this.mAdapterView, View.class, "com.byted.broadcast.lite"));
                    }
                    invalidate();
                } catch (Exception unused) {
                    Object initLoadingView2 = this.mAdapter.initLoadingView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), !TextUtils.isEmpty(this.messageInfo) ? this.messageInfo : ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.cj_pay_h5_loading_tip, "string", "cj_pay_h5_loading_tip")));
                    this.mAdapterView = initLoadingView2;
                    if (ZeusTransformUtils.instanceOf(initLoadingView2, View.class)) {
                        addView((View) ZeusTransformUtils.preCheckCast(this.mAdapterView, View.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            this.mAdapter.onShow(this.mAdapterView);
            return;
        }
        View view = this.mDefaultLoadingView;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.mDefaultLoadingLayout;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (this.mDefaultLoadingText != null) {
            if (!TextUtils.isEmpty(this.messageInfo)) {
                this.mDefaultLoadingText.setText(this.messageInfo);
            } else {
                this.mDefaultLoadingText.setText(ZeusTransformUtils.mapRes(R.string.cj_pay_h5_loading_tip, "string", "cj_pay_h5_loading_tip"));
            }
        }
    }

    public void hide() {
        Object obj;
        this.isShow = false;
        TTCJPayLoadingAdapter tTCJPayLoadingAdapter = this.mAdapter;
        if (tTCJPayLoadingAdapter != null && (obj = this.mAdapterView) != null) {
            tTCJPayLoadingAdapter.onHide(obj);
            return;
        }
        View view = this.mDefaultLoadingView;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.mDefaultLoadingLayout;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        setPayMessage("");
    }

    public boolean isShow() {
        return this.isShow;
    }

    public void setPayMessage(String str) {
        this.messageInfo = str;
    }
}
