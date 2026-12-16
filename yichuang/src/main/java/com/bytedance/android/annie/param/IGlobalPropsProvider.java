package com.bytedance.android.annie.param;

import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: GlobalPropsCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\"\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/param/IGlobalPropsProvider;", "", "clear", "", "get", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "hasCache", "", "report", "duration", "", "url", "", "useCache", "tryPrepareCacheOnBackground", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IGlobalPropsProvider {
    GlobalPropsParams a();

    void a(long j, String str, boolean z);

    /* compiled from: GlobalPropsCache.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.g.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static void a(IGlobalPropsProvider iGlobalPropsProvider, long j, String str, boolean z) {
            ICustomMonitor c2 = ((IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite")).c();
            d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.P;
            l.b(dVar, "AnnieConfigSettingKeys.GLOBAL_PROPS_PARAM_OPT");
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
            JSONObject jSONObject = new JSONObject();
            l.b(bool, "enable");
            jSONObject.put("hit_opt", bool.booleanValue());
            jSONObject.put("use_cache", z);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(bool.booleanValue() ? "duration_after" : "duration_before", j);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("virtual_aid", AnnieEnv.f1249c.f().getF985a());
            c2.a(null, "create_global_props_duration", str, jSONObject, jSONObject2, null, jSONObject3, 0);
        }
    }
}
