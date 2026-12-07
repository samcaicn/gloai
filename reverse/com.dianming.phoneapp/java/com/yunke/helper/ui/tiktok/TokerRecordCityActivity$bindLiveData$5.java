package com.yunke.helper.ui.tiktok;
final class TokerRecordCityActivity$bindLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.TokerRecordCityActivity a;

    TokerRecordCityActivity$bindLiveData$5(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskIdModel p5)
    {
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity.N(this.a).setId(p5.getExecuteId());
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity.N(this.a).setTodayFollowMax((p5.getMaxNum() - p5.getTodayNum()));
        String v1_2 = p5.getMaxNum();
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity v5_1 = p5.getTodayNum();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("--viewModel===");
        v2_2.append(v1_2);
        v2_2.append("---");
        v2_2.append(v5_1);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if (com.yunke.helper.ui.tiktok.TokerRecordCityActivity.N(this.a).getTodayFollowMax() > 0) {
            if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
                com.yunke.helper.ui.tiktok.TokerRecordCityActivity.R(this.a);
                return;
            } else {
                com.yunke.helper.utils.AiDialogUtil.a.a(this.a, "未安装抖音");
                return;
            }
        } else {
            com.yunke.helper.utils.AiDialogUtil.a.a(this.a, "今日关注已达上限");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskIdModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
