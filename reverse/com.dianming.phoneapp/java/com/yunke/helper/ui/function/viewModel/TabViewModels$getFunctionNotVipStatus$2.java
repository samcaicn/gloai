package com.yunke.helper.ui.function.viewModel;
public final class TabViewModels$getFunctionNotVipStatus$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels a;

    TabViewModels$getFunctionNotVipStatus$2(com.yunke.helper.ui.function.viewModel.TabViewModels p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataMapEntity p5)
    {
        StringBuilder v2_0;
        if (p5 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p5.getData();
        }
        String v1_2 = com.yunke.util.GsonUtils.a.d(v2_0);
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("---sss---");
        v2_2.append(v1_2);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if ((p5 != null) && (p5.getData() != null)) {
            this.a.f().setValue(p5.getData());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataMapEntity) p1));
        return;
    }
}
