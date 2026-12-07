package com.yunke.taskmanager.pool;
public class ObjectPool {
    private static final int MAX_CACHED_SIZE = 50;
    private static String TAG = "TM_ObjectPool";
    private static volatile boolean enabled;
    private static final android.util.SparseArray map;

    static ObjectPool()
    {
        com.yunke.taskmanager.pool.ObjectPool.map = new android.util.SparseArray();
        return;
    }

    public ObjectPool()
    {
        return;
    }

    public static boolean cleanUp()
    {
        int v1 = 0;
        if (com.yunke.taskmanager.pool.ObjectPool.enabled) {
            java.util.Iterator v0_4 = new java.util.LinkedList();
            int v3 = com.yunke.taskmanager.pool.ObjectPool.map.size();
            int v4 = 0;
            while (v4 < v3) {
                v0_4.addLast(((com.yunke.taskmanager.pool.ObjectPool$Queue) com.yunke.taskmanager.pool.ObjectPool.map.valueAt(v4)));
                v4++;
            }
            java.util.Iterator v0_1 = v0_4.iterator();
            while (v0_1.hasNext()) {
                v1 |= ((com.yunke.taskmanager.pool.ObjectPool$Queue) v0_1.next()).clean();
            }
            return v1;
        } else {
            return 0;
        }
    }

    public static void enableDataPool(boolean p0)
    {
        com.yunke.taskmanager.pool.ObjectPool.enabled = p0;
        return;
    }

    public static com.yunke.taskmanager.pool.RecycleObject obtain(Class p2)
    {
        if (com.yunke.taskmanager.pool.ObjectPool.enabled) {
            com.yunke.taskmanager.pool.RecycleObject v2_6 = ((com.yunke.taskmanager.pool.ObjectPool$Queue) com.yunke.taskmanager.pool.ObjectPool.map.get(System.identityHashCode(p2)));
            if (v2_6 != null) {
                return ((com.yunke.taskmanager.pool.RecycleObject) v2_6.poll());
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void recycle(com.yunke.taskmanager.pool.RecycleObject p4)
    {
        if (com.yunke.taskmanager.pool.ObjectPool.enabled) {
            if (p4 != null) {
                Class v0_1 = p4.getClass();
                int v1 = System.identityHashCode(v0_1);
                android.util.SparseArray v2 = com.yunke.taskmanager.pool.ObjectPool.map;
                com.yunke.taskmanager.pool.ObjectPool$Queue v3_0 = ((com.yunke.taskmanager.pool.ObjectPool$Queue) v2.get(v1));
                if (v3_0 == null) {
                    v3_0 = new com.yunke.taskmanager.pool.ObjectPool$Queue(v0_1);
                    v2.put(v1, v3_0);
                }
                p4.recycle();
                v3_0.put(p4);
            }
            return;
        } else {
            return;
        }
    }
}
