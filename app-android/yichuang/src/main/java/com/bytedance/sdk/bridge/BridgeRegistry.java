package com.bytedance.sdk.bridge;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.bytedance.sdk.bridge.model.BridgeInfo;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.BridgeTmpInfo;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: BridgeRegistry.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b¢\u0006\u0002\u0010 J%\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00012\b\u0010'\u001a\u0004\u0018\u00010(J\u0018\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00012\b\u0010'\u001a\u0004\u0018\u00010(J\"\u0010*\u001a\u0004\u0018\u00010\u000f2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010,2\b\u0010'\u001a\u0004\u0018\u00010(J\u001e\u0010-\u001a\u0004\u0018\u00010\u000f2\u0006\u0010.\u001a\u00020\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H\u0007J\u0010\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u00100\u001a\u00020\u0004J\u0006\u00101\u001a\u00020%J\u001a\u00102\u001a\u0002032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u00104\u001a\u00020\u0004H\u0002J\u001a\u00105\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u00104\u001a\u00020\u0004H\u0002J\"\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u001d2\u0006\u00104\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0001H\u0002J\b\u0010:\u001a\u00020%H\u0002J/\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b2\u0006\u0010<\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010=\u001a\u00020>H\u0002¢\u0006\u0002\u0010?J\u001a\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020\u00012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(J\u0016\u0010B\u001a\u00020%2\u0006\u0010A\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(J\u0018\u0010C\u001a\u00020%2\u0006\u00100\u001a\u00020\u00042\b\b\u0001\u0010D\u001a\u00020\u0004J\"\u0010E\u001a\u0004\u0018\u00010\"2\u0006\u0010F\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010=\u001a\u00020>J\u0016\u0010G\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R!\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006H"}, d2 = {"Lcom/bytedance/sdk/bridge/BridgeRegistry;", "", "()V", "TAG", "", "bridgeService", "Lcom/bytedance/sdk/bridge/api/BridgeService;", "commonBridgeModuleContainer", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/sdk/bridge/model/BridgeTmpInfo;", "commonEventInfoContainer", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/sdk/bridge/BridgeMethodInfo;", "commonMethodInfoContainer", "", "Lcom/bytedance/sdk/bridge/model/BridgeInfo;", "isNotInitBridgeSdk", "", "()Z", "setNotInitBridgeSdk", "(Z)V", "mModuleMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "getMModuleMap", "()Ljava/util/HashMap;", "checkParamsRequired", "", Api.COL_PARAM, "Lorg/json/JSONObject;", "paramInfos", "Lcom/bytedance/sdk/bridge/BridgeParamInfo;", "(Lorg/json/JSONObject;[Lcom/bytedance/sdk/bridge/BridgeParamInfo;)[Ljava/lang/String;", "checkRequiredParams", "Lcom/bytedance/sdk/bridge/model/BridgeResult;", "(Lorg/json/JSONObject;[Lcom/bytedance/sdk/bridge/BridgeParamInfo;)Lcom/bytedance/sdk/bridge/model/BridgeResult;", "disableBridgeMethods", "", "module", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "enableBridgeMethods", "findBridgeInfoByLifecycle", "infos", "", "getBridgeMethodInfoByName", "bridgeName", "getEventMethodInfoByName", Api.KEY_V1, "initBridgeSdk", "optJSONArray", "Lorg/json/JSONArray;", Api.KEY_ENCRYPT_RESP_KEY, "optJSONObject", "optLong", "", "jsonObject", "defaultValue", "printCurrentMethod", "processBridgeParams", "bridgeMethodInfo", "bridgeContext", "Lcom/bytedance/sdk/bridge/model/IBridgeContext;", "(Lcom/bytedance/sdk/bridge/BridgeMethodInfo;Lorg/json/JSONObject;Lcom/bytedance/sdk/bridge/model/IBridgeContext;)[Ljava/lang/Object;", "registerBridge", "bridgeModule", "registerBridgeWithLifeCycle", "registerEvent", "privilege", "runBridgeMethod", "bridgeInfo", "unregister", "bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BridgeRegistry {
    public static final BridgeRegistry a = new BridgeRegistry();
    private static final String b = b;
    private static final String b = b;
    private static final ConcurrentHashMap<String, List<BridgeInfo>> c = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, f> d = new ConcurrentHashMap<>();
    private static final CopyOnWriteArrayList<BridgeTmpInfo> e = new CopyOnWriteArrayList<>();
    private static final BridgeService f = (BridgeService) ZeusTransformUtils.preCheckCast(com.bytedance.news.common.service.manager.d.a(BridgeService.class), BridgeService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static volatile boolean g = true;
    private static final HashMap<String, Class<?>> h = new HashMap<>();

    private BridgeRegistry() {
    }

    public final BridgeInfo a(List<BridgeInfo> list, Lifecycle lifecycle) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BridgeInfo bridgeInfo = (BridgeInfo) ZeusTransformUtils.preCheckCast((Object) null, BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lifecycle == null && list2 != null && (!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            Boolean e2 = BridgeManager.a.a().e();
            kotlin.jvm.internal.l.b(e2, "BridgeManager.bridgeConf…sCompatiblePreLoadWebview");
            if (e2.booleanValue()) {
                for (int size = list2.size() - 1; size >= 0; size--) {
                    if (((BridgeInfo) ZeusTransformUtils.preCheckCast(list2.get(size), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC()) {
                        return (BridgeInfo) ZeusTransformUtils.preCheckCast(list2.get(size), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                }
            }
            return (BridgeInfo) ZeusTransformUtils.preCheckCast(s.i(list2), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                BridgeInfo bridgeInfo2 = (BridgeInfo) ZeusTransformUtils.preCheckCast(it.next(), BridgeInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (kotlin.jvm.internal.l.a(bridgeInfo2.getD(), lifecycle)) {
                    return bridgeInfo2;
                }
                if (bridgeInfo2.getD() == null) {
                    bridgeInfo = bridgeInfo2;
                }
            }
        }
        return bridgeInfo;
    }

    public final void a(Object obj, Lifecycle lifecycle) {
        kotlin.jvm.internal.l.d(obj, "module");
        Logger.a.a(b, " disableBridgeMethods " + obj.getClass().getSimpleName());
        m a2 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
        if (a2 != null) {
            Iterator<f> it = a2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(fVar, "methodInfo");
                String b2 = fVar.b();
                BridgeInfo a3 = a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(c.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
                if (a3 != null) {
                    a3.a(false);
                }
                Logger.a.a(b, " disable  " + b2 + '\n');
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(obj, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h();
        }
    }

    public final void b(Object obj, Lifecycle lifecycle) {
        kotlin.jvm.internal.l.d(obj, "module");
        Logger.a.a(b, " enableBridgeMethods " + obj.getClass().getSimpleName());
        m a2 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
        if (a2 != null) {
            Iterator<f> it = a2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(fVar, "methodInfo");
                String b2 = fVar.b();
                BridgeInfo a3 = a.a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(c.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
                if (a3 != null) {
                    a3.a(true);
                }
                Logger.a.a(b, " enable  " + b2 + '\n');
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(obj, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
        }
    }

    public final void c(Object obj, Lifecycle lifecycle) {
        kotlin.jvm.internal.l.d(obj, "module");
        kotlin.jvm.internal.l.d(lifecycle, "lifecycle");
        m a2 = com.bytedance.sdk.bridge.annotation.a.a(obj.getClass());
        if (a2 != null) {
            Iterator<f> it = a2.a().iterator();
            while (it.hasNext()) {
                f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(fVar, "methodInfo");
                String b2 = fVar.b();
                List<BridgeInfo> list = (List) ZeusTransformUtils.preCheckCast(c.get(b2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                BridgeInfo a3 = a.a(list, lifecycle);
                if (list != null && a3 != null) {
                    list.remove(a3);
                    Logger.a.a(b, "unregister  " + lifecycle + " -- " + b2);
                }
            }
        }
        Iterator<BridgeTmpInfo> it2 = e.iterator();
        while (it2.hasNext()) {
            BridgeTmpInfo bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast(it2.next(), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kotlin.jvm.internal.l.a(obj, bridgeTmpInfo.getA())) {
                e.remove(bridgeTmpInfo);
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, AbsBridgeLifeCycleModule.class)) {
            ((AbsBridgeLifeCycleModule) ZeusTransformUtils.preCheckCast(obj, AbsBridgeLifeCycleModule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i();
        }
    }

    public final BridgeResult a(BridgeInfo bridgeInfo, JSONObject jSONObject, IBridgeContext iBridgeContext) {
        IBridgeContext iBridgeContext2 = (IBridgeContext) ZeusTransformUtils.wrapperContextForParams(iBridgeContext, IBridgeContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(bridgeInfo, "bridgeInfo");
        kotlin.jvm.internal.l.d(iBridgeContext2, "bridgeContext");
        try {
            Object[] a2 = a(bridgeInfo.getB(), jSONObject, iBridgeContext2);
            BridgeResult bridgeResult = (BridgeResult) ZeusTransformUtils.preCheckCast(bridgeInfo.getB().a().invoke(bridgeInfo.getA(), Arrays.copyOf(a2, a2.length)), BridgeResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Logger.a.a(b, "Bridge method [" + bridgeInfo.getB().b() + "] run successfully.");
            return bridgeResult;
        } catch (Exception e2) {
            e2.printStackTrace();
            BridgeService bridgeService = f;
            if (bridgeService == null) {
                return null;
            }
            String str = b;
            StringBuilder sb = new StringBuilder();
            sb.append("runBridgeMethod ");
            e2.printStackTrace();
            sb.append(ab.a.toString());
            bridgeService.reportErrorInfo(str, sb.toString());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ee, code lost:
    
        if (r6 != null) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object[] a(com.bytedance.sdk.bridge.f r11, org.json.JSONObject r12, com.bytedance.sdk.bridge.model.IBridgeContext r13) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.bridge.BridgeRegistry.a(com.bytedance.sdk.bridge.f, org.json.JSONObject, com.bytedance.sdk.bridge.a.d):java.lang.Object[]");
    }

    public final HashMap<String, Class<?>> a() {
        return h;
    }

    public final BridgeInfo a(String str, Lifecycle lifecycle) {
        m a2;
        kotlin.jvm.internal.l.d(str, "bridgeName");
        ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap = c;
        if (concurrentHashMap.containsKey(str)) {
            BridgeInfo a3 = a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
            f b2 = a3 != null ? a3.getB() : null;
            if (a3 != null && b2 != null && a3.getC()) {
                return a3;
            }
        }
        BridgeSDKInitHelper.a.a(str);
        if (h.isEmpty()) {
            Iterator<k> it = BridgeSDKInitHelper.a.a().iterator();
            while (it.hasNext()) {
                k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (kVar != null) {
                    kVar.getSubscriberClassMap((Map) ZeusTransformUtils.preCheckCast(h, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        Class cls = (Class) ZeusTransformUtils.preCheckCast(h.get(str), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BridgeTmpInfo bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast((Object) null, BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls != null) {
            for (int size = e.size() - 1; size >= 0; size--) {
                CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList = e;
                if (cls.isAssignableFrom(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList.get(size), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().getClass()) && (bridgeTmpInfo = (BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList.get(size), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (a2 = com.bytedance.sdk.bridge.annotation.a.a((Class<?>) cls)) != null) {
                    Iterator<f> it2 = a2.a().iterator();
                    while (it2.hasNext()) {
                        f fVar = (f) ZeusTransformUtils.preCheckCast(it2.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        kotlin.jvm.internal.l.b(fVar, "methodInfo");
                        String b3 = fVar.b();
                        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(b3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            Logger.a.c(b, "Bridge method name cannot be empty！");
                            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Bridge method name cannot be empty！"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap2 = c;
                        List<BridgeInfo> list = (List) ZeusTransformUtils.preCheckCast(concurrentHashMap2.get(b3), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (list == null) {
                            list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            Map map = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            kotlin.jvm.internal.l.b(b3, "bridgeMethodName");
                            map.put(b3, list);
                        }
                        BridgeInfo a4 = a.a(list, lifecycle);
                        if (a4 == null) {
                            list.add(new BridgeInfo(bridgeTmpInfo.getA(), fVar, false, bridgeTmpInfo.getC(), 4, null));
                        } else {
                            Boolean e2 = BridgeManager.a.a().e();
                            kotlin.jvm.internal.l.b(e2, "BridgeManager.bridgeConf…sCompatiblePreLoadWebview");
                            if (e2.booleanValue() && !a4.getC()) {
                                list.add(new BridgeInfo(bridgeTmpInfo.getA(), fVar, false, bridgeTmpInfo.getC(), 4, null));
                            }
                        }
                    }
                }
            }
        }
        if (bridgeTmpInfo == null) {
            for (int size2 = e.size() - 1; size2 >= 0; size2--) {
                m a5 = com.bytedance.sdk.bridge.annotation.a.a(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(e.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().getClass());
                if (a5 != null) {
                    Iterator<f> it3 = a5.a().iterator();
                    while (it3.hasNext()) {
                        f fVar2 = (f) ZeusTransformUtils.preCheckCast(it3.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        kotlin.jvm.internal.l.b(fVar2, "methodInfo");
                        String b4 = fVar2.b();
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(b4, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                            ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap3 = c;
                            List<BridgeInfo> list2 = (List) ZeusTransformUtils.preCheckCast(concurrentHashMap3.get(b4), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (list2 == null) {
                                list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                Map map2 = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                kotlin.jvm.internal.l.b(b4, "bridgeMethodName");
                                map2.put(b4, list2);
                            }
                            List<BridgeInfo> list3 = list2;
                            BridgeInfo a6 = a.a(list3, lifecycle);
                            if (a6 == null) {
                                CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList2 = e;
                                list3.add(new BridgeInfo(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList2.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), fVar2, false, ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList2.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC(), 4, null));
                            } else {
                                Boolean e3 = BridgeManager.a.a().e();
                                kotlin.jvm.internal.l.b(e3, "BridgeManager.bridgeConf…sCompatiblePreLoadWebview");
                                if (e3.booleanValue() && !a6.getC()) {
                                    CopyOnWriteArrayList<BridgeTmpInfo> copyOnWriteArrayList3 = e;
                                    list3.add(new BridgeInfo(((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), fVar2, false, ((BridgeTmpInfo) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList3.get(size2), BridgeTmpInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getC(), 4, null));
                                }
                            }
                        }
                    }
                }
                ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap4 = c;
                if (concurrentHashMap4.containsKey(str) && a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(concurrentHashMap4.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle) != null) {
                    break;
                }
            }
        }
        ConcurrentHashMap<String, List<BridgeInfo>> concurrentHashMap5 = c;
        if (concurrentHashMap5.containsKey(str)) {
            BridgeInfo a7 = a((List<BridgeInfo>) ZeusTransformUtils.preCheckCast(concurrentHashMap5.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
            f b5 = a7 != null ? a7.getB() : null;
            if (a7 != null && b5 != null && a7.getC()) {
                return a7;
            }
        }
        c();
        return null;
    }

    public final f a(String str) {
        kotlin.jvm.internal.l.d(str, Api.KEY_V1);
        return (f) ZeusTransformUtils.preCheckCast(d.get(str), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String[] a(JSONObject jSONObject, g[] gVarArr) {
        kotlin.jvm.internal.l.d(gVarArr, "paramInfos");
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (gVarArr.length == 0) {
            Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new u("null cannot be cast to non-null type kotlin.Array<T>");
        }
        for (g gVar : gVarArr) {
            if (gVar.e()) {
                if (jSONObject == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (jSONObject.opt(gVar.c()) == null) {
                    String c2 = gVar.c();
                    kotlin.jvm.internal.l.b(c2, "it.paramName");
                    list.add(c2);
                }
            }
        }
        Object[] array2 = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toArray(new String[0]);
        if (array2 != null) {
            return (String[]) array2;
        }
        throw new u("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final BridgeResult b(JSONObject jSONObject, g[] gVarArr) {
        kotlin.jvm.internal.l.d(gVarArr, "paramInfos");
        String[] a2 = a(jSONObject, gVarArr);
        if (!(!(a2.length == 0))) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (String str : a2) {
            jSONArray.put(str);
        }
        jSONObject2.put(Api.COL_PARAM, jSONArray);
        Logger.a.a(b, "params is error");
        return BridgeResult.a.d("params error", jSONObject2);
    }

    private final void c() {
        if (!kotlin.jvm.internal.l.a(BridgeManager.a.a() != null ? r0.a() : null, true)) {
            return;
        }
        StringBuilder sb = new StringBuilder("--------- Current Common BridgeMethod --------\n");
        Set<String> keySet = c.keySet();
        kotlin.jvm.internal.l.b(keySet, "commonMethodInfoContainer.keys");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            sb.append(((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + "\n");
        }
        Logger logger = Logger.a;
        String str = b;
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.b(sb2, "sb.toString()");
        logger.a(str, sb2);
    }

    private final long a(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null) {
            if (obj != null) {
                return ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            }
            throw new u("null cannot be cast to non-null type kotlin.Long");
        }
        String optString = jSONObject.optString(str);
        if (obj != null) {
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            try {
                Long valueOf = Long.valueOf(optString);
                kotlin.jvm.internal.l.b(valueOf, "java.lang.Long.valueOf(value)");
                return valueOf.longValue();
            } catch (NumberFormatException unused) {
                return longValue;
            }
        }
        throw new u("null cannot be cast to non-null type kotlin.Long");
    }

    private final JSONObject a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        if (kotlin.jvm.internal.l.a(str, "__all_params__")) {
            return jSONObject;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(str);
            if (optJSONObject != null) {
                return optJSONObject;
            }
        } catch (Exception unused) {
        }
        return new JSONObject();
    }

    private final JSONArray b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONArray();
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(str);
            if (optJSONArray != null) {
                return optJSONArray;
            }
        } catch (Exception unused) {
        }
        return new JSONArray();
    }

    public final void b() {
        if (g) {
            g = false;
            BridgeService bridgeService = (BridgeService) ZeusTransformUtils.preCheckCast(com.bytedance.news.common.service.manager.d.a(BridgeService.class), BridgeService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bridgeService != null) {
                bridgeService.initBridgeSDK();
            }
        }
    }
}
