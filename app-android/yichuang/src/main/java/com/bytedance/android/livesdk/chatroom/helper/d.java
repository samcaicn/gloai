package com.bytedance.android.livesdk.chatroom.helper;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: EnterRoomTimeTracer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends com.bytedance.android.live.core.monitor.a {
    private String a;
    private long b;
    private Map<String, String> d;
    private JSONObject e;
    private boolean g;
    private boolean h;
    private String i;
    private boolean j;
    private boolean k;
    private boolean l;
    private Map<String, String> m;
    private boolean n;
    private boolean c = false;
    private SparseArray<a> f = new SparseArray<>();

    /* compiled from: EnterRoomTimeTracer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        start_enter_room,
        start_request_feed,
        end_request_feed,
        start_request_room,
        end_request_room,
        start_setup,
        end_setup,
        room_container_build,
        play_container_build,
        play_container_end,
        start_pull_stream,
        first_frame,
        playing,
        stream_start,
        stream_sdk_dns_analysis_end,
        end_p0_widget_load,
        stream_prepare_block_end,
        stream_player_dns_analysis_end,
        stream_tfo_fall_back_time,
        stream_tcp_connect_end,
        stream_tcp_first_package_end,
        stream_first_video_package_end,
        stream_first_audio_package_end,
        stream_first_video_frame_decode_end,
        stream_first_audio_frame_decode_end,
        stream_first_frame_from_player_core,
        stream_first_frame_render_end,
        stream_video_device_open_start,
        stream_video_device_open_end,
        stream_audio_device_open_start,
        stream_audio_device_open_end,
        stream_prepare_end,
        stream_set_surface_time,
        stream_video_device_wait_start,
        stream_video_device_wait_end,
        stream_find_stream_info_start,
        stream_find_stream_info_end;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    public void a(Bundle bundle) {
        if (bundle == null || this.c) {
            return;
        }
        Bundle b2 = com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.b(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (b2 == null || !b2.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
            long j = bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L);
            String string = bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "");
            if (j < 0 || TextUtils.isEmpty(string)) {
                return;
            }
            this.c = true;
            if (this.f.get(b.playing.ordinal()) == null) {
                this.f.clear();
            }
            this.b = j;
            this.a = string;
            a(b.start_enter_room, j);
            a(b.start_request_feed, bundle.getLong("live.intent.extra.EXTRA_FEED_REQUEST_START_TIME"));
            a(b.end_request_feed, bundle.getLong("live.intent.extra.EXTRA_FEED_REQUEST_END_TIME"));
            a(b.start_request_room, bundle.getLong("live.intent.extra.EXTRA_ROOM_REQUEST_START_TIME"));
            a(b.end_request_room, bundle.getLong("live.intent.extra.EXTRA_ROOM_REQUEST_END_TIME"));
            a(b.start_setup, bundle.getLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME"));
            a(b.start_pull_stream, bundle.getLong("live.intent.extra.EXTRA_START_PULL_STREAM"));
            a(b.end_setup, bundle.getLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME"));
            a(b.room_container_build, bundle.getLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE"));
            a(b.play_container_build, bundle.getLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE"));
            a(b.play_container_end, bundle.getLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_END"));
            this.g = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM", this.g);
            this.h = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_HAS_STREAM_ADDR", this.h);
            this.i = String.valueOf(LiveMode.valueOf(bundle.getInt("live.intent.extra.STREAM_TYPE", 0)).ordinal());
            this.l = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_HIT_CACHE", false);
        }
    }

    public void a(b bVar) {
        a(bVar, System.currentTimeMillis());
    }

    public void a(b bVar, long j) {
        if (j <= 0 || j < this.b || ((a) ZeusTransformUtils.preCheckCast(this.f.get(bVar.ordinal()), a.class, "com.byted.broadcast.lite")) != null) {
            return;
        }
        this.f.put(bVar.ordinal(), new a(bVar.toString(), j));
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        a(b.stream_start, jSONObject.optLong("start"));
        a(b.stream_sdk_dns_analysis_end, jSONObject.optLong("sdk_dns_analysis_end"));
        a(b.stream_prepare_block_end, jSONObject.optLong("prepare_block_end"));
        a(b.stream_player_dns_analysis_end, jSONObject.optLong("player_dns_analysis_end"));
        a(b.stream_tfo_fall_back_time, jSONObject.optLong("tfo_fall_back_time"));
        a(b.stream_tcp_connect_end, jSONObject.optLong("tcp_connect_end"));
        a(b.stream_tcp_first_package_end, jSONObject.optLong("tcp_first_package_end"));
        a(b.stream_first_video_package_end, jSONObject.optLong("first_video_package_end"));
        a(b.stream_first_audio_package_end, jSONObject.optLong("first_audio_package_end"));
        a(b.stream_first_video_frame_decode_end, jSONObject.optLong("first_video_frame_decode_end"));
        a(b.stream_first_audio_frame_decode_end, jSONObject.optLong("first_audio_frame_decode_end"));
        a(b.stream_first_frame_from_player_core, jSONObject.optLong("first_frame_from_player_core"));
        a(b.stream_first_frame_render_end, jSONObject.optLong("first_frame_render_end"));
        a(b.stream_video_device_open_start, jSONObject.optLong("video_device_open_start"));
        a(b.stream_video_device_open_end, jSONObject.optLong("video_device_open_end"));
        a(b.stream_audio_device_open_start, jSONObject.optLong("audio_device_open_start"));
        a(b.stream_audio_device_open_end, jSONObject.optLong("audio_device_open_end"));
        a(b.stream_prepare_end, jSONObject.optLong("prepare_end"));
        a(b.stream_set_surface_time, jSONObject.optLong("set_surface_time"));
        a(b.stream_video_device_wait_start, jSONObject.optLong("video_device_wait_start"));
        a(b.stream_video_device_wait_end, jSONObject.optLong("video_device_wait_end"));
        a(b.stream_find_stream_info_start, jSONObject.optLong("find_stream_info_start"));
        a(b.stream_find_stream_info_end, jSONObject.optLong("find_stream_info_end"));
    }

    public void a() {
        if (this.c) {
            this.c = false;
            long a2 = a(b.start_enter_room, b.playing);
            if (a2 < 0) {
                c();
                return;
            }
            this.d = new HashMap();
            this.e = new JSONObject();
            this.d.put("type", this.a);
            d();
            e();
            this.d.put("duration", String.valueOf(a2));
            glide.a("ttlive_enter_room_duration_all", 0, a2, this.e);
            h.a().a("livesdk_enter_room_duration", this.d, new Object[0]);
            c();
        }
    }

    public void a(long j) {
        if (this.c) {
            this.b = j;
            a(b.start_enter_room, j);
        }
    }

    private void c() {
        this.c = false;
        this.f.clear();
        this.b = 0L;
        this.d = null;
        this.e = null;
        this.a = null;
        this.g = false;
        this.h = false;
        this.i = null;
        this.j = false;
        this.k = false;
        this.n = false;
    }

    public void b() {
        c();
    }

    private long a(b bVar, b bVar2) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.f.get(bVar.ordinal()), a.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.preCheckCast(this.f.get(bVar2.ordinal()), a.class, "com.byted.broadcast.lite");
        if (aVar == null || aVar2 == null || aVar.b() <= 0 || aVar2.b() <= 0 || aVar2.b() - aVar.b() > 3600000) {
            return -1L;
        }
        return Math.max(aVar2.b() - aVar.b(), 0L);
    }

    private void d() {
        if (this.d == null || this.e == null) {
            return;
        }
        i a2 = h.a().a(s.class);
        i a3 = h.a().a(Room.class);
        if (a2 != null) {
            a2.a(this.d);
        }
        if (a3 != null && !this.i.contains("vs")) {
            a3.a(this.d);
        }
        if (this.m != null && this.i.contains("vs")) {
            this.d.putAll(this.m);
        }
        Map<String, String> map = this.d;
        boolean z = this.g;
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        map.put("pre_pull_stream", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        this.d.put("is_hit_cache", this.l ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        this.d.put("has_stream_addr", this.h ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map<String, String> map2 = this.d;
        String str2 = this.i;
        if (str2 == null) {
            str2 = String.valueOf(LiveMode.VIDEO.ordinal());
        }
        map2.put("stream_type", str2);
        this.d.put("push_stream_type", this.j ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : this.k ? IHostAction.IBeautyValueChangeService.GENDER_ALL : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        this.d.put("is_slide", "type_slide".equals(this.a) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Map<String, String> map3 = this.d;
        if (!this.n) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        map3.put("is_share_view", str);
        if (this.d.size() > 0) {
            Iterator<Map.Entry<String, String>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a(this.e, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private void e() {
        if (this.d == null || this.e == null) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.f.valueAt(i), a.class, "com.byted.broadcast.lite");
            if (aVar != null && !TextUtils.isEmpty(aVar.a())) {
                this.d.put(aVar.a, String.valueOf(aVar.b()));
                a(this.e, aVar.a, aVar.b());
            }
        }
    }

    public void a(boolean z) {
        this.g = z;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public void a(boolean z, boolean z2) {
        this.j = z;
        this.k = z2;
    }

    public void a(LiveMode liveMode) {
        if (liveMode == null) {
            liveMode = LiveMode.VIDEO;
        }
        this.i = String.valueOf(liveMode.ordinal());
    }

    /* compiled from: EnterRoomTimeTracer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private String a;
        private long b;

        public a(String str, long j) {
            this.a = str;
            this.b = j;
        }

        public String a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        public String toString() {
            return "Event: " + this.a + " : " + this.b + "\n";
        }
    }
}
