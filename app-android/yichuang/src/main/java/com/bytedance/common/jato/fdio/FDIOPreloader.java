package com.bytedance.common.jato.fdio;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FDIOPreloader implements b {
    private ExecutorService a = Jato.getWorkExecutorService();
    private Context b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Jato.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private static native void nativeStartPreload(String str, boolean z);

    @Override // com.bytedance.common.jato.fdio.b
    public void b(boolean z) {
    }

    @Override // com.bytedance.common.jato.fdio.b
    public void a(String str, boolean z) {
        if (str.isEmpty() || this.b == null || this.a == null) {
            return;
        }
        Log.i("testFDIO", "start preload: " + str);
        File file = new File(this.b.getCacheDir().getAbsolutePath() + File.separator + "jato_fdio" + File.separator + str);
        if (file.exists()) {
            nativeStartPreload(file.getAbsolutePath(), z);
        }
    }
}
