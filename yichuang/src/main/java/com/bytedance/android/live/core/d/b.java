package com.bytedance.android.live.core.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NetworkStat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f3314c = new b(a.RUNNING, null);
    public static final b d = new b(a.SUCCESS, null);

    /* renamed from: a, reason: collision with root package name */
    public a f3315a;

    /* renamed from: b, reason: collision with root package name */
    public Throwable f3316b;

    /* compiled from: NetworkStat.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        RUNNING(0),
        SUCCESS(1),
        FAILED(-1);

        public final int d;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.d = i;
        }
    }

    private b(a aVar, Throwable th) {
        this.f3315a = aVar;
        this.f3316b = th;
    }

    public static b a(Throwable th) {
        return new b(a.FAILED, th);
    }

    public boolean a() {
        return this.f3315a == a.RUNNING;
    }

    public boolean b() {
        return this.f3315a == a.FAILED;
    }

    public boolean c() {
        return this.f3315a == a.SUCCESS;
    }
}
