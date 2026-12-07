package com.yunke.live.business.guitask;
public final class GuiTaskServiceManager$a extends com.yunke.guitask.service.c$a {
    public final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager a;

    public GuiTaskServiceManager$a(com.yunke.live.business.guitask.GuiTaskServiceManager p1)
    {
        this.a = p1;
        return;
    }

    public void p(com.yunke.guitask.service.TaskResult p6)
    {
        Object[] v2_0;
        com.yunke.live.business.guitask.GuiTaskServiceManager v0_2 = timber.log.Timber.a.v("GuiTaskServiceManager");
        String v1_1 = 0;
        if (p6 == null) {
            v2_0 = 0;
        } else {
            v2_0 = Boolean.valueOf(p6.getSuccess());
        }
        if (p6 != null) {
            v1_1 = p6.getMessage();
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("onTaskResult: success=");
        v3_1.append(v2_0);
        v3_1.append(", message=");
        v3_1.append(v1_1);
        Object[] v2_3 = new Object[0];
        v0_2.a(v3_1.toString(), v2_3);
        if (p6 != null) {
            com.yunke.live.business.guitask.GuiTaskServiceManager.i(this.a).setValue(p6);
            com.yunke.live.business.guitask.GuiTaskServiceManager.l(this.a, p6);
            com.yunke.live.business.guitask.GuiTaskServiceManager.f(this.a);
        }
        return;
    }
}
