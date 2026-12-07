package com.yunke.taskmanager.provider;
public abstract class DataProvider implements com.yunke.taskmanager.provider.IProvider {
    private static final String TAG = "TM_DataProvider";
    private static java.util.concurrent.locks.ReentrantReadWriteLock lock;
    private static android.util.SparseArray providers;
    private static java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock readLock;
    private static java.util.HashMap typeMatcher;
    private static java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock writeLock;
    private int providerId;
    private final java.util.LinkedList queue;

    static DataProvider()
    {
        java.util.HashMap v0_1 = new java.util.concurrent.locks.ReentrantReadWriteLock();
        com.yunke.taskmanager.provider.DataProvider.lock = v0_1;
        com.yunke.taskmanager.provider.DataProvider.readLock = v0_1.readLock();
        com.yunke.taskmanager.provider.DataProvider.writeLock = com.yunke.taskmanager.provider.DataProvider.lock.writeLock();
        com.yunke.taskmanager.provider.DataProvider.providers = new android.util.SparseArray();
        java.util.HashMap v0_5 = new java.util.HashMap(8, 1065353216);
        com.yunke.taskmanager.provider.DataProvider.typeMatcher = v0_5;
        v0_5.put(Integer.TYPE, Integer.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Boolean.TYPE, Boolean.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Float.TYPE, Float.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Double.TYPE, Double.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Long.TYPE, Long.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Byte.TYPE, Byte.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Short.TYPE, Short.valueOf(0));
        com.yunke.taskmanager.provider.DataProvider.typeMatcher.put(Character.TYPE, Character.valueOf(0));
        return;
    }

    public DataProvider(int p2)
    {
        this.queue = new java.util.LinkedList();
        this.providerId = p2;
        return;
    }

    public DataProvider(String p2)
    {
        this.queue = new java.util.LinkedList();
        this.providerId = System.identityHashCode(p2);
        return;
    }

    private static com.yunke.taskmanager.provider.DataProvider findProvider(int p1)
    {
        com.yunke.taskmanager.provider.DataProvider.readLock.lock();
        try {
            Throwable v1_2 = ((com.yunke.taskmanager.provider.DataProvider) com.yunke.taskmanager.provider.DataProvider.providers.get(p1));
            com.yunke.taskmanager.provider.DataProvider.readLock.unlock();
            return v1_2;
        } catch (Throwable v1_3) {
            com.yunke.taskmanager.provider.DataProvider.readLock.unlock();
            throw v1_3;
        }
    }

    public static com.yunke.taskmanager.provider.DataProvider obtain()
    {
        return com.yunke.taskmanager.provider.DefaultProvider.get();
    }

    public static com.yunke.taskmanager.provider.DataProvider of(Object p2)
    {
        if (p2 != null) {
            com.yunke.taskmanager.provider.DataProvider v2_4 = com.yunke.taskmanager.provider.DataProvider.findProvider(System.identityHashCode(p2));
            if (v2_4 == null) {
                v2_4 = com.yunke.taskmanager.provider.EmptyProvider.get();
            }
            return v2_4;
        } else {
            com.yunke.taskmanager.provider.DataProvider v2_1 = new Object[1];
            v2_1[0] = "get provider with null identifier";
            com.yunke.taskmanager.other.TMLog.e("TM_DataProvider", v2_1);
            return com.yunke.taskmanager.provider.DefaultProvider.get();
        }
    }

    public static com.yunke.taskmanager.provider.IProvider of(int p0)
    {
        if (p0 != null) {
            com.yunke.taskmanager.provider.DataProvider v0_1 = com.yunke.taskmanager.provider.DataProvider.findProvider(p0);
            if (v0_1 == null) {
                v0_1 = com.yunke.taskmanager.provider.EmptyProvider.get();
            }
            return v0_1;
        } else {
            return com.yunke.taskmanager.provider.DefaultProvider.get();
        }
    }

