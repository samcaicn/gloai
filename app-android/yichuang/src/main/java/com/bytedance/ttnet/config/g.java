package com.bytedance.ttnet.config;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.frameworks.baselib.network.http.cronet.TTAppStateManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.ttnet.TTNetInit;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements SsHttpCall.IHttpCallThrottleControl {
    private static final String m = "g";
    private static String n;
    private static g o;
    private static final Object p = new Object();
    private static final Object q = new Object();
    private final Context a;
    private final boolean b;
    private Map<TTAppStateManager.AppStartState, b> c;
    private String d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private Set<String> i;
    private Map<String, Integer> j;
    private Map<String, Integer> k;
    private AtomicInteger l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b {
        Map<String, Integer> a;
        Set<String> b;
        int c;
        int d;
        int e;

        private b(g gVar) {
            this.a = new HashMap();
            this.b = new HashSet();
            this.c = 1000;
            this.d = 100;
            this.e = 1000;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends PluginBroadcastReceiver {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        class a extends ThreadPlus {
            a(c cVar, String str) {
                super(str);
            }

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public void run() {
                h.b().a();
            }
        }

        c() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"com.bytedance.ttnet.config.appconfig.SYNC_APP_DELAY_CONFIG_ACTION".equals(intent.getAction())) {
                return;
            }
            new a(this, "SyncAppDelayConfig").start();
        }
    }

    private g(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new HashMap();
        this.d = "";
        this.e = false;
        this.f = false;
        this.g = 1000;
        this.h = 100;
        this.i = new HashSet();
        this.j = new HashMap();
        this.k = new ConcurrentHashMap();
        this.l = new AtomicInteger(0);
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = z;
    }

    public static g a(Context context) {
        g gVar;
        SsHttpCall.IHttpCallThrottleControl b2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (g.class) {
            if (o == null) {
                boolean isMainProcessByProcessFlag = ProcessUtils.isMainProcessByProcessFlag(context2);
                o = new g((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), isMainProcessByProcessFlag);
                n = context2.getPackageName();
                if (isMainProcessByProcessFlag) {
                    b2 = o;
                } else {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.bytedance.ttnet.config.appconfig.SYNC_APP_DELAY_CONFIG_ACTION");
                    try {
                        ZeusTransformUtils.registerReceiver(context2, new c(), intentFilter, (String) null, (Handler) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    b2 = h.b();
                }
                SsHttpCall.setThrottleControl(b2);
            }
            gVar = o;
        }
        return gVar;
    }

    public static Map<String, Integer> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap.put(str2, Integer.valueOf(jSONObject.optInt(str2)));
        }
        return hashMap;
    }

    private void a(b bVar) {
        int i;
        synchronized (q) {
            this.f = false;
            this.j = new HashMap();
            this.h = 100;
            this.i = new HashSet();
            this.g = 1000;
            this.k.clear();
            if (bVar == null) {
                if (Logger.debug()) {
                    Logger.d(m, "app delay, config is null, set enable fasle");
                }
                this.e = false;
            } else {
                if (!bVar.b.isEmpty()) {
                    if (Logger.debug()) {
                        Logger.d(m, "app delay, set white list");
                    }
                    this.e = true;
                    this.h = bVar.d;
                    this.i = bVar.b;
                    i = bVar.e;
                } else if (!bVar.a.isEmpty()) {
                    if (Logger.debug()) {
                        Logger.d(m, "app delay, set black list");
                    }
                    this.e = true;
                    this.f = true;
                    this.j = bVar.a;
                    i = bVar.c;
                }
                this.g = i;
            }
            d();
        }
    }

    public static Set<String> b(String str) {
        return TextUtils.isEmpty(str) ? new HashSet() : new HashSet(Arrays.asList(str.split(",")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        a(TTAppStateManager.AppStartState.Default);
    }

    private void b(JSONObject jSONObject) {
        TTAppStateManager.AppStartState appStartState;
        JSONArray optJSONArray = jSONObject.optJSONArray("tt_req_delay_config");
        if (optJSONArray == null) {
            synchronized (p) {
                this.c.clear();
            }
            return;
        }
        if (Logger.debug()) {
            Logger.d(m, "app delay, tnc response config is " + optJSONArray.toString());
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            b bVar = new b();
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                int optInt = optJSONObject.optInt("state", -2);
                if (optInt == -1) {
                    appStartState = TTAppStateManager.AppStartState.NormalStart;
                } else if (optInt == 0) {
                    appStartState = TTAppStateManager.AppStartState.ColdStart;
                } else if (optInt == 1) {
                    appStartState = TTAppStateManager.AppStartState.HotStart;
                } else if (optInt == 2) {
                    appStartState = TTAppStateManager.AppStartState.WarmStart;
                } else if (optInt == 3) {
                    appStartState = TTAppStateManager.AppStartState.WeakNet;
                } else {
                    continue;
                }
                bVar.b = new HashSet();
                bVar.a = new HashMap();
                if (!optJSONObject.isNull("bl_with_delay_ms")) {
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("bl_with_delay_ms");
                    Iterator<String> keys = optJSONObject2.keys();
                    while (keys.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        bVar.a.put(str, Integer.valueOf(optJSONObject2.optInt(str)));
                    }
                    bVar.c = optJSONObject.optInt("bl_disable_time_ms");
                } else if (!optJSONObject.isNull("wl")) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("wl");
                    if (optJSONArray2 != null) {
                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                            bVar.b.add((String) ZeusTransformUtils.preCheckCast(optJSONArray2.opt(i2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                    }
                    bVar.d = optJSONObject.optInt("delay_time_ms");
                    bVar.e = optJSONObject.optInt("wl_disable_time_ms");
                }
                synchronized (p) {
                    a(this.a).c.put(appStartState, bVar);
                }
            }
        }
    }

    private void c() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("tt_state_config", 0).edit();
        edit.putString("tnc_delay_config", this.d);
        SharedPrefsEditorCompat.apply(edit);
    }

    private void d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.e) {
            linkedHashMap.put("app_delay_enable", 1);
        } else {
            linkedHashMap.put("app_delay_enable", 0);
        }
        if (this.f) {
            linkedHashMap.put("app_delay_use_black_list", 1);
        } else {
            linkedHashMap.put("app_delay_use_black_list", 0);
        }
        linkedHashMap.put("app_delay_whitelist_delay_time", Integer.valueOf(this.h));
        Set<String> set = this.i;
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            stringBuffer.append(str + ",");
        }
        linkedHashMap.put("app_delay_white_list", strArr.length > 0 ? stringBuffer.substring(0, stringBuffer.length() - 1) : "");
        linkedHashMap.put("app_delay_black_list", new JSONObject(this.j).toString());
        TTNetInit.getTTNetDepend().saveMapToProvider(this.a, linkedHashMap);
        Intent intent = new Intent("com.bytedance.ttnet.config.appconfig.SYNC_APP_DELAY_CONFIG_ACTION");
        if (!TextUtils.isEmpty(n)) {
            intent.setPackage(n);
        }
        this.a.sendBroadcast(intent);
    }

    public void a() {
        String string = this.a.getSharedPreferences("tt_state_config", 0).getString("tnc_delay_config", "");
        this.d = string;
        if (!TextUtils.isEmpty(string)) {
            try {
                b(new JSONObject(this.d));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (Logger.debug()) {
            Logger.d(m, "app delay, From local, mTncDelayConfigString is " + this.d);
        }
        if (this.b) {
            a(TTAppStateManager.getAppDelayState());
        }
    }

    public void a(TTAppStateManager.AppStartState appStartState) {
        synchronized (p) {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (Logger.debug()) {
                    Logger.d(m, "app delay," + stackTraceElement.toString());
                }
            }
            if (Logger.debug()) {
                Logger.d(m, "app delay, set app start state : " + appStartState);
            }
            a((b) ZeusTransformUtils.preCheckCast(this.c.get(appStartState), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            TTAppStateManager.setAppDelayState(appStartState);
            if (appStartState == TTAppStateManager.AppStartState.ColdStart && this.e) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.ttnet.config.-$$Lambda$g$OZQ9ouasaR8Lb_F--zcob6Pw4vA
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.this.b();
                    }
                }, this.g);
            }
        }
    }

    public void a(JSONObject jSONObject) {
        this.d = jSONObject.toString();
        c();
        b(jSONObject);
        a(this.a).a(TTAppStateManager.getAppDelayState());
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public int getDelayTimeByApp(String str) {
        int intValue = this.f ? ((Integer) ZeusTransformUtils.preCheckCast(this.j.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() : this.h;
        if (intValue > 0) {
            this.l.incrementAndGet();
        }
        this.k.put(str, Integer.valueOf(intValue));
        return this.h;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean isAppDelayHandleEnable() {
        return this.e;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean isInAppDelayBlackList(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        boolean a2 = com.bytedance.ttnet.retrofit.a.a(str, this.j.keySet());
        boolean debug = Logger.debug();
        if (a2) {
            if (debug) {
                str2 = m;
                sb = new StringBuilder();
                str3 = "app delay, delay, matched with black list, path is ";
                sb.append(str3);
                sb.append(str);
                Logger.d(str2, sb.toString());
            }
        } else if (debug) {
            str2 = m;
            sb = new StringBuilder();
            str3 = "app delay, not delay, not matched with black list, path is ";
            sb.append(str3);
            sb.append(str);
            Logger.d(str2, sb.toString());
        }
        return a2;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean isInAppDelayWhiteList(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        boolean a2 = com.bytedance.ttnet.retrofit.a.a(str, this.i);
        boolean debug = Logger.debug();
        if (a2) {
            if (debug) {
                str2 = m;
                sb = new StringBuilder();
                str3 = "app delay, not delay, matched with white list, path is ";
                sb.append(str3);
                sb.append(str);
                Logger.d(str2, sb.toString());
            }
        } else if (debug) {
            str2 = m;
            sb = new StringBuilder();
            str3 = "app delay, delay, not matched with white list, path is ";
            sb.append(str3);
            sb.append(str);
            Logger.d(str2, sb.toString());
        }
        return a2;
    }

    @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallThrottleControl
    public boolean shouldBeDelayedByApp(String str) {
        if (Logger.debug()) {
            Logger.d(m, "app delay, App delay enable: " + this.e);
        }
        if (this.e) {
            return this.f ? isInAppDelayBlackList(str) : !isInAppDelayWhiteList(str);
        }
        return false;
    }
}
