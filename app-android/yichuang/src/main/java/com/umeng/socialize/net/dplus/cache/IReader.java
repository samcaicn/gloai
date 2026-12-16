package com.umeng.socialize.net.dplus.cache;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public abstract class IReader<T> {
    private String a;
    public T result;

    public IReader(String str) {
        this.a = str;
    }

    public static double formatSize(long j) {
        return (j / 1024.0d) / 1024.0d;
    }

    public abstract void create(String str);

    public String getLogFileName() {
        return this.a;
    }
}
