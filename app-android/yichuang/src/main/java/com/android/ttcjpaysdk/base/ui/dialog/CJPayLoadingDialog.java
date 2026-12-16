package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import com.android.ttcjpaysdk.base.ui.widget.CJPayTextLoadingView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayLoadingDialog extends Dialog {
    CJPayTextLoadingView cjPayTextLoadingView;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayLoadingDialog(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            int r0 = com.byted.broadcast.lite.R.style.CJ_Pay_Dialog_With_Layer
            java.lang.String r1 = "style"
            java.lang.String r2 = "CJ_Pay_Dialog_With_Layer"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            r3.initView(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CJPayLoadingDialog.<init>(android.content.Context):void");
    }

    private void initView(Context context) {
        setContentView(ZeusTransformUtils.mapRes(R.layout.cj_pay_loading_dialog, "layout", "cj_pay_loading_dialog"));
        this.cjPayTextLoadingView = (CJPayTextLoadingView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_view, "id", "cj_pay_loading_view")), CJPayTextLoadingView.class, "com.byted.broadcast.lite");
        getWindow().setDimAmount(0.0f);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.cjPayTextLoadingView.show();
    }

    @Override // android.app.Dialog
    public void hide() {
        super.hide();
        this.cjPayTextLoadingView.hide();
    }
}
