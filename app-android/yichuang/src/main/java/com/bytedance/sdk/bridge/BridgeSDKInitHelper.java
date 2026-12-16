package com.bytedance.sdk.bridge;

import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: BridgeSDKInitHelper.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J*\u0010\f\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/bytedance/sdk/bridge/BridgeSDKInitHelper;", "", "()V", "iBridgeIndexList", "", "Lcom/bytedance/sdk/bridge/IBridgeIndex;", "getIBridgeIndexList", "()Ljava/util/List;", "getSubscriberInfoFromModule", "", "bridgeName", "", "initBridgeIndex", "callBack", "Lcom/bytedance/sdk/bridge/BridgeSDKInitHelper$IBridgeIndexInitCallBack;", "moduleNames", "executor", "Ljava/util/concurrent/Executor;", "replaceStr", "str", "oldValue", "newValue", "IBridgeIndexInitCallBack", "bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BridgeSDKInitHelper {
    public static final BridgeSDKInitHelper a = new BridgeSDKInitHelper();
    private static final List<k> b;

    static {
        List<k> a2 = c.a();
        kotlin.jvm.internal.l.b(a2, "BridgeIndexManager.getIBridgeIndices()");
        b = a2;
    }

    private BridgeSDKInitHelper() {
    }

    public final List<k> a() {
        return b;
    }

    public final void a(String str) {
        boolean z;
        kotlin.jvm.internal.l.d(str, "bridgeName");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = new HashMap();
        Logger.a.a("inittask", " getSubscriberInfoFromModule bridgeName - " + str);
        Iterator<k> it = b.iterator();
        while (it.hasNext()) {
            k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kVar != null) {
                kVar.getSubscriberInfoMap((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
                if (!((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                    break;
                }
            }
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        Logger.a.a("inittask", " getSubscriberInfoMapTime endTime sync - " + (elapsedRealtime2 - elapsedRealtime));
        Iterator it2 = hashMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z = true;
                break;
            }
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!kotlin.jvm.internal.l.a((m) ZeusTransformUtils.preCheckCast(entry.getValue(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (m) ZeusTransformUtils.preCheckCast(com.bytedance.sdk.bridge.annotation.a.a().get(entry.getKey()), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                z = false;
                break;
            }
        }
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        Logger.a.a("inittask", " isSameTime endTime sync - " + (elapsedRealtime3 - elapsedRealtime2));
        if (z || !(!((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            return;
        }
        com.bytedance.sdk.bridge.annotation.a.a((Map<Class<?>, m>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        long elapsedRealtime4 = SystemClock.elapsedRealtime();
        Logger.a.a("inittask", " setSubscriberInfoIndexTime endTime sync - " + (elapsedRealtime4 - elapsedRealtime3));
    }
}
