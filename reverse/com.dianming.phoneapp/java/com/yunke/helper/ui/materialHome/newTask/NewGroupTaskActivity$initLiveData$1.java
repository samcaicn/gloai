package com.yunke.helper.ui.materialHome.newTask;
final class NewGroupTaskActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity a;

    NewGroupTaskActivity$initLiveData$1(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.VipInfoEntity p3)
    {
        com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity v0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        v0.putVipType(p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.VipInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
