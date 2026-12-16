package com.bytedance.android.live.lynx.g;

import com.bytedance.android.live.lynx.c;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LynxRuntimeConfigurator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0004\u001a\n \u0005*\u0004\u0018\u00010\u00030\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0002\u0010\f\u001a&\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"lynxGroup", "", "", "Lcom/lynx/tasm/LynxGroup;", "getLynxGroup", "kotlin.jvm.PlatformType", "name", "preloadJSPaths", "", "useProviderJsEnv", "", "enableCanvas", "(Ljava/lang/String;[Ljava/lang/String;ZZ)Lcom/lynx/tasm/LynxGroup;", "setupLynxGroup", "", "Lcom/lynx/tasm/LynxViewBuilder;", IHostAction.BUNDLE_URL, "containerId", "livehybrid-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a {
    private static final Map<String, l> a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    /* JADX WARN: Removed duplicated region for block: B:11:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.lynx.tasm.m r5, java.lang.String r6, java.lang.String r7, boolean r8) throws java.lang.IllegalStateException {
        /*
            java.lang.String r0 = "$this$setupLynxGroup"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "containerId"
            kotlin.jvm.internal.l.d(r7, r0)
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.ENABLE_LYNX_SHARE_GROUP
            java.lang.String r1 = "LiveConfigSettingKeys.ENABLE_LYNX_SHARE_GROUP"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = "LiveConfigSettingKeys.EN…LE_LYNX_SHARE_GROUP.value"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "unspecified-"
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L82
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.e.n.a(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L82
            android.net.Uri r6 = android.net.Uri.parse(r6)
            if (r6 == 0) goto L52
            java.lang.String r0 = "business_type"
            java.lang.String r6 = r6.getQueryParameter(r0)
            goto L53
        L52:
            r6 = r3
        L53:
            if (r6 == 0) goto L72
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r7 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.ENABLE_LYNX_REAL_SHARE_GROUP
            java.lang.String r0 = "LiveConfigSettingKeys.ENABLE_LYNX_REAL_SHARE_GROUP"
            kotlin.jvm.internal.l.b(r7, r0)
            java.lang.Object r7 = r7.getValue()
            java.lang.String r0 = "LiveConfigSettingKeys.EN…NX_REAL_SHARE_GROUP.value"
            kotlin.jvm.internal.l.b(r7, r0)
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r2)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L97
        L72:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            goto L96
        L82:
            com.bytedance.android.live.lynx.f.a r0 = com.bytedance.android.live.lynx.monitor.LynxMonitor.a
            r0.a(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
        L96:
            r7 = 0
        L97:
            if (r7 == 0) goto Lb9
            java.util.Map<java.lang.String, com.lynx.tasm.l> r7 = com.bytedance.android.live.lynx.g.a.a
            java.lang.Object r0 = r7.get(r6)
            if (r0 != 0) goto Lad
            com.lynx.tasm.l r0 = a(r6, r3, r4, r8)
            java.lang.String r8 = "getLynxGroup(businessTyp…ull, false, enableCanvas)"
            kotlin.jvm.internal.l.b(r0, r8)
            r7.put(r6, r0)
        Lad:
            java.lang.Class<com.lynx.tasm.l> r6 = com.lynx.tasm.l.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r6, r2)
            com.lynx.tasm.l r6 = (com.lynx.tasm.l) r6
            r5.a(r6)
            goto Lc0
        Lb9:
            com.lynx.tasm.l r6 = a(r6, r3, r4, r8)
            r5.a(r6)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.g.a.a(com.lynx.tasm.m, java.lang.String, java.lang.String, boolean):void");
    }

    public static final l a(String str, String[] strArr, boolean z, boolean z2) {
        l a2;
        com.bytedance.android.live.lynx.a aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
        return (aVar == null || (a2 = aVar.a(str, strArr, z, z2)) == null) ? l.a(str, strArr) : a2;
    }
}
