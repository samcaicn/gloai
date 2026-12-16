package com.bytedance.android.livesdk.broadcast.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.presettings.PreBroadcastEvents;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBroadcastJumpDouyinDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\b\u0010\u0015\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastJumpDouyinDialog;", "Lcom/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog;", "context", "Landroid/content/Context;", "isGame", "", "type", "", "listener", "Lcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastJumpDouyinDialog$Listener;", "(Landroid/content/Context;ZILcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastJumpDouyinDialog$Listener;)V", "layoutId", "getLayoutId", "()I", "close", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNegativeClick", "onPositiveClick", "onStart", "Listener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastJumpDouyinDialog extends BaseGameBroadcastDialog {
    private final boolean b;
    private final int c;
    private final a d;

    /* compiled from: LiveBroadcastJumpDouyinDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastJumpDouyinDialog$Listener;", "", "onCancel", "", "onJump", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBroadcastJumpDouyinDialog(android.content.Context r3, boolean r4, int r5, com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog.a r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdk.broadcast.a.g$a> r0 = com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog.a.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.livesdk.broadcast.a.g$a r6 = (com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog.a) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3)
            r2.b = r4
            r2.c = r5
            r2.d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog.<init>(android.content.Context, boolean, int, com.bytedance.android.livesdk.broadcast.a.g$a):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        int mapRes;
        String str;
        String str2;
        super.onCreate(savedInstanceState);
        int i = this.c;
        if (i == 1) {
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.img_verify, "id", "img_verify"));
            l.b(findViewById, "findViewById<View>(R.id.img_verify)");
            ay.c(findViewById);
            mapRes = ZeusTransformUtils.mapRes(R.drawable.jump_douyin_game_verify, "drawable", "jump_douyin_game_verify");
            str = "无开播权限";
            str2 = "可前往抖音手游开播页面申请权限，并点击开播按钮完成实名认证（已实名可忽略）";
        } else if (i == 2) {
            if (this.b) {
                mapRes = ZeusTransformUtils.mapRes(R.drawable.jump_douyin_game_verify, "drawable", "jump_douyin_game_verify");
                str2 = "可前往抖音手游开播页面点击「开始手游直播」完成实名认证";
            } else {
                mapRes = ZeusTransformUtils.mapRes(R.drawable.jump_douyin_video_verify, "drawable", "jump_douyin_video_verify");
                str2 = "可前往抖音视频开播页面点击「开始视频直播」完成实名认证";
            }
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.img_verify, "id", "img_verify"));
            l.b(findViewById2, "findViewById<View>(R.id.img_verify)");
            ay.a(findViewById2);
            str = "无实名认证";
        } else {
            if (this.b) {
                mapRes = ZeusTransformUtils.mapRes(R.drawable.jump_douyin_game_check, "drawable", "jump_douyin_game_check");
                str2 = "可前往抖音手游开播页面点击「开始手游直播」检查账号是否异常";
            } else {
                mapRes = ZeusTransformUtils.mapRes(R.drawable.jump_douyin_video_check, "drawable", "jump_douyin_video_check");
                str2 = "可前往抖音视频开播页面点击「开始视频直播」检查账号是否异常";
            }
            View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.img_verify, "id", "img_verify"));
            l.b(findViewById3, "findViewById<View>(R.id.img_verify)");
            ay.a(findViewById3);
            str = "开播失败";
        }
        a(str);
        b("前往抖音");
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.tip, "id", "tip"));
        l.b(findViewById4, "findViewById<TextView>(R.id.tip)");
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.img_tip, "id", "img_tip")), ImageView.class, "com.byted.broadcast.lite")).setImageResource(mapRes);
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public int b() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_jump_douyin_dialog, "layout", "ttlive_layout_jump_douyin_dialog");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        PreBroadcastEvents.a.a(this.c);
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void h() {
        super.h();
        PreBroadcastEvents.a.a(this.c, false);
        this.d.a();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void g() {
        super.g();
        PreBroadcastEvents.a.a(this.c, false);
        this.d.a();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void f() {
        super.f();
        PreBroadcastEvents.a.a(this.c, true);
        this.d.b();
    }
}
