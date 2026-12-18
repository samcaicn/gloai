package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: GuideRoomQuitDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/GuideRoomQuitDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "actionView", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "background", "Lcom/bytedance/android/live/core/widget/HSImageView;", "desc", "rootView", "Landroid/view/View;", IHostAction.BUNDLE_TITLE, "isLoaded", "", "onStart", "", "onStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuideRoomQuitDialog extends Dialog {
    private View a;
    private HSImageView b;
    private TextView c;
    private TextView d;
    private TextView e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GuideRoomQuitDialog(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.GuideRoomQuitDialog.<init>(android.content.Context):void");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        com.bytedance.android.livesdk.c_.a().b();
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        com.bytedance.android.livesdk.c_.a().c();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            r8 = this;
            com.bytedance.android.livesdk.ao.c<java.util.Map<java.lang.String, java.lang.Boolean>> r0 = com.bytedance.android.livesdk.ao.b.es
            java.lang.String r1 = "LivePluginProperties.HAS…VITY_SHOW_GUIDE_EXIT_ROOM"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r3)
            java.util.Map r0 = (java.util.Map) r0
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.c> r2 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.CLOSE_GUIDE_CONFIG
            java.lang.String r4 = "LiveConfigSettingKeys.CLOSE_GUIDE_CONFIG"
            kotlin.jvm.internal.l.b(r2, r4)
            java.lang.Object r2 = r2.getValue()
            java.lang.Class<com.bytedance.android.livesdk.config.c> r5 = com.bytedance.android.livesdk.config.c.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r3)
            com.bytedance.android.livesdk.config.c r2 = (com.bytedance.android.livesdk.config.c) r2
            java.lang.String r2 = r2.f
            java.lang.Class<java.lang.CharSequence> r5 = java.lang.CharSequence.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r3)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L3f
            int r5 = r5.length()
            if (r5 != 0) goto L3d
            goto L3f
        L3d:
            r5 = 0
            goto L40
        L3f:
            r5 = 1
        L40:
            if (r5 != 0) goto L68
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.c> r5 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.CLOSE_GUIDE_CONFIG
            kotlin.jvm.internal.l.b(r5, r4)
            java.lang.Object r4 = r5.getValue()
            java.lang.Class<com.bytedance.android.livesdk.config.c> r5 = com.bytedance.android.livesdk.config.c.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            com.bytedance.android.livesdk.config.c r4 = (com.bytedance.android.livesdk.config.c) r4
            java.lang.String r4 = r4.f
            java.lang.Object r4 = r0.get(r4)
            java.lang.Class<java.lang.Boolean> r5 = java.lang.Boolean.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L68
            boolean r4 = r4.booleanValue()
            goto L69
        L68:
            r4 = 0
        L69:
            if (r4 == 0) goto L6c
            return r6
        L6c:
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto L7f
            int r3 = r3.length()
            if (r3 != 0) goto L7d
            goto L7f
        L7d:
            r3 = 0
            goto L80
        L7f:
            r3 = 1
        L80:
            if (r3 != 0) goto L96
            java.lang.String r3 = "map"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            r0.put(r2, r3)
            com.bytedance.android.livesdk.ao.c<java.util.Map<java.lang.String, java.lang.Boolean>> r2 = com.bytedance.android.livesdk.ao.b.es
            kotlin.jvm.internal.l.b(r2, r1)
            r2.setValue(r0)
        L96:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.GuideRoomQuitDialog.a():boolean");
    }
}
