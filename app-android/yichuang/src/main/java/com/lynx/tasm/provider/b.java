package com.lynx.tasm.provider;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LynxProviderRegistry.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    final Map<String, g> a = new HashMap();

    public void a(String str, g gVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put(str, gVar);
    }

    public g a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (g) ZeusTransformUtils.preCheckCast(this.a.get(str), g.class, "com.byted.broadcast.lite");
    }

    public void a() {
        this.a.clear();
    }
}
