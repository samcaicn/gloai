package com.android.okhttp;

import com.android.okhttp.internal.URLFilter;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_48_039.dex */
public class OkUrlFactories {
    private OkUrlFactories() {
    }

    public static HttpURLConnection open(OkUrlFactory okUrlFactory, URL url, Proxy proxy) {
        return okUrlFactory.open(url, proxy);
    }

    public static void setUrlFilter(OkUrlFactory okUrlFactory, URLFilter urlFilter) {
        okUrlFactory.setUrlFilter(urlFilter);
    }
}
