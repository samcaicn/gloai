package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: BaseProducerContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements ak {
    private final com.facebook.imagepipeline.k.b a;
    private final String b;
    private final am c;
    private final Object d;
    private final b.EnumC0128b e;
    private boolean f;
    private Priority g;
    private boolean h;
    private boolean i;
    private final List<al> j;

    public d(com.facebook.imagepipeline.k.b bVar, String str, am amVar, Object obj, b.EnumC0128b enumC0128b, boolean z, boolean z2, Priority priority) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = bVar;
        this.b = str;
        this.c = amVar2;
        this.d = obj;
        this.e = enumC0128b;
        this.f = z;
        this.g = priority;
        this.h = z2;
        this.i = false;
        this.j = new ArrayList();
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public com.facebook.imagepipeline.k.b a() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public String b() {
        return this.b;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public am c() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public Object d() {
        return this.d;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public b.EnumC0128b e() {
        return this.e;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public synchronized boolean f() {
        return this.f;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public synchronized Priority g() {
        return this.g;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public synchronized boolean h() {
        return this.h;
    }

    @Override // com.facebook.imagepipeline.producers.ak
    public void a(al alVar) {
        boolean z;
        al alVar2 = (al) ZeusTransformUtils.wrapperContextForParams(alVar, al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            this.j.add(alVar2);
            z = this.i;
        }
        if (z) {
            alVar2.a();
        }
    }

    public void i() {
        a(j());
    }

    @Nullable
    public synchronized List<al> a(boolean z) {
        if (z == this.f) {
            return null;
        }
        this.f = z;
        return new ArrayList(this.j);
    }

    @Nullable
    public synchronized List<al> a(Priority priority) {
        if (priority == this.g) {
            return null;
        }
        this.g = priority;
        return new ArrayList(this.j);
    }

    @Nullable
    public synchronized List<al> b(boolean z) {
        if (z == this.h) {
            return null;
        }
        this.h = z;
        return new ArrayList(this.j);
    }

    @Nullable
    public synchronized List<al> j() {
        if (this.i) {
            return null;
        }
        this.i = true;
        return new ArrayList(this.j);
    }

    public static void a(@Nullable List<al> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((al) ZeusTransformUtils.preCheckCast(it.next(), al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    public static void b(@Nullable List<al> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((al) ZeusTransformUtils.preCheckCast(it.next(), al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    public static void c(@Nullable List<al> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((al) ZeusTransformUtils.preCheckCast(it.next(), al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }
    }

    public static void d(@Nullable List<al> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((al) ZeusTransformUtils.preCheckCast(it.next(), al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }
    }
}
