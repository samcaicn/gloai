package com.bytedance.android.livesdk.action.instance;

import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdkapi.eventbus.DoFollowEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

@ActionMethod("webcast_inroom_followanchor")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FollowAnchorAction extends BaseActionMethod {
    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map map) throws Exception {
        a.a().a(new DoFollowEvent(String.valueOf(((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).get("user_id"))));
    }
}
