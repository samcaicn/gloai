package com.bytedance.sdk.component.log.impl.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.c.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: EventMemoryCacheManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class d<T extends com.bytedance.sdk.component.log.impl.c.a> {
    private com.bytedance.sdk.component.log.impl.c.b.a a;
    private Queue<T> b;
    private Queue<String> c;

    public d(com.bytedance.sdk.component.log.impl.c.b.a aVar, Queue<String> queue) {
        Queue<String> queue2 = (Queue) ZeusTransformUtils.wrapperContextForParams(queue, Queue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new ConcurrentLinkedQueue();
        this.a = aVar;
        this.c = queue2;
    }

    public void a(T t) {
        com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(t, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Queue<T> queue = this.b;
        if (queue == null || aVar == null) {
            return;
        }
        queue.offer(aVar);
    }

    public synchronized List<com.bytedance.sdk.component.log.impl.c.a> a(int i, int i2) {
        if (!b(i, i2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.a.a());
        do {
            com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(this.b.poll(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null) {
                break;
            }
            arrayList.add(aVar);
        } while (arrayList.size() != this.a.b());
        return arrayList;
    }

    public synchronized void a(int i, List<T> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != -1 && i != 200 && i != 509) {
            this.b.addAll(list2);
        }
    }

    public synchronized boolean b(int i, int i2) {
        if (i == 2 || i == 1) {
            return this.b.size() >= this.a.a();
        }
        return this.b.size() >= this.a.a();
    }
}
