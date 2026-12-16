package com.android.ttcjpaysdk.base.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayLoadingView extends FrameLayout {
    private boolean isShow;
    private View mLoadingOuterLayout;

    public CJPayLoadingView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public CJPayLoadingView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayLoadingView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r2.init(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.CJPayLoadingView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void init(Context context) {
        View findViewById = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_loading_layout, "layout", "cj_pay_view_loading_layout"), this, "com.byted.broadcast.lite").findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_root_layout, "id", "cj_pay_loading_root_layout"));
        this.mLoadingOuterLayout = findViewById;
        findViewById.setVisibility(8);
        this.mLoadingOuterLayout.setOnClickListener(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.CJPayLoadingView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    public void show() {
        this.isShow = true;
        View view = this.mLoadingOuterLayout;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void hide() {
        this.isShow = false;
        View view = this.mLoadingOuterLayout;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public boolean isShow() {
        return this.isShow;
    }
}
