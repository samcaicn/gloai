package com.ss.avframework.livestreamv2.c_.b_.f_;

import android.content.Context;
import android.os.Process;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ProcInfoStatistics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private Context a;
    private long b;
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private long f657d;

    /* renamed from: e, reason: collision with root package name */
    private short f658e;

    /* renamed from: f, reason: collision with root package name */
    private short f659f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f660g;

    public g(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = 0L;
        this.c = 0L;
        this.f657d = 0L;
        this.f658e = (short) 0;
        this.f659f = (short) 0;
        this.f660g = false;
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        a();
        this.f660g = true;
    }

    public void a() {
        this.b = glide.a();
        this.c = glide.b();
        this.f657d = glide.a(Process.myPid());
    }

    public a b() {
        long a2 = glide.a();
        long b = glide.b();
        long a3 = glide.a(Process.myPid());
        float f2 = (float) (a2 - this.b);
        float f3 = (float) (b - this.c);
        float f4 = (float) (a3 - this.f657d);
        if (f2 > 0.0f) {
            if (f4 > 0.0f) {
                this.f658e = (short) Math.round((f4 / f2) * 100.0f);
            }
            if (f3 > 0.0f) {
                this.f659f = (short) Math.round((f3 / f2) * 100.0f);
            }
        }
        a aVar = new a();
        aVar.a = this.f660g ? this.f658e : (short) -1;
        aVar.b = this.f660g ? this.f659f : (short) -1;
        Context context = this.a;
        if (context != null) {
            aVar.c = glide.a(Process.myPid(), context);
            aVar.f661d = (float) glide.a(context);
        }
        this.b = a2;
        this.c = b;
        this.f657d = a3;
        return aVar;
    }

    /* compiled from: ProcInfoStatistics.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a {
        public short a;
        public short b;
        public float c;

        /* renamed from: d, reason: collision with root package name */
        public float f661d;

        public a() {
        }
    }
}
