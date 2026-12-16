package com.bytedance.bdinstall.b.a;

import android.text.TextUtils;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.q;
import org.json.JSONObject;

/* compiled from: Monitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c {
    public abstract JSONObject a();

    public abstract void b();

    public void a(ai aiVar, String str) {
        JSONObject a = a();
        if (aiVar == null || aiVar.E() == null) {
            return;
        }
        aiVar.E().onEvent(str, a);
        if (!TextUtils.isEmpty(str)) {
            q.a("EventTracking# " + str + aiVar.a() + ", " + a);
        }
        b();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        q.a("EventTracking# " + str + aiVar.a() + " reset.");
    }
}
