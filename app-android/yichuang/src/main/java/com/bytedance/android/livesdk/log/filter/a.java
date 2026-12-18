package com.bytedance.android.livesdk.log.filter;

import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AbsLiveLogFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<T> implements i<T> {
    private final Map<String, String> a = Collections.synchronizedMap(new HashMap());

    @Override // com.bytedance.android.livesdk.log.filter.i
    public void a(T t) {
    }

    @Override // com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!b()) {
            com.bytedance.android.live.core.b_.a.e("ttlive_log", "thread exception, current thread: " + Thread.currentThread().toString() + ", id: " + Thread.currentThread().getId());
        }
        map2.putAll(this.a);
    }

    @Override // com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map, T t) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!b()) {
            com.bytedance.android.live.core.b_.a.e("ttlive_log", "thread exception, current thread: " + Thread.currentThread().toString() + ", id: " + Thread.currentThread().getId());
        }
        map2.putAll(this.a);
    }

    @Override // com.bytedance.android.livesdk.log.filter.i
    public Map<String, String> a() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.log.filter.i
    public void a(String str, String str2) {
        if (!b()) {
            com.bytedance.android.live.core.b_.a.e("ttlive_log", "thread exception, current thread: " + Thread.currentThread().toString() + ", id: " + Thread.currentThread().getId());
        }
        this.a.put(str, str2);
    }

    @Override // com.bytedance.android.livesdk.log.filter.i
    public void a(String str) {
        this.a.remove(str);
    }

    private boolean b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.bytedance.android.live.core.b_.a.a(6, "ttlive_log", Thread.currentThread().getStackTrace());
        }
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
