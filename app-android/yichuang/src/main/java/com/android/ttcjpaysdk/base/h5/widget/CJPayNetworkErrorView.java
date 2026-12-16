package com.android.ttcjpaysdk.base.h5.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.adapter.TTCJPayNetworkErrorAdapter;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.eventbus.Observer;
import com.android.ttcjpaysdk.base.framework.listener.CJPayDebouncingOnClickListener;
import com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayNetworkErrorView extends FrameLayout {
    private static final String DARK = "dark";
    private static final String LIGHT = "light";
    private TTCJPayNetworkErrorAdapter mCJPayNetworkErrorAdapter;
    private TextView mNetworkErrorRefresh;
    private Observer mObserver;
    private OnRefreshBenClickListener mOnRefreshBenClickListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnRefreshBenClickListener {
        void onRefreshClick();
    }

    public CJPayNetworkErrorView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public CJPayNetworkErrorView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayNetworkErrorView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            com.android.ttcjpaysdk.base.h5.widget.CJPayNetworkErrorView$2 r4 = new com.android.ttcjpaysdk.base.h5.widget.CJPayNetworkErrorView$2
            r4.<init>()
            r2.mObserver = r4
            r2.initView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.widget.CJPayNetworkErrorView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void initView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        TTCJPayNetworkErrorAdapter networkErrorAdapter = CJPayCallBackCenter.getInstance().getNetworkErrorAdapter();
        this.mCJPayNetworkErrorAdapter = networkErrorAdapter;
        if (networkErrorAdapter == null) {
            initDefaultLayout(context2);
            return;
        }
        if (!ZeusTransformUtils.instanceOf(context2, MvpBaseActivity.class)) {
            initDefaultLayout(context2);
            return;
        }
        if (((MvpBaseActivity) ZeusTransformUtils.preCheckCast(context2, MvpBaseActivity.class, "com.byted.broadcast.lite")).isSupportMultipleTheme()) {
            String str = CJPayHostInfo.inheritTheme;
            if (!TextUtils.isEmpty(str)) {
                if ("light".equals(str)) {
                    initLightLayout(context2);
                    return;
                } else if ("dark".equals(str)) {
                    initDarkLayout(context2);
                    return;
                } else {
                    initLightLayout(context2);
                    return;
                }
            }
            if (CJPayHostInfo.isFollowSystemTheme) {
                if (AppCompatDelegate.getDefaultNightMode() == 2) {
                    initDarkLayout(context2);
                    return;
                } else if (AppCompatDelegate.getDefaultNightMode() == 1) {
                    initLightLayout(context2);
                    return;
                } else {
                    initLightLayout(context2);
                    return;
                }
            }
            CJPayThemeManager.ThemeInfo themeInfo = CJPayThemeManager.getInstance().getThemeInfo();
            if (themeInfo != null) {
                if ("dark".equals(themeInfo.themeType)) {
                    initDarkLayout(context2);
                    return;
                } else {
                    initLightLayout(context2);
                    return;
                }
            }
            initLightLayout(context2);
            return;
        }
        initLightLayout(context2);
    }

    private void initLightLayout(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View lightErrorView = this.mCJPayNetworkErrorAdapter.getLightErrorView(context2);
        if (lightErrorView != null) {
            addView(lightErrorView);
        } else {
            initDefaultLayout(context2);
        }
    }

    private void initDarkLayout(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        View darkErrorView = this.mCJPayNetworkErrorAdapter.getDarkErrorView(context2);
        if (darkErrorView != null) {
            addView(darkErrorView);
        } else {
            initDefaultLayout(context2);
        }
    }

    private void initDefaultLayout(Context context) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_network_error_layout, "layout", "cj_pay_view_network_error_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        addView(inflate);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_network_error_refresh_button, "id", "cj_pay_network_error_refresh_button")), TextView.class, "com.byted.broadcast.lite");
        this.mNetworkErrorRefresh = textView;
        textView.setOnClickListener(new CJPayDebouncingOnClickListener() { // from class: com.android.ttcjpaysdk.base.h5.widget.CJPayNetworkErrorView.1
            @Override // com.android.ttcjpaysdk.base.framework.listener.CJPayDebouncingOnClickListener
            public void doClick(View view) {
                if (CJPayNetworkErrorView.this.mOnRefreshBenClickListener != null) {
                    CJPayNetworkErrorView.this.mOnRefreshBenClickListener.onRefreshClick();
                }
            }
        });
    }

    public void setOnRefreshBenClickListener(OnRefreshBenClickListener onRefreshBenClickListener) {
        this.mOnRefreshBenClickListener = (OnRefreshBenClickListener) ZeusTransformUtils.wrapperContextForParams(onRefreshBenClickListener, OnRefreshBenClickListener.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventManager.INSTANCE.unregister(this.mObserver);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            EventManager.INSTANCE.register(this.mObserver);
        } else {
            EventManager.INSTANCE.unregister(this.mObserver);
        }
    }
}
