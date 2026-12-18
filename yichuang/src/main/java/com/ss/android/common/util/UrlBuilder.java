package com.ss.android.common.util;

import com.ss.android.a.a.a_.a_.a;
import com.ss.android.a.a.b_.e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UrlBuilder {
    private String mEncoding;
    private final List<e> mList;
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

    public void addParam(String str, int i) {
        this.mList.add(new e(str, String.valueOf(i)));
    }

    public void addParam(String str, long j) {
        this.mList.add(new e(str, String.valueOf(j)));
    }

    public void addParam(String str, double d2) {
        this.mList.add(new e(str, String.valueOf(d2)));
    }

    public void addParam(String str, String str2) {
        this.mList.add(new e(str, str2));
    }

    public List<e> getParamList() {
        return this.mList;
    }

    public String build() {
        if (this.mList.isEmpty()) {
            return this.mUrl;
        }
        String a = a.a(this.mList, this.mEncoding);
        String str = this.mUrl;
        if (str == null || str.length() == 0) {
            return a;
        }
        if (this.mUrl.indexOf(63) >= 0) {
            return this.mUrl + "&" + a;
        }
        return this.mUrl + "?" + a;
    }

    public String toString() {
        return build();
    }
}
