package com.bytedance.android.livesdk.gift.platform.core;

import android.text.TextUtils;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveGiftMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {
    private static String c(String str) {
        return com.bytedance.android.live.core.c.e.a(str);
    }

    private static String d(String str) {
        return com.bytedance.android.live.core.c.e.b(str);
    }

    public static void a(long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("gift_id", Long.valueOf(j));
        hashMap.put("gift_icon_url", str);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_icon_load_status"), 0, hashMap);
    }

    public static void a(long j, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("gift_id", Long.valueOf(j));
        hashMap.put("gift_icon_url", str);
        hashMap.put("error_msg", str2);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_icon_load_status"), 1, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_icon_load_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_icon_load_status", 1, hashMap);
    }

    public static void a(long j, int i, long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put("asset_id", Long.valueOf(j));
        hashMap.put("asset_type", Integer.valueOf(i));
        hashMap.put("download_assets_from", Long.valueOf(j2));
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_download_status"), 0, hashMap);
    }

    public static void a(long j, int i, long j2, int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("asset_id", Long.valueOf(j));
        hashMap.put("asset_type", Integer.valueOf(i));
        hashMap.put("download_assets_from", Long.valueOf(j2));
        hashMap.put("error_code", Integer.valueOf(i2));
        hashMap.put("error_msg", str);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_download_status"), 1, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_asset_download_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_asset_download_status", 1, hashMap);
    }

    public static void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("link_mode", str);
        hashMap.put("is_interact_empty", str2);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_guest_list_is_empty"), 1, hashMap);
    }

    public static void a(long j, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("asset_id", Long.valueOf(j));
        hashMap.put("source_type", Integer.valueOf(i));
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_download_source"), 0, hashMap);
    }

    public static void a(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("source_type", Integer.valueOf(i));
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_download_list_status"), 0, hashMap);
    }

    public static void a(String str, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_msg", str);
        hashMap.put("source_type", Integer.valueOf(i));
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_download_list_status"), 1, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_asset_download_list_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_asset_download_list_status", 1, hashMap);
    }

    public static void a(long j) {
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_list_status"), 0, j);
    }

    public static void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_msg", str);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_list_status"), 1, 0L, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_list_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_list_status", 1, hashMap);
    }

    public static void b(long j) {
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_prop_list_status"), 0, j);
    }

    public static void b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_msg", str);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_prop_list_status"), 1, 0L, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_prop_list_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_prop_list_status", 1, hashMap);
    }

    public static void c(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("gift_id", Long.valueOf(j));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(currentRoom.getId()));
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_id_not_found"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_id_not_found", 1, hashMap);
    }

    public static void a(long j, long j2, String str, long j3) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("gift_id", Long.valueOf(j));
        hashMap.put("log_id", str);
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_send_status"), 0, j3, hashMap);
    }

    public static void a(long j, long j2, Throwable th) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("gift_id", Long.valueOf(j));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            hashMap.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b()));
        } else if (ZeusTransformUtils.instanceOf(th, HttpResponseException.class)) {
            hashMap.put("http_status_code", Integer.valueOf(((HttpResponseException) ZeusTransformUtils.preCheckCast(th, HttpResponseException.class, "com.byted.broadcast.lite")).getStatusCode()));
        } else {
            hashMap.put("error_code", 0);
        }
        if (th != null) {
            hashMap.put("error_msg", th.getMessage());
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_send_status"), 1, 0L, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_send_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_send_status", 1, hashMap);
    }

    public static void b(long j, long j2, String str, long j3) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("gift_id", Long.valueOf(j));
        hashMap.put("log_id", str);
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_xg_gift_send"), 0, j3, hashMap);
    }

    public static void b(long j, long j2, Throwable th) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("gift_id", Long.valueOf(j));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            hashMap.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b()));
        } else {
            hashMap.put("error_code", 0);
        }
        hashMap.put("error_msg", th.getMessage());
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_xg_gift_send"), 1, 0L, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_xg_gift_send"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_xg_gift_send", 1, hashMap);
    }

    public static void c(long j, long j2, String str, long j3) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("prop_id", Long.valueOf(j));
        hashMap.put("log_id", str);
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_prop_send_status"), 0, j3, hashMap);
    }

    public static void c(long j, long j2, Throwable th) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("prop_id", Long.valueOf(j));
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            hashMap.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b()));
        } else if (ZeusTransformUtils.instanceOf(th, HttpResponseException.class)) {
            hashMap.put("http_status_code", Integer.valueOf(((HttpResponseException) ZeusTransformUtils.preCheckCast(th, HttpResponseException.class, "com.byted.broadcast.lite")).getStatusCode()));
        } else {
            hashMap.put("error_code", 0);
        }
        hashMap.put("error_msg", th.getMessage());
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_prop_send_status"), 1, 0L, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_prop_send_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_prop_send_status", 1, hashMap);
    }

    public static void a(boolean z, long j, String str, int i, String str2, int i2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("asset_id", Long.valueOf(j));
        hashMap.put(IHostAction.BUNDLE_URL, str);
        hashMap.put("error_code", Integer.valueOf(i));
        hashMap.put("error_msg", str2);
        hashMap.put("asset_show_extra", Integer.valueOf(i2));
        hashMap.put("gift_player_type", str3);
        if (TextUtils.equals("TTGiftPlayerImpl", str3) || TextUtils.equals("TTEnginePlayerImpl", str3)) {
            hashMap.put("gift_ttplayer_hardcore", LiveSettingKeys.LIVE_GIFT_TTPLAYER_USE_HARDCORE.getValue());
        }
        hashMap.put("log_id", str4);
        if (z) {
            com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_show_status"), 0, hashMap);
            return;
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_show_status"), 1, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_gift_asset_show_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_asset_show_status", 1, hashMap);
    }

    public static void b(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("gift_page_type", Integer.valueOf(i));
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(currentRoom.getId()));
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_panel_red_dot_show"), 0, hashMap);
    }

    public static void a(long j, long j2, String str, int i, String str2, long j3) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("gift_id", Long.valueOf(j));
        hashMap.put("log_id", str);
        hashMap.put("count", Integer.valueOf(i));
        hashMap.put("send_gift_position", str2);
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_cny_gift_send_status"), 0, j3, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_cny_gift_send_status", 0, hashMap);
    }

    public static void a(long j, long j2, int i, String str, Throwable th) {
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, Long.valueOf(j2));
        hashMap.put("gift_id", Long.valueOf(j));
        hashMap.put("count", Integer.valueOf(i));
        hashMap.put("send_gift_position", str);
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.put("anchor_id", currentRoom.getOwnerUserId());
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
            hashMap.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b()));
        } else {
            hashMap.put("error_code", 0);
        }
        if (th != null) {
            hashMap.put("error_msg", th.getMessage());
        }
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_cny_gift_send_status"), 1, 0L, hashMap);
        com.bytedance.android.live.core.monitor.f.a(d("ttlive_cny_gift_send_status"), 1, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_cny_gift_send_status", 1, hashMap);
    }

    public static void a(int i, long j, long j2, float f, float f2) {
        HashMap hashMap = new HashMap();
        hashMap.put("assets_count", Integer.valueOf(i));
        hashMap.put("assets_size", Long.valueOf(j));
        hashMap.put("total_time", Long.valueOf(j2));
        hashMap.put("download_speed", Float.valueOf(f));
        hashMap.put("average_time", Float.valueOf(f2));
        com.bytedance.android.live.core.monitor.f.a(c("ttlive_gift_asset_download_duration_status"), 0, hashMap);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.b.n, "ttlive_gift_asset_download_duration_status", 0, hashMap);
    }
}
