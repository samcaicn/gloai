package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: MiniAppNotifyDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \t*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/MiniAppNotifyDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "message", "Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/broadcast/StampInfo;)V", "actionView", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "desc", "descPattern", "", "refuse", "rootView", "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.ag, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MiniAppNotifyDialog extends Dialog {
    private View a;
    private TextView b;
    private TextView c;
    private String d;
    private String e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MiniAppNotifyDialog(android.content.Context r6, com.bytedance.android.livesdkapi.broadcast.StampInfo r7) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.d(r7, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_live_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_live_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r5.<init>(r6, r0)
            android.content.Context r0 = r5.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r2 = com.byted.broadcast.lite.R.layout.ttlive_dialog_mini_app_notify_layout
            java.lang.String r3 = "layout"
            java.lang.String r4 = "ttlive_dialog_mini_app_notify_layout"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            r3 = 0
            android.view.View r0 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r2, r3, r1)
            java.lang.String r2 = "LayoutInflater.from(getC…_app_notify_layout, null)"
            kotlin.jvm.internal.l.b(r0, r2)
            r5.a = r0
            int r2 = com.byted.broadcast.lite.R.id.ttlive_dialog_guide_room_quit_desc
            java.lang.String r3 = "id"
            java.lang.String r4 = "ttlive_dialog_guide_room_quit_desc"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.view.View r0 = r0.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.b = r0
            android.view.View r0 = r5.a
            int r2 = com.byted.broadcast.lite.R.id.ttlive_dialog_guide_room_quit_action_title
            java.lang.String r4 = "ttlive_dialog_guide_room_quit_action_title"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.view.View r0 = r0.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.c = r0
            int r0 = com.byted.broadcast.lite.R.string.ttlive_mini_app_notify_content
            java.lang.String r2 = "string"
            java.lang.String r3 = "ttlive_mini_app_notify_content"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            java.lang.String r0 = r6.getString(r0)
            r5.d = r0
            int r0 = com.byted.broadcast.lite.R.string.ttlive_mini_app_notify_content_refuse
            java.lang.String r3 = "ttlive_mini_app_notify_content_refuse"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            java.lang.String r6 = r6.getString(r0)
            r5.e = r6
            android.view.View r6 = r5.a
            r5.setContentView(r6)
            android.widget.TextView r6 = r5.c
            com.bytedance.android.livesdk.chatroom.ui.ag$1 r0 = new com.bytedance.android.livesdk.chatroom.ui.ag$1
            r0.<init>()
            java.lang.Class<android.view.View$OnClickListener> r2 = android.view.View.OnClickListener.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.view.View$OnClickListener r0 = (android.view.View.OnClickListener) r0
            r6.setOnClickListener(r0)
            android.widget.TextView r6 = r5.b
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.l.b(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r5.d
            r0.append(r2)
            r2 = 34
            r0.append(r2)
            java.lang.String r7 = r7.getTitle()
            r0.append(r7)
            r0.append(r2)
            java.lang.String r7 = r5.e
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r6.setText(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.MiniAppNotifyDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.broadcast.StampInfo):void");
    }
}
