package com.bytedance.android.livesdk.rank;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveRankAudienceRightsHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/rank/LiveRankAudienceRightsHelper;", "", "()V", "enableBottomGuide", "", "getAnchorBottomGuideText", "", "getAudienceBottomGuideText", "getGuideUrl", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRankAudienceRightsHelper {
    public static final LiveRankAudienceRightsHelper a = new LiveRankAudienceRightsHelper();

    private LiveRankAudienceRightsHelper() {
    }

    public final boolean a() {
        SettingKey settingKey = LiveSettingKeys.LIVE_AUDIENCE_LIST_NEW_RIGHTS_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUD…CE_LIST_NEW_RIGHTS_CONFIG");
        return ((com.bytedance.android.livesdk.model.d) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    public final String b() {
        SettingKey settingKey = LiveSettingKeys.LIVE_AUDIENCE_LIST_NEW_RIGHTS_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUD…CE_LIST_NEW_RIGHTS_CONFIG");
        return ((com.bytedance.android.livesdk.model.d) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    public final String c() {
        SettingKey settingKey = LiveSettingKeys.LIVE_AUDIENCE_LIST_NEW_RIGHTS_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUD…CE_LIST_NEW_RIGHTS_CONFIG");
        return ((com.bytedance.android.livesdk.model.d) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
    }

    public final String d() {
        SettingKey settingKey = LiveSettingKeys.LIVE_AUDIENCE_LIST_NEW_RIGHTS_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_AUD…CE_LIST_NEW_RIGHTS_CONFIG");
        return ((com.bytedance.android.livesdk.model.d) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
    }
}
