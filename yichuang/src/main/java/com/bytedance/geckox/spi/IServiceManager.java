package com.bytedance.geckox.spi;

import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IServiceManager {
    <T> void bindService(Class<T> cls, T t);

    <T> T getService(Class<T> cls);

    <T> Set<T> getServices(Class<T> cls);
}
