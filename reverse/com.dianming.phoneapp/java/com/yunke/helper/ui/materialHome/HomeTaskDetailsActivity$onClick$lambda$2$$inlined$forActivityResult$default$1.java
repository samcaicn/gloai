package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity$onClick$lambda$2$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    public HomeTaskDetailsActivity$onClick$lambda$2$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p8)
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v8_5;
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v8_1 = p8.getData();
        if (v8_1 == null) {
            v8_5 = 0;
        } else {
            v8_5 = Integer.valueOf(v8_1.getIntExtra("resultCode", 0));
        }
        if ((v8_5 == null) || (v8_5.intValue() != -1)) {
            com.yunke.util.LogUtils.a.c("当前没有开启权限");
            return;
        } else {
            com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, this.a, this.b, 0, 4, 0);
            this.a.finish();
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
