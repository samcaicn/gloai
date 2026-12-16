package com.bytedance.bae.router.device.base;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseHotplugAudioDeviceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b extends a {
    private com.bytedance.bae.router.a.a.a a;

    public abstract IntentFilter a();

    public abstract void a(Intent intent);

    public void registerReceiver() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null || this.a.a()) {
            return;
        }
        Intent registerReceiver = ZeusTransformUtils.registerReceiver(context, this.a, a(), (String) null, (Handler) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.a(true);
        if (registerReceiver != null) {
            a(registerReceiver);
        }
    }
}
