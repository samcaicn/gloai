package com.yunke.taskmanager.provider;
public abstract class DataProvider$DataNotifier {
    int idCount;
    int[] ids;
    int token;

    public DataProvider$DataNotifier()
    {
        return;
    }

    varargs boolean dispatch(int p6, Object[] p7)
    {
        if (this.idCount != 0) {
            int[] v0_1 = this.ids;
            int v3 = 0;
            while (v3 < v0_1.length) {
                if ((v0_1[v3] != p6) || (!this.onDataDispatch(p6, p7))) {
                    v3++;
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            return this.onDataDispatch(p6, p7);
        }
    }

    public boolean equals(Object p2)
    {
        if ((p2 != this) && ((!(p2 instanceof com.yunke.taskmanager.provider.DataProvider$DataNotifier)) || (((com.yunke.taskmanager.provider.DataProvider$DataNotifier) p2).token != this.token))) {
            int v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        return v2_3;
    }

    public int hashCode()
    {
        return this.token;
    }

    public abstract varargs boolean onDataDispatch(int p0, Object[] p1);

    varargs boolean unwatchIds(int[] p10)
    {
        int[] v0 = this.ids;
        int v2 = 0;
        if ((this.idCount > 0) && ((p10 != 0) && (p10.length > 0))) {
            int v1_2 = v0.length;
            int v4 = p10.length;
            int v5 = 0;
            while (v5 < v4) {
                int v6 = p10[v5];
                int v7 = 0;
                while (v7 < v1_2) {
                    if (v0[v7] == v6) {
                        v0[v7] = -1;
                        this.idCount = (this.idCount - 1);
                    }
                    v7++;
                }
                v5++;
            }
        }
        if (this.idCount == 0) {
            v2 = 1;
        }
        return v2;
    }

    varargs void watchedIds(int[] p4)
    {
        int v1_2;
        this.ids = p4;
        String v0_0 = 0;
        if (p4 != null) {
            v1_2 = p4.length;
        } else {
            v1_2 = 0;
        }
        this.idCount = v1_2;
        if ((p4 != null) && ((com.yunke.taskmanager.other.TMLog.isDebug()) && (com.yunke.taskmanager.TaskManager.isDebugCrashEnabled()))) {
            while (v0_0 < p4.length) {
                if (p4[v0_0] < null) {
                    throw new IllegalStateException("registered ids of DataProvider must be > 0");
                } else {
                    v0_0++;
                }
            }
        }
        return;
    }
}
