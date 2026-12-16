package io.netty.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ReferenceCounted {
    int refCnt();

    boolean release();

    boolean release(int i2);

    ReferenceCounted retain();

    ReferenceCounted retain(int i2);

    ReferenceCounted touch();

    ReferenceCounted touch(Object obj);
}
