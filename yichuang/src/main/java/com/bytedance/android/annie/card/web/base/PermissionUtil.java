package com.bytedance.android.annie.card.web.base;

import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PermissionUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/card/web/base/PermissionUtil;", "", "()V", "disableCheckContainerPermission", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PermissionUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final PermissionUtil f1373a = new PermissionUtil();

    private PermissionUtil() {
    }

    public final boolean a() {
        if (AnnieEnv.f1249c.j() && AnnieEnv.f1249c.a().getF977b()) {
            d<Boolean> dVar = a.m;
            l.b(dVar, "AnnieConfigSettingKeys.JSB_ENABLE_PERMISSION_CHECK");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
