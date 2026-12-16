package com.bytedance.bdinstall.k;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;

/* compiled from: DeviceParamsProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Context context, k kVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), kVar);
    }

    @Override // com.bytedance.bdinstall.j.a
    public void c() {
        this.c.a(Arrays.asList(Api.KEY_OPEN_UDID, Api.KEY_C_UDID, Api.KEY_DEVICE_ID, Api.KEY_INSTALL_ID));
    }
}
