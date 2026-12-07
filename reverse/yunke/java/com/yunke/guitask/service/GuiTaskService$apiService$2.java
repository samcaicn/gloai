package com.yunke.guitask.service;
final class GuiTaskService$apiService$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.guitask.service.GuiTaskService$apiService$2 INSTANCE;

    static GuiTaskService$apiService$2()
    {
        com.yunke.guitask.service.GuiTaskService$apiService$2.INSTANCE = new com.yunke.guitask.service.GuiTaskService$apiService$2();
        return;
    }

    public GuiTaskService$apiService$2()
    {
        super(0);
        return;
    }

    public final com.yunke.guitask.api.g invoke()
    {
        return ((com.yunke.guitask.api.g) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.guitask.api.g));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
