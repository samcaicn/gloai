package com.yunke.helper.service;
public final class TaskManagerService$postHyyLogHistory$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.FriendVerificationTemplateModel a;

    TaskManagerService$postHyyLogHistory$1(com.yunke.common.net.entity.FriendVerificationTemplateModel p1)
    {
        this.a = p1;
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

    public void onSuccess(com.yunke.entity.DataEntity p7)
    {
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_7;
        if (p7 == null) {
            v7_7 = 0;
        } else {
            com.yunke.common.net.entity.FriendVerificationTemplateModel v7_6 = ((com.yunke.common.net.entity.GetBackId) p7.getData());
            if (v7_6 == null) {
            } else {
                v7_7 = v7_6.getId();
            }
        }
        String v2 = v7_7;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_1 = new StringBuilder();
        v7_1.append("postHyyLogHistory--发送记录成功---");
        v7_1.append(v2);
        com.yunke.util.j.d(v7_1.toString());
        if ((!android.text.TextUtils.isEmpty(v2)) && (v2 != null)) {
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.updateTaskNetworkId$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, this.a.getAppLocalityId(), v2, 0, 4, 0);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
