package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.os.Bundle;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowLogger;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PlaySettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/PlaySettingDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "requestPage", "", "switchButton", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "getLayoutId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.aj, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PlaySettingDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private LiveSwitchButton a;
    private String b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PlaySettingDialog(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.lang.String r3 = "room"
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog.<init>(android.content.Context):void");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.float_window_switch, "id", "float_window_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        this.a = liveSwitchButton;
        if (liveSwitchButton != null) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.co;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
            Boolean value = cVar.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.value");
            liveSwitchButton.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && com.bytedance.android.livesdk.floatwindow.h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        }
        LiveSwitchButton liveSwitchButton2 = this.a;
        if (liveSwitchButton2 != null) {
            liveSwitchButton2.setOnCheckedChangeListener((LiveSwitchButton.a) ZeusTransformUtils.preCheckCast(new a(), LiveSwitchButton.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PlaySettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aj$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements LiveSwitchButton.a {
        a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton.a
        public final void a(LiveSwitchButton liveSwitchButton, boolean z) {
            if (!z) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.co;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
                cVar.setValue(false);
                VideoFloatWindowLogger.a.a().b(PlaySettingDialog.this.b);
                return;
            }
            if (z) {
                if (com.bytedance.android.livesdk.floatwindow.h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PlaySettingDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.co;
                    kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
                    cVar2.setValue(true);
                    VideoFloatWindowLogger.a.a().a(PlaySettingDialog.this.b);
                    return;
                }
                PlaySettingDialog.this.dismiss();
                com.bytedance.android.livesdk.ao.c<Boolean> cVar3 = com.bytedance.android.livesdk.ao.b.co;
                kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
                cVar3.setValue(true);
                VideoFloatWindowHelper.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PlaySettingDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                VideoFloatWindowLogger.a.a().a(PlaySettingDialog.this.b);
            }
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_play_setting, "layout", "ttlive_dialog_play_setting");
    }
}
