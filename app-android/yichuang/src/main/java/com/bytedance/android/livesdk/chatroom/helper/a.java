package com.bytedance.android.livesdk.chatroom.helper;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.chatroom.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackToRoomDataUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static ILiveRoomListProvider a = null;
    private static boolean b = true;
    private static String c = "";

    private static Bundle a(Room room) {
        Bundle buildRoomArgs;
        if (room == null || (buildRoomArgs = ArgumentsBuilder.buildRoomArgs(room)) == null) {
            return null;
        }
        User owner = room.getOwner();
        if (owner != null) {
            buildRoomArgs.putString("anchor_id", owner.getId());
            buildRoomArgs.putParcelable("pre_room_user_avatar", owner.getAvatarThumb());
        }
        buildRoomArgs.putBoolean("can_go_back", true);
        return buildRoomArgs;
    }

    private static Bundle b(Room room) {
        if (room != null && ArgumentsBuilder.buildRoomArgs(room) == null) {
        }
        return null;
    }

    public static void a(com.bytedance.ies.sdk.widgets.a aVar, Bundle bundle) {
        Bundle bundle2;
        b(aVar, bundle);
        if (bundle == null || aVar == null || (bundle2 = bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA")) == null) {
            return;
        }
        if (bundle2.getBoolean("can_go_back", false)) {
            Bundle a2 = h.a(bundle);
            boolean z = a2 != null ? a2.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false) : false;
            if ("draw".equals(bundle.getString("live.intent.extra.ENTER_TYPE"))) {
                aVar.a("data_room_back", (Object) null);
            } else {
                if (z) {
                    bundle2 = null;
                }
                aVar.a("data_room_back", bundle2);
            }
            if (a2 != null) {
                aVar.a("data_back_to_pre_room_countdown_dismiss", Boolean.valueOf(a2.getBoolean("data_back_to_pre_room_countdown_dismiss", true)));
            }
        }
    }

    public static void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle a2 = h.a(bundle);
        if (a2 == null) {
            if (Logger.debug()) {
                Logger.d("BackToRoomDataUtils", "copy:null");
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putAll(a2);
        bundle2.remove("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        a2.putBundle("copy_extra", bundle2);
        if (Logger.debug()) {
            Logger.d("BackToRoomDataUtils", "copy:" + bundle2.toString());
        }
    }

    private static void b(com.bytedance.ies.sdk.widgets.a aVar, Bundle bundle) {
        Bundle a2;
        if (bundle == null || aVar == null || (a2 = h.a(bundle)) == null) {
            return;
        }
        Bundle bundle2 = a2.getBundle("copy_extra");
        if (Logger.debug()) {
            StringBuilder sb = new StringBuilder();
            sb.append("save:");
            sb.append(bundle2 != null ? bundle2.toString() : "null");
            Logger.d("BackToRoomDataUtils", sb.toString());
        }
        if (bundle2 == null) {
            return;
        }
        bundle2.remove("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        aVar.a("data_room_back_extra", bundle2);
    }

    public static void a(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, Bundle bundle) {
        Room room;
        Bundle a2;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (!c(bundle) || aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = (Bundle) ZeusTransformUtils.preCheckCast(aVar.e("data_room_back_extra"), Bundle.class, "com.byted.broadcast.lite");
        if (Logger.debug()) {
            StringBuilder sb = new StringBuilder();
            sb.append("next:");
            sb.append(bundle2 != null ? bundle2.toString() : "null");
            Logger.d("BackToRoomDataUtils", sb.toString());
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null && iMicRoomService.isMicRoom(room)) {
            a2 = b(room);
        } else {
            a2 = a(room);
        }
        if (a2 != null) {
            if (bundle2 != null) {
                a2.putBundle("log_extra", bundle2);
            }
            if (bundle.containsKey("enter_from_merge") && bundle.containsKey("challenge_page")) {
                a2.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", bundle.getString("enter_from_merge", "") + "_" + bundle.getString("challenge_page"));
                a2.putLong("live.intent.extra.PRE_ROOM_ID", ((Long) ZeusTransformUtils.preCheckCast(aVar.b("data_room_id", 0L), Long.class, "com.byted.broadcast.lite")).longValue());
            }
            bundle.putBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA", a2);
            com.bytedance.android.livesdk.chatroom.e.a().a(a2.getLong("live.intent.extra.ROOM_ID"), activity2 != null ? activity2.hashCode() : -1);
        }
    }

    public static Bundle b(Bundle bundle) {
        if (bundle == null) {
            return new Bundle();
        }
        Bundle bundle2 = bundle.getBundle("log_extra");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        if (Logger.debug()) {
            Logger.d("BackToRoomDataUtils", "back:" + bundle2.toString());
        }
        bundle2.putInt("orientation", bundle.getInt("orientation", 0));
        bundle2.putBoolean("live.intent.extra.IS_MULTI", bundle.getBoolean("live.intent.extra.IS_MULTI", false));
        bundle2.putInt("live.intent.extra.POSITION", bundle.getInt("live.intent.extra.POSITION", 0));
        if (bundle.containsKey("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE") && !TextUtils.isEmpty(bundle.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE"))) {
            bundle2.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", bundle.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", null));
        }
        if (bundle.containsKey("live.intent.extra.PRE_ROOM_ID") && bundle.getLong("live.intent.extra.PRE_ROOM_ID") > 0) {
            bundle2.putLong("live.intent.extra.PRE_ROOM_ID", bundle.getLong("live.intent.extra.PRE_ROOM_ID", 0L));
        }
        if (bundle.getBoolean("from_mic_room", false)) {
            bundle2.putBoolean("from_mic_room", true);
        }
        bundle2.putBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM", true);
        bundle2.putLong("anchor_id", bundle.getLong("anchor_id", 0L));
        bundle2.remove("live.intent.extra.FROM_PORTAL_ID");
        return bundle2;
    }

    private static boolean c(Bundle bundle) {
        int i = bundle.getInt("back_source", 0);
        return i == 1 || i == 3 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8;
    }
}
