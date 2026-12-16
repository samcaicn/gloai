package io.netty.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ResourceLeakTracker<T> {
    boolean close(T t2);

    void record();

    void record(Object obj);
}
