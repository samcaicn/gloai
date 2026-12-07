package com.yunke.helper.service;
public final class ShenLanRefreshService extends android.app.IntentService {
    public static final int b;
    private final String a;

    static ShenLanRefreshService()
    {
        return;
    }

    public ShenLanRefreshService()
    {
        super(com.yunke.helper.service.ShenLanRefreshService.getName());
        super.a = "ShenLanRefreshService";
        return;
    }

    public static final synthetic String a(com.yunke.helper.service.ShenLanRefreshService p0)
    {
        return p0.a;
    }

    public final void b(String p4, String p5, com.yunke.common.net.entity.ShenLanWechatInfo p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "entity");
        com.yunke.common.net.d.with().g1(new com.yunke.common.net.request.ContactInfoBody().setCustomerWechatNickName(p6.getCustomerWechatNickName()).customerWechat(p6.getCustomerWechat()).isDuo(0)).enqueue(new com.yunke.helper.service.ShenLanRefreshService$getCustomerInfo$1(this, p4, p5, p6));
        return;
    }

    protected void onHandleIntent(android.content.Intent p8)
    {
        if (p8 != null) {
            Class v3_0;
            String v0_1 = p8.getStringExtra("url");
            String v1_1 = p8.getStringExtra("code");
            String v8_6 = p8.getStringExtra("wxInfoEntity");
            com.yunke.util.GsonUtils v2_0 = "";
            if (v0_1 != null) {
                v3_0 = v0_1;
            } else {
                v3_0 = "";
            }
            String v4;
            if (v1_1 != null) {
                v4 = v1_1;
            } else {
                v4 = "";
            }
            if (v8_6 != null) {
                v2_0 = v8_6;
            }
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("--url:");
            v5_1.append(v3_0);
            v5_1.append("---code:");
            v5_1.append(v4);
            v5_1.append("---wechatId:");
            v5_1.append(v2_0);
            com.yunke.util.j.c("ShenLanRefreshService", v5_1.toString());
            if ((!android.text.TextUtils.isEmpty(v0_1)) && ((!android.text.TextUtils.isEmpty(v1_1)) && (!android.text.TextUtils.isEmpty(v8_6)))) {
                String v8_3;
                String v8_2 = ((com.yunke.common.net.entity.ShenLanWechatInfo) com.yunke.util.GsonUtils.a.a(v8_6, com.yunke.common.net.entity.ShenLanWechatInfo));
                if (v8_2 == null) {
                    v8_3 = 0;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                    this.b(v0_1, v1_1, v8_2);
                    v8_3 = kotlin.Unit.INSTANCE;
                }
                if (v8_3 == null) {
                    com.yunke.util.j.c(this.a, "数据对象异常--");
                    return;
                }
            } else {
                com.yunke.util.j.c(this.a, "数据异常--");
            }
        }
        return;
    }
}
