package com.bytedance.android.livesdk.log;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livesdkapi.feed.IFeedSceneTracer;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: FeedSceneTracer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements IFeedSceneTracer {
    private static String a = "ttlive_feed_first_frame_scene_monitor_all";
    private static d e = new d();
    private long b;
    private String c;
    private boolean d = false;

    private d() {
    }

    public static d a() {
        return e;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IFeedSceneTracer
    public void start(String str) {
        this.c = str;
        this.b = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IFeedSceneTracer
    public void realStart(String str) {
        if (!TextUtils.equals(str, this.c)) {
            this.c = null;
            this.d = false;
        } else {
            this.d = true;
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IFeedSceneTracer
    public void end(String str) {
        if (TextUtils.equals(str, this.c) && this.d) {
            this.d = false;
            this.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            HashMap hashMap = new HashMap();
            hashMap.put("scene_type", str);
            hashMap.put(Api.KEY_DURATION, Long.valueOf(elapsedRealtime));
            if (e.a(IHostConfig.class) != null && ((IHostConfig) ZeusTransformUtils.preCheckCast(e.a(IHostConfig.class), IHostConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appConfig() != null) {
                if (((IHostConfig) ZeusTransformUtils.preCheckCast(e.a(IHostConfig.class), IHostConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appConfig().enableLiveVideoMixOpt()) {
                    hashMap.put("opt_enable", 1);
                } else {
                    hashMap.put("opt_enable", 0);
                }
            }
            f.a(a, 0, elapsedRealtime, hashMap);
        }
    }

    public void b() {
        this.c = null;
        this.d = false;
    }
}
