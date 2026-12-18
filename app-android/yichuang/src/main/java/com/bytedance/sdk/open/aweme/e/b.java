package com.bytedance.sdk.open.aweme.e;

import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.bytedance.sdk.open.aweme.a_.a.b {
    @Override // com.bytedance.sdk.open.aweme.a_.a.b
    public boolean a(int i, Bundle bundle, com.bytedance.sdk.open.aweme.a_.a.a aVar) {
        com.bytedance.sdk.open.aweme.a_.a.a aVar2 = (com.bytedance.sdk.open.aweme.a_.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a_.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle != null && aVar2 != null) {
            if (i == 3) {
                a.C0103a c0103a = new a.C0103a(bundle);
                if (!c0103a.checkArgs()) {
                    return false;
                }
                aVar2.a(c0103a);
                return true;
            }
            if (i == 4) {
                a.b bVar = new a.b(bundle);
                com.bytedance.sdk.open.aweme.c.a_.b.a(bVar);
                if (bVar.checkArgs()) {
                    aVar2.a(bVar);
                    return true;
                }
            }
        }
        return false;
    }
}
