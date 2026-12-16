package com.lynx.tasm.d;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.c.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxFontFaceLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static a a = new a() { // from class: com.lynx.tasm.d.c.1
    };

    /* compiled from: LynxFontFaceLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a {
        public final Typeface a(j jVar, a.EnumC0164a enumC0164a, String str) {
            return b((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), enumC0164a, str);
        }

        public Typeface b(j jVar, a.EnumC0164a enumC0164a, String str) {
            j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str) && enumC0164a != a.EnumC0164a.LOCAL) {
                int indexOf = str.indexOf("base64,");
                if (str.startsWith("data:") && indexOf != -1) {
                    try {
                        return com.lynx.tasm.utils.j.a(jVar2, Base64.decode(str.substring(indexOf + 7), 0));
                    } catch (Exception e) {
                        jVar2.a(str, "font", e.getMessage());
                    }
                }
            }
            return null;
        }
    }

    public static a a() {
        return a;
    }
}
