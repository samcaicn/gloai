package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: TTFontManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bo {
    private static HashMap<String, Typeface> a = new HashMap<>();

    public static Typeface a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Typeface typeface = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!a.containsKey(str) && context2 != null) {
            try {
                typeface = Typeface.createFromAsset(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets(), str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            a.put(str, typeface);
            return typeface;
        }
        return (Typeface) ZeusTransformUtils.preCheckCast(a.get(str), Typeface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static Typeface a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Typeface a2 = a(context2, "fonts/ByteNumber-Bold.ttf");
        return a2 != null ? a2 : a(context2, "fonts/DIN_Alternate.ttf");
    }
}
