package com.yunke.lib_call;
public final class CallApp {
    public static final com.yunke.lib_call.CallApp INSTANCE;
    private static android.content.Context context;

    static CallApp()
    {
        com.yunke.lib_call.CallApp.INSTANCE = new com.yunke.lib_call.CallApp();
        return;
    }

    private CallApp()
    {
        return;
    }

    public final android.content.Context getContext()
    {
        return com.yunke.lib_call.CallApp.context;
    }

    public final void init(android.content.Context p1)
    {
        p1.getClass();
        com.yunke.lib_call.CallApp.context = p1;
        return;
    }

    public final void setContext(android.content.Context p1)
    {
        com.yunke.lib_call.CallApp.context = p1;
        return;
    }
}
