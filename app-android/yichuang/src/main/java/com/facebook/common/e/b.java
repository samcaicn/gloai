package com.facebook.common.e;

import android.webkit.MimeTypeMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: MimeTypeMapWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static final MimeTypeMap a = MimeTypeMap.getSingleton();
    private static final Map<String, String> b = e.a("image/heif", "heif", "image/heic", "heic");
    private static final Map<String, String> c = e.a("heif", "image/heif", "heic", "image/heic");

    public static String a(String str) {
        String str2 = (String) ZeusTransformUtils.preCheckCast(c.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return str2 != null ? str2 : a.getMimeTypeFromExtension(str);
    }
}
