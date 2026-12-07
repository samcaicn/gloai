package com.yunke.helper.utils;
public class j {
    private static final java.util.Map a;
    private static final Object b;

    static j()
    {
        com.yunke.helper.utils.j.a = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.utils.j.b = new Object();
        return;
    }

    public j()
    {
        return;
    }

    public static void a()
    {
        java.util.Map v0 = com.yunke.helper.utils.j.a;
        if (v0 != null) {
            v0.clear();
            return;
        } else {
            return;
        }
    }

    public static boolean b(int p4)
    {
        if (com.yunke.helper.utils.FunctionConfigHelper.a.k()) {
            boolean v0_8 = new StringBuilder();
            v0_8.append("");
            v0_8.append(p4);
            boolean v0_1 = v0_8.toString();
            if (!android.text.TextUtils.isEmpty(v0_1)) {
                boolean v0_3 = ((com.yunke.repository.model.HomeFunctionItem) com.yunke.helper.utils.j.a.get(v0_1));
                String v2_3 = new StringBuilder();
                v2_3.append("有数据");
                v2_3.append(com.yunke.util.GsonUtils.a.d(v0_3));
                com.yunke.util.j.a("功能显隐", v2_3.toString());
                if ((180 != p4) || (!v0_3)) {
                    if (((v0_3) && (!v0_3.getValue().equals("1"))) || (180 == p4)) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return v0_3.getValue().equals("1");
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static void c(java.util.List p4)
    {
        Throwable v0_1 = new java.util.HashMap();
        if ((p4 != null) && (!p4.isEmpty())) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                java.util.Iterator v1_2 = ((com.yunke.repository.model.FunctionGroup) v4_1.next());
                if ((v1_2 != null) && (v1_2.getFunctions() != null)) {
                    java.util.Iterator v1_4 = v1_2.getFunctions().iterator();
                    while (v1_4.hasNext()) {
                        com.yunke.repository.model.HomeFunctionItem v2_3 = ((com.yunke.repository.model.HomeFunctionItem) v1_4.next());
                        if ((v2_3 != null) && (v2_3.getId() != null)) {
                            v0_1.put(v2_3.getId(), v2_3);
                        }
                    }
                }
            }
        }
        try {
            java.util.Iterator v1_0 = com.yunke.helper.utils.j.a;
            v1_0.clear();
            v1_0.putAll(v0_1);
            return;
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }
}
