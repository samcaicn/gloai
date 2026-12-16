package com.bytedance.common.jato.fdio;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FDIOCollector implements b {
    private ExecutorService a = Jato.getWorkExecutorService();
    private Context b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Jato.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private String c;
    private boolean d;

    private static native void nativeEndCollect(String str, String str2, boolean z, boolean z2);

    private static native void nativeStartCollect(String str, String str2, List<String> list);

    public void a(boolean z) {
        this.d = z;
    }

    @Override // com.bytedance.common.jato.fdio.b
    public void a(String str, boolean z) {
        Context context;
        String str2;
        if (this.a == null || (context = this.b) == null) {
            return;
        }
        this.c = str;
        String packageCodePath = context.getPackageCodePath();
        String substring = packageCodePath.substring(0, packageCodePath.lastIndexOf("/"));
        if (Build.VERSION.SDK_INT < 29) {
            str2 = System.getenv("BOOTCLASSPATH");
        } else {
            str2 = System.getenv("DEX2OATBOOTCLASSPATH");
        }
        ArrayList arrayList = new ArrayList(30);
        if (str2 != null) {
            for (String str3 : str2.split(":")) {
                if (str3.endsWith(".apk")) {
                    arrayList.add(str3);
                }
                try {
                    arrayList.add(str3.substring(str3.lastIndexOf("/") + 1, str3.lastIndexOf(".")));
                } catch (Throwable unused) {
                }
            }
        }
        nativeStartCollect(str, substring, arrayList);
    }

    @Override // com.bytedance.common.jato.fdio.b
    public void b(boolean z) {
        if (this.a == null || this.b == null || this.c.isEmpty()) {
            return;
        }
        String str = this.b.getCacheDir().getAbsolutePath() + File.separator + "jato_fdio" + File.separator + this.c;
        File parentFile = new File(str).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            nativeEndCollect(this.c, str, this.d, z);
        } catch (Throwable unused) {
        }
        Log.i("testFDIO", "end, save path: " + str);
    }
}
