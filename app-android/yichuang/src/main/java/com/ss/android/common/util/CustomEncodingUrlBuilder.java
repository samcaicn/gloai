package com.ss.android.common.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CustomEncodingUrlBuilder extends UrlBuilder {
    public static String URL_ENCODING = "UTF-8";

    public CustomEncodingUrlBuilder(String str) {
        super(str);
        setEncoding(URL_ENCODING);
    }

    public CustomEncodingUrlBuilder() {
        setEncoding(URL_ENCODING);
    }
}
