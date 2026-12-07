package com.yunke.live.business.guitask;
public final class GuiTaskServiceManager$d implements android.content.ServiceConnection {
    public final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager a;

    public GuiTaskServiceManager$d(com.yunke.live.business.guitask.GuiTaskServiceManager p1)
    {
        this.a = p1;
        return;
    }

    public void onBindingDied(android.content.ComponentName p4)
    {
        super.onBindingDied(p4);
        kotlin.l v0_3 = timber.log.Timber.a.v("GuiTaskServiceManager");
        Boolean v1_4 = new StringBuilder();
        v1_4.append("onBindingDied: ");
        v1_4.append(p4);
        int v2_0 = new Object[0];
        v0_3.a(v1_4.toString(), v2_0);
        com.yunke.live.business.guitask.GuiTaskServiceManager.c(this.a);
        kotlin.l v0_1 = this.a;
        try {
            com.yunke.live.business.guitask.GuiTaskServiceManager.q(v0_1);
            com.yunke.live.business.guitask.GuiTaskServiceManager.r(v0_1);
            com.yunke.live.business.guitask.GuiTaskServiceManager.m(v0_1, 0);
            com.yunke.live.business.guitask.GuiTaskServiceManager.n(v0_1, 0);
            com.yunke.live.business.guitask.GuiTaskServiceManager.o(v0_1, 0);
            com.yunke.live.business.guitask.GuiTaskServiceManager.h(v0_1).setValue(Boolean.FALSE);
            com.yunke.live.business.guitask.GuiTaskServiceManager.b(this.a);
            return;
        } catch (Throwable v3_2) {
            throw v3_2;
        }
    }

    public void onServiceConnected(android.content.ComponentName p4, android.os.IBinder p5)
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager v0_2 = timber.log.Timber.a.v("GuiTaskServiceManager");
        kotlinx.coroutines.flow.q v1_7 = new StringBuilder();
        v1_7.append("onServiceConnected: ");
        v1_7.append(p4);
        kotlinx.coroutines.flow.q v1_2 = new Object[0];
        v0_2.a(v1_7.toString(), v1_2);
        com.yunke.live.business.guitask.GuiTaskServiceManager.c(this.a);
        com.yunke.live.business.guitask.GuiTaskServiceManager v0_1 = this.a;
        try {
            com.yunke.live.business.guitask.GuiTaskServiceManager.n(v0_1, p5);
            com.yunke.live.business.guitask.GuiTaskServiceManager.m(v0_1, com.yunke.guitask.service.b$a.M(p5));
            com.yunke.live.business.guitask.GuiTaskServiceManager.o(v0_1, 1);
            com.yunke.live.business.guitask.GuiTaskServiceManager.h(v0_1).setValue(Boolean.TRUE);
            com.yunke.live.business.guitask.GuiTaskServiceManager.j(v0_1, p5);
            com.yunke.live.business.guitask.GuiTaskServiceManager.k(v0_1);
            com.yunke.live.business.guitask.GuiTaskServiceManager.b(this.a);
            return;
        } catch (Throwable v3_2) {
            throw v3_2;
        }
    }

    public void onServiceDisconnected(android.content.ComponentName p4)
    {
        kotlin.l v0_3 = timber.log.Timber.a.v("GuiTaskServiceManager");
        Boolean v1_4 = new StringBuilder();
        v1_4.append("onServiceDisconnected: ");
        v1_4.append(p4);
        int v2_0 = new Object[0];
        v0_3.a(v1_4.toString(), v2_0);
        com.yunke.live.business.guitask.GuiTaskServiceManager.c(this.a);
        kotlin.l v0_1 = this.a;
        try {
            com.yunke.live.business.guitask.GuiTaskServiceManager.q(v0_1);
            com.yunke.live.business.guitask.GuiTaskServiceManager.r(v0_1);
            com.yunke.live.business.guitask.GuiTaskServiceManager.m(v0_1, 0);
            com.yunke.live.business.guitask.GuiTaskServiceManager.n(v0_1, 0);
            com.yunke.live.business.guitask.GuiTaskServiceManager.o(v0_1, 0);
            com.yunke.live.business.guitask.GuiTaskServiceManager.h(v0_1).setValue(Boolean.FALSE);
            com.yunke.live.business.guitask.GuiTaskServiceManager.b(this.a);
            return;
        } catch (Throwable v3_2) {
            throw v3_2;
        }
    }
}
