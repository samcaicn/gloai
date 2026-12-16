package com.bytedance.sdk.component.log.impl.b;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.component.log.impl.core.d;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventDebugUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static final LinkedList<String> a = new LinkedList<>();
    public static final LinkedList<String> b = new LinkedList<>();
    public static final LinkedList<String> c = new LinkedList<>();
    public static final LinkedList<String> d = new LinkedList<>();

    public static synchronized String a(String str) {
        String sb;
        synchronized (a.class) {
            LinkedList<String> linkedList = b;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sb2.append(",");
            }
            sb = sb2.toString();
        }
        return sb;
    }

    public static synchronized String b(String str) {
        String sb;
        synchronized (a.class) {
            LinkedList<String> linkedList = c;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sb2.append(",");
            }
            sb = sb2.toString();
        }
        return sb;
    }

    public static synchronized String a() {
        String sb;
        synchronized (a.class) {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                sb2.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sb2.append(",");
            }
            sb = sb2.toString();
        }
        return sb;
    }

    public static synchronized void c(String str) {
        synchronized (a.class) {
            LinkedList<String> linkedList = d;
            if (linkedList.size() > 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
        }
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString(Api.COL_LABEL);
    }

    public static String b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("log_extra");
        if (!TextUtils.isEmpty(optString)) {
            try {
                return new JSONObject(optString).optString("req_id");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static void a(com.bytedance.sdk.component.log.impl.c.a aVar) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            JSONObject g = aVar2.g();
            String a2 = a(g);
            b(g);
            if (aVar2.d() == 0) {
                a(g, "net");
                String optString = g.optString("ad_extra_data");
                if (!TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject = new JSONObject(optString);
                    if (TextUtils.isEmpty(jSONObject.optString("upload_labels"))) {
                        jSONObject.put("upload_labels", b(a2 + "_" + d(g)));
                        jSONObject.put("logid_move", a());
                    }
                    g.put("ad_extra_data", jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("upload_labels", b(a2 + "_" + d(g)));
                jSONObject2.put("logid_move", a());
                g.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
    }

    public static void b(com.bytedance.sdk.component.log.impl.c.a aVar) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (i.d().l().isOpenMonitor()) {
                d.d.a(System.currentTimeMillis() - aVar2.h());
                aVar2.b(System.currentTimeMillis());
                String a2 = a(aVar2.g());
                b(aVar2.g());
                if (aVar2.d() == 0) {
                    a(aVar2.g(), "save");
                    JSONObject g = aVar2.g();
                    String optString = aVar2.g().optString("ad_extra_data");
                    if (!TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject = new JSONObject(optString);
                        if (TextUtils.isEmpty(jSONObject.optString("save_labels"))) {
                            jSONObject.put("save_labels", a(a2 + "_" + d(g)));
                        }
                        g.put("ad_extra_data", jSONObject.toString());
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("save_labels", a(a2 + "_" + d(g)));
                    g.put("ad_extra_data", jSONObject2.toString());
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void a(com.bytedance.sdk.component.log.impl.c.a aVar, String str) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject g = aVar2.g();
        String a2 = a(g);
        String b2 = b(g);
        if (aVar2.d() == 0) {
            c(a2 + "_" + b2 + "_" + d(g) + "_" + str);
        }
    }

    public static void a(JSONObject jSONObject, String str) {
        try {
            if (i.d().l().isDebug()) {
                String str2 = "log_show_" + str;
                c.a(str2, "label:" + jSONObject.optString(Api.COL_LABEL) + " index:" + d(jSONObject) + "_" + c(jSONObject));
            }
        } catch (Exception unused) {
        }
    }

    public static long c(JSONObject jSONObject) {
        try {
            return new JSONObject(jSONObject.optString("ad_extra_data")).optLong("new_create_time");
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static long d(JSONObject jSONObject) {
        try {
            return new JSONObject(jSONObject.optString("ad_extra_data")).optLong("global_event_index");
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }
}
