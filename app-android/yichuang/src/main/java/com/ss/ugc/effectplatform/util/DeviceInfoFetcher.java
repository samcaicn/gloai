package com.ss.ugc.effectplatform.util;

import android.content.Context;
import android.os.Build;
import com.ss.ugc.effectplatform.util.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.json.JSONObject;

/* compiled from: DeviceInfoFetcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¨\u0006\u0006"}, d2 = {"Lcom/ss/ugc/effectplatform/util/DeviceInfoFetcher;", "", "()V", "fetch", "", "context", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DeviceInfoFetcher {
    public final String a(Object obj) {
        Object f2;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("platform", 1);
        try {
            Result.a aVar = Result.a;
            f2 = Result.f(Float.valueOf(Float.parseFloat(GPUUtils.a.b())));
        } catch (Throwable th) {
            Result.a aVar2 = Result.a;
            f2 = Result.f(kotlin.p.a(th));
        }
        if (Result.b(f2)) {
            f2 = null;
        }
        Float f3 = (Float) ZeusTransformUtils.preCheckCast(f2, Float.class, "com.byted.broadcast.lite");
        if (f3 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gl_version", Float.valueOf(((Number) ZeusTransformUtils.preCheckCast(f3, Number.class, "com.byted.broadcast.lite")).floatValue()));
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gl_vendor", GPUUtils.a.c());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gl_renderer", GPUUtils.a.a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gl_extension", GPUUtils.a.d());
        if (obj != null && ZeusTransformUtils.instanceOf(obj, Context.class)) {
            e.a c = e.c((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(c, "DeviceUtil.getMemoryInfo(context)");
            long a = c.a();
            if (a > 0) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("memory_total_size", Long.valueOf(a));
            }
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String a2 = e.a();
        kotlin.jvm.internal.l.b(a2, "DeviceUtil.getCpuModel()");
        map.put("cpu_vendor", a2);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str = Build.VERSION.RELEASE;
        kotlin.jvm.internal.l.b(str, "Build.VERSION.RELEASE");
        map2.put("os_version", str);
        return new JSONObject((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).toString();
    }
}
