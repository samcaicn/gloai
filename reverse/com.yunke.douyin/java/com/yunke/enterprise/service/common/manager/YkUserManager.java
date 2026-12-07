package com.yunke.enterprise.service.common.manager;
public class YkUserManager {

    public YkUserManager()
    {
        return;
    }

    public static int[] getAllUsers(android.os.UserManager p5)
    {
        int v1 = 0;
        int[] v2_3 = new Class[0];
        reflect.Field v0_3 = android.os.UserManager.getDeclaredMethod("getUsers", v2_3);
        v0_3.setAccessible(1);
        int[] v2_5 = new Object[0];
        java.util.Iterator v5_2 = ((java.util.List) v0_3.invoke(p5, v2_5));
        reflect.Field v0_1 = 0;
        if ((v5_2 != null) && (!v5_2.isEmpty())) {
            int[] v2_2 = new int[v5_2.size()];
            java.util.Iterator v5_3 = v5_2.iterator();
            while (v5_3.hasNext()) {
                int v3_1 = v5_3.next();
                if (v0_1 == null) {
                    v0_1 = v3_1.getClass().getDeclaredField("id");
                }
                int v4_1 = (v1 + 1);
                v2_2[v1] = ((Integer) v0_1.get(v3_1)).intValue();
                v1 = v4_1;
            }
            return v2_2;
        } else {
            return 0;
        }
    }
}
