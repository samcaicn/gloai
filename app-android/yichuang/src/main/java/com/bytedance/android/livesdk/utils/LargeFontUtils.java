package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LargeFontUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/utils/LargeFontUtils;", "", "()V", "fitBigFont", "", "spOrDpValue", "getBigFontScale", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.LargeFontUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LargeFontUtils {
    public static final LargeFontUtils a = new LargeFontUtils();

    private LargeFontUtils() {
    }

    @JvmStatic
    public static final float a() {
        SettingKey settingKey = LiveSettingKeys.LIVE_FIT_BIG_FONT_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FIT_BIG_FONT_ENABLE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_FIT_BIG_FONT_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            return com.bytedance.android.live.core.utils.an.d();
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(context, "ResUtil.getContext()");
        Resources resources = ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(resources, "ResUtil.getContext().resources");
        return resources.getDisplayMetrics().density;
    }
}
