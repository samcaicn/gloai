package com.bytedance.android.annie.scheme.helper;

import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveSchemaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/scheme/helper/LiveSchemaUtil;", "", "()V", "enableSchemaOptimizePerformance", "", "enableSchemaStockManagement", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSchemaUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveSchemaUtil f1552a = new LiveSchemaUtil();

    private LiveSchemaUtil() {
    }

    @JvmStatic
    public static final boolean a() {
        d<Boolean> dVar = a.z;
        l.b(dVar, "AnnieConfigSettingKeys.E…TIMIZE_SCHEMA_PERFORMANCE");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.E…_SCHEMA_PERFORMANCE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
