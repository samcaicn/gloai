package com.mediatek.common.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IPatterns {
    UrlData getWebUrl(String str, int i, int i2);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class UrlData {
        public int end;
        public int start;
        public String urlStr;

        public UrlData(String url, int s, int e) {
            this.urlStr = url;
            this.start = s;
            this.end = e;
        }
    }
}
