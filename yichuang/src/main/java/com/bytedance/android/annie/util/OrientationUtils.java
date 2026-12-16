package com.bytedance.android.annie.util;

import android.app.Activity;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: OrientationUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/util/OrientationUtils;", "", "()V", "isLandOrientationNoPad", "", "orientation", "", "isLandOrientationNoPad$annie_release", "isLandscape", "activity", "Landroid/app/Activity;", "isUIPhysicalLandscapeForActivityInfoFlag", "orientationInActivityInfo", "isUIPhysicalLandscapeInResConfiguration", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OrientationUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final OrientationUtils f1588a = new OrientationUtils();

    private OrientationUtils() {
    }

    @JvmStatic
    public static final boolean a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 != null && activity2.getRequestedOrientation() == 0) {
            return true;
        }
        if (activity2 == null || activity2.getRequestedOrientation() != 8) {
            return activity2 != null && activity2.getRequestedOrientation() == 6;
        }
        return true;
    }

    @JvmStatic
    public static final boolean a(int i) {
        if (i == 0 || i == 8) {
            return true;
        }
        d<Boolean> dVar = a.e;
        l.b(dVar, "AnnieConfigSettingKeys.L…E_LANDSCAPE_SENSOR_ENABLE");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.L…SCAPE_SENSOR_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && i == 6;
    }

    public final boolean b(int i) {
        if (AnnieEnv.f1249c.e().getF980b()) {
            return ZeusTransformUtils.getResources(ResUtil.f1589a, "com.byted.broadcast.lite").getConfiguration().orientation == 2;
        }
        return a(i);
    }

    public final boolean a() {
        return ZeusTransformUtils.getResources(ResUtil.f1589a, "com.byted.broadcast.lite").getConfiguration().orientation == 2;
    }
}
