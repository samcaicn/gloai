package com.bytedance.android.live.recharge.jsbridge;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import org.json.JSONObject;

/* compiled from: OpenLiveRechargeMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends e<JSONObject, JSONObject> {
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, final g gVar) throws Exception {
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        int i;
        int i2;
        long j2;
        long j3;
        long j4;
        String str5 = "";
        if (jSONObject != null) {
            int i3 = TextUtils.equals("new_page", jSONObject.optString("type", "")) ? 2 : 1;
            String optString = jSONObject.optString("enter_from", "H5");
            String optString2 = jSONObject.optString("click_type", "H5");
            JSONObject optJSONObject = jSONObject.optJSONObject("args");
            if (optJSONObject != null) {
                String optString3 = optJSONObject.optString("charge_reason", "H5");
                int optInt = optJSONObject.optInt("charge_type");
                j2 = optJSONObject.optLong("previous_gift_id", 0L);
                j3 = optJSONObject.optLong("previous_gift_money", 0L);
                j4 = optJSONObject.optLong("previous_pay_money", 0L);
                long optLong = optJSONObject.optLong("money_diff", 0L);
                String optString4 = optJSONObject.optString("previous_gift_type", "");
                str = optJSONObject.optString("request_page", "");
                i = i3;
                str2 = optString;
                str5 = optString4;
                str4 = optString3;
                i2 = optInt;
                str3 = optString2;
                j = optLong;
            } else {
                str = "";
                i = i3;
                str2 = optString;
                str3 = optString2;
                j = 0;
                i2 = 0;
                j2 = 0;
                j3 = 0;
                j4 = 0;
                str4 = "H5";
            }
        } else {
            str = "";
            str2 = "H5";
            str3 = str2;
            str4 = str3;
            j = 0;
            i = 1;
            i2 = 0;
            j2 = 0;
            j3 = 0;
            j4 = 0;
        }
        String str6 = str5;
        long j5 = j4;
        ((y) ZeusTransformUtils.preCheckCast(((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().observeWallet().compose(j.a()).as(d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))), y.class, "com.byted.broadcast.lite")).a(new Consumer<Long>() { // from class: com.bytedance.android.live.recharge.b.b.1
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void a(Long l) throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("current_diamond", ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().getAvailableDiamonds());
                gVar.a("h5_diamond_change", jSONObject2);
            }
        }, j.b());
        av avVar = new av(i, str2, str3, str4, i2);
        if (j > 0) {
            avVar.a(j);
            avVar.a(1);
        }
        if (j2 > 0) {
            avVar.b(j2);
        }
        if (j3 > 0) {
            avVar.c(j3);
        }
        if (j5 > 0) {
            avVar.d(j5);
        }
        if (!TextUtils.isEmpty(str6)) {
            avVar.a(str6);
        }
        if (!TextUtils.isEmpty(str)) {
            avVar.b(str);
        }
        a.a().a(avVar);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        finishWithResult(jSONObject2);
    }
}
