package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiTaskQueueListActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef a;
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity b;

    AiTaskQueueListActivity$initLiveData$1(kotlin.jvm.internal.Ref$ObjectRef p1, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p4)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiTaskQueueAdapter v1 = 0;
        if ((((java.util.Collection) this.a.element).isEmpty()) || ((p4 == null) || (p4.isEmpty()))) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity v0_4 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity.L(this.b);
            if (v0_4 != null) {
                v1 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p4));
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity v0_7 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity.L(this.b);
            if (v0_7 != null) {
                v1 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v1.setNewInstance(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity.M(this.b, ((java.util.ArrayList) this.a.element), p4));
            return;
        }
    }
}
