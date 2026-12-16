package com.ss.texturerender;

import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextureRenderLog {
    private static OnLogListener mLogListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface OnLogListener {
        int log(String str, String str2);
    }

    public static synchronized void setOnLogListener(OnLogListener onLogListener) {
        synchronized (TextureRenderLog.class) {
            mLogListener = (OnLogListener) ZeusTransformUtils.wrapperContextForParams(onLogListener, OnLogListener.class, "com.byted.broadcast.lite");
        }
    }

    public static int d(String str, String str2) {
        OnLogListener onLogListener = mLogListener;
        if (onLogListener == null) {
            return Log.d(str, str2);
        }
        return onLogListener.log(str, str2);
    }
}
