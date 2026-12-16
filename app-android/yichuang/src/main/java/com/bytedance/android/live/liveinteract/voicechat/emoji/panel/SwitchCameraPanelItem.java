package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.j;
import com.bytedance.c.a.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ChatRoomPanelItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/SwitchCameraPanelItem;", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItem;", "action", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;", "(Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;)V", "getIcon", "", "getText", "", "onClick", "", v.a, "Landroid/view/View;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SwitchCameraPanelItem extends ChatRoomPanelItem {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SwitchCameraPanelItem(com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.voicechat.a.a.h> r0 = com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.live.liveinteract.voicechat.a.a.h r3 = (com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider) r3
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.panel.SwitchCameraPanelItem.<init>(com.bytedance.android.live.liveinteract.voicechat.a.a.h):void");
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem
    public int a() {
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_talk_switch_camera, "drawable", "ttlive_icon_talk_switch_camera");
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem
    public String b() {
        String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_switch_camera, "string", "ttlive_interact_switch_camera"));
        l.b(a, "ResUtil.getString(R.stri…e_interact_switch_camera)");
        return a;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem
    public void a(View view) {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        l.d(view, v.a);
        IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
        Boolean valueOf = a2 != null ? Boolean.valueOf(a2.isCameraFront()) : null;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a.getA()), (Integer) null, 4, (Object) null);
        }
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", "guest");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("filp_status", l.a(valueOf, false) ? "before" : "after");
        h.a().a("livesdk_connection_camera_flip", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
        getA().dismissDialog();
        ISwitchCameraManager a3 = ISwitchCameraManager.a.a();
        if (a3 != null) {
            ISwitchCameraManager.b.a(a3, true, true, true, true, null, 16, null);
        }
    }
}
