package com.lynx.tasm.b_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LynxDetailEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends b {
    private Map<String, Object> a;

    @Override // com.lynx.tasm.b_.b
    public String b() {
        return "detail";
    }

    public c(int i, String str) {
        super(i, str);
        this.a = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i, String str, Map<String, Object> map) {
        super(i, str);
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = map2;
    }

    public void a(String str, Object obj) {
        this.a.put(str, obj);
    }

    @Override // com.lynx.tasm.b_.b
    public Map<String, Object> a() {
        return this.a;
    }
}
