package com.yunke.helper.task.data;
public class z {
    private java.util.LinkedHashMap a;
    private long b;
    private long c;

    public z()
    {
        return;
    }

    public static java.util.LinkedHashMap a(java.util.List p15)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        java.util.LinkedHashMap v1_1 = 0;
        java.util.ArrayList v3_1 = 0;
        java.util.ArrayList v4_2 = 0;
        int v5 = 0;
        while (v5 < p15.size()) {
            String v8_14;
            com.yunke.helper.task.data.z v6_1 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get(v5));
            com.yunke.helper.task.data.z v7_7 = com.yunke.helper.task.data.z.e(v6_1);
            if (v5 != 0) {
                v8_14 = com.yunke.helper.task.data.z.e(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get((v5 - 1))));
            } else {
                v8_14 = 0;
            }
            if (v5 != 0) {
                long v10_0 = (v5 - 1);
                if (((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get(v10_0)).getIntervalTime() != 0) {
                    java.util.ArrayList v4_6 = Boolean.FALSE;
                    v1_1.put(new com.yunke.helper.task.data.y().A(v8_14).a(v3_1).m(v4_2).y(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get(v10_0))), v4_6);
                    v0_1.put(new com.yunke.helper.task.data.z().h(v1_1).i(com.yunke.helper.task.data.z.c(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get(v10_0)).getIntervalTime(), ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get(v10_0)).getIntervalType())), v4_6);
                    v1_1 = new java.util.LinkedHashMap();
                    v3_1 = new java.util.ArrayList();
                    v4_2 = new java.util.ArrayList();
                    v3_1.add(com.yunke.helper.task.data.z.b(v6_1));
                    v4_2.add(v6_1.getMaterialKey());
                } else {
                    if ((v7_7 != v8_14) || ((v7_7 != 1) && ((v7_7 != 2) && (v7_7 != 5)))) {
                        v1_1.put(new com.yunke.helper.task.data.y().A(v8_14).a(v3_1).m(v4_2).y(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) p15.get(v10_0))), Boolean.FALSE);
                        v3_1 = new java.util.ArrayList();
                        v4_2 = new java.util.ArrayList();
                        v3_1.add(com.yunke.helper.task.data.z.b(v6_1));
                        v4_2.add(v6_1.getMaterialKey());
                    } else {
                        v3_1.add(com.yunke.helper.task.data.z.b(v6_1));
                        v4_2.add(v6_1.getMaterialKey());
                    }
                }
            } else {
                v1_1 = new java.util.LinkedHashMap();
                v3_1 = new java.util.ArrayList();
                v4_2 = new java.util.ArrayList();
                v3_1.add(com.yunke.helper.task.data.z.b(v6_1));
                v4_2.add(v6_1.getMaterialKey());
            }
            if (v5 == (p15.size() - 1)) {
                String v8_10 = Boolean.FALSE;
                v1_1.put(new com.yunke.helper.task.data.y().A(v7_7).a(v3_1).m(v4_2).y(v6_1), v8_10);
                v0_1.put(new com.yunke.helper.task.data.z().h(v1_1).i(com.yunke.helper.task.data.z.c(v6_1.getIntervalTime(), v6_1.getIntervalType())), v8_10);
            }
            v5++;
        }
        return v0_1;
    }

    private static String b(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p4)
    {
        if (com.yunke.helper.task.data.z.e(p4) != 4) {
            String v0_1 = p4.getContent();
            if ((com.yunke.helper.task.data.z.e(p4) == 5) && ((!android.text.TextUtils.isEmpty(v0_1)) && (!android.text.TextUtils.isEmpty(p4.getRemark())))) {
                com.yunke.common.utils.m.A(v0_1, p4.getRemark());
            }
            if ((com.yunke.helper.task.data.z.e(p4) == 3) && ((!android.text.TextUtils.isEmpty(v0_1)) && (!android.text.TextUtils.isEmpty(p4.getRemark())))) {
                com.yunke.common.utils.m.B(v0_1, p4.getRemark());
            }
            if ((p4.getType() == 2) || (p4.getType() == 3)) {
                com.yunke.common.utils.m.z(v0_1, p4.getType());
                if (!android.text.TextUtils.isEmpty(v0_1)) {
                    String v4_4 = new StringBuilder();
                    v4_4.append("material_");
                    v4_4.append(System.currentTimeMillis());
                    v4_4.append(v0_1.substring((v0_1.lastIndexOf("/") + 1)));
                    com.yunke.common.utils.m.A(v0_1, v4_4.toString());
                }
            }
            return v0_1;
        } else {
            return p4.getImagePath();
        }
    }

    private static long c(long p2, String p4)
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

    private static int e(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p4)
    {
        int v0 = p4.getType();
        if (p4.getType() != 3) {
            if (p4.getType() != 6) {
                if (p4.getType() != 7) {
                    return v0;
                } else {
                    return 4;
                }
            } else {
                return 3;
            }
        } else {
            return 2;
        }
    }

    public java.util.LinkedHashMap d()
    {
        return this.a;
    }

    public long f()
    {
        return this.b;
    }

    public long g()
    {
        return this.c;
    }

    public com.yunke.helper.task.data.z h(java.util.LinkedHashMap p1)
    {
        this.a = p1;
        return this;
    }

    public com.yunke.helper.task.data.z i(long p1)
    {
        this.b = p1;
        return this;
    }

    public void j(java.util.LinkedHashMap p1)
    {
        this.a = p1;
        return;
    }

    public void k(long p1)
    {
        this.b = p1;
        return;
    }

    public void l(long p1)
    {
        this.c = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MaterialMassSendTopEntity{materialMassSendEntity=");
        v0_1.append(this.a);
        v0_1.append(", nextSleepTime=");
        v0_1.append(this.b);
        v0_1.append(", startTime=");
        v0_1.append(this.c);
        v0_1.append(125);
        return v0_1.toString();
    }
}
