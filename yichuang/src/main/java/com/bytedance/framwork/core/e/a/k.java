package com.bytedance.framwork.core.e.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.services.apm.api.IHttpService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: SDKContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    private static volatile Context a;
    private static Map<String, String> c;
    private static FileLock d;
    private static boolean f;
    private static final ConcurrentHashMap<Long, JSONObject> b = new ConcurrentHashMap<>();
    private static volatile boolean e = false;

    public static synchronized void a(Context context) {
        synchronized (k.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a != null) {
                return;
            }
            a = context2;
        }
    }

    public static Context getContext() {
        return a;
    }

    public static synchronized JSONObject a(long j) {
        JSONObject jSONObject;
        synchronized (k.class) {
            jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(b.get(Long.valueOf(j)), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return jSONObject;
    }

    public static synchronized JSONObject a() {
        synchronized (k.class) {
            ConcurrentHashMap<Long, JSONObject> concurrentHashMap = b;
            Iterator<Long> it = concurrentHashMap.keySet().iterator();
            if (!it.hasNext()) {
                return null;
            }
            return (JSONObject) ZeusTransformUtils.preCheckCast(concurrentHashMap.get((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static synchronized void a(String str, JSONObject jSONObject) {
        synchronized (k.class) {
            try {
                b.put(Long.valueOf(Long.parseLong(str)), jSONObject);
            } catch (Exception e2) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "setHeader", e2);
            }
        }
    }

    public static Map<String, String> b() {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c.get(Api.KEY_DEVICE_ID), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return c;
        }
        Iterator<Long> it = b.keySet().iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(b.get((Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jSONObject != null) {
                try {
                    Long.parseLong(jSONObject.optString(Api.KEY_DEVICE_ID));
                    c.put(Api.KEY_DEVICE_ID, jSONObject.optString(Api.KEY_DEVICE_ID));
                    break;
                } catch (Throwable unused) {
                }
            }
        }
        return c;
    }

    public static void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        if (c == null) {
            c = new HashMap();
        }
        Map<? extends String, ? extends String> map3 = c;
        map3.putAll(map3);
        c.remove(Api.KEY_AID);
    }

    public static synchronized boolean c() {
        synchronized (k.class) {
            try {
                if (e) {
                    return true;
                }
                File g = a.g();
                if (!g.exists()) {
                    g.createNewFile();
                }
                FileChannel channel = new RandomAccessFile(g, "rw").getChannel();
                if (channel != null) {
                    FileLock tryLock = channel.tryLock();
                    d = tryLock;
                    e = tryLock.isValid();
                }
                return e;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    public static boolean d() {
        return f;
    }

    public static com.bytedance.services.apm.api.c a(String str, Map<String, String> map, byte[] bArr) throws Exception {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHttpService iHttpService = (IHttpService) ZeusTransformUtils.preCheckCast(com.bytedance.news.common.service.manager.d.a(IHttpService.class), IHttpService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHttpService != null) {
            return iHttpService.doPost(str, bArr, map2);
        }
        return com.bytedance.framwork.core.e.a.b.a.a(str, bArr, map2);
    }
}
