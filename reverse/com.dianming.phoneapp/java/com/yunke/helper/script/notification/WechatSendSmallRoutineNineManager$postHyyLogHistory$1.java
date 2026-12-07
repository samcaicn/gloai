package com.yunke.helper.script.notification;
public final class WechatSendSmallRoutineNineManager$postHyyLogHistory$1 extends com.yunke.net.a {

    WechatSendSmallRoutineNineManager$postHyyLogHistory$1()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        String v3_2;
        super.onError(p3);
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getMessage();
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("postHyyLogHistory--发送记录失败: ");
        v0_1.append(v3_2);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_2 = p3.getMessage();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("postHyyLogHistory---发送记录失败--网络异常: ");
        v3_2.append(v2_2);
        com.yunke.util.j.d(v3_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        String v3_4;
        if (p3 == null) {
            v3_4 = 0;
        } else {
            String v3_3 = ((com.yunke.common.net.entity.GetBackId) p3.getData());
            if (v3_3 == null) {
            } else {
                v3_4 = v3_3.getId();
            }
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("postHyyLogHistory--发送记录成功---");
        v0_1.append(v3_4);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
