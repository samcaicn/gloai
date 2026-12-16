package com.bytedance.bdinstall.l;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.bdinstall.af;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.as;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SensitiveUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    private static final r<String> a = new r<String>() { // from class: com.bytedance.bdinstall.l.q.1
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String create(Object... objArr) {
            return q.j((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ai) ZeusTransformUtils.preCheckCast(objArr[1], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    private static final r<String[]> b = new r<String[]>() { // from class: com.bytedance.bdinstall.l.q.2
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String[] create(Object... objArr) {
            return q.b((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ai) ZeusTransformUtils.preCheckCast(objArr[1], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    private static final r<JSONArray> c = new r<JSONArray>() { // from class: com.bytedance.bdinstall.l.q.3
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONArray create(Object... objArr) {
            return q.e((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ai) ZeusTransformUtils.preCheckCast(objArr[1], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    private static final r<String> d = new r<String>() { // from class: com.bytedance.bdinstall.l.q.4
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String create(Object... objArr) {
            return q.f((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ai) ZeusTransformUtils.preCheckCast(objArr[1], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    private static final r<String> e = new r<String>() { // from class: com.bytedance.bdinstall.l.q.5
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String create(Object... objArr) {
            if (p.F() && p.b((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return "";
            }
            af a2 = as.a((String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a2 != null) {
                return a2.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ai) ZeusTransformUtils.preCheckCast(objArr[2], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return null;
        }
    };
    private static final r<JSONArray> f = new r<JSONArray>() { // from class: com.bytedance.bdinstall.l.q.6
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONArray create(Object... objArr) {
            af a2 = as.a((String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a2 != null) {
                return a2.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return new JSONArray();
        }
    };
    private static final r<String> g = new r<String>() { // from class: com.bytedance.bdinstall.l.q.7
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String create(Object... objArr) {
            ai aiVar = (ai) ZeusTransformUtils.preCheckCast(objArr[0], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return aiVar != null ? aiVar.aa().j() : "";
        }
    };

    static /* synthetic */ String j(Context context, ai aiVar) {
        return k((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
    }

    private static String k(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        if ((aiVar == null || aiVar.V()) && !h.a(context2)) {
            return null;
        }
        return as.a(String.valueOf(aiVar.a())).b(context2, aiVar);
    }

    public static String a(Context context, ai aiVar) {
        return (String) ZeusTransformUtils.preCheckCast(a.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static String[] b(Context context, ai aiVar) {
        String[] d2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || p.E() || ((aiVar == null || aiVar.V()) && !h.a(context2))) {
            return new String[0];
        }
        af a2 = as.a(String.valueOf(aiVar.a()));
        return (a2 == null || (d2 = a2.d(context2, aiVar)) == null) ? new String[0] : d2;
    }

    public static String[] c(Context context, ai aiVar) {
        return b.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
    }

    public static JSONArray d(Context context, ai aiVar) {
        return (JSONArray) ZeusTransformUtils.preCheckCast(c.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar), JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static JSONArray e(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONArray jSONArray = new JSONArray();
        if ((aiVar == null || aiVar.V()) && !h.a(context2)) {
            return new JSONArray();
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    af a2 = as.a(String.valueOf(aiVar.a()));
                    jSONArray.put(a(a2 != null ? a2.a(context2, 0, aiVar) : null, 0, "meid"));
                } catch (Exception e2) {
                    if (ZeusTransformUtils.instanceOf(e2, SecurityException.class)) {
                        com.bytedance.bdinstall.q.c("读取imei没有权限");
                    } else {
                        e2.printStackTrace();
                    }
                }
                try {
                    af a3 = as.a(String.valueOf(aiVar.a()));
                    jSONArray.put(a(a3 != null ? a3.a(context2, 1, aiVar) : null, 1, "meid"));
                } catch (Exception e3) {
                    if (ZeusTransformUtils.instanceOf(e3, SecurityException.class)) {
                        com.bytedance.bdinstall.q.c("读取imei没有权限");
                    } else {
                        e3.printStackTrace();
                    }
                }
                try {
                    af a4 = as.a(String.valueOf(aiVar.a()));
                    jSONArray.put(a(a4 != null ? a4.b(context2, 0, aiVar) : null, 0, "imei"));
                } catch (Exception e4) {
                    if (ZeusTransformUtils.instanceOf(e4, SecurityException.class)) {
                        com.bytedance.bdinstall.q.c("读取imei没有权限");
                    } else {
                        e4.printStackTrace();
                    }
                }
                try {
                    af a5 = as.a(String.valueOf(aiVar.a()));
                    jSONArray.put(a(a5 != null ? a5.b(context2, 1, aiVar) : null, 1, "imei"));
                } catch (Exception e5) {
                    if (ZeusTransformUtils.instanceOf(e5, SecurityException.class)) {
                        com.bytedance.bdinstall.q.c("读取imei没有权限");
                    } else {
                        e5.printStackTrace();
                    }
                }
            } else {
                af a6 = as.a(String.valueOf(aiVar.a()));
                jSONArray.put(a(a6 == null ? null : a6.a(context2, 0), 0, MagicNumber.UNKNOWN));
                if (a6 != null) {
                    r9 = a6.a(context2, 1);
                }
                jSONArray.put(a(r9, 1, MagicNumber.UNKNOWN));
            }
        } catch (Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, SecurityException.class)) {
                com.bytedance.bdinstall.q.c("读取imei没有权限");
            } else {
                th.printStackTrace();
            }
        }
        return jSONArray;
    }

    private static JSONObject a(String str, int i, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("id", str);
            jSONObject.put("slot_index", i);
            jSONObject.put("type", str2);
        }
        return jSONObject;
    }

    public static String f(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 26 || context2.getApplicationInfo().targetSdkVersion < 26 || (!(aiVar == null || aiVar.V()) || h.a(context2))) {
            return as.a(String.valueOf(aiVar.a())).c(context2, aiVar);
        }
        return null;
    }

    public static String g(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aiVar.X()) {
            return (String) ZeusTransformUtils.preCheckCast(d.get(context2, aiVar), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public static String h(Context context, ai aiVar) {
        return (String) ZeusTransformUtils.preCheckCast(e.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), String.valueOf(aiVar.a()), aiVar), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static JSONArray i(Context context, ai aiVar) {
        return (JSONArray) ZeusTransformUtils.preCheckCast(f.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), String.valueOf(aiVar.a()), aiVar), JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static String a(ai aiVar) {
        return aiVar.aa().g();
    }

    public static String b(ai aiVar) {
        return aiVar.aa().f();
    }

    public static String c(ai aiVar) {
        return aiVar.aa().h();
    }

    public static String d(ai aiVar) {
        return aiVar.aa().i();
    }

    public static String e(ai aiVar) {
        return (String) ZeusTransformUtils.preCheckCast(g.get(aiVar), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
