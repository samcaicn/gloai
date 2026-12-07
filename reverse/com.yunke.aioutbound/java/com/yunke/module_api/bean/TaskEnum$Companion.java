package com.yunke.module_api.bean;
public final class TaskEnum$Companion {

    private TaskEnum$Companion()
    {
        return;
    }

    public synthetic TaskEnum$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.module_api.bean.TaskEnum fromKey(int p3)
    {
        com.yunke.module_api.bean.TaskEnum v2_2 = com.yunke.module_api.bean.TaskEnum.getEntries().iterator();
        while (v2_2.hasNext()) {
            com.yunke.module_api.bean.TaskEnum v0_2 = v2_2.next();
            if (((com.yunke.module_api.bean.TaskEnum) v0_2).getKey() == p3) {
            }
            com.yunke.module_api.bean.TaskEnum v0_0 = ((com.yunke.module_api.bean.TaskEnum) v0_2);
            if (v0_0 != null) {
                return v0_0;
            } else {
                return com.yunke.module_api.bean.TaskEnum.IN_PROGRESS;
            }
        }
        v0_2 = 0;
    }
}
