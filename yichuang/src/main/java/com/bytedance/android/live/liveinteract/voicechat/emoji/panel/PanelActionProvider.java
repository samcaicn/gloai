package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: ChatRoomPanelItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H\u0016¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;", "", "cameraOperation", "", "disconnect", "dismissDialog", "fastMatch", "follow", "sendGift", "setKtvHost", "showBeautyDialog", "showPairDialog", "showProfile", "silence", "switchCamera", "openCamera", "", "unFollow", "unSilence", "unsetKtvHost", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface PanelActionProvider {

    /* compiled from: ChatRoomPanelItem.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static void a(PanelActionProvider panelActionProvider) {
        }

        public static void a(PanelActionProvider panelActionProvider, boolean z) {
        }

        public static void b(PanelActionProvider panelActionProvider) {
        }

        public static void c(PanelActionProvider panelActionProvider) {
        }

        public static void d(PanelActionProvider panelActionProvider) {
        }

        public static void e(PanelActionProvider panelActionProvider) {
        }

        public static void f(PanelActionProvider panelActionProvider) {
        }
    }

    void disconnect();

    void dismissDialog();

    void fastMatch();

    void showPairDialog();

    void silence();

    void switchCamera(boolean openCamera);

    void unSilence();
}
