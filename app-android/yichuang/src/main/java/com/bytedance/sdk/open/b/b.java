package com.bytedance.sdk.open.b;

import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.douyin.model.OpenRecord;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.bytedance.sdk.open.aweme.a.a.b {
    @Override // com.bytedance.sdk.open.aweme.a.a.b
    public boolean a(int i, Bundle bundle, com.bytedance.sdk.open.aweme.a.a.a aVar) {
        com.bytedance.sdk.open.aweme.a.a.a aVar2 = (com.bytedance.sdk.open.aweme.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle != null && aVar2 != null) {
            if (i == 7) {
                OpenRecord.Request request = new OpenRecord.Request(bundle);
                if (!request.checkArgs()) {
                    return false;
                }
                aVar2.a(request);
                return true;
            }
            if (i == 8) {
                OpenRecord.Response response = new OpenRecord.Response(bundle);
                com.bytedance.sdk.open.aweme.c.a.b.a(response);
                if (response.checkArgs()) {
                    aVar2.a(response);
                    return true;
                }
            }
        }
        return false;
    }
}
