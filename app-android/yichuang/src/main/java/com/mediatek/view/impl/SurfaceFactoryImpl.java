package com.mediatek.view.impl;

import com.mediatek.view.SurfaceExt;
import com.mediatek.view.SurfaceFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class SurfaceFactoryImpl extends SurfaceFactory {
    private static SurfaceExt mSurfaceExt = null;

    public SurfaceExt getSurfaceExt() {
        if (mSurfaceExt == null) {
            mSurfaceExt = new SurfaceExtimpl();
        }
        return mSurfaceExt;
    }
}
