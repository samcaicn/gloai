package com.bytedance.sdk.component.b.b_;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* compiled from: NetExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b {
    protected v c;
    protected String d = null;
    protected final Map<String, String> e = new HashMap();
    protected String f = null;

    public b(v vVar) {
        this.c = vVar;
        b(UUID.randomUUID().toString());
    }

    public void a(String str) {
        this.f = str;
    }

    public void b(String str, String str2) {
        this.e.put(str, str2);
    }

    public void b(String str) {
        this.d = str;
    }

    public String b() {
        return this.d;
    }

    public void a(y.a aVar) {
        if (aVar != null && this.e.size() > 0) {
            Iterator<Map.Entry<String, String>> it = this.e.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!TextUtils.isEmpty(str)) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (str2 == null) {
                        str2 = "";
                    }
                    aVar.b(str, str2);
                }
            }
        }
    }
}
