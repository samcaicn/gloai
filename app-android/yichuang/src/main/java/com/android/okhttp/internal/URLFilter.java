package com.android.okhttp.internal;

import java.io.IOException;
import java.net.URL;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public interface URLFilter {
    void checkURLPermitted(URL url) throws IOException;
}
