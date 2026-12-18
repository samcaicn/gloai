package com.bytedance.android.live.liveinteract.chatroom.chatroom.d_;

import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ObserverView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a<V extends View> implements Observer<d> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f4661a;

    /* renamed from: b, reason: collision with root package name */
    private V f4662b;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, b> f4663c;

    /* compiled from: ObserverView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b<V extends View, T> {
        void onChanged(V v, T t);
    }

    /* compiled from: ObserverView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c<V extends View> {
        void onInit(V v);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    private a(com.bytedance.ies.sdk.widgets.a aVar, V v, C0112a<V> c0112a) {
        this.f4663c = new HashMap();
        this.f4661a = aVar;
        this.f4662b = v;
        if (((C0112a) c0112a).e != null) {
            ((C0112a) c0112a).e.onInit(this.f4662b);
        }
        while (c0112a != null) {
            C0112a.C0113a c0113a = ((C0112a) c0112a).f;
            this.f4663c.put(c0113a.f4667a, c0113a.f4668b);
            if (c0113a.f4669c) {
                if (c0113a.d) {
                    this.f4661a.b(c0113a.f4667a, this, true);
                } else {
                    this.f4661a.b(c0113a.f4667a, this);
                }
            } else if (c0113a.d) {
                this.f4661a.a(c0113a.f4667a, this, true);
            } else {
                this.f4661a.a(c0113a.f4667a, this);
            }
            c0112a = ((C0112a) c0112a).f4664a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f4661a.a(this);
        this.f4663c.clear();
    }

    public void a(d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        Object b2 = dVar.b();
        if (this.f4663c.keySet().contains(a2)) {
            ((b) ZeusTransformUtils.preCheckCast(this.f4663c.get(a2), b.class, "com.byted.broadcast.lite")).onChanged(this.f4662b, b2);
        }
    }

    public V b() {
        return this.f4662b;
    }

    /* compiled from: ObserverView.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.d_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class C0112a<V extends View> {

        /* renamed from: a, reason: collision with root package name */
        private C0112a<V> f4664a;

        /* renamed from: b, reason: collision with root package name */
        private com.bytedance.android.live.liveinteract.chatroom.chatroom.d_.b f4665b;

        /* renamed from: c, reason: collision with root package name */
        private com.bytedance.ies.sdk.widgets.a f4666c;
        private V d;
        private c<V> e;
        private C0113a f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0112a(com.bytedance.ies.sdk.widgets.a aVar, V v, com.bytedance.android.live.liveinteract.chatroom.chatroom.d_.b bVar) {
            this.f4666c = aVar;
            this.d = v;
            this.f4665b = bVar;
        }

        public C0112a<V> a(c<V> cVar) {
            this.e = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            return this;
        }

        public <T> C0112a<V> a(String str, b<V, T> bVar) {
            this.f = new C0113a(str, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"), false, false);
            return b();
        }

        public a<V> a() {
            a<V> aVar = new a<>(this.f4666c, this.d, this.f4664a);
            this.f4665b.a(aVar);
            return aVar;
        }

        private C0112a<V> b() {
            C0112a<V> c0112a = new C0112a<>(this.f4666c, this.d, this.f4665b);
            c0112a.f4664a = this;
            c0112a.e = this.e;
            return c0112a;
        }

        /* compiled from: ObserverView.java */
        /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.d_.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        private static final class C0113a<V extends View, T> {

            /* renamed from: a, reason: collision with root package name */
            private String f4667a;

            /* renamed from: b, reason: collision with root package name */
            private b<V, T> f4668b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f4669c;
            private boolean d;

            private C0113a(String str, b<V, T> bVar, boolean z, boolean z2) {
                b<V, T> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                this.f4667a = str;
                this.f4668b = bVar2;
                this.f4669c = z;
                this.d = z2;
            }
        }
    }
}
