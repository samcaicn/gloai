package com.baidu.tiny.yu.UD.yu.yu;

import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public int a() {
        if (TextUtils.isEmpty(this.f)) {
            return 0;
        }
        return !TextUtils.isEmpty(this.g) ? 1 : 2;
    }

    public String toString() {
        return String.format("{scheme:%s, host:%s, mimeType:%s, path:%s, pathPattern:%s, pathPrefix:%s, port:%s}", this.a, this.b, this.d, this.f, this.g, this.e, this.c);
    }
}
