package com.lynx.tasm.utils;

import android.content.Context;
import com.lynx.tasm.LynxEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EnvUtils {
    public static String getCacheDir() {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getCacheDir().getAbsolutePath();
    }
}
