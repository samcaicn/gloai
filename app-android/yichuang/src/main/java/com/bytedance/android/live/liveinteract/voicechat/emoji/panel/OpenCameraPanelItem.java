package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ChatRoomPanelItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/OpenCameraPanelItem;", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItem;", "action", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;", "isCameraOpen", "", "(Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/PanelActionProvider;Z)V", "()Z", "setCameraOpen", "(Z)V", "getIcon", "", "getText", "", "onClick", "", v.a, "Landroid/view/View;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenCameraPanelItem extends ChatRoomPanelItem {
    private boolean a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenCameraPanelItem(com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider r3, boolean r4) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.voicechat.a.a.h> r0 = com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.live.liveinteract.voicechat.a.a.h r3 = (com.bytedance.android.live.liveinteract.voicechat.emoji.panel.PanelActionProvider) r3
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.panel.OpenCameraPanelItem.<init>(com.bytedance.android.live.liveinteract.voicechat.a.a.h, boolean):void");
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem
    public int a() {
        ISwitchCameraManager a = ISwitchCameraManager.a.a();
        if (a != null && !a.a()) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_talk_camera_closed_cool, "drawable", "ttlive_icon_talk_camera_closed_cool");
        }
        if (this.a) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_talk_camera_closed, "drawable", "ttlive_icon_talk_camera_closed");
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_talk_open_camera, "drawable", "ttlive_icon_talk_open_camera");
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem
    public String b() {
        c<Boolean> cVar = b.gf;
        l.b(cVar, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !this.a) {
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_open_camera, "string", "ttlive_interact_open_camera"));
            l.b(a, "ResUtil.getString(R.stri…ive_interact_open_camera)");
            return a;
        }
        ISwitchCameraManager a2 = ISwitchCameraManager.a.a();
        if (a2 != null && !a2.a()) {
            String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_camera_beclosed, "string", "ttlive_interact_camera_beclosed"));
            l.b(a3, "ResUtil.getString(R.stri…interact_camera_beclosed)");
            return a3;
        }
        if (this.a) {
            String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_camera, "string", "ttlive_interact_close_camera"));
            l.b(a4, "ResUtil.getString(R.stri…ve_interact_close_camera)");
            return a4;
        }
        String a5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_open_camera, "string", "ttlive_interact_open_camera"));
        l.b(a5, "ResUtil.getString(R.stri…ive_interact_open_camera)");
        return a5;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.panel.ChatRoomPanelItem
    public void a(View view) {
        l.d(view, v.a);
        ISwitchCameraManager a = ISwitchCameraManager.a.a();
        if (a != null && !a.a()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_close_camera, "string", "ttlive_interact_anchor_close_camera"));
            return;
        }
        PanelActionProvider c = getA();
        if (c != null) {
            c.switchCamera(!this.a);
        }
    }
}
