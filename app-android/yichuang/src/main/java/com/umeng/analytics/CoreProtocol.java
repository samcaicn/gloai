package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.o;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {
    private static Context a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class a {
        private static final CoreProtocol a = new CoreProtocol();

        private a() {
        }
    }

    public static CoreProtocol getInstance(Context context) {
        if (a == null && context != null) {
            a = context.getApplicationContext();
        }
        return a.a;
    }

    public void onConnectionAvailable() {
        o.a(a).a();
    }

    public void onSenderIdle() {
        o.a(a).b();
    }

    public void removeCacheData(Object obj) {
        o.a(a).a(obj);
    }

    public JSONObject setupReportData(long j) {
        return o.a(a).a(j);
    }

    public void workEvent(Object obj, int i) {
        o.a(a).a(obj, i);
    }

    private CoreProtocol() {
    }
}
