package com.yunke.helper.task.data;
public class a1 {
    private static com.yunke.common.net.entity.TaskEntity a;
    private static boolean b;
    private static java.util.LinkedList c;
    private static com.yunke.common.net.entity.WeWorkAutoFriendEntity d;
    private static java.util.List e;
    private static boolean f;
    private static boolean g;
    private static int h;
    private static int i;
    private static java.util.List j;
    private static com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean k;
    private static int l;
    private static int m;
    private static boolean n;
    private static boolean o;

    static a1()
    {
        com.yunke.helper.task.data.a1.c = new java.util.LinkedList();
        return;
    }

    public a1()
    {
        return;
    }

    public static void A(int p2)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("mPosition: ");
        v0_1.append(com.yunke.helper.task.data.a1.m);
        v0_1.append("   count: ");
        v0_1.append(p2);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.task.data.a1.m = (com.yunke.helper.task.data.a1.m - p2);
        String v2_2 = new StringBuilder();
        v2_2.append("设置后的position：  ");
        v2_2.append(com.yunke.helper.task.data.a1.m);
        com.yunke.util.j.c("wxz", v2_2.toString());
        return;
    }

    public static void B(boolean p0)
    {
        com.yunke.helper.task.data.a1.o = p0;
        return;
    }

    static bridge synthetic java.util.List a()
    {
        return com.yunke.helper.task.data.a1.e;
    }

    static bridge synthetic java.util.LinkedList b()
    {
        return com.yunke.helper.task.data.a1.c;
    }

    static bridge synthetic com.yunke.common.net.entity.TaskEntity c()
    {
        return com.yunke.helper.task.data.a1.a;
    }

    static bridge synthetic void d(boolean p0)
    {
        com.yunke.helper.task.data.a1.b = p0;
        return;
    }

    public static boolean e(String p4, String p5)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (!android.text.TextUtils.isEmpty(p5))) {
            boolean v1_5 = new java.text.SimpleDateFormat("HH:mm:ss");
            try {
                String v5_2;
                new java.util.Date();
                new java.util.Date();
                boolean v1_2 = com.yunke.common.utils.e.a(v1_5.parse(v1_5.format(new java.util.Date())), v1_5.parse(p4), v1_5.parse(p5));
                StringBuilder v2_7 = new StringBuilder();
                v2_7.append("taskStartTime: ");
                v2_7.append(p4);
                v2_7.append("  taskEndTime: ");
                v2_7.append(p5);
                com.yunke.util.j.c("wxz", v2_7.toString());
                String v4_4 = new StringBuilder();
                v4_4.append("当前时间");
            } catch (java.text.ParseException) {
                return 0;
            }
            if (!v1_2) {
                v5_2 = "不在";
            } else {
                v5_2 = "在";
            }
            v4_4.append(v5_2);
            v4_4.append("范围内：  ");
            com.yunke.util.j.c("wxz", v4_4.toString());
            return v1_2;
        } else {
            return 1;
        }
    }

    private static void f(int p3)
    {
        if (!com.yunke.helper.task.data.a1.b) {
            com.yunke.common.net.d.with().x(new com.yunke.common.net.request.WeWorkAutoFriendBody().setPageSize(p3).setTaskKey(com.yunke.helper.task.data.a1.a.getTaskKey())).enqueue(new com.yunke.helper.task.data.a1$a(p3));
        }
        return;
    }

    public static com.yunke.common.net.entity.WeWorkAutoFriendEntity g()
    {
        com.yunke.util.j.c("wxz", "getFriendInfo    ");
        com.yunke.common.net.entity.WeWorkAutoFriendEntity v0_16 = ((com.yunke.common.net.entity.WeWorkAutoFriendEntity) com.yunke.helper.task.data.a1.c.poll());
        com.yunke.helper.task.data.a1.d = v0_16;
        if (v0_16 != null) {
            com.yunke.common.net.entity.WeWorkAutoFriendEntity v0_1 = new StringBuilder();
            v0_1.append("entity:   ");
            v0_1.append(new com.google.gson.Gson().toJson(com.yunke.helper.task.data.a1.d));
            com.yunke.util.j.c("wxz", v0_1.toString());
        }
        if (com.yunke.helper.task.data.a1.c.size() == 10) {
            com.yunke.helper.task.data.a1.f(60);
        }
        com.yunke.common.net.entity.WeWorkAutoFriendEntity v0_8 = new java.util.ArrayList();
        com.yunke.helper.task.data.a1.j = v0_8;
        v0_8.addAll(com.yunke.helper.task.data.a1.a.getMaterials());
        com.yunke.util.j.c("wxz", "materials.addAll(taskEntity.getMaterials())");
        com.yunke.common.net.entity.WeWorkAutoFriendEntity v0_11 = new StringBuilder();
        v0_11.append("taskEntity.getMaterials():  ");
        v0_11.append(com.yunke.helper.task.data.a1.a.getMaterials().size());
        com.yunke.util.j.c("wxz", v0_11.toString());
        com.yunke.common.net.entity.WeWorkAutoFriendEntity v0_15 = new StringBuilder();
        v0_15.append("materials:  ");
        v0_15.append(com.yunke.helper.task.data.a1.j.size());
        com.yunke.util.j.c("wxz", v0_15.toString());
        com.yunke.helper.task.data.a1.a.getMaterials().size();
        com.yunke.helper.task.data.a1.j.size();
        com.yunke.helper.task.data.a1.m = com.yunke.helper.task.data.a1.l;
        com.yunke.helper.task.data.a1.g = 0;
        com.yunke.helper.task.data.a1.n = 0;
        return com.yunke.helper.task.data.a1.d;
    }

    public static long h(long p2, String p4)
    {
        long v0_1;
        if (!"s".equals(p4)) {
            if (!"m".equals(p4)) {
                return 0;
            } else {
                v0_1 = 60000;
            }
        } else {
            v0_1 = 1000;
        }
        return (p2 * v0_1);
    }

    public static com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean i()
    {
        com.yunke.helper.task.data.a1.j.size();
        int v0_9 = new StringBuilder();
        v0_9.append(com.yunke.helper.task.data.a1.j.size());
        v0_9.append("-----");
        com.yunke.util.j.c("wxz", v0_9.toString());
        if (com.yunke.helper.task.data.a1.j.size() <= 0) {
            return 0;
        } else {
            int v0_8 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) com.yunke.helper.task.data.a1.j.remove(0));
            com.yunke.helper.task.data.a1.k = v0_8;
            return v0_8;
        }
    }

    public static int j()
    {
        return com.yunke.helper.task.data.a1.i;
    }

    public static com.yunke.common.net.entity.TaskEntity k()
    {
        return com.yunke.helper.task.data.a1.a;
    }

    public static int l()
    {
        return com.yunke.helper.task.data.a1.h;
    }

    public static com.yunke.common.net.entity.WeWorkAutoFriendEntity m()
    {
        return com.yunke.helper.task.data.a1.d;
    }

    public static com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean n()
    {
        return com.yunke.helper.task.data.a1.k;
    }

    public static int o()
    {
        return com.yunke.helper.task.data.a1.m;
    }

    public static boolean p()
    {
        return com.yunke.helper.task.data.a1.f;
    }

    private static boolean q(String p2)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.a1.c.iterator();
        while (v0_1.hasNext()) {
            if (((com.yunke.common.net.entity.WeWorkAutoFriendEntity) v0_1.next()).getQwFriendId().equals(p2)) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.a1.g;
    }

    public static boolean s()
    {
        return com.yunke.helper.task.data.a1.n;
    }

    public static boolean t()
    {
        return com.yunke.helper.task.data.a1.o;
    }

    public static void u(java.util.List p3, boolean p4, com.yunke.common.net.entity.TaskEntity p5)
    {
        if (com.yunke.helper.task.data.a1.c == null) {
            com.yunke.helper.task.data.a1.c = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.a1.c.clear();
        if (p3 != null) {
            com.yunke.helper.task.data.a1.c.addAll(p3);
        }
        com.yunke.helper.task.data.a1.e = new java.util.ArrayList();
        com.yunke.helper.task.data.a1.b = p4;
        com.yunke.helper.task.data.a1.a = p5;
        com.yunke.helper.task.data.a1.f = 0;
        com.yunke.helper.task.data.a1.n = 0;
        com.yunke.helper.task.data.a1.g = 0;
        com.yunke.helper.task.data.a1.l = 0;
        com.yunke.helper.task.data.a1.o = 0;
        String v3_12 = com.yunke.helper.task.data.a1.c.iterator();
        while (v3_12.hasNext()) {
            com.yunke.helper.task.data.a1.e.add(((com.yunke.common.net.entity.WeWorkAutoFriendEntity) v3_12.next()).getQwFriendId());
        }
        String v3_13 = com.yunke.helper.task.data.a1.a;
        if (v3_13 != null) {
            if ((v3_13.getMaterials() != null) && (com.yunke.helper.task.data.a1.a.getMaterials().size() != 0)) {
                com.yunke.helper.task.data.a1.h = -1;
                if ((com.yunke.helper.task.data.a1.a.getMaterials() != null) && (com.yunke.helper.task.data.a1.a.getMaterials().size() > 0)) {
                    String v3_26 = com.yunke.helper.task.data.a1.a.getMaterials().iterator();
                    while (v3_26.hasNext()) {
                        String v5_6 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v3_26.next());
                        String v1_1 = v5_6.getType();
                        v5_6.getType();
                        if (v1_1 != 2) {
                            if (v1_1 == 3) {
                                com.yunke.helper.task.data.a1.l = (com.yunke.helper.task.data.a1.l + 1);
                                com.yunke.util.j.c("wxz", "mCount += 1");
                            }
                        } else {
                            String v1_3 = new StringBuilder();
                            v1_3.append("material.getPics().size(): ");
                            v1_3.append(v5_6.getPics().size());
                            com.yunke.util.j.c("wxz", v1_3.toString());
                            v5_6.getPics().size();
                            com.yunke.helper.task.data.a1.l = (com.yunke.helper.task.data.a1.l + v5_6.getPics().size());
                        }
                    }
                    String v3_28 = new StringBuilder();
                    v3_28.append("mCount:  ");
                    v3_28.append(com.yunke.helper.task.data.a1.l);
                    com.yunke.util.j.c("wxz", v3_28.toString());
                    com.yunke.helper.task.data.a1.m = com.yunke.helper.task.data.a1.l;
                    String v3_32 = new StringBuilder();
                    v3_32.append(" mPosition = mCount  ");
                    v3_32.append(com.yunke.helper.task.data.a1.m);
                    com.yunke.util.j.c("wxz", v3_32.toString());
                }
            } else {
                String v3_4 = com.yunke.helper.task.data.a1.a.getType();
                com.yunke.helper.task.data.a1.h = v3_4;
                if (v3_4 == 2) {
                    com.yunke.helper.task.data.a1.i = com.yunke.helper.task.data.a1.a.getPics().size();
                }
            }
        }
        com.yunke.helper.task.data.a1.j = new java.util.ArrayList();
        return;
    }

    public static void v()
    {
        com.yunke.helper.w0.g();
        int v0_2 = com.yunke.helper.task.data.a1.l();
        if (v0_2 <= 1) {
            int v0_5 = com.yunke.helper.task.data.a1.n();
            if (v0_5 != 0) {
                int v3_0 = v0_5.getType();
                v0_5.getType();
                if (v3_0 != 2) {
                    if (v3_0 == 3) {
                        b3.c.b(com.yunke.helper.task.data.a1.o());
                    }
                } else {
                    b3.c.a(v0_5.getPics().size(), com.yunke.helper.task.data.a1.o());
                }
            }
            return;
        } else {
            if (v0_2 != 2) {
                if (v0_2 == 3) {
                    b3.c.b(1);
                }
            } else {
                b3.c.a(com.yunke.helper.task.data.a1.j(), 1);
            }
            com.yunke.helper.task.data.a1.x(1);
            return;
        }
    }

    public static void w(boolean p0)
    {
        com.yunke.helper.task.data.a1.f = p0;
        return;
    }

    public static void x(boolean p0)
    {
        com.yunke.helper.task.data.a1.g = p0;
        return;
    }

    public static void y(int p0)
    {
        com.yunke.helper.task.data.a1.h = p0;
        return;
    }

    public static void z()
    {
        com.yunke.helper.task.data.a1.n = 1;
        return;
    }
}
