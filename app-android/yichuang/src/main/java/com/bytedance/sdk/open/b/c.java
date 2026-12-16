package com.bytedance.sdk.open.b;

import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.douyin.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements com.bytedance.sdk.open.aweme.a.a.b {
    @Override // com.bytedance.sdk.open.aweme.a.a.b
    public boolean a(int i, Bundle bundle, com.bytedance.sdk.open.aweme.a.a.a aVar) {
        com.bytedance.sdk.open.aweme.a.a.a aVar2 = (com.bytedance.sdk.open.aweme.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle != null && aVar2 != null) {
            if (i == 5) {
                c.a aVar3 = new c.a(bundle);
                if (!aVar3.checkArgs()) {
                    return false;
                }
                aVar2.a(aVar3);
                return true;
            }
            if (i == 6) {
                c.b bVar = new c.b(bundle);
                com.bytedance.sdk.open.aweme.c.a.b.a(bVar);
                if (bVar.checkArgs()) {
                    aVar2.a(bVar);
                    return true;
                }
            }
        }
        return false;
    }
}
