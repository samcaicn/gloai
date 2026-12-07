package com.yunke.taskmanager.provider;
final class DefaultProvider extends com.yunke.taskmanager.provider.DataProvider {
    private static com.yunke.taskmanager.provider.DefaultProvider provider;
    java.util.TreeMap map;

    static DefaultProvider()
    {
        com.yunke.taskmanager.provider.DefaultProvider.provider = new com.yunke.taskmanager.provider.DefaultProvider();
        return;
    }

    private DefaultProvider()
    {
        super(0);
        super.map = new java.util.TreeMap();
        com.yunke.taskmanager.provider.DataProvider.registerProvider(super);
        return;
    }

    public static com.yunke.taskmanager.provider.DefaultProvider get()
    {
        return com.yunke.taskmanager.provider.DefaultProvider.provider;
    }

    public void install()
    {
        throw new IllegalStateException("no need to call install for Default data provider");
    }

    protected varargs boolean onDispatch(int p3, Object[] p4)
    {
        if (p4 != 0) {
            if (p4.length != 1) {
                if (p4.length == 0) {
                    p4 = 0;
                }
            } else {
                p4 = p4[0];
            }
        }
        this.map.put(Integer.valueOf(p3), p4);
        return 1;
    }

    protected varargs Object onQuery(int p1, Object[] p2)
    {
        return this.map.get(Integer.valueOf(p1));
    }

    public void unInstall()
    {
        throw new IllegalStateException("Default data provider can\'t be uninstalled");
    }
}
