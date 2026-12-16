package com.bytedance.ugc.glue.monitor;

import com.bytedance.ugc.glue.a;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCMonitorService {
    private static UGCMonitorService instance = new UGCMonitorService();

    public void eventImpl(String str, Object obj) {
    }

    public void metricImpl(String str, String str2, int i, Object... objArr) {
    }

    public void monitorImpl(String str, String str2, int i, Object... objArr) {
    }

    public void sendImpl(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
    }

    private static UGCMonitorService getInstance() {
        a.a(0);
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void monitor(String str, String str2, int i, Object... objArr) {
        getInstance().monitorImpl(str, str2, i, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void metric(String str, String str2, int i, Object... objArr) {
        getInstance().metricImpl(str, str2, i, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void event(String str, Object obj) {
        getInstance().eventImpl(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void send(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        getInstance().sendImpl(str, jSONObject, jSONObject2, jSONObject3);
    }

    public final void register() {
        instance = this;
    }
}
