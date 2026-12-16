package com.bytedance.android.monitorV2.standard;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ContainerStandardApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0014J\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0004J \u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0001H\u0002J*\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010$\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0004J\u0016\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0007J \u0010(\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010)\u001a\u00020*J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/android/monitorV2/standard/ContainerStandardApi;", "", "()V", "TAG", "", "actionMap", "", "Lcom/bytedance/android/monitorV2/standard/ContainerStandardAction;", "containerDataCache", "Lcom/bytedance/android/monitorV2/standard/ContainerDataCache;", "attach", "", "monitorId", "ct", "Lcom/bytedance/android/monitorV2/standard/ContainerType;", "collectBoolean", "field", "value", "", "collectInt", "", "collectLong", "", "collectString", "customReport", "customInfo", "Lcom/bytedance/android/monitorV2/entity/CustomInfo;", "generateIDForContainer", "handleCollect", "handleNativeInfo", "view", "Landroid/view/View;", "type", "jsonObject", "Lorg/json/JSONObject;", "invalidateID", "isContainerBase", "registerAction", "name", "action", "reportContainerError", PlayerMonitorEvent.LEVEL_ERROR, "Lcom/bytedance/android/monitorV2/standard/ContainerError;", "reportContainerErrorWithoutContainerType", "containerCommon", "Lcom/bytedance/android/monitorV2/entity/ContainerCommon;", "viewForContainerID", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.m.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ContainerStandardApi {
    public static final ContainerStandardApi a = new ContainerStandardApi();
    private static final ContainerDataCache b = ContainerDataCache.a;
    private static Map<String, ContainerStandardAction> c = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private ContainerStandardApi() {
    }

    public final void a(String str, ContainerStandardAction containerStandardAction) {
        ContainerStandardAction containerStandardAction2 = (ContainerStandardAction) ZeusTransformUtils.wrapperContextForParams(containerStandardAction, ContainerStandardAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "name");
        l.d(containerStandardAction2, "action");
        c.put(str, containerStandardAction2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        r2 = (com.bytedance.android.monitorV2.standard.ContainerStandardAction) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(com.bytedance.android.monitorV2.standard.ContainerStandardApi.c.get(r7.getB()), com.bytedance.android.monitorV2.standard.ContainerStandardAction.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
    
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        r2.a(r7.a(), r8, r9);
        r7 = kotlin.ab.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        r7 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.view.View r6, java.lang.String r7, java.lang.String r8, org.json.JSONObject r9) {
        /*
            r5 = this;
            java.lang.Class<com.bytedance.android.monitorV2.m.c> r6 = com.bytedance.android.monitorV2.standard.ContainerStandardApi.class
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.d(r8, r0)
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.l.d(r9, r0)
            java.lang.String r0 = "ContainerStandardApi"
            java.lang.String r1 = "com.byted.broadcast.lite"
            if (r7 == 0) goto L76
            com.bytedance.android.monitorV2.m.a r2 = com.bytedance.android.monitorV2.standard.ContainerStandardApi.b
            com.bytedance.android.monitorV2.m.d r7 = r2.c(r7)
            if (r7 == 0) goto L68
            java.lang.String r2 = r7.getB()
            int r3 = r2.hashCode()
            r4 = 117588(0x1cb54, float:1.64776E-40)
            if (r3 == r4) goto L36
            r4 = 3337239(0x32ec17, float:4.676468E-39)
            if (r3 == r4) goto L2d
            goto L5e
        L2d:
            java.lang.String r3 = "lynx"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L5e
            goto L3e
        L36:
            java.lang.String r3 = "web"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L5e
        L3e:
            java.util.Map<java.lang.String, com.bytedance.android.monitorV2.m.b> r2 = com.bytedance.android.monitorV2.standard.ContainerStandardApi.c
            java.lang.String r3 = r7.getB()
            java.lang.Object r2 = r2.get(r3)
            java.lang.Class<com.bytedance.android.monitorV2.m.b> r3 = com.bytedance.android.monitorV2.standard.ContainerStandardAction.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            com.bytedance.android.monitorV2.m.b r2 = (com.bytedance.android.monitorV2.standard.ContainerStandardAction) r2
            if (r2 == 0) goto L5c
            android.view.View r7 = r7.a()
            r2.a(r7, r8, r9)
            kotlin.ab r7 = kotlin.ab.a
            goto L65
        L5c:
            r7 = 0
            goto L65
        L5e:
            java.lang.String r7 = "handleNativeInfo, type not register"
            com.bytedance.android.monitorV2.l.b.c(r0, r7)
            kotlin.ab r7 = kotlin.ab.a
        L65:
            if (r7 == 0) goto L68
            goto L75
        L68:
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            com.bytedance.android.monitorV2.m.c r6 = (com.bytedance.android.monitorV2.standard.ContainerStandardApi) r6
            java.lang.String r6 = "handleNativeInfo, attachedView is null"
            com.bytedance.android.monitorV2.l.b.c(r0, r6)
            kotlin.ab r6 = kotlin.ab.a
        L75:
            return
        L76:
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            com.bytedance.android.monitorV2.m.c r6 = (com.bytedance.android.monitorV2.standard.ContainerStandardApi) r6
            java.lang.String r6 = "handleNativeInfo, monitorId is null"
            com.bytedance.android.monitorV2.l.b.c(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.standard.ContainerStandardApi.a(android.view.View, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }
}
