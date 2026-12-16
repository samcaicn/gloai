package com.ss.ugc.effectplatform.util;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: EffectRequestUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b¨\u0006\f"}, d2 = {"Lcom/ss/ugc/effectplatform/util/EffectRequestUtil;", "", "()V", "addCommonParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "configuration", "Lcom/ss/ugc/effectplatform/EffectConfig;", "isModelOnlineEnv", "", "effectConfig", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectRequestUtil {
    public static final EffectRequestUtil a = new EffectRequestUtil();

    private EffectRequestUtil() {
    }

    public final HashMap<String, String> a(EffectConfig configuration) {
        kotlin.jvm.internal.l.d(configuration, "configuration");
        HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.a.a(configuration.getC())) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String c = configuration.getC();
            if (c == null) {
                kotlin.jvm.internal.l.a();
            }
            map.put("access_key", c);
        }
        if (!TextUtils.a.a(configuration.getF1072f())) {
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String f1072f = configuration.getF1072f();
            if (f1072f == null) {
                kotlin.jvm.internal.l.a();
            }
            map2.put(MonitorConstants.EXTRA_DEVICE_ID, f1072f);
        }
        if (!TextUtils.a.a(configuration.getI())) {
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String i = configuration.getI();
            if (i == null) {
                kotlin.jvm.internal.l.a();
            }
            map3.put("device_type", i);
        }
        if (!TextUtils.a.a(configuration.getH())) {
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String h = configuration.getH();
            if (h == null) {
                kotlin.jvm.internal.l.a();
            }
            map4.put("device_platform", h);
        }
        if (!TextUtils.a.a(configuration.getK())) {
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String k = configuration.getK();
            if (k == null) {
                kotlin.jvm.internal.l.a();
            }
            map5.put("region", k);
        }
        if (!TextUtils.a.a(configuration.getF1070d())) {
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String f1070d = configuration.getF1070d();
            if (f1070d == null) {
                kotlin.jvm.internal.l.a();
            }
            map6.put("sdk_version", f1070d);
        }
        if (!TextUtils.a.a(configuration.getF1071e())) {
            Map map7 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String f1071e = configuration.getF1071e();
            if (f1071e == null) {
                kotlin.jvm.internal.l.a();
            }
            map7.put("app_version", f1071e);
        }
        if (!TextUtils.a.a(configuration.getF1073g())) {
            Map map8 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String f1073g = configuration.getF1073g();
            if (f1073g == null) {
                kotlin.jvm.internal.l.a();
            }
            map8.put("channel", f1073g);
        }
        if (!TextUtils.a.a(configuration.getL())) {
            Map map9 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String l = configuration.getL();
            if (l == null) {
                kotlin.jvm.internal.l.a();
            }
            map9.put("aid", l);
        }
        if (!TextUtils.a.a(configuration.getM())) {
            Map map10 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String m = configuration.getM();
            if (m == null) {
                kotlin.jvm.internal.l.a();
            }
            map10.put("app_language", m);
        }
        if (!c.a.g.a.a.a((Map) ZeusTransformUtils.preCheckCast(configuration.m(), Map.class, "com.byted.broadcast.lite"))) {
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(configuration.m(), Map.class, "com.byted.broadcast.lite"));
        }
        if (!TextUtils.a.a(configuration.getY())) {
            Map map11 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String y = configuration.getY();
            if (y == null) {
                kotlin.jvm.internal.l.a();
            }
            map11.put("gpu", y);
        }
        Integer m2 = configuration.getM();
        if (m2 != null && ((Number) ZeusTransformUtils.preCheckCast(m2, Number.class, "com.byted.broadcast.lite")).intValue() > 0) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("filter_type", String.valueOf(configuration.getM()));
        }
        String a2 = new DeviceInfoFetcher().a(configuration.getD());
        if (a2 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("device_info", a2);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("platform_ab_params", String.valueOf(configuration.getQ()));
        String a3 = EffectPlatformAES.a.a();
        if (a3 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("platform_sdk_version", a3);
        }
        return hashMap;
    }
}
