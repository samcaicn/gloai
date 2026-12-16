package com.oplus.wrapper.media;

import android.media.MediaRouter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaRouter {
    private final android.media.MediaRouter mMediaRouter;

    public MediaRouter(android.media.MediaRouter mediaRouter) {
        this.mMediaRouter = mediaRouter;
    }

    public MediaRouter.RouteInfo getSelectedRoute() {
        return this.mMediaRouter.getSelectedRoute();
    }
}
