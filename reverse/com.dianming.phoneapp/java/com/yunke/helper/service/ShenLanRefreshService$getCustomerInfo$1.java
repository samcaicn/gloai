package com.yunke.helper.service;
public final class ShenLanRefreshService$getCustomerInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.ShenLanRefreshService a;
    final synthetic String b;
    final synthetic String c;
    final synthetic com.yunke.common.net.entity.ShenLanWechatInfo d;

    ShenLanRefreshService$getCustomerInfo$1(com.yunke.helper.service.ShenLanRefreshService p1, String p2, String p3, com.yunke.common.net.entity.ShenLanWechatInfo p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.a, "获取异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.common.util.a.b(this.a, "网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        com.yunke.helper.ui.task.TaskDataUtils v0_1;
        com.yunke.helper.ui.task.TaskDataUtils v0_4 = com.yunke.util.GsonUtils.a.d(p6);
        com.yunke.helper.service.ShenLanRefreshService v1_3 = new StringBuilder();
        v1_3.append("entity:  ");
        v1_3.append(v0_4);
        com.yunke.util.j.c("getWxInfoByNickName", v1_3.toString());
        if (p6 == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.common.net.entity.ShenLanWxInfoEntity) p6.getData());
        }
        if (v0_1 != null) {
            com.yunke.helper.ui.task.TaskDataUtils v0_6 = ((com.yunke.common.net.entity.ShenLanWxInfoEntity) p6.getData()).getWechat();
            if ((v0_6 == null) || (android.text.TextUtils.isEmpty(v0_6.getCustomerWechatId()))) {
                com.yunke.util.j.c(com.yunke.helper.service.ShenLanRefreshService.a(this.a), "数据不完整，使用微信号打开");
                com.yunke.helper.ui.task.TaskDataUtils v0_10 = this.a;
                com.yunke.helper.service.ShenLanRefreshService v1_2 = this.b;
                String v2_1 = new com.yunke.common.net.entity.ShenLanWxInfoEntity();
                com.yunke.common.net.entity.ShenLanWxInfoEntity v4_0 = this.d;
                v2_1.setCode(this.c);
                v2_1.setWechat(v4_0);
                com.yunke.helper.ui.task.TaskDataUtils.a.Q(v0_10, v1_2, v2_1);
            } else {
                com.yunke.util.j.c(com.yunke.helper.service.ShenLanRefreshService.a(this.a), "当前数据完整，可以使用微信号打开");
                com.yunke.helper.service.ShenLanRefreshService v1_5 = this.a;
                String v2_3 = this.b;
                x2.b v6_4 = p6.getData();
                com.yunke.common.net.entity.ShenLanWxInfoEntity v4_2 = ((com.yunke.common.net.entity.ShenLanWxInfoEntity) v6_4);
                v4_2.setCode(this.c);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "body.data.apply {\n      …                        }");
                com.yunke.helper.ui.task.TaskDataUtils.a.Q(v1_5, v2_3, v4_2);
                return;
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
