package com.yunke.live.business.guitask;
public final synthetic class a implements android.os.IBinder$DeathRecipient {
    public final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager a;

    public synthetic a(com.yunke.live.business.guitask.GuiTaskServiceManager p1)
    {
        this.a = p1;
        return;
    }

    public final void binderDied()
    {
        com.yunke.live.business.guitask.GuiTaskServiceManager.a(this.a);
        return;
    }
}
