package com.bytedance.android.livesdk.provideservices;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.IRoomUserInfoService;
import com.bytedance.android.livesdk.chatroom.widget.MinimalistStyleUserInfoWidget;
import com.bytedance.android.livesdk.chatroom.widget.OvalFollowWidget;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RoomUserInfoService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0016J\u0010\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/provideservices/RoomUserInfoService;", "Lcom/bytedance/android/live/room/IRoomUserInfoService;", "()V", "getFansResDelegate", "Lcom/bytedance/android/live/room/fans/IFansResDelegate;", "getMinimalistUserInfoWidget", "Ljava/lang/Class;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getOvalFollowWidget", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomUserInfoService implements IRoomUserInfoService {
    public RoomUserInfoService() {
        com.bytedance.android.live.m.e.a(IRoomUserInfoService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public Class<? extends LiveRecyclableWidget> getOvalFollowWidget() {
        return OvalFollowWidget.class;
    }

    public Class<? extends LiveRecyclableWidget> getMinimalistUserInfoWidget() {
        return MinimalistStyleUserInfoWidget.class;
    }

    public com.bytedance.android.live.room.a.a getFansResDelegate() {
        return (com.bytedance.android.live.room.a.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.fans.a.a.a(), com.bytedance.android.live.room.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
