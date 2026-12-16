package com.ss.android.ugc.aweme.a;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPoolInitConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private boolean a;
    private List<k> b;
    private List<String> c;

    /* renamed from: d, reason: collision with root package name */
    private long f208d;

    /* renamed from: e, reason: collision with root package name */
    private long f209e;

    /* renamed from: f, reason: collision with root package name */
    private long f210f;

    public boolean a() {
        return this.a;
    }

    public List<k> b() {
        return this.b;
    }

    public List<String> c() {
        return this.c;
    }

    public long d() {
        return this.f208d;
    }

    public long e() {
        return this.f209e;
    }

    public long f() {
        return this.f210f;
    }

    private g(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.f208d = aVar.f211d;
        this.f209e = aVar.f212e;
        this.f210f = aVar.f213f;
    }

    public static a g() {
        return new a();
    }

    /* compiled from: ThreadPoolInitConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private boolean a;
        private List<k> b;
        private List<String> c;

        /* renamed from: d, reason: collision with root package name */
        private long f211d;

        /* renamed from: e, reason: collision with root package name */
        private long f212e;

        /* renamed from: f, reason: collision with root package name */
        private long f213f;

        private a() {
            this.a = false;
            this.b = Collections.emptyList();
            this.c = Collections.emptyList();
            this.f211d = TimeUnit.MINUTES.toMillis(5L);
            this.f212e = TimeUnit.MINUTES.toMillis(5L);
            this.f213f = TimeUnit.MINUTES.toMillis(15L);
        }

        public g a() {
            return new g(this);
        }
    }
}
