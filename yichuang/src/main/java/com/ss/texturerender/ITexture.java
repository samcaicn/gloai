package com.ss.texturerender;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface ITexture extends IRef {
    int getTexTarget();

    int lock();

    int tryLock(int i);

    void unlock();
}
