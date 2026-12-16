package io.netty.util;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ResourceLeak {
    boolean close();

    void record();

    void record(Object obj);
}
