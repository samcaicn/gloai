package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeAiHistoryViewModel$getAiReminder$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel a;

    HomeAiHistoryViewModel$getAiReminder$2(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        androidx.lifecycle.MutableLiveData v3_4;
        super.onError(p3);
        if (p3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = p3.getMessage();
        }
        Double v0_4 = new StringBuilder();
        v0_4.append("getAiReminder点数获取失败");
        v0_4.append(v3_4);
        com.yunke.util.j.c("getAiReminder", v0_4.toString());
        this.a.f().setValue(Double.valueOf(0));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        com.yunke.util.j.c("getAiReminder", "getAiRemind网络异常");
        this.a.f().setValue(Double.valueOf(0));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if (p4 != null) {
            Double v4_3 = ((com.yunke.common.net.entity.AiReminderEntity) p4.getData());
            if (v4_3 != null) {
                this.a.f().setValue(Double.valueOf(v4_3.getRemainingTimes()));
                return;
            }
        }
        this.a.f().setValue(Double.valueOf(0));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
