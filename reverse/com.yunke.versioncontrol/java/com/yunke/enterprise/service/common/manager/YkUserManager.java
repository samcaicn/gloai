package com.yunke.enterprise.service.common.manager;
public class YkUserManager {

    public YkUserManager()
    {
        return;
    }

    public static int[] getAllUsers(android.os.UserManager p5)
    {
        reflect.Field v2_0 = 0;
        int[] v0_4 = android.os.UserManager.getDeclaredMethod("getUsers", 0);
        v0_4.setAccessible(1);
        java.util.Iterator v5_3 = ((java.util.List) v0_4.invoke(p5, 0));
        if ((v5_3 != null) && (!v5_3.isEmpty())) {
            int[] v0_3 = new int[v5_3.size()];
            java.util.Iterator v5_1 = v5_3.iterator();
            int v1_1 = 0;
            while (v5_1.hasNext()) {
                int v3_1 = v5_1.next();
                if (v2_0 == null) {
                    v2_0 = v3_1.getClass().getDeclaredField("id");
                }
                int v4_1 = (v1_1 + 1);
                v0_3[v1_1] = ((Integer) v2_0.get(v3_1)).intValue();
                v1_1 = v4_1;
            }
            return v0_3;
        } else {
            return 0;
        }
    }
}
