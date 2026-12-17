package com.bytedance.android.livesdk.chatroom.backtrack;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.HashMap;

/* compiled from: AnchorBacktrackLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static void a(boolean z, boolean z2, String str, String str2, LiveMode liveMode) {
        if (z) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", str);
            hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
            hashMap.put("_param_live_platform", "live");
            hashMap.put("event_belong", "live");
            hashMap.put("event_page", z2 ? "live_take_page" : "live_take_detail");
            hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_swich_open", hashMap, new Object[0]);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("anchor_id", str);
        hashMap2.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
        hashMap2.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap2.put("_param_live_platform", "live");
        hashMap2.put("event_belong", "live");
        hashMap2.put("event_page", z2 ? "live_take_page" : "live_take_detail");
        hashMap2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_swich_close", hashMap2, new Object[0]);
    }

    public static void a(String str, String str2, LiveMode liveMode) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", str);
        hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap.put("_param_live_platform", "live");
        hashMap.put("event_belong", "live");
        hashMap.put("event_page", "live_take_detail");
        hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_button_click", hashMap, new Object[0]);
    }

    public static void b(String str, String str2, LiveMode liveMode) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", str);
        hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap.put("_param_live_platform", "live");
        hashMap.put("event_belong", "live");
        hashMap.put("event_page", "live_take_detail");
        hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_start", hashMap, new Object[0]);
    }

    public static void a(long j, String str, String str2, LiveMode liveMode) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", str);
        hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap.put("_param_live_platform", "live");
        hashMap.put("event_belong", "live");
        hashMap.put("event_page", "live_take_detail");
        hashMap.put("duration", String.valueOf(j));
        hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_over", hashMap, new Object[0]);
    }

    public static void a(boolean z, long j, String str, String str2, LiveMode liveMode) {
        if (z) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", str);
            hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
            hashMap.put("duration", String.valueOf(j));
            hashMap.put("_param_live_platform", "live");
            hashMap.put("event_belong", "live");
            hashMap.put("event_page", "live_take_detail");
            hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_video_download", hashMap, new Object[0]);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("anchor_id", str);
        hashMap2.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
        hashMap2.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap2.put("duration", String.valueOf(j));
        hashMap2.put("_param_live_platform", "live");
        hashMap2.put("event_belong", "live");
        hashMap2.put("event_page", "live_take_detail");
        hashMap2.put("save_type", "download");
        hashMap2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_video_save_fail", hashMap2, new Object[0]);
    }

    public static void b(boolean z, long j, String str, String str2, LiveMode liveMode) {
        if (z) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", str);
            hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
            hashMap.put("duration", String.valueOf(j));
            hashMap.put("_param_live_platform", "live");
            hashMap.put("event_belong", "live");
            hashMap.put("event_page", "live_take_detail");
            hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_video_save", hashMap, new Object[0]);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("anchor_id", str);
        hashMap2.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
        hashMap2.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        hashMap2.put("duration", String.valueOf(j));
        hashMap2.put("_param_live_platform", "live");
        hashMap2.put("event_belong", "live");
        hashMap2.put("event_page", "live_take_detail");
        hashMap2.put("save_type", "save");
        hashMap2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_video_save_fail", hashMap2, new Object[0]);
    }

    public static void a(boolean z, String str, String str2, LiveMode liveMode) {
        if (com.bytedance.android.livesdk.utils.b.m()) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", str);
            hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(liveMode));
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
            hashMap.put("_param_live_platform", "live");
            hashMap.put("event_belong", "live");
            hashMap.put("isOpen", z ? "open" : "close");
            hashMap.put("request_page", com.bytedance.android.livesdk.utils.b.n());
            hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_swich_use", hashMap, new Object[0]);
            com.bytedance.android.livesdk.utils.b.l();
        }
    }

    public static void a(boolean z, String str, String str2, String str3) {
        if (com.bytedance.android.livesdk.utils.b.m()) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", str);
            hashMap.put("live_type", str3);
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, str2);
            hashMap.put("_param_live_platform", "live");
            hashMap.put("event_belong", "live");
            hashMap.put("isOpen", z ? "open" : "close");
            hashMap.put("request_page", com.bytedance.android.livesdk.utils.b.n());
            hashMap.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_back_record_swich_use", hashMap, new Object[0]);
            com.bytedance.android.livesdk.utils.b.l();
        }
    }
}
