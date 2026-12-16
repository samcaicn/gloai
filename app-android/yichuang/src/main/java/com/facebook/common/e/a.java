package com.facebook.common.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: MediaUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static final Map<String, String> a = e.a("mkv", "video/x-matroska", "glb", "model/gltf-binary");

    public static boolean a(@Nullable String str) {
        return str != null && str.startsWith("video/");
    }

    @Nullable
    public static String b(String str) {
        String c = c(str);
        if (c == null) {
            return null;
        }
        String lowerCase = c.toLowerCase(Locale.US);
        String a2 = b.a(lowerCase);
        return a2 == null ? (String) ZeusTransformUtils.preCheckCast(a.get(lowerCase), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : a2;
    }

    @Nullable
    private static String c(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0 || lastIndexOf == str.length() - 1) {
            return null;
        }
        return str.substring(lastIndexOf + 1);
    }
}
