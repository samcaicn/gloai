package com.bytedance.android.live.core.utils;

import android.app.Activity;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: OrientationUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0003J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0010\u001a\u00020\bH\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/core/utils/OrientationUtils;", "", "()V", "SCREEN_NOT_SUPPORT_ROTATE", "", "SCREEN_ONLY_LANDSCAPE_ROTATE", "SCREEN_PORTRAIT_LANDSCAPE_ROTATE", "isInteractionFragmentLandOrientation", "", "orientation", "isLandOrientationNoPad", "isLandscape", "activity", "Landroid/app/Activity;", "isUIPhysicalLandscapeForActivityInfoFlag", "orientationInActivityInfo", "isUIPhysicalLandscapeInResConfiguration", "isUIPhysicalLandscapeOnConfigurationChanged", "neworientation", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.utils.al, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OrientationUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final OrientationUtils f3606a = new OrientationUtils();

    @JvmStatic
    public static final boolean c(int i) {
        return i == 2;
    }

    @JvmStatic
    private static final boolean d(int i) {
        return i == 0 || i == 8 || i == 6;
    }

    private OrientationUtils() {
    }

    @JvmStatic
    public static final boolean a(int i) {
        return d(i);
    }

    @Deprecated(message = "pad 兼容好像有问题")
    @JvmStatic
    public static final boolean a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 != null && activity2.getRequestedOrientation() == 0) {
            return true;
        }
        if (activity2 != null && activity2.getRequestedOrientation() == 8) {
            return true;
        }
        SettingKey settingKey = LiveSettingKeys.LIVE_LANDSCAPE_SENSOR_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_LANDSCAPE_SENSOR_ENABLE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_LANDSCAPE_SENSOR_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && activity2 != null && activity2.getRequestedOrientation() == 6;
    }

    @JvmStatic
    public static final boolean b(int i) {
        return d(i);
    }
}
