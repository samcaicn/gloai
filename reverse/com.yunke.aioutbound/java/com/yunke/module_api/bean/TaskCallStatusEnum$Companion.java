package com.yunke.module_api.bean;
public final class TaskCallStatusEnum$Companion {

    private TaskCallStatusEnum$Companion()
    {
        return;
    }

    public synthetic TaskCallStatusEnum$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.module_api.bean.TaskCallStatusEnum fromMsg(android.content.Context p4, String p5)
    {
        p4.getClass();
        this = 0;
        if ((p5 != null) && (p5.length() != 0)) {
            java.util.Iterator v0_2 = com.yunke.module_api.bean.TaskCallStatusEnum.getEntries().iterator();
            while (v0_2.hasNext()) {
                Object v1_1 = v0_2.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.TaskCallStatusEnum) v1_1).getMsg(p4), p5)) {
                    this = v1_1;
                    break;
                }
            }
            this = ((com.yunke.module_api.bean.TaskCallStatusEnum) this);
        }
        return this;
    }
}
