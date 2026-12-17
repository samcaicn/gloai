package com.bytedance.android.livesdk.player;

import android.os.SystemClock;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: LivePlayerMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l extends com.bytedance.android.live.core.monitor.a {
    private com.bytedance.android.livesdk.live.b.a a;
    private volatile boolean c;
    private ai f;
    private long b = 0;
    private volatile boolean d = false;
    private int e = 0;

    public void a(com.bytedance.android.livesdk.live.b.a aVar) {
        if (aVar != null) {
            this.a = aVar;
        } else {
            this.b = SystemClock.uptimeMillis();
        }
    }

    public long a() {
        long uptimeMillis;
        com.bytedance.android.livesdk.live.b.a aVar = this.a;
        if (aVar != null) {
            uptimeMillis = aVar.a();
        } else {
            uptimeMillis = this.b > 0 ? SystemClock.uptimeMillis() - this.b : 0L;
        }
        this.a = null;
        this.b = 0L;
        return uptimeMillis;
    }

    public void a(long j, String str) {
        if (this.c) {
            return;
        }
        this.c = true;
        com.bytedance.android.livesdk.live.b.a aVar = this.a;
        String str2 = aVar != null ? aVar.a : "other";
        long a = a();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "enter_room_type", str2);
        a(jSONObject, IPerformanceManager.Params.room_id, j);
        a(jSONObject, "pull_url", str);
        a(jSONObject, "enable_pb", ((Boolean) ZeusTransformUtils.preCheckCast(NetworkSettingKeys.ENABLE_PB_REQUESTS.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? "1" : Room.USER_FROM_TIMELINE);
        com.bytedance.android.live.core.monitor.f.a("ttlive_audience_enter_room_all", 0, a, jSONObject);
    }

    public void a(int i, String str, long j, String str2, String str3) {
        if (this.c) {
            return;
        }
        this.c = true;
        com.bytedance.android.livesdk.live.b.a aVar = this.a;
        String str4 = aVar != null ? aVar.a : "other";
        a();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "enter_room_type", str4);
        a(jSONObject, IPerformanceManager.Params.room_type, str2);
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        a(jSONObject, IPerformanceManager.Params.room_id, j);
        a(jSONObject, "pull_url", str3);
        com.bytedance.android.live.core.monitor.f.b("ttlive_audience_enter_room_all", 1, jSONObject);
        com.bytedance.android.live.core.monitor.f.a("ttlive_audience_enter_room_error", 1, jSONObject);
        com.bytedance.android.livesdk.log.a.a.a().a(com.bytedance.android.livesdk.log.a.b.Room.n, "ttlive_audience_enter_room", 1, jSONObject);
    }

    public void a(long j) {
        if (this.c) {
            return;
        }
        this.c = true;
        com.bytedance.android.livesdk.live.b.a aVar = this.a;
        String str = aVar != null ? aVar.a : "other";
        long a = a();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "enter_room_type", str);
        a(jSONObject, IPerformanceManager.Params.room_id, j);
        com.bytedance.android.live.core.monitor.f.a("ttlive_audience_enter_room_all", 2, a, jSONObject);
        com.bytedance.android.live.core.monitor.f.a("ttlive_audience_enter_room_error", 2, jSONObject);
        com.bytedance.android.livesdk.log.a.a.a().a(com.bytedance.android.livesdk.log.a.b.Room.n, "ttlive_audience_enter_room", 2, jSONObject);
    }

    public void a(aj ajVar) {
        if (this.d) {
            return;
        }
        if (ajVar.a != 115) {
            this.d = true;
        }
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "exit_code", ajVar.a);
        if (ajVar.b != null) {
            a(jSONObject, "exit_msg", ajVar.b);
        }
        a(jSONObject, IPerformanceManager.Params.room_id, ajVar.d);
        a(jSONObject, "real_error_code", ajVar.e);
        if (ajVar.c != null) {
            a(jSONObject, "room_info", ajVar.c);
        }
        if (ajVar.a()) {
            com.bytedance.android.live.core.monitor.f.a("ttlive_audience_leave_room_error", ajVar.a, jSONObject);
        } else {
            com.bytedance.android.live.core.monitor.f.a("ttlive_audience_leave_room", ajVar.a, jSONObject);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("service_name", "ttlive_audience_leave_room");
        hashMap.put("exit_code", String.valueOf(ajVar.a));
        if (ajVar.b != null) {
            hashMap.put("exit_msg", ajVar.b);
        }
        hashMap.put(IPerformanceManager.Params.room_id, String.valueOf(ajVar.d));
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", hashMap);
    }

    public void b(int i, String str, long j, String str2, String str3) {
        int i2 = this.e;
        if (i2 == 1) {
            return;
        }
        if (i2 == 2) {
            a(i, str, j, str2, str3);
        } else if (this.f == null) {
            this.f = new ai(i, str, j, str2, str3);
        }
    }

    public void b() {
        this.e = 2;
        ai aiVar = this.f;
        if (aiVar != null) {
            a(aiVar.a, this.f.b, this.f.c, this.f.d, this.f.e);
            this.f = null;
        }
    }

    public void c() {
        this.e = 1;
    }
}
