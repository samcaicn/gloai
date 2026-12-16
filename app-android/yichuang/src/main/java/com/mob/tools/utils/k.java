package com.mob.tools.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0244r;
import com.mob.commons.a.l;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k {
    private static volatile k a;
    private BroadcastReceiver b;
    private final ConcurrentHashMap<String, a> c = new ConcurrentHashMap<>();
    private volatile long d = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    private k() {
        this.b = null;
        if (com.mob.commons.d.c() || com.mob.commons.d.d()) {
            this.b = new BroadcastReceiver() { // from class: com.mob.tools.utils.k.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    k.a().a(context, intent);
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C0244r.b("029cd>cbcicjchcbckGdehLckefchdechckdkebecebfhcgdcejecdfhcfh"));
            v.a(this.b, intentFilter);
        }
    }

    public static k a() {
        if (a == null) {
            synchronized (k.class) {
                if (a == null) {
                    a = new k();
                }
            }
        }
        return a;
    }

    public void a(String str, a aVar) {
        if (aVar == null || str == null || this.c.containsKey(str)) {
            return;
        }
        this.c.put(str, aVar);
    }

    public void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!C0244r.b("029cd[cbcicjchcbckEdehMckefchdechckdkebecebfhcgdcejecdfhcfh").equals(intent.getAction()) || intent.getParcelableExtra(C0244r.b("011dehPefcjcidgddBdJdecj")) == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.d > 2000) {
                this.d = currentTimeMillis;
                l.a().d(2500L, new i() { // from class: com.mob.tools.utils.k.2
                    @Override // com.mob.tools.utils.i
                    public void a() {
                        if (com.mob.commons.d.j()) {
                            DH.requester(MobSDK.getContext()).getMwfoForce(true).request(new DH.DHResponder() { // from class: com.mob.tools.utils.k.2.1
                                @Override // com.mob.tools.utils.DH.DHResponder
                                public void onResponse(DH.DHResponse dHResponse) {
                                    HashMap<String, Object> mwfoForce = dHResponse.getMwfoForce(new int[0]);
                                    if (mwfoForce == null) {
                                        return;
                                    }
                                    String str = (String) mwfoForce.get("ssmt");
                                    String str2 = (String) mwfoForce.get("bsmt");
                                    MobLog.getInstance().d("[MCM] cdi " + str + " bcdi " + str2 + " len " + k.a().c.size(), new Object[0]);
                                    if (TextUtils.isEmpty(str2) && (TextUtils.isEmpty(str) || C0244r.b("014MhdcfJdUdg[dZcjef(d3heehehchcbhf").equalsIgnoreCase(str))) {
                                        return;
                                    }
                                    TreeMap treeMap = new TreeMap();
                                    treeMap.put("ssmt", str);
                                    treeMap.put("bsmt", str2);
                                    String MD5 = Data.MD5(new JSONObject(treeMap).toString());
                                    String b = ab.a().b(ab.i, (String) null);
                                    if (b == null || !b.equals(MD5)) {
                                        Iterator it = k.this.c.values().iterator();
                                        while (it.hasNext()) {
                                            ((a) it.next()).a();
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
