package com.yunke.taskmanager.provider;
public class EmptyProvider extends com.yunke.taskmanager.provider.DataProvider {
    private static com.yunke.taskmanager.provider.EmptyProvider provider;

    static EmptyProvider()
    {
        com.yunke.taskmanager.provider.EmptyProvider.provider = new com.yunke.taskmanager.provider.EmptyProvider();
        return;
    }

    private EmptyProvider()
    {
        super(-1);
        return;
    }

    public static com.yunke.taskmanager.provider.DataProvider get()
    {
        return com.yunke.taskmanager.provider.EmptyProvider.provider;
    }

    public void install()
    {
        return;
    }

    protected varargs boolean onDispatch(int p1, Object[] p2)
    {
        return 0;
    }

    protected varargs Object onQuery(int p1, Object[] p2)
    {
        return 0;
    }

    public void unInstall()
    {
        return;
    }
}
