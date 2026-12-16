package com.bytedance.android.livesdk.wgamex.logger;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WGameXLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ.\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/logger/WGameXLogger;", "", "()V", "gameActivation", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, "", "logInvite", "gameID", "", "playKind", "", "switchId", "inviteId", "success", "", "userBeInvited", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WGameXLogger {
    public static final WGameXLogger a = new WGameXLogger();

    private WGameXLogger() {
    }

    public final void a(Room room, au.b bVar, au.a aVar) {
        String str;
        l.d(room, "room");
        h a2 = h.a();
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        User owner = room.getOwner();
        if (owner == null || (str = owner.getIdStr()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        String idStr = room.getIdStr();
        l.b(idStr, "room.idStr");
        map.put(IPerformanceManager.Params.room_id, idStr);
        map.put("live_app_id", String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appId()));
        map.put("game_id", String.valueOf(bVar != null ? Long.valueOf(bVar.c) : null));
        map.put("play_kind", String.valueOf(bVar != null ? Integer.valueOf(bVar.d) : null));
        map.put("switch_id", String.valueOf(bVar != null ? Long.valueOf(bVar.a) : null));
        map.put("invite_id", String.valueOf(aVar != null ? aVar.a : null));
        String b = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
        l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
        map.put("re_user_id", b);
        map.put("event_type", "g_app_game");
        a2.a("livesdk_appgame_user_beinvited", map, new Object[0]);
    }

    public final void a(Room room, au.b bVar, au.a aVar, String str) {
        String str2;
        l.d(room, "room");
        l.d(str, ILiveRoomPlayFragment.ENTER_ROOM_SCHEME);
        String b = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
        h a2 = h.a();
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        User owner = room.getOwner();
        String str3 = "";
        if (owner == null || (str2 = owner.getIdStr()) == null) {
            str2 = "";
        }
        map.put("anchor_id", str2);
        String idStr = room.getIdStr();
        l.b(idStr, "room.idStr");
        map.put(IPerformanceManager.Params.room_id, idStr);
        map.put("live_app_id", String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appId()));
        map.put("game_id", String.valueOf(bVar != null ? Long.valueOf(bVar.c) : null));
        map.put("play_kind", String.valueOf(bVar != null ? Integer.valueOf(bVar.d) : null));
        map.put("switch_id", String.valueOf(bVar != null ? Long.valueOf(bVar.a) : null));
        map.put("invite_id", String.valueOf(aVar != null ? aVar.a : null));
        map.put(Api.KEY_USER_ID, b.toString());
        map.put(ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, str);
        Integer valueOf = aVar != null ? Integer.valueOf(aVar.c) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            str3 = "1";
        } else if (valueOf != null && valueOf.intValue() == 3) {
            str3 = Room.USER_FROM_FOLLOW;
        } else if (valueOf != null && valueOf.intValue() == 2) {
            str3 = Room.USER_FROM_PROFILE;
        }
        map.put("process_type", str3);
        map.put("event_type", "g_app_game");
        a2.a("livesdk_appgame_game_activation", map, new Object[0]);
    }

    public final void a(long j, int i, long j2, String str, boolean z) {
        User owner;
        IMutableNonNull a2;
        l.d(str, "inviteId");
        DataContext a3 = DataContexts.a(i.class);
        String str2 = null;
        if (!ZeusTransformUtils.instanceOf(a3, i.class)) {
            a3 = null;
        }
        i iVar = (i) ZeusTransformUtils.preCheckCast((DataContext) ZeusTransformUtils.preCheckCast((i) ZeusTransformUtils.preCheckCast(a3, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), DataContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Room room = (iVar == null || (a2 = iVar.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h a4 = h.a();
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map.put(IPerformanceManager.Params.room_id, String.valueOf(room != null ? Long.valueOf(room.getId()) : null));
        map.put("live_app_id", String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appId()));
        map.put("game_id", String.valueOf(j));
        map.put("play_kind", String.valueOf(i));
        if (room != null && (owner = room.getOwner()) != null) {
            str2 = owner.getIdStr();
        }
        map.put("anchor_id", String.valueOf(str2));
        map.put("switch_id", String.valueOf(j2));
        map.put("invite_id", str.toString());
        map.put("action", z ? "1" : Room.USER_FROM_FOLLOW);
        map.put("event_type", "g_app_game");
        a4.a("livesdk_appgame_invitation_start", map, new Object[0]);
    }
}
