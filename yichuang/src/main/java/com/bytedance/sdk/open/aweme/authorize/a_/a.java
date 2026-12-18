package com.bytedance.sdk.open.aweme.authorize.a_;

import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.a_.a.b;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    @Override // com.bytedance.sdk.open.aweme.a_.a.b
    public boolean a(int i, Bundle bundle, com.bytedance.sdk.open.aweme.a_.a.a aVar) {
        com.bytedance.sdk.open.aweme.a_.a.a aVar2 = (com.bytedance.sdk.open.aweme.a_.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a_.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle != null && aVar2 != null) {
            if (i == 1) {
                Authorization.Request request = new Authorization.Request(bundle);
                if (!request.checkArgs()) {
                    return false;
                }
                String str = request.scope;
                if (str != null) {
                    request.scope = str.replace(" ", "");
                }
                String str2 = request.optionalScope1;
                if (str2 != null) {
                    request.optionalScope1 = str2.replace(" ", "");
                }
                String str3 = request.optionalScope0;
                if (str3 != null) {
                    request.optionalScope0 = str3.replace(" ", "");
                }
                aVar2.a(request);
                return true;
            }
            if (i == 2) {
                Authorization.Response response = new Authorization.Response(bundle);
                com.bytedance.sdk.open.aweme.c.a_.b.a(response);
                if (response.checkArgs()) {
                    aVar2.a(response);
                    return true;
                }
            }
        }
        return false;
    }
}
