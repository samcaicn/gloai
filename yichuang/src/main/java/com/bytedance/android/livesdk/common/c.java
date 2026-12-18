package com.bytedance.android.livesdk.common;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;

/* compiled from: BaseLiveDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends Dialog {
    protected boolean mIsVertical;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r4, boolean r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "style"
            if (r5 == 0) goto L13
            int r1 = com.byted.broadcast.lite.R.style.ttlive_CommonBottomDialog
            java.lang.String r2 = "ttlive_CommonBottomDialog"
            goto L17
        L13:
            int r1 = com.byted.broadcast.lite.R.style.ttlive_CommonRightDialog
            java.lang.String r2 = "ttlive_CommonRightDialog"
        L17:
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r0, r2)
            r3.<init>(r4, r0)
            android.view.Window r4 = r3.getWindow()
            if (r4 == 0) goto L3a
            android.view.Window r0 = r3.getWindow()
            r1 = 1
            r0.requestFeature(r1)
            if (r5 == 0) goto L34
            r0 = 80
            r4.setGravity(r0)
            goto L3a
        L34:
            r0 = 8388613(0x800005, float:1.175495E-38)
            r4.setGravity(r0)
        L3a:
            r3.mIsVertical = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.common.c.<init>(android.content.Context, boolean):void");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (this.mIsVertical) {
                window.setLayout(-1, -2);
            } else {
                window.setLayout(-2, -1);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.b_.a().c();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        com.bytedance.android.livesdk.b_.a().b();
    }
}
