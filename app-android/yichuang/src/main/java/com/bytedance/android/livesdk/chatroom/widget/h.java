package com.bytedance.android.livesdk.chatroom.widget;

import android.app.Dialog;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.record.IRecordDialog;

/* compiled from: LiveRecordBackgroundDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends Dialog implements IRecordDialog {
    private i a;
    private boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(android.app.Activity r9, com.bytedance.android.livesdkapi.depend.model.live.Room r10, com.bytedance.android.livesdk.chatroom.widget.i.a r11, boolean r12, int r13, java.lang.String r14) {
        /*
            r8 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            r3 = r9
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.Class<com.bytedance.android.livesdk.chatroom.widget.i$a> r9 = com.bytedance.android.livesdk.chatroom.widget.i.a.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r9, r1)
            com.bytedance.android.livesdk.chatroom.widget.i$a r9 = (com.bytedance.android.livesdk.chatroom.widget.i.a) r9
            int r11 = com.byted.broadcast.lite.R.style.ttlive_live_record_share_background
            java.lang.String r0 = "style"
            java.lang.String r1 = "ttlive_live_record_share_background"
            int r11 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r11, r0, r1)
            r8.<init>(r3, r11)
            com.bytedance.android.livesdk.chatroom.widget.i r11 = new com.bytedance.android.livesdk.chatroom.widget.i
            r2 = r11
            r4 = r10
            r5 = r12
            r6 = r13
            r7 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            r8.a = r11
            r11.a(r9)
            com.bytedance.android.livesdk.chatroom.widget.i r9 = r8.a
            com.bytedance.android.livesdk.chatroom.widget.h$1 r10 = new com.bytedance.android.livesdk.chatroom.widget.h$1
            r10.<init>()
            r9.setOnDismissListener(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.h.<init>(android.app.Activity, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.chatroom.widget.i$a, boolean, int, java.lang.String):void");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.c_.a().c();
        this.b = true;
        this.a.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.show();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = true;
        i iVar = this.a;
        if (iVar == null || !iVar.isShowing()) {
            return;
        }
        this.a.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        com.bytedance.android.livesdk.c_.a().b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.record.IRecordDialog
    public void show(FragmentManager fragmentManager, String str) {
        show();
    }

    @Override // com.bytedance.android.livesdk.chatroom.record.IRecordDialog
    public void dismissAllowingStateLoss() {
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.chatroom.record.IRecordDialog
    public boolean a() {
        return isShowing();
    }
}
