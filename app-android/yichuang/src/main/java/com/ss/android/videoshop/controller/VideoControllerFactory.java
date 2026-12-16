package com.ss.android.videoshop.controller;

import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.VideoShop;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoControllerFactory {
    public IVideoController newVideoController() {
        if (VideoShop.isUseRefControllerEnable()) {
            return new g();
        }
        return new j();
    }

    public IVideoController newVideoController(IVideoContext iVideoContext) {
        IVideoContext iVideoContext2 = (IVideoContext) ZeusTransformUtils.wrapperContextForParams(iVideoContext, IVideoContext.class, "com.byted.broadcast.lite");
        if (VideoShop.isUseRefControllerEnable()) {
            return new g(iVideoContext2);
        }
        return new j(iVideoContext2);
    }
}
