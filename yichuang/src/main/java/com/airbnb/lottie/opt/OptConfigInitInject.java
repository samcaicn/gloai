package com.airbnb.lottie.opt;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class OptConfigInitInject {
    private static boolean callInitButNotInject = false;
    private static IInitCallback sInitCallback;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface IInitCallback {
        void callInit();
    }

    public static void setInjectCallback(IInitCallback iInitCallback) {
        sInitCallback = (IInitCallback) ZeusTransformUtils.wrapperContextForParams(iInitCallback, IInitCallback.class, "com.byted.broadcast.lite");
        if (callInitButNotInject) {
            callInit();
            callInitButNotInject = false;
        }
    }

    public static synchronized void callInit() {
        synchronized (OptConfigInitInject.class) {
            IInitCallback iInitCallback = sInitCallback;
            if (iInitCallback != null) {
                iInitCallback.callInit();
                sInitCallback = null;
            } else {
                callInitButNotInject = true;
            }
        }
    }
}
