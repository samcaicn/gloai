package com.ss.texturerender;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextureRenderHelper {
    public static Class<?> getClzUsingPluginLoader(int i, String str) throws Exception {
        if (i < 0 || TextUtils.isEmpty(str)) {
            throw new Exception("pluginName or/and className is empty");
        }
        ClassLoader classLoader = TextureRenderConfig.getClassLoader(i);
        if (classLoader == null) {
            return ZeusTransformUtils.forName(str, "com.byted.broadcast.lite");
        }
        return Class.forName(str, true, classLoader);
    }
}
