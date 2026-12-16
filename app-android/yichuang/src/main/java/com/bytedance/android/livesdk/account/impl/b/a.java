package com.bytedance.android.livesdk.account.impl.b;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LoginParamsExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"toAuthExtra", "", "", "Lcom/bytedance/android/livesdk/user/LoginParams;", "account-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoginParamsExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"broadcastExtras", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.account.impl.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0035a extends m implements Function0<String> {
        public static final C0035a a = new C0035a();

        C0035a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("content", "已阅读并同意用户授权协议以及抖音主播入驻协议");
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("parts", jSONArray);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("start", 6);
                jSONObject2.put("end", 12);
                jSONObject2.put(IHostAction.BUNDLE_URL, "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ies-fe-bee/bee_prod/biz_167/bee_prod_167_bee_publish_915.html");
                jSONArray.put(jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("start", 14);
                jSONObject3.put("end", 22);
                jSONObject3.put(IHostAction.BUNDLE_URL, "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_agreement/index.html?type=fullscreen&title=&hide_more=0&hide_status_bar=0&status_bar_color=white&status_bar_bg_color=%2300000000&__live_platform__=webcast");
                jSONArray.put(jSONObject3);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            String jSONObject4 = jSONObject.toString();
            l.b(jSONObject4, "jsonObject.toString()");
            return jSONObject4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> a(com.bytedance.android.livesdk.user.LoginParams r9) {
        /*
            java.lang.String r0 = "$this$toAuthExtra"
            kotlin.jvm.internal.l.d(r9, r0)
            com.bytedance.android.livesdk.account.impl.b.a$a r0 = com.bytedance.android.livesdk.account.impl.b.a.C0035a.a
            java.lang.String r1 = r9.b()
            java.lang.String r2 = "com.byted.broadcast.lite"
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L26
            java.lang.Class<java.lang.CharSequence> r5 = java.lang.CharSequence.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L21
            r1 = 1
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 != r4) goto L26
            r1 = 1
            goto L27
        L26:
            r1 = 0
        L27:
            kotlin.n[] r5 = new kotlin.n[r4]
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r6 = "KEY_IS_INTERACTION"
            kotlin.n r1 = kotlin.t.a(r6, r1)
            r5[r3] = r1
            java.util.Map r1 = kotlin.collections.ak.b(r5)
            java.lang.String r5 = r9.b()
            java.lang.String r6 = "source"
            kotlin.jvm.internal.l.b(r5, r6)
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.String r8 = "broadcast_force_login"
            r7[r3] = r8
            java.lang.String r3 = "broadcast"
            r7[r4] = r3
            boolean r3 = com.bytedance.android.live.core.utils.ay.a(r5, r7)
            if (r3 == 0) goto L5c
            java.lang.String r0 = r0.invoke()
            java.lang.String r3 = "privacy_agreements"
            r1.put(r3, r0)
        L5c:
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_SAAS_BROADCAST_FUSION_ENABLE
            java.lang.String r3 = "LiveConfigSettingKeys.LI…S_BROADCAST_FUSION_ENABLE"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r3 = "LiveConfigSettingKeys.LI…DCAST_FUSION_ENABLE.value"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L81
            java.lang.String r0 = "enable_fusion_auth"
            java.lang.String r3 = "true"
            r1.put(r0, r3)
        L81:
            java.lang.String r0 = r9.b()
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L9a
            java.lang.String r9 = r9.b()
            r1.put(r6, r9)
        L9a:
            java.util.Map r9 = kotlin.collections.ak.b(r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.account.impl.b.a.a(com.bytedance.android.livesdk.user.LoginParams):java.util.Map");
    }
}
