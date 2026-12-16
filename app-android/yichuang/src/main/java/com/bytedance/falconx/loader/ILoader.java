package com.bytedance.falconx.loader;

import java.io.InputStream;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILoader {
    boolean exist(String str) throws Throwable;

    Map<String, Long> getChannelVersion();

    InputStream getInputStream(String str) throws Throwable;

    String getResRootDir();

    void release() throws Throwable;
}
