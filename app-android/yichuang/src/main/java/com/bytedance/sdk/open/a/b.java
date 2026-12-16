package com.bytedance.sdk.open.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.core.OpenHostSettingService;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.f.d;
import com.bytedance.sdk.open.aweme.f.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static volatile b a;
    private boolean b;
    private SharedPreferences c;
    private SharedPreferences.Editor d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;

        a(String str, long j) {
            this.a = str;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!b.this.b) {
                b.this.b = true;
                b.this.a();
            }
            synchronized (this) {
                try {
                    if (!b.this.c.contains(this.a)) {
                        b.this.c.edit().putString(this.a, String.valueOf(this.b)).apply();
                        d.a("OpenAbManager", "put vid key=" + this.a);
                    } else if (this.b != Long.parseLong(b.this.c.getString(this.a, Room.USER_FROM_TIMELINE))) {
                        b.this.c.edit().putString(this.a, String.valueOf(this.b)).apply();
                        d.a("OpenAbManager", "put vid key=" + this.a);
                    }
                } catch (Exception e) {
                    d.d("OpenAbManager", "updateVidInfo", e);
                }
            }
            b.this.a();
        }
    }

    private b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = false;
        SharedPreferences sharedPreferences = context2.getSharedPreferences("_douyin_open_sdk.ab.exposed.vids.sp", 0);
        this.c = sharedPreferences;
        this.d = sharedPreferences.edit();
    }

    public static b a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context2);
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.c.getAll().values()) {
                if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                    arrayList.add((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            OpenHostSettingService openHostSettingService = (OpenHostSettingService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenHostSettingService.class), OpenHostSettingService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (openHostSettingService != null) {
                List<String> exposeVids = openHostSettingService.getExposeVids();
                if (exposeVids != null) {
                    arrayList.addAll(exposeVids);
                }
                openHostSettingService.setExposeVids(arrayList);
            }
        } catch (Exception e) {
            d.d("OpenAbManager", "updateAllAppExposeVids", e);
        }
    }

    public void a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        long optLong = jSONObject.optLong(str, -1L);
        if (optLong <= 0) {
            return;
        }
        i.a(new a(str, optLong));
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!this.b) {
            this.b = true;
            a();
        }
        synchronized (this) {
            Iterator<String> it = this.c.getAll().keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    if (jSONObject.has(str)) {
                        try {
                            if (jSONObject.optLong(str) != Long.parseLong(this.c.getString(str, Room.USER_FROM_TIMELINE))) {
                                this.d.remove(str);
                                d.a("OpenAbManager", "remove vid key=" + str);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        this.d.remove(str);
                        d.a("OpenAbManager", "remove vid key=" + str);
                    }
                    this.d.apply();
                } catch (Exception e2) {
                    d.d("OpenAbManager", e2);
                }
            }
            a();
        }
    }
}
