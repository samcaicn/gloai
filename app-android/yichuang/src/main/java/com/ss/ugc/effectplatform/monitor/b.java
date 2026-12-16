package com.ss.ugc.effectplatform.monitor;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: MobExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aJ\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001aB\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u001aB\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001aB\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001a.\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001a:\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001aJ\u0010\u001c\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001a.\u0010\u001f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u001aB\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¨\u0006!"}, d2 = {"mobCategoryEffectList", "", "Lcom/ss/ugc/effectplatform/monitor/IMonitorReport;", "success", "", "config", "Lcom/ss/ugc/effectplatform/EffectConfig;", "panel", "", "category", "extraMap", "", "", "errorMsg", "mobDecryptError", "content", "stackTrackString", "platformType", "", "platformVersionString", "isThirdPartyBusiness", "mobEffectDownload", "effectId", "mobEffectList", "mobEffectUnzip", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "mobHotEffectList", "mobModelDownload", "modelName", "modelType", "mobModelFind", "mobPanelInfo", "effectplatform_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    public static /* synthetic */ void a(IMonitorReport iMonitorReport, boolean z, EffectConfig effectConfig, Effect effect, String str, int i, Object obj) {
        IMonitorReport iMonitorReport2 = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        if ((i & 8) != 0) {
            str = "";
        }
        a(iMonitorReport2, z, effectConfig, effect, str);
    }

    public static final void a(IMonitorReport iMonitorReport, boolean z, EffectConfig config, Effect effect, String str) {
        IMonitorReport mobEffectUnzip = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        l.d(mobEffectUnzip, "$this$mobEffectUnzip");
        l.d(config, "config");
        l.d(effect, "effect");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = t.a("effect_id", effect.getEffect_id());
        pairArr[1] = t.a("effect_name", effect.getName());
        pairArr[2] = t.a("effect_platform_type", 1);
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[3] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[4] = t.a("access_key", c);
        Map<String, ? extends Object> b = ak.b(pairArr);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobEffectUnzip.a("effect_resource_unzip_success_rate", !z ? 1 : 0, b);
    }

    public static /* synthetic */ void a(IMonitorReport iMonitorReport, boolean z, EffectConfig effectConfig, String str, String str2, int i, Object obj) {
        IMonitorReport iMonitorReport2 = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        if ((i & 8) != 0) {
            str2 = "";
        }
        a(iMonitorReport2, z, effectConfig, str, str2);
    }

    public static final void a(IMonitorReport iMonitorReport, boolean z, EffectConfig config, String modelName, String str) {
        IMonitorReport mobModelFind = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        l.d(mobModelFind, "$this$mobModelFind");
        l.d(config, "config");
        l.d(modelName, "modelName");
        Pair[] pairArr = new Pair[4];
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[0] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[1] = t.a("access_key", c);
        pairArr[2] = t.a("effect_platform_type", 1);
        pairArr[3] = t.a("model_name", modelName);
        Map<String, ? extends Object> b = ak.b(pairArr);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobModelFind.a("find_resource_uri_success_rate", !z ? 1 : 0, b);
    }

    public static /* synthetic */ void a(IMonitorReport iMonitorReport, boolean z, EffectConfig effectConfig, String str, Map map, String str2, int i, Object obj) {
        IMonitorReport iMonitorReport2 = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 16) != 0) {
            str2 = "";
        }
        a(iMonitorReport2, z, effectConfig, str, map2, str2);
    }

    public static final void a(IMonitorReport iMonitorReport, boolean z, EffectConfig config, String panel, Map<String, ? extends Object> map, String str) {
        IMonitorReport mobPanelInfo = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map<? extends String, ? extends Object> extraMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(mobPanelInfo, "$this$mobPanelInfo");
        l.d(config, "config");
        l.d(panel, "panel");
        l.d(extraMap, "extraMap");
        Pair[] pairArr = new Pair[4];
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[0] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[1] = t.a("access_key", c);
        pairArr[2] = t.a("effect_platform_type", 1);
        pairArr[3] = t.a("panel", panel);
        Map<String, ? extends Object> b = ak.b(pairArr);
        b.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobPanelInfo.a("panel_info_success_rate", !z ? 1 : 0, b);
    }

    public static /* synthetic */ void b(IMonitorReport iMonitorReport, boolean z, EffectConfig effectConfig, String str, Map map, String str2, int i, Object obj) {
        IMonitorReport iMonitorReport2 = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 16) != 0) {
            str2 = "";
        }
        b(iMonitorReport2, z, effectConfig, str, map2, str2);
    }

    public static final void b(IMonitorReport iMonitorReport, boolean z, EffectConfig config, String panel, Map<String, ? extends Object> map, String str) {
        IMonitorReport mobEffectList = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map<? extends String, ? extends Object> extraMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(mobEffectList, "$this$mobEffectList");
        l.d(config, "config");
        l.d(panel, "panel");
        l.d(extraMap, "extraMap");
        Pair[] pairArr = new Pair[4];
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[0] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[1] = t.a("access_key", c);
        pairArr[2] = t.a("effect_platform_type", 1);
        pairArr[3] = t.a("panel", panel);
        Map<String, ? extends Object> b = ak.b(pairArr);
        b.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobEffectList.a("effect_list_success_rate", !z ? 1 : 0, b);
    }

    public static final void a(IMonitorReport iMonitorReport, boolean z, EffectConfig config, String panel, String category, Map<String, ? extends Object> map, String str) {
        IMonitorReport mobCategoryEffectList = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map<? extends String, ? extends Object> extraMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(mobCategoryEffectList, "$this$mobCategoryEffectList");
        l.d(config, "config");
        l.d(panel, "panel");
        l.d(category, "category");
        l.d(extraMap, "extraMap");
        Pair[] pairArr = new Pair[5];
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[0] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[1] = t.a("access_key", c);
        pairArr[2] = t.a("effect_platform_type", 1);
        pairArr[3] = t.a("panel", panel);
        pairArr[4] = t.a("category", category);
        Map<String, ? extends Object> b = ak.b(pairArr);
        b.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobCategoryEffectList.a("category_list_success_rate", !z ? 1 : 0, b);
    }

    public static /* synthetic */ void c(IMonitorReport iMonitorReport, boolean z, EffectConfig effectConfig, String str, Map map, String str2, int i, Object obj) {
        IMonitorReport iMonitorReport2 = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 16) != 0) {
            str2 = "";
        }
        c(iMonitorReport2, z, effectConfig, str, map2, str2);
    }

    public static final void c(IMonitorReport iMonitorReport, boolean z, EffectConfig config, String effectId, Map<String, ? extends Object> map, String str) {
        IMonitorReport mobEffectDownload = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map<? extends String, ? extends Object> extraMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(mobEffectDownload, "$this$mobEffectDownload");
        l.d(config, "config");
        l.d(effectId, "effectId");
        l.d(extraMap, "extraMap");
        Pair[] pairArr = new Pair[5];
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[0] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[1] = t.a("access_key", c);
        pairArr[2] = t.a("effect_platform_type", 1);
        pairArr[3] = t.a("effect_id", effectId);
        pairArr[4] = t.a("lru_max_size", String.valueOf(config.getJ()));
        Map<String, ? extends Object> b = ak.b(pairArr);
        b.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobEffectDownload.a("effect_download_success_rate", !z ? 1 : 0, b);
    }

    public static final void b(IMonitorReport iMonitorReport, boolean z, EffectConfig config, String modelName, String modelType, Map<String, ? extends Object> map, String str) {
        IMonitorReport mobModelDownload = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        Map<? extends String, ? extends Object> extraMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(mobModelDownload, "$this$mobModelDownload");
        l.d(config, "config");
        l.d(modelName, "modelName");
        l.d(modelType, "modelType");
        l.d(extraMap, "extraMap");
        Pair[] pairArr = new Pair[5];
        String l = config.getL();
        if (l == null) {
            l = "";
        }
        pairArr[0] = t.a(MonitorConstants.EXTRA_APP_ID, l);
        String c = config.getC();
        if (c == null) {
            c = "";
        }
        pairArr[1] = t.a("access_key", c);
        pairArr[2] = t.a("effect_platform_type", 1);
        pairArr[3] = t.a("resource_name", modelName);
        pairArr[4] = t.a("resource_type", modelType);
        Map<String, ? extends Object> b = ak.b(pairArr);
        b.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            b.put("error_msg", str);
        }
        mobModelDownload.a("resource_download_success_rate", !z ? 1 : 0, b);
    }

    public static final void a(IMonitorReport iMonitorReport, String str, String str2, String stackTrackString, int i, String str3, int i2) {
        IMonitorReport mobDecryptError = (IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite");
        l.d(mobDecryptError, "$this$mobDecryptError");
        l.d(stackTrackString, "stackTrackString");
        Pair[] pairArr = new Pair[6];
        if (str == null) {
            str = "";
        }
        pairArr[0] = t.a("content", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = t.a("error_msg", str2);
        pairArr[2] = t.a("stack_trace", stackTrackString);
        pairArr[3] = t.a("effect_platform_type", Integer.valueOf(i));
        if (str3 == null) {
            str3 = "";
        }
        pairArr[4] = t.a("platform_sdk_version", str3);
        pairArr[5] = t.a("is_third_party_business", Integer.valueOf(i2));
        mobDecryptError.a("effectplatform_decrypt_fail", 1, ak.b(pairArr));
    }
}
