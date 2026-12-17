package com.bytedance.android.livesdk.action.instance;

import android.app.Application;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.b;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.model.g;
import com.bytedance.android.livesdk.log.model.a;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.model.y;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@ActionMethod("webcast_inroom_sendgift")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class SendGiftAction extends BaseActionMethod<JSONObject> {
    private String giftType;

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map<String, Object> map) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        long a = bg.a(String.valueOf(map2.get("gift_id")));
        int c = bg.c(String.valueOf(map2.get("count")));
        int c2 = bg.c(String.valueOf(map2.get("allow_charge")));
        this.giftType = String.valueOf(map2.get("gift_type"));
        if (a <= 0 || c <= 0 || e.a(IGiftService.class) == null) {
            return;
        }
        ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).sendGiftInternal(a, c, c2).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.action.instance.-$$Lambda$SendGiftAction$4BGfB6D4RTZ__wNIyFQJeI9zHTc
            public final void accept(Object obj) {
                SendGiftAction.this.lambda$invoke$0$SendGiftAction((com.bytedance.android.livesdk.gift.model.j) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.action.instance.-$$Lambda$SendGiftAction$Q7hNxnB6nIKwicQFTf3bV5BGL-I
            public final void accept(Object obj) {
                SendGiftAction.this.lambda$invoke$1$SendGiftAction((Throwable) obj);
            }
        });
    }

    public /* synthetic */ void lambda$invoke$0$SendGiftAction(com.bytedance.android.livesdk.gift.model.j jVar) throws Exception {
        if (jVar != null) {
            onSuccess(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onError, reason: merged with bridge method [inline-methods] */
    public void lambda$invoke$1$SendGiftAction(Throwable th) {
        finishWithError(th);
    }

    private void onSuccess(com.bytedance.android.livesdk.gift.model.j jVar) {
        List<g> o = jVar.o();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 1);
            JSONArray jSONArray = new JSONArray();
            Iterator<g> it = o.iterator();
            while (it.hasNext()) {
                g gVar = (g) ZeusTransformUtils.preCheckCast(it.next(), g.class, "com.byted.broadcast.lite");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("gift_id", gVar.c);
                jSONObject2.put("group_count", gVar.d);
                c findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(gVar.c);
                jSONObject2.put("gift_type", findGiftById != null ? findGiftById.getType() : 1);
                jSONObject2.put("combo_count", gVar.f);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("result_list", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        HashMap hashMap = new HashMap();
        if ("lottery".equals(this.giftType)) {
            hashMap.put("request_page", "lottery");
        }
        hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        y sendGiftResultLog = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getSendGiftResultLog(jVar);
        LiveAccessibilityHelper.a(hashMap, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_send_gift", hashMap, new Object[]{p.class, Room.class, s.class, a.class, sendGiftResultLog, u.class, com.bytedance.android.livesdk.log.model.j.a()});
        finishWithResult(jSONObject);
    }
}
