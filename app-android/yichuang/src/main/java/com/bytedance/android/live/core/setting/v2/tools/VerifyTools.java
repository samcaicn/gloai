package com.bytedance.android.live.core.setting.v2.tools;

import com.bytedance.android.live.core.setting.LiveSettingOldContext;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.live.core.setting.v2.helper.SettingGsonHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VerifyTools.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J;\u0010\u0005\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u0002H\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/tools/VerifyTools;", "", "()V", "isVerifyModel", "", "verifyValue", "", "T", "v1Value", "key", "", "defaultValue", "type", "Ljava/lang/reflect/Type;", "isSticky", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Z)V", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.e.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class VerifyTools {

    /* renamed from: a, reason: collision with root package name */
    public static final VerifyTools f3546a = new VerifyTools();

    public final boolean a() {
        return false;
    }

    private VerifyTools() {
    }

    public final <T> void a(T t, String str, T t2, Type type, boolean z) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        if (a()) {
            try {
                Object a2 = SettingCacheV2.f3515a.a(str, t2, type2, z, LiveSettingOldContext.b());
                if (l.a(t, a2)) {
                    return;
                }
                String json = SettingGsonHelper.f3529a.a().toJson(t, type2);
                String json2 = SettingGsonHelper.f3529a.a().toJson(a2, type2);
                if (l.a(t, a2) || (!l.a(json, json2))) {
                    SettingReportMonitor.f3543a.a("_VERIFY", "key: " + str + ", v1: value=" + json + ", v2: value = " + json2 + ", type = " + type2);
                }
            } catch (Exception e) {
                SettingReportMonitor.f3543a.e("key " + str + ", e = " + e + ".localizedMessage");
            }
        }
    }
}
