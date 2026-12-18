package com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.b;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.model.y;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SendGiftMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends e<a, JSONObject> {
    private Disposable a;
    private String b;

    public /* synthetic */ void invoke(Object obj, g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(final a aVar, g gVar) {
        long j = aVar.a;
        int i = aVar.b;
        int i2 = aVar.d;
        this.b = aVar.c;
        if (j <= 0 || i <= 0 || com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            a(new IllegalArgumentException("Invalid gift_id or gift_count"));
        } else {
            this.a = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).sendGiftInternal(j, i, i2).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.b.a.-$$Lambda$c$GNFv_DYQIGSgYwwavkLHNMw4_BE
                public final void accept(Object obj) {
                    c.this.b(aVar, (j) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.b.a.-$$Lambda$c$T0GeUdPTMIFV2fdIAeXSLL-qeUc
                public final void accept(Object obj) {
                    c.this.a((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(a aVar, j jVar) {
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", 0);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.android.livesdk.gift.model.g> it = jVar.o().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.android.livesdk.gift.model.g gVar = (com.bytedance.android.livesdk.gift.model.g) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.model.g.class, "com.byted.broadcast.lite");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("gift_id", gVar.c);
                jSONObject2.put("group_count", gVar.d);
                com.bytedance.android.livesdk.gift.model.c findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(gVar.c);
                jSONObject2.put("gift_type", findGiftById != null ? findGiftById.getType() : 1);
                jSONObject2.put("combo_count", gVar.f);
                if (gVar.i != null) {
                    jSONObject2.put("box_count", gVar.i.h);
                    jSONObject2.put("box_id", gVar.i.g);
                }
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("result_list", jSONArray);
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(this.b)) {
                hashMap.put("request_page", this.b);
            }
            hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            y sendGiftResultLog = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getSendGiftResultLog(jVar);
            LiveAccessibilityHelper.a(hashMap, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
            h.a().a("livesdk_send_gift", hashMap, new Object[]{p.class, Room.class, s.class, com.bytedance.android.livesdk.log.model.a.class, sendGiftResultLog, u.class, com.bytedance.android.livesdk.log.model.j.a()});
            finishWithResult(jSONObject);
        } catch (JSONException e) {
            a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class)) {
                jSONObject.put("error_code", ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b());
                if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                    jSONObject.put("error_msg", ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
                }
                finishWithResult(jSONObject);
                return;
            }
            finishWithFailure(th);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendGiftMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("gift_id")
        long a;

        @SerializedName("gift_count")
        int b;

        @SerializedName("gift_type")
        String c;

        @SerializedName("allow_charge")
        int d;

        a() {
        }
    }
}
