package com.ss.bytertc.engine.handler;

import com.ss.bytertc.engine.utils.c;
import org.json.JSONObject;

/* compiled from: IRTCEngineEventHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a {
    public void a(int i) {
    }

    public void a(C0045a c0045a) {
    }

    public void a(c.a aVar, String str, Throwable th) {
    }

    public void a(String str, JSONObject jSONObject) {
    }

    /* compiled from: IRTCEngineEventHandler.java */
    /* renamed from: com.ss.bytertc.engine.handler.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0045a {
        public int a;
        public long b;
        public long c;

        /* renamed from: d, reason: collision with root package name */
        public int f997d;

        /* renamed from: e, reason: collision with root package name */
        public int f998e;

        /* renamed from: f, reason: collision with root package name */
        public int f999f;

        /* renamed from: g, reason: collision with root package name */
        public int f1000g;
        public int h;
        public int i;
        public int j;
        public double k;
        public double l;

        public String toString() {
            return "RtcStats{totalDuration=" + this.a + ", txBytes=" + this.b + ", rxBytes=" + this.c + ", txKBitRate=" + this.f997d + ", rxKBitRate=" + this.f998e + ", txAudioKBitRate=" + this.f999f + ", rxAudioKBitRate=" + this.f1000g + ", txVideoKBitRate=" + this.h + ", rxVideoKBitRate=" + this.i + ", users=" + this.j + ", cpuTotalUsage=" + this.k + ", cpuAppUsage=" + this.l + '}';
        }
    }
}
