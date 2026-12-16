package com.bytedance.android.livesdkapi.util.url;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UrlBuilder {
    private String mEncoding;
    private final List<BasicNameValuePair> mList;
    private String mUrl;

    public UrlBuilder(String str) {
        this.mList = new ArrayList();
        this.mEncoding = "UTF-8";
        this.mUrl = str;
    }

    public UrlBuilder() {
        this.mList = new ArrayList();
        this.mEncoding = "UTF-8";
        this.mUrl = null;
    }

    public String getEncoding() {
        return this.mEncoding;
    }

    public void setEncoding(String str) {
        this.mEncoding = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public UrlBuilder addParam(String str, int i) {
        this.mList.add(new BasicNameValuePair(str, String.valueOf(i)));
        return this;
    }

    public UrlBuilder addParam(String str, long j) {
        this.mList.add(new BasicNameValuePair(str, String.valueOf(j)));
        return this;
    }

    public UrlBuilder addParam(String str, double d) {
        this.mList.add(new BasicNameValuePair(str, String.valueOf(d)));
        return this;
    }

    public UrlBuilder addParam(String str, String str2) {
        this.mList.add(new BasicNameValuePair(str, str2));
        return this;
    }

    public List<BasicNameValuePair> getParamList() {
        return this.mList;
    }

    public String build() {
        if (this.mList.isEmpty()) {
            return this.mUrl;
        }
        String format = URLEncodedUtils.format(this.mList, this.mEncoding);
        String str = this.mUrl;
        if (str == null || str.length() == 0) {
            return format;
        }
        int indexOf = this.mUrl.indexOf(63);
        if (indexOf >= 0) {
            if (this.mUrl.indexOf(61, indexOf) > 0) {
                int i = indexOf + 1;
                return this.mUrl.substring(0, i) + format + "&" + this.mUrl.substring(i);
            }
            return this.mUrl + "&" + format;
        }
        return this.mUrl + "?" + format;
    }

    public String toString() {
        return build();
    }
}
