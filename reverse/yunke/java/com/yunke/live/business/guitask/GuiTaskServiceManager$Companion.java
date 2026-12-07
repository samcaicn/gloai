package com.yunke.live.business.guitask;
public final class GuiTaskServiceManager$Companion {

    private GuiTaskServiceManager$Companion()
    {
        return;
    }

    public synthetic GuiTaskServiceManager$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.live.business.guitask.GuiTaskServiceManager getInstance()
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager v0_0 = com.yunke.live.business.guitask.GuiTaskServiceManager.g();
        if (v0_0 != null) {
            return v0_0;
        } else {
            try {
                com.yunke.live.business.guitask.GuiTaskServiceManager v0_1 = com.yunke.live.business.guitask.GuiTaskServiceManager.g();
            } catch (com.yunke.live.business.guitask.GuiTaskServiceManager v0_2) {
                throw v0_2;
            }
            if (v0_1 == null) {
                v0_1 = new com.yunke.live.business.guitask.GuiTaskServiceManager(0);
                com.yunke.live.business.guitask.GuiTaskServiceManager.p(v0_1);
            }
            return v0_1;
        }
    }
}
