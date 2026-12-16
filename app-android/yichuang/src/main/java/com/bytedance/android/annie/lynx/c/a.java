package com.bytedance.android.annie.lynx.c;

import com.bytedance.android.annie.lynx.AnnieLynxEnv;
import com.bytedance.android.annie.lynx.config.LynxGroupProvider;
import com.lynx.tasm.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LynxRuntimeConfigurator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0004\u001a\n \u0005*\u0004\u0018\u00010\u00030\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0002\u0010\r\u001a0\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"lynxGroup", "", "", "Lcom/lynx/tasm/LynxGroup;", "getLynxGroup", "kotlin.jvm.PlatformType", "name", "preloadJSPaths", "", "useProviderJsEnv", "", "enableCanvas", "enableDynamicV8", "(Ljava/lang/String;[Ljava/lang/String;ZZZ)Lcom/lynx/tasm/LynxGroup;", "setupLynxGroup", "", "Lcom/lynx/tasm/LynxViewBuilder;", "url", "containerId", "annie-lynx_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, l> f1688a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    /* JADX WARN: Removed duplicated region for block: B:10:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.lynx.tasm.m r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10) throws java.lang.IllegalStateException {
        /*
            java.lang.String r0 = "$this$setupLynxGroup"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.d(r7, r0)
            java.lang.String r0 = "containerId"
            kotlin.jvm.internal.l.d(r8, r0)
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.e.n.a(r0)
            r2 = 1
            r0 = r0 ^ r2
            java.lang.String r3 = "unspecified-"
            r4 = 0
            r5 = 0
            if (r0 == 0) goto L48
            android.net.Uri r7 = android.net.Uri.parse(r7)
            if (r7 == 0) goto L34
            java.lang.String r0 = "business_type"
            java.lang.String r7 = r7.getQueryParameter(r0)
            goto L35
        L34:
            r7 = r4
        L35:
            if (r7 == 0) goto L38
            goto L58
        L38:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L57
        L48:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
        L57:
            r2 = 0
        L58:
            if (r2 == 0) goto L7a
            java.util.Map<java.lang.String, com.lynx.tasm.l> r8 = com.bytedance.android.annie.lynx.c.a.f1688a
            java.lang.Object r0 = r8.get(r7)
            if (r0 != 0) goto L6e
            com.lynx.tasm.l r0 = a(r7, r4, r5, r9, r10)
            java.lang.String r9 = "getLynxGroup(businessTyp…eCanvas, enableDynamicV8)"
            kotlin.jvm.internal.l.b(r0, r9)
            r8.put(r7, r0)
        L6e:
            java.lang.Class<com.lynx.tasm.l> r7 = com.lynx.tasm.l.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r7, r1)
            com.lynx.tasm.l r7 = (com.lynx.tasm.l) r7
            r6.a(r7)
            goto L81
        L7a:
            com.lynx.tasm.l r7 = a(r7, r4, r5, r9, r10)
            r6.a(r7)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.c.a.a(com.lynx.tasm.m, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public static final l a(String str, String[] strArr, boolean z, boolean z2, boolean z3) {
        l a2;
        LynxGroupProvider f1638c = AnnieLynxEnv.f1634b.a().getF1638c();
        return (f1638c == null || (a2 = f1638c.a(str, strArr, z, z2, z3)) == null) ? l.a(str, strArr) : a2;
    }
}
