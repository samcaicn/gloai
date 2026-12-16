package com.lynx.tasm.c;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.text.z;
import com.lynx.tasm.c.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FontFaceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private Map<String, d> a = new HashMap();
    private List<b> b = new ArrayList();

    /* compiled from: FontFaceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        static final c a = new c();
    }

    static /* synthetic */ void a(c cVar, j jVar, com.lynx.tasm.c.a aVar, int i, z.b bVar, Handler handler) {
        cVar.a((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar, i, (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), handler);
    }

    public static c a() {
        return a.a;
    }

    public Typeface a(j jVar, String str, int i, z.b bVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        z.b bVar2 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.c.a d = jVar2.d(str);
        if (d == null) {
            return null;
        }
        d a2 = d.a();
        Handler handler = new Handler(Looper.myLooper());
        if (a2 != null) {
            if (bVar2 != null) {
                handler.post(new AnonymousClass1(this, str, i, bVar2, a2, handler));
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return a2.a(i);
            }
            return a2.a(0);
        }
        com.lynx.tasm.core.a.a().execute(new Runnable(this, jVar2, d, i, bVar2, handler) { // from class: com.lynx.tasm.c.c.2
            final /* synthetic */ j a;
            final /* synthetic */ com.lynx.tasm.c.a b;
            final /* synthetic */ int c;
            final /* synthetic */ z.b d;
            final /* synthetic */ Handler e;
            final /* synthetic */ c f;

            {
                j jVar3 = (j) ZeusTransformUtils.wrapperContextForParams(jVar2, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                z.b bVar3 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar2, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.f = this;
                this.a = jVar3;
                this.b = d;
                this.c = i;
                this.d = bVar3;
                this.e = handler;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.a(this.f, this.a, this.b, this.c, this.d, this.e);
            }
        });
        return null;
    }

    /* compiled from: FontFaceManager.java */
    /* renamed from: com.lynx.tasm.c.c$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ z.b c;
        final /* synthetic */ d d;
        final /* synthetic */ Handler e;
        final /* synthetic */ c f;

        AnonymousClass1(c cVar, String str, int i, z.b bVar, d dVar, Handler handler) {
            z.b bVar2 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = cVar;
            this.a = str;
            this.b = i;
            this.c = bVar2;
            this.d = dVar;
            this.e = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            LLog.c("Lynx", "load font success " + this.a + this.b);
            if (Build.VERSION.SDK_INT >= 28) {
                this.c.a(this.d.a(this.b), this.b);
            } else if (Looper.getMainLooper() == Looper.myLooper()) {
                this.c.a(this.d.a(this.b), this.b);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lynx.tasm.c.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        final Typeface a = AnonymousClass1.this.d.a(AnonymousClass1.this.b);
                        AnonymousClass1.this.e.post(new Runnable() { // from class: com.lynx.tasm.c.c.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1.this.c.a(a, AnonymousClass1.this.b);
                            }
                        });
                    }
                });
            }
        }
    }

    private void a(j jVar, com.lynx.tasm.c.a aVar, int i, z.b bVar, Handler handler) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        z.b bVar2 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            d a2 = a(aVar);
            if (a2 != null) {
                aVar.a(a2);
                a(aVar, a2);
                if (Build.VERSION.SDK_INT >= 28) {
                    Typeface a3 = a2.a(i);
                    if (bVar2 == null) {
                        return;
                    } else {
                        handler.post(new Runnable(this, bVar2, a3, i) { // from class: com.lynx.tasm.c.c.3
                            final /* synthetic */ z.b a;
                            final /* synthetic */ Typeface b;
                            final /* synthetic */ int c;
                            final /* synthetic */ c d;

                            {
                                z.b bVar3 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar2, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                this.d = this;
                                this.a = bVar3;
                                this.b = a3;
                                this.c = i;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                LLog.c("Lynx", "load font success");
                                this.a.a(this.b, this.c);
                            }
                        });
                    }
                } else if (bVar2 == null) {
                    return;
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable(this, a2, i, handler, bVar2) { // from class: com.lynx.tasm.c.c.4
                        final /* synthetic */ d a;
                        final /* synthetic */ int b;
                        final /* synthetic */ Handler c;
                        final /* synthetic */ z.b d;
                        final /* synthetic */ c e;

                        {
                            z.b bVar3 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar2, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            this.e = this;
                            this.d = bVar3;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            final Typeface a4 = this.a.a(this.b);
                            this.c.post(new Runnable() { // from class: com.lynx.tasm.c.c.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    LLog.c("Lynx", "load font success");
                                    AnonymousClass4.this.d.a(a4, AnonymousClass4.this.b);
                                }
                            });
                        }
                    });
                }
                return;
            }
            Iterator<b> it = this.b.iterator();
            while (it.hasNext()) {
                b bVar3 = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (bVar3.b(aVar)) {
                    bVar3.a(aVar);
                    bVar3.a(new Pair<>(bVar2, Integer.valueOf(i)));
                    return;
                }
            }
            b bVar4 = new b();
            bVar4.a(new Pair<>(bVar2, Integer.valueOf(i)));
            bVar4.a(aVar);
            this.b.add(bVar4);
            a(jVar2, bVar4, aVar.b().iterator(), handler);
        }
    }

    private synchronized void a(com.lynx.tasm.c.a aVar, d dVar) {
        Iterator<Pair<a.EnumC0164a, String>> it = aVar.b().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a.put(((a.EnumC0164a) ZeusTransformUtils.preCheckCast(pair.first, a.EnumC0164a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).name() + ((String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), dVar);
        }
    }

    private void a(j jVar, final b bVar, Iterator<Pair<a.EnumC0164a, String>> it, final Handler handler) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<Pair<a.EnumC0164a, String>> it2 = (Iterator) ZeusTransformUtils.wrapperContextForParams(it, Iterator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (it2.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it2.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Typeface a2 = com.lynx.tasm.d.c.a().a(jVar2, (a.EnumC0164a) ZeusTransformUtils.preCheckCast(pair.first, a.EnumC0164a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a2 == null) {
                a(jVar2, bVar, it2, handler);
                return;
            }
            final d dVar = new d(a2);
            synchronized (this) {
                Iterator<com.lynx.tasm.c.a> it3 = bVar.a().iterator();
                while (it3.hasNext()) {
                    com.lynx.tasm.c.a aVar = (com.lynx.tasm.c.a) ZeusTransformUtils.preCheckCast(it3.next(), com.lynx.tasm.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    aVar.a(dVar);
                    a(aVar, dVar);
                }
                this.b.remove(bVar);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                Iterator<Pair<z.b, Integer>> it4 = bVar.b().iterator();
                while (it4.hasNext()) {
                    dVar.a(((Integer) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(it4.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                }
            }
            handler.post(new Runnable() { // from class: com.lynx.tasm.c.c.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<Pair<z.b, Integer>> it5 = bVar.b().iterator();
                    while (it5.hasNext()) {
                        final Pair pair2 = (Pair) ZeusTransformUtils.preCheckCast(it5.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        it5.remove();
                        if (pair2.first != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                LLog.c("Lynx", "load font success");
                                ((z.b) ZeusTransformUtils.preCheckCast(pair2.first, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(dVar.a(((Integer) ZeusTransformUtils.preCheckCast(pair2.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()), ((Integer) ZeusTransformUtils.preCheckCast(pair2.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                            } else {
                                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lynx.tasm.c.c.5.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        final Typeface a3 = dVar.a(((Integer) ZeusTransformUtils.preCheckCast(pair2.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                                        handler.post(new Runnable() { // from class: com.lynx.tasm.c.c.5.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                LLog.c("Lynx", "load font success");
                                                ((z.b) ZeusTransformUtils.preCheckCast(pair2.first, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(a3, ((Integer) ZeusTransformUtils.preCheckCast(pair2.second, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                                            }
                                        });
                                    }
                                });
                            }
                        }
                    }
                }
            });
        }
    }

    private synchronized d a(com.lynx.tasm.c.a aVar) {
        Iterator<Pair<a.EnumC0164a, String>> it = aVar.b().iterator();
        if (!it.hasNext()) {
            return null;
        }
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (d) ZeusTransformUtils.preCheckCast(this.a.get(((a.EnumC0164a) ZeusTransformUtils.preCheckCast(pair.first, a.EnumC0164a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).name() + ((String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
