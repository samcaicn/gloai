package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.log.model.t;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: RankInfoFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class u extends a<t> {
    private t a = null;

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Object obj) {
        a((t) ZeusTransformUtils.preCheckCast(obj, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(t tVar) {
        this.a = tVar;
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        t tVar = this.a;
        if (tVar != null) {
            map2.put("draw_rank", String.valueOf(tVar.a));
            map2.put("draw_num", String.valueOf(this.a.b));
        }
    }
}
