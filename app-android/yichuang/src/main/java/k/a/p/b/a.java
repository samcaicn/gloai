package k.a.p.b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import k.a.m;

/* compiled from: AndroidSchedulers.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static final m a = k.a.p.a.a.d(new CallableC0021a());

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: k.a.p.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class CallableC0021a implements Callable<m> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() {
            return b.a;
        }
    }

    /* compiled from: AndroidSchedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b {
        public static final m a = new k.a.p.b.b(new Handler(Looper.getMainLooper()), false);
    }

    public static m a() {
        return k.a.p.a.a.e(a);
    }
}
