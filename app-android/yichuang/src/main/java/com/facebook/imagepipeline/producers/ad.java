package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.common.Priority;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nullable;

/* compiled from: MultiplexProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ad<K, T extends Closeable> implements aj<T> {
    final Map<K, ad<K, T>.a> a = new HashMap();
    private final aj<T> b;

    public abstract T a(T t);

    public abstract K b(ak akVar);

    public ad(aj<T> ajVar) {
        this.b = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<T> consumer, ak akVar) {
        boolean z;
        ad<K, T>.a a2;
        Consumer<T> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("MultiplexProducer#produceResults");
            }
            K b = b(akVar2);
            do {
                z = false;
                synchronized (this) {
                    a2 = a((ad<K, T>) b);
                    if (a2 == null) {
                        a2 = b((ad<K, T>) b);
                        z = true;
                    }
                }
            } while (!a2.a(consumer2, akVar2));
            if (z) {
                a2.a();
            }
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ad<K, T>.a a(K k) {
        return (a) ZeusTransformUtils.preCheckCast(this.a.get(k), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private synchronized ad<K, T>.a b(K k) {
        ad<K, T>.a aVar;
        aVar = new a(k);
        this.a.put(k, aVar);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(K k, ad<K, T>.a aVar) {
        if (this.a.get(k) == aVar) {
            this.a.remove(k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiplexProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a {
        private final K b;
        private final CopyOnWriteArraySet<Pair<Consumer<T>, ak>> c = com.facebook.common.internal.j.b();

        @Nullable
        private T d;
        private float e;
        private int f;

        @Nullable
        private d g;

        @Nullable
        private ad<K, T>.a.C0132a h;

        public a(K k) {
            this.b = k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean a(Consumer<T> consumer, ak akVar) {
            Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Pair<Consumer<T>, ak> create = Pair.create(consumer2, akVar2);
            synchronized (this) {
                if (ad.this.a((ad) this.b) != this) {
                    return false;
                }
                this.c.add(create);
                List<al> b = b();
                List<al> f = f();
                List<al> d = d();
                Closeable closeable = this.d;
                float f2 = this.e;
                int i = this.f;
                d.b(b);
                d.d(f);
                d.c(d);
                synchronized (create) {
                    synchronized (this) {
                        if (closeable != this.d) {
                            closeable = null;
                        } else if (closeable != null) {
                            closeable = ad.this.a((ad) closeable);
                        }
                    }
                    if (closeable != null) {
                        if (f2 > 0.0f) {
                            consumer2.b(f2);
                        }
                        consumer2.b(closeable, i);
                        a(closeable);
                    }
                }
                a(create, akVar2);
                return true;
            }
        }

        private void a(final Pair<Consumer<T>, ak> pair, ak akVar) {
            ((ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new e() { // from class: com.facebook.imagepipeline.producers.ad.a.1
                @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
                public void a() {
                    boolean remove;
                    List list;
                    d dVar;
                    List list2;
                    List list3;
                    synchronized (a.this) {
                        remove = a.this.c.remove(pair);
                        list = null;
                        if (!remove) {
                            dVar = null;
                            list2 = null;
                        } else if (a.this.c.isEmpty()) {
                            dVar = a.this.g;
                            list2 = null;
                        } else {
                            List b = a.this.b();
                            list2 = a.this.f();
                            list3 = a.this.d();
                            dVar = null;
                            list = b;
                        }
                        list3 = list2;
                    }
                    d.b((List<al>) list);
                    d.d(list2);
                    d.c(list3);
                    if (dVar != null) {
                        dVar.i();
                    }
                    if (remove) {
                        ((Consumer) ZeusTransformUtils.preCheckCast(pair.first, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
                    }
                }

                @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
                public void b() {
                    d.b((List<al>) a.this.b());
                }

                @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
                public void c() {
                    d.c(a.this.d());
                }

                @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
                public void d() {
                    d.d(a.this.f());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            synchronized (this) {
                boolean z = true;
                com.facebook.common.internal.h.a(this.g == null);
                if (this.h != null) {
                    z = false;
                }
                com.facebook.common.internal.h.a(z);
                if (this.c.isEmpty()) {
                    ad.this.a((ad) this.b, (ad<ad, T>.a) this);
                    return;
                }
                ak akVar = (ak) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.c.iterator().next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.g = new d(akVar.a(), akVar.b(), akVar.c(), akVar.d(), akVar.e(), c(), e(), g());
                ad<K, T>.a.C0132a c0132a = new C0132a();
                this.h = c0132a;
                ad.this.b.a(c0132a, this.g);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        public synchronized List<al> b() {
            d dVar = this.g;
            if (dVar == null) {
                return null;
            }
            return dVar.a(c());
        }

        private synchronized boolean c() {
            Iterator<Pair<Consumer<T>, ak>> it = this.c.iterator();
            while (it.hasNext()) {
                if (!((ak) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f()) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        public synchronized List<al> d() {
            d dVar = this.g;
            if (dVar == null) {
                return null;
            }
            return dVar.b(e());
        }

        private synchronized boolean e() {
            Iterator<Pair<Consumer<T>, ak>> it = this.c.iterator();
            while (it.hasNext()) {
                if (((ak) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        public synchronized List<al> f() {
            d dVar = this.g;
            if (dVar == null) {
                return null;
            }
            return dVar.a(g());
        }

        private synchronized Priority g() {
            Priority priority;
            priority = Priority.LOW;
            Iterator<Pair<Consumer<T>, ak>> it = this.c.iterator();
            while (it.hasNext()) {
                priority = Priority.getHigherPriority(priority, ((ak) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g());
            }
            return priority;
        }

        public void a(ad<K, T>.a.C0132a c0132a, Throwable th) {
            synchronized (this) {
                if (this.h != c0132a) {
                    return;
                }
                Iterator<Pair<Consumer<T>, ak>> it = this.c.iterator();
                this.c.clear();
                ad.this.a((ad) this.b, (ad<ad, T>.a) this);
                a(this.d);
                this.d = null;
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    synchronized (pair) {
                        ((Consumer) ZeusTransformUtils.preCheckCast(pair.first, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(th);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(ad<K, T>.a.C0132a c0132a, T t, int i) {
            Closeable closeable = (Closeable) ZeusTransformUtils.wrapperContextForParams(t, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            synchronized (this) {
                if (this.h != c0132a) {
                    return;
                }
                a(this.d);
                this.d = null;
                Iterator<Pair<Consumer<T>, ak>> it = this.c.iterator();
                if (b.b(i)) {
                    this.d = (T) ad.this.a((ad) closeable);
                    this.f = i;
                } else {
                    this.c.clear();
                    ad.this.a((ad) this.b, (ad<ad, T>.a) this);
                }
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    synchronized (pair) {
                        ((Consumer) ZeusTransformUtils.preCheckCast(pair.first, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(closeable, i);
                    }
                }
            }
        }

        public void a(ad<K, T>.a.C0132a c0132a) {
            synchronized (this) {
                if (this.h != c0132a) {
                    return;
                }
                this.h = null;
                this.g = null;
                a(this.d);
                this.d = null;
                a();
            }
        }

        public void a(ad<K, T>.a.C0132a c0132a, float f) {
            synchronized (this) {
                if (this.h != c0132a) {
                    return;
                }
                this.e = f;
                Iterator<Pair<Consumer<T>, ak>> it = this.c.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    synchronized (pair) {
                        ((Consumer) ZeusTransformUtils.preCheckCast(pair.first, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(f);
                    }
                }
            }
        }

        private void a(Closeable closeable) {
            Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (closeable2 != null) {
                try {
                    closeable2.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: MultiplexProducer.java */
        /* renamed from: com.facebook.imagepipeline.producers.ad$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public class C0132a extends b<T> {
            private C0132a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.imagepipeline.producers.b
            public /* synthetic */ void a(Object obj, int i) {
                a((C0132a) ZeusTransformUtils.preCheckCast(obj, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void a(T t, int i) {
                Closeable closeable = (Closeable) ZeusTransformUtils.wrapperContextForParams(t, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a("MultiplexProducer#onNewResult");
                    }
                    a.this.a(this, closeable, i);
                } finally {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.b
            public void a(Throwable th) {
                try {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a("MultiplexProducer#onFailure");
                    }
                    a.this.a(this, th);
                } finally {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.b
            public void a() {
                try {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a("MultiplexProducer#onCancellation");
                    }
                    a.this.a(this);
                } finally {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.b
            public void a(float f) {
                try {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.a(this, f);
                } finally {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                }
            }
        }
    }
}
