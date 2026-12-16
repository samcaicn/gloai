package com.bytedance.android.livesdk.ah;

import android.content.Context;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostHSFunc;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: PromotionAdLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(Context context, Room room, c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || room == null || cVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("gift_value", cVar.e());
            jSONObject.put("ad_extra_data", jSONObject2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(context2, "live_ad", room.getId(), "live_gift", jSONObject, true);
    }

    public static void a(Context context, String str, long j, String str2, JSONObject jSONObject, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        ((IHostHSFunc) ZeusTransformUtils.preCheckCast(e.a(IHostHSFunc.class), IHostHSFunc.class, "com.byted.broadcast.lite")).adLog(context2, str, j, str2, jSONObject, z);
    }
}
