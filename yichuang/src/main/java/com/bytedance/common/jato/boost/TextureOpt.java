package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.d;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextureOpt {
    private static native int nativeUnblockJNISurfaceTexture();

    public static int a() {
        if (!d.a()) {
            return -1;
        }
        if (new File("/data/local/tmp/disable_sf_opt").exists()) {
            return 0;
        }
        return nativeUnblockJNISurfaceTexture();
    }
}
