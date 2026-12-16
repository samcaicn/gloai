package com.ss.android.ugc.aweme.a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: ThreadPoolOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    public k a;
    public String b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public BlockingQueue<Runnable> f214d;

    /* renamed from: e, reason: collision with root package name */
    public RejectedExecutionHandler f215e;

    /* renamed from: f, reason: collision with root package name */
    public long f216f;

    /* renamed from: g, reason: collision with root package name */
    public ThreadFactory f217g;

    private h(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.f214d = aVar.f218d;
        this.f215e = aVar.f219e;
        this.f216f = aVar.f220f;
        this.f217g = aVar.f221g;
    }

    public static a a(k kVar) {
        return new a(kVar);
    }

    /* compiled from: ThreadPoolOptions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private k a;
        private String b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private BlockingQueue<Runnable> f218d;

        /* renamed from: e, reason: collision with root package name */
        private RejectedExecutionHandler f219e;

        /* renamed from: f, reason: collision with root package name */
        private long f220f;

        /* renamed from: g, reason: collision with root package name */
        private ThreadFactory f221g;

        private a(k kVar) {
            this.c = 1;
            this.f218d = new LinkedBlockingQueue();
            this.f219e = new ThreadPoolExecutor.AbortPolicy();
            this.f220f = -1L;
            this.a = kVar;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(int i) {
            this.c = i;
            return this;
        }

        public h a() {
            return new h(this);
        }
    }
}
