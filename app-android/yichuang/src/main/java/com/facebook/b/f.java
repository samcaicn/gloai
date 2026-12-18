package com.facebook.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: FirstAvailableDataSourceSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f<T> implements k<c<T>> {
    private final List<k<c<T>>> a;

    private f(List<k<c<T>>> list) {
        List<k<c<T>>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(!list2.isEmpty(), "List of suppliers is empty!");
        this.a = list2;
    }

    public static <T> f<T> a(List<k<c<T>>> list) {
        return new f<>((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c<T> get() {
        return new a();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, glide.class)) {
            return false;
        }
        return com.facebook.common.internal.g.a(this.a, ((f) ZeusTransformUtils.preCheckCast(obj, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public String toString() {
        return com.facebook.common.internal.g.a(this).a("list", this.a).toString();
    }

    /* compiled from: FirstAvailableDataSourceSupplier.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends com.facebook.b.a<T> {
        private int b = 0;
        private c<T> c = null;
        private c<T> d = null;

        static /* synthetic */ void a(a aVar, c cVar) {
            aVar.c((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        static /* synthetic */ void b(a aVar, c cVar) {
            aVar.d((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public a() {
            if (l()) {
                return;
            }
            a((Throwable) new RuntimeException("No data source supplier or supplier returned null."));
        }

        @Override // com.facebook.b.a, com.facebook.b.c
        @Nullable
        public synchronized T d() {
            c<T> n;
            n = n();
            return n != null ? n.d() : null;
        }

        @Override // com.facebook.b.a, com.facebook.b.c
        public synchronized boolean c() {
            boolean z;
            c<T> n = n();
            if (n != null) {
                z = n.c();
            }
            return z;
        }

        @Override // com.facebook.b.a, com.facebook.b.c
        public boolean h() {
            synchronized (this) {
                if (!super.h()) {
                    return false;
                }
                c<T> cVar = this.c;
                this.c = null;
                c<T> cVar2 = this.d;
                this.d = null;
                e(cVar2);
                e(cVar);
                return true;
            }
        }

        private boolean l() {
            k<c<T>> m = m();
            c<T> cVar = m != null ? (c) ZeusTransformUtils.preCheckCast(m.get(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (a((c) cVar) && cVar != null) {
                cVar.a(new C0112a(), com.facebook.common.b.a.a());
                return true;
            }
            e(cVar);
            return false;
        }

        @Nullable
        private synchronized k<c<T>> m() {
            if (a() || this.b >= glide.this.a.size()) {
                return null;
            }
            List list = glide.this.a;
            int i = this.b;
            this.b = i + 1;
            return (k) ZeusTransformUtils.preCheckCast(list.get(i), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public k<c<T>> k() {
            if (a() || this.b > glide.this.a.size()) {
                return null;
            }
            return (k) ZeusTransformUtils.preCheckCast(glide.this.a.get(this.b - 1), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        private synchronized boolean a(c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a()) {
                return false;
            }
            this.c = cVar2;
            return true;
        }

        private synchronized boolean b(c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!a() && cVar2 == this.c) {
                this.c = null;
                return true;
            }
            return false;
        }

        @Nullable
        private synchronized c<T> n() {
            return this.d;
        }

        private void a(c<T> cVar, boolean z) {
            c<T> cVar2;
            c<T> cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            synchronized (this) {
                if (cVar3 == this.c && cVar3 != (cVar2 = this.d)) {
                    if (cVar2 != null && !z) {
                        cVar2 = null;
                        e(cVar2);
                    }
                    this.d = cVar3;
                    e(cVar2);
                }
            }
        }

        private void c(c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (b(cVar2)) {
                if (cVar2 != n()) {
                    e(cVar2);
                }
                if (l()) {
                    return;
                }
                a(cVar2.f());
            }
        }

        private void d(c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a((c) cVar2, cVar2.b());
            if (cVar2 == n()) {
                setResult(null, cVar2.b());
            }
        }

        private void e(c<T> cVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar2 != null) {
                cVar2.h();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: FirstAvailableDataSourceSupplier.java */
        /* renamed from: com.facebook.b.f$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public class C0112a implements e<T> {
            @Override // com.facebook.b.e
            public void onCancellation(c<T> cVar) {
            }

            private C0112a() {
            }

            @Override // com.facebook.b.e
            public void onFailure(c<T> cVar) {
                a.a(a.this, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.b.e
            public void onNewResult(c<T> cVar) {
                c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar2.c()) {
                    a.b(a.this, cVar2);
                } else if (cVar2.b()) {
                    a.a(a.this, cVar2);
                }
            }

            @Override // com.facebook.b.e
            public void onProgressUpdate(c<T> cVar) {
                c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a.this.a(Math.max(a.this.g(), cVar2.g()));
            }
        }
    }
}
