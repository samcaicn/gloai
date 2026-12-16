package com.bytedance.android.livesdk.room.business;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.chatroom.room.e;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoomLinkObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J2\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/room/business/RoomLinkObserver;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "roomSession", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "onEnter", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterExtra", "Lcom/bytedance/android/livesdkapi/depend/model/live/EnterExtra;", "onExit", "roomId", "", "userId", "", "fromNotification", "", PlayerMonitorEvent.LEVEL_ERROR, "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomLinkObserver implements IRoomLifecycleObserver {
    private final e a;

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public void onExit(long roomId, String userId, boolean fromNotification, Room room, RoomError error) {
        l.d(userId, "userId");
        l.d(error, PlayerMonitorEvent.LEVEL_ERROR);
    }

    public RoomLinkObserver(e eVar) {
        l.d(eVar, "roomSession");
        this.a = eVar;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver
    public void onEnter(Room room, EnterExtra enterExtra) {
        l.d(room, "room");
        l.d(enterExtra, "enterExtra");
        Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(this.a.ac().invoke(), Fragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c a = fragment != null ? c.a(room.getId(), ViewModelProviders.of(fragment), (LifecycleOwner) ZeusTransformUtils.preCheckCast(fragment, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : null;
        if (room.getLinkMicInfo() != null) {
            if (room.getStreamType() == LiveMode.THIRD_PARTY) {
                SettingKey settingKey = LiveSettingKeys.LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE;
                l.b(settingKey, "LiveSettingKeys.LIVE_PC_…HOR_INTERACT_ADAPT_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveSettingKeys.LIVE_PC_…TERACT_ADAPT_ENABLE.value");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                    return;
                }
            }
            if (a != null) {
                a.a(room.getLinkMicInfo(), room);
            }
        }
    }
}
