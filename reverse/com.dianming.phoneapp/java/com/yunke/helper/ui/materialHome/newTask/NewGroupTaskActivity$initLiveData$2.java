package com.yunke.helper.ui.materialHome.newTask;
final class NewGroupTaskActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity a;

    NewGroupTaskActivity$initLiveData$2(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p3)
    {
        kotlin.Pair[] v0_4 = com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.N(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        v0_4.t();
        if ((p3 == null) || (p3.intValue() != 1)) {
            if ((p3 == null) || (p3.intValue() != 0)) {
                com.yunke.helper.util.f.a("创建失败!");
                return;
            } else {
                com.yunke.helper.util.f.a("网络异常!");
                return;
            }
        } else {
            com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("success", Boolean.TRUE)}));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
