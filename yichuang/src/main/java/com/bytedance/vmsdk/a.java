package com.bytedance.vmsdk;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.SafelyLibraryLoader;
import com.bytedance.mira.pm.PluginPackageManager;
import com.bytedance.vmsdk.a_.b;
import com.bytedance.vmsdk.a_.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VmSdk.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static boolean a(String str) {
        if (!b()) {
            return false;
        }
        try {
            if (PluginPackageManager.checkPluginInstalled(str)) {
                return true;
            }
            return Mira.loadPlugin(str);
        } catch (Throwable th) {
            Log.e("VmSdk", "preloadPlugin error: " + th.getMessage());
            return false;
        }
    }

    public static boolean a() {
        if (!b()) {
            return false;
        }
        try {
            System.loadLibrary("quick");
            Log.d("VmSdk", "loadQuickJsLibrary in host success");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(String str) {
        if (!b()) {
            return false;
        }
        String[] strArr = {"napi", "worker"};
        for (int i = 0; i < 2; i++) {
            String str2 = strArr[i];
            if (!SafelyLibraryLoader.loadLibrary(str, str2)) {
                Log.e("VmSdk", "loadWorkerLibrary failed: soname : lib" + str2 + ".so, PluginName: " + str);
                return false;
            }
            Log.d("VmSdk", "loadWorkerLibrary success: soname : lib" + str2 + ".so, PluginName: " + str);
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        if (!b()) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e("VmSdk", "loadLibrary failed: soname : lib" + str2 + ".so, PluginName: " + str);
            return false;
        }
        boolean loadLibrary = SafelyLibraryLoader.loadLibrary(str, str2);
        StringBuilder sb = new StringBuilder();
        sb.append("loadLibrary: soname : lib");
        sb.append(str2);
        sb.append(".so, PluginName: ");
        sb.append(str);
        sb.append(loadLibrary ? " Success" : " Failed");
        Log.d("VmSdk", sb.toString());
        return loadLibrary;
    }

    public static boolean b() {
        b bVar = (b) ZeusTransformUtils.preCheckCast(c.a().a(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = bVar != null && bVar.a();
        Log.d("VmSdk", "isSettingsEnable: " + z);
        return z;
    }
}
