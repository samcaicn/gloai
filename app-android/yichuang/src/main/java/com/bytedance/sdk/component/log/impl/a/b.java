package com.bytedance.sdk.component.log.impl.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: CacheManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends a {
    private final d a;
    private final c b;
    private final Queue<String> c;

    public b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.c = concurrentLinkedQueue;
        this.a = new f(concurrentLinkedQueue);
        this.b = new c();
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public synchronized void a(com.bytedance.sdk.component.log.impl.c.a aVar, int i) {
        d dVar;
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 5 && i.d().l().isAvailableNet((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (dVar = this.a) != null && aVar2 != null) {
            dVar.a(aVar2, i);
        }
        c cVar = this.b;
        if (cVar != null && aVar2 != null) {
            cVar.a(aVar2, i);
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public synchronized void a(int i, List<com.bytedance.sdk.component.log.impl.c.a> list) {
        List<com.bytedance.sdk.component.log.impl.c.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList(this.c.size());
        arrayList.addAll(this.c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator<com.bytedance.sdk.component.log.impl.c.a> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals(str, ((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c())) {
                    this.c.remove(str);
                }
            }
        }
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(i, list2);
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(i, list2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.log.impl.a.d
    public synchronized List<com.bytedance.sdk.component.log.impl.c.a> a(int i, int i2) {
        List<com.bytedance.sdk.component.log.impl.c.a> b;
        boolean z;
        List<com.bytedance.sdk.component.log.impl.c.a> a = this.a.a(i, i2);
        if (a != 0 && a.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.c.a("memory get " + a.size());
            if ((i == 1 || i == 2) && (b = this.b.b((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(a.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.size())) != null && b.size() != 0) {
                com.bytedance.sdk.component.log.impl.b.c.a("db get " + b.size());
                HashMap hashMap = new HashMap();
                Iterator<com.bytedance.sdk.component.log.impl.c.a> it = b.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap.put(aVar.c(), aVar);
                }
                ArrayList arrayList = new ArrayList(this.c);
                Iterator<com.bytedance.sdk.component.log.impl.c.a> it2 = b.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        if (TextUtils.equals(aVar2.c(), (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            com.bytedance.sdk.component.log.impl.b.c.a(" duplicate delete ");
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        hashMap.remove(aVar2.c());
                    }
                }
                Iterator it4 = a.iterator();
                while (it4.hasNext()) {
                    com.bytedance.sdk.component.log.impl.c.a aVar3 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it4.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap.put(aVar3.c(), aVar3);
                }
                a.clear();
                Iterator it5 = hashMap.keySet().iterator();
                while (it5.hasNext()) {
                    a.add(hashMap.get((String) ZeusTransformUtils.preCheckCast(it5.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
        } else {
            a = this.b.a(i, i2);
            if (a != 0 && a.size() != 0) {
                HashMap hashMap2 = new HashMap();
                Iterator it6 = a.iterator();
                while (it6.hasNext()) {
                    com.bytedance.sdk.component.log.impl.c.a aVar4 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it6.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap2.put(aVar4.c(), aVar4);
                }
                ArrayList arrayList2 = new ArrayList(this.c);
                com.bytedance.sdk.component.log.impl.b.c.a("allSendingQueue:" + arrayList2.size());
                if (arrayList2.size() != 0) {
                    Iterator it7 = arrayList2.iterator();
                    while (it7.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(it7.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (hashMap2.get(str) != null) {
                            com.bytedance.sdk.component.log.impl.b.c.a("db duplicate delete");
                            hashMap2.remove(str);
                        }
                    }
                }
                a.clear();
                Iterator it8 = hashMap2.keySet().iterator();
                while (it8.hasNext()) {
                    a.add(hashMap2.get((String) ZeusTransformUtils.preCheckCast(it8.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
        }
        if (a != 0 && !a.isEmpty()) {
            Iterator it9 = a.iterator();
            while (it9.hasNext()) {
                this.c.offer(((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it9.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c());
            }
            return a;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public synchronized boolean a(int i, boolean z) {
        if (this.a.a(i, z)) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.E(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.b.a(i, z)) {
            return false;
        }
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.F(), 1);
        return true;
    }
}
