package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: UserFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ad extends a<User> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (User) ZeusTransformUtils.preCheckCast(obj, User.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, User user) {
        super.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map<String, String>) user);
        if (user == null) {
        }
    }
}
