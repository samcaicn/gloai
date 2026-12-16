package com.bytedance.android.dy.a;

import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.plugin.Plugin;

/* compiled from: ZeusPlatformUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static String a(String str) {
        Plugin plugin = Zeus.getPlugin(str);
        return plugin != null ? plugin.getNativeLibraryDir() : "";
    }
}
