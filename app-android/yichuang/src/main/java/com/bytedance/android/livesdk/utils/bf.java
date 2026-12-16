package com.bytedance.android.livesdk.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MultiSwitch.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bf {
    private boolean a;
    private Map<String, Boolean> b = new HashMap();

    public bf(boolean z) {
        this.a = z;
    }

    public void a(String str, boolean z) {
        this.b.put(str, Boolean.valueOf(z));
    }

    public boolean a() {
        if (this.b.isEmpty()) {
            return this.a;
        }
        Iterator<Boolean> it = this.b.values().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ZeusTransformUtils.preCheckCast(it.next(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
