package com.ss.bytertc.engine.f_;

/* compiled from: RTCNativeLibraryLoaderInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private String a = "";
    private Long b = 0L;
    private String c = "";

    /* renamed from: d, reason: collision with root package name */
    private int f980d = 0;

    /* renamed from: e, reason: collision with root package name */
    private boolean f981e = false;

    public void a(String str) {
        this.a = str;
    }

    public void a(long j) {
        this.b = Long.valueOf(j);
    }

    public void b(String str) {
        this.c = str;
    }

    public void a(boolean z) {
        this.f981e = z;
    }

    public void a() {
        this.f980d++;
    }

    public String toString() {
        return "RTCNativeLibraryLoaderInfo{SdkVersion='" + this.a + "', LoadTimeStamp=" + this.b + ", LoaderClassName='" + this.c + "', LoadTimes=" + this.f980d + ", IsLoadSuccess=" + this.f981e + '}';
    }
}
