package com.yunke.whats4b.util;
public class CollectionUtil {

    public CollectionUtil()
    {
        return;
    }

    public static boolean isEmpty(java.util.Collection p0)
    {
        if ((p0 != 0) && (!p0.isEmpty())) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isEmpty(java.util.Map p0)
    {
        if ((p0 != 0) && (!p0.isEmpty())) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static java.util.List listChunk(java.util.List p5, int p6)
    {
        if ((p5) && (p6 > null)) {
            boolean v5_2 = p5.iterator();
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v3 = 1;
            while (v5_2.hasNext()) {
                v1_1.add(v5_2.next());
                if (v3 == p6) {
                    v0_1.add(v1_1);
                    v1_1 = new java.util.ArrayList();
                    v3 = 0;
                }
                v3++;
            }
            if (!com.yunke.whats4b.util.CollectionUtil.isEmpty(v1_1)) {
                v0_1.add(v1_1);
            }
            return v0_1;
        } else {
            java.util.ArrayList v6_2 = new java.util.ArrayList();
            v6_2.add(p5);
            return v6_2;
        }
    }

    public static java.util.List mapChunk(java.util.Map p7, int p8)
    {
        if ((p7) && (p8 > 0)) {
            java.util.Iterator v0_1 = p7.keySet().iterator();
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            java.util.HashMap v2_1 = new java.util.HashMap();
            int v4 = 1;
            while (v0_1.hasNext()) {
                Object v5_1 = v0_1.next();
                v2_1.put(v5_1, p7.get(v5_1));
                if (v4 == p8) {
                    v1_1.add(v2_1);
                    v2_1 = new java.util.HashMap();
                    v4 = 0;
                }
                v4++;
            }
            if (!com.yunke.whats4b.util.CollectionUtil.isEmpty(v2_1)) {
                v1_1.add(v2_1);
            }
            return v1_1;
        } else {
            return 0;
        }
    }
}
