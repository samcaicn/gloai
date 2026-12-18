package com.bytedance.android.livesdk.action.instance;

import android.content.Context;
import com.bytedance.android.live.c_.a;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.bg;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

@ActionMethod("webcast_inroom_showfansclub")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ShowFansGroupAction extends BaseActionMethod<Void> {
    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map<String, Object> map) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        long a = bg.a(String.valueOf(map2.get(DefaultLivePlayerActivity.ROOM_ID)));
        long a2 = bg.a(String.valueOf(map2.get("anchor_id")));
        ((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).showFansClubPage((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), String.valueOf(map2.get("schema_url")), a, a2, false, an.e(), "schema", "schema", "schema");
        finishWithResult(null);
    }
}
