package com.bytedance.sdk.component.log.impl.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.core.d;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: EventMonitorUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static void a(AtomicLong atomicLong, int i) {
        if (i.d().l() == null || !i.d().l().isOpenMonitor() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i);
    }

    public static void a(int i, List<com.bytedance.sdk.component.log.impl.c.a> list, int i2, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i.d().l().isOpenMonitor()) {
            long currentTimeMillis = System.currentTimeMillis() - j;
            c.a("uploadCost:" + currentTimeMillis);
            if (i == 200) {
                d.d.ag().getAndAdd(currentTimeMillis);
                d.d.ae().incrementAndGet();
                d.d.ab().getAndAdd(list2.size());
                d.d.M().getAndAdd(list2.size());
                return;
            }
            c.b("-------AdThread code is " + i + " error  ------------");
            if (i == -1) {
                d.d.ac().getAndAdd(list2.size());
            } else {
                d.d.Q().getAndAdd(list2.size());
            }
            d.d.ah().getAndAdd(currentTimeMillis);
            d.d.af().incrementAndGet();
        }
    }

    public static void a(List<com.bytedance.sdk.component.log.impl.c.a> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (i.d().l().isOpenMonitor()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (aVar != null && aVar.i() != 0) {
                        long currentTimeMillis = System.currentTimeMillis() - aVar.i();
                        d.d.R().incrementAndGet();
                        d.d.W().getAndAdd(currentTimeMillis);
                        aVar.c(System.currentTimeMillis());
                    }
                    if (aVar != null) {
                        a.a(aVar);
                    }
                }
                d.d.T().getAndAdd(list2.size());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(List<com.bytedance.sdk.component.log.impl.c.a> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (!i.d().l().isOpenMonitor() || list2 == null) {
                return;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar != null) {
                    a.a(aVar, str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