    static void registerProvider(com.yunke.taskmanager.provider.DataProvider p5)
    {
        com.yunke.taskmanager.provider.DataProvider.writeLock.lock();
        try {
            if (com.yunke.taskmanager.provider.DataProvider.providers.indexOfKey(p5.providerId) >= 0) {
                if (com.yunke.taskmanager.other.TMLog.isDebug()) {
                    throw new IllegalStateException(new StringBuilder().append(p5).append(" is already registered").toString());
                } else {
                    StringBuilder v2_3 = new Object[1];
                    v2_3[0] = new StringBuilder().append(p5).append(" is already registered").toString();
                    com.yunke.taskmanager.other.TMLog.e("TM_DataProvider", v2_3);
                }
            } else {
                com.yunke.taskmanager.provider.DataProvider.providers.put(p5.providerId, p5);
            }
        } catch (String v5_7) {
            com.yunke.taskmanager.provider.DataProvider.writeLock.unlock();
            throw v5_7;
        }
        com.yunke.taskmanager.provider.DataProvider.writeLock.unlock();
        return;
    }

    private static void unRegister(com.yunke.taskmanager.provider.DataProvider p1)
    {
        com.yunke.taskmanager.provider.DataProvider.writeLock.lock();
        try {
            com.yunke.taskmanager.provider.DataProvider.providers.remove(p1.providerId);
            com.yunke.taskmanager.provider.DataProvider.writeLock.unlock();
            return;
        } catch (Throwable v1_3) {
            com.yunke.taskmanager.provider.DataProvider.writeLock.unlock();
            throw v1_3;
        }
    }

    public varargs void dispatch(int p5, Object[] p6)
    {
        if (!this.queue.isEmpty()) {
            int v1_1 = this.queue.size();
            com.yunke.taskmanager.provider.DataProvider$DataNotifier[] v2 = new com.yunke.taskmanager.provider.DataProvider$DataNotifier[v1_1];
            this.queue.toArray(v2);
            int v0_1 = 0;
            while (v0_1 < v1_1) {
                if (!v2[v0_1].dispatch(p5, p6)) {
                    v0_1++;
                } else {
                    return;
                }
            }
        }
        this.onDispatch(p5, p6);
        return;
    }

    public varargs Object getSingleMessage(Class p2, Object[] p3)
    {
        if ((p3 != null) && (p3.length > 0)) {
            java.util.HashMap v3_3 = p3[0];
            if ((v3_3 == null) || (!p2.isAssignableFrom(v3_3.getClass()))) {
                if (p2.isPrimitive()) {
                    return com.yunke.taskmanager.provider.DataProvider.typeMatcher.get(p2);
                }
            } else {
                return v3_3;
            }
        }
        return 0;
    }

    public void install()
    {
        com.yunke.taskmanager.provider.DataProvider.registerProvider(this);
        return;
    }

    public varargs void observe(com.yunke.taskmanager.provider.DataProvider$DataNotifier p1, Object p2, int[] p3)
    {
        p1.token = System.identityHashCode(p2);
        try {
            p1.watchedIds(p3);
            this.queue.add(p1);
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    protected abstract varargs boolean onDispatch(int p0, Object[] p1);

    protected abstract varargs Object onQuery(int p0, Object[] p1);

    public varargs Object query(int p1, Class p2, Object[] p3)
    {
        int v1_1 = this.onQuery(p1, p3);
        if ((v1_1 == 0) || (!p2.isAssignableFrom(v1_1.getClass()))) {
            if (!p2.isPrimitive()) {
                return 0;
            } else {
                return com.yunke.taskmanager.provider.DataProvider.typeMatcher.get(p2);
            }
        } else {
            return v1_1;
        }
    }

    public void unInstall()
    {
        com.yunke.taskmanager.provider.DataProvider.unRegister(this);
        return;
    }

    public varargs void unObserve(Object p5, int[] p6)
    {
        Throwable v5_1 = System.identityHashCode(p5);
        try {
            java.util.Iterator v1_1 = this.queue.iterator();
        } catch (Throwable v5_2) {
            throw v5_2;
        }
        while (v1_1.hasNext()) {
            boolean v2_1 = ((com.yunke.taskmanager.provider.DataProvider$DataNotifier) v1_1.next());
            if ((v2_1.token == v5_1) && (v2_1.unwatchIds(p6))) {
                v1_1.remove();
            }
        }
        return;
    }
}
