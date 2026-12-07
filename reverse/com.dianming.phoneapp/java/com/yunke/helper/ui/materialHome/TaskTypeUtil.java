package com.yunke.helper.ui.materialHome;
public final class TaskTypeUtil {
    public static final com.yunke.helper.ui.materialHome.TaskTypeUtil a;
    private static final int b;
    private static final int c;
    private static final int d;
    private static final int e;
    private static final int f;
    private static final int g;
    private static final int h;
    private static final int i;
    private static final int j;
    private static final int k;
    private static final int l;
    public static final int m;

    static TaskTypeUtil()
    {
        com.yunke.helper.ui.materialHome.TaskTypeUtil.a = new com.yunke.helper.ui.materialHome.TaskTypeUtil();
        com.yunke.helper.ui.materialHome.TaskTypeUtil.c = 1;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.d = 2;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.e = 3;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.f = 4;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.g = 6;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.h = 7;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.i = 8;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.j = 9;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.k = 10;
        com.yunke.helper.ui.materialHome.TaskTypeUtil.l = 11;
        return;
    }

    private TaskTypeUtil()
    {
        return;
    }

    public static synthetic java.util.List b(com.yunke.helper.ui.materialHome.TaskTypeUtil p0, java.util.List p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        return p0.a(p1, p2);
    }

    public final java.util.List a(java.util.List p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "data");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v1 = p11.size();
        int v2 = 0;
        while (v2 < v1) {
            com.yunke.helper.entity.TaskMultiEntity v3_0 = new com.yunke.helper.entity.TaskMultiEntity();
            com.yunke.common.net.entity.TaskEntity v4_1 = ((com.yunke.common.net.entity.TaskEntity) p11.get(v2));
            if (!this.o(v4_1)) {
                if (!this.n(v4_1)) {
                    if ((v4_1.getMaterial() == null) || (v4_1.getMaterial().getMsgs().size() <= 0)) {
                        com.yunke.util.j.a("dataConversion", "444");
                        int v5_33 = v4_1.getTaskType();
                        if (v5_33 != 0) {
                            int v6_7 = v5_33.hashCode();
                            switch (v6_7) {
                                case 49:
                                    if (v5_33.equals("1")) {
                                        int v5_44 = v4_1.getType();
                                        if (v5_44 != 1) {
                                            if (v5_44 != 2) {
                                                if (v5_44 == 3) {
                                                    v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.e);
                                                    v3_0.setTaskEntity(v4_1);
                                                    v0_2.add(v3_0);
                                                    v2++;
                                                } else {
                                                    if ((v5_44 == 4) || (v5_44 == 8)) {
                                                        int v5_46;
                                                        if (!p12) {
                                                            v5_46 = com.yunke.helper.ui.materialHome.TaskTypeUtil.h;
                                                        } else {
                                                            v5_46 = com.yunke.helper.ui.materialHome.TaskTypeUtil.f;
                                                        }
                                                        v3_0.setType(v5_46);
                                                    } else {
                                                        if (v5_44 != 9) {
                                                            if (v5_44 != 11) {
                                                                v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.h);
                                                            }
                                                            v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.c);
                                                        }
                                                    }
                                                }
                                            }
                                            v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.d);
                                        }
                                    }
                                    break;
                                case 50:
                                    if (v5_33.equals("2")) {
                                    }
                                    break;
                                case 51:
                                    if (v5_33.equals("3")) {
                                        int v5_41;
                                        if (!p12) {
                                            v5_41 = com.yunke.helper.ui.materialHome.TaskTypeUtil.g;
                                        } else {
                                            v5_41 = com.yunke.helper.ui.materialHome.TaskTypeUtil.h;
                                        }
                                        v3_0.setType(v5_41);
                                    }
                                    break;
                                case 52:
                                    if (v5_33.equals("4")) {
                                        if (v4_1.getType() != 8) {
                                            v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.h);
                                        } else {
                                            int v5_39;
                                            if (!p12) {
                                                v5_39 = com.yunke.helper.ui.materialHome.TaskTypeUtil.h;
                                            } else {
                                                v5_39 = com.yunke.helper.ui.materialHome.TaskTypeUtil.f;
                                            }
                                            v3_0.setType(v5_39);
                                        }
                                    }
                                    break;
                                case 53:
                                    if (v5_33.equals("5")) {
                                    }
                                    break;
                                case 54:
                                    if (v5_33.equals("6")) {
                                    }
                                    break;
                                default:
                                    switch (v6_7) {
                                        case 1567:
                                            if (v5_33.equals("10")) {
                                            }
                                            break;
                                        case 1568:
                                            if (v5_33.equals("11")) {
                                            }
                                            break;
                                        case 1569:
                                            if (v5_33.equals("12")) {
                                                v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.h);
                                            }
                                            break;
                                        case 1570:
                                            if (v5_33.equals("13")) {
                                            }
                                            break;
                                        case 1571:
                                            if (v5_33.equals("14")) {
                                            }
                                            break;
                                        case 1572:
                                            if (v5_33.equals("15")) {
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getIsCondition(), "1")) || ((v4_1.getTui() == null) || (v4_1.getTui().getAiGenerateStatus() < 0))) {
                                                    if (v4_1.getType() != 2) {
                                                        v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.e);
                                                    } else {
                                                        v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.d);
                                                    }
                                                } else {
                                                    v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.l);
                                                }
                                            }
                                            break;
                                        default:
                                    }
                                    v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.c);
                            }
                        }
                        v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.h);
                    } else {
                        v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.i);
                        com.yunke.util.j.a("dataConversion", "333");
                    }
                } else {
                    v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.k);
                    com.yunke.util.j.a("dataConversion", "222");
                }
            } else {
                v3_0.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.j);
                com.yunke.util.j.a("dataConversion", "111");
            }
        }
        return v0_2;
    }

    public final int c()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.g;
    }

    public final int d()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.b;
    }

    public final int e()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.h;
    }

    public final int f()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.d;
    }

    public final int g()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.f;
    }

    public final int h()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.k;
    }

    public final int i()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.i;
    }

    public final int j()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.j;
    }

    public final int k()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.c;
    }

    public final int l()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.e;
    }

    public final int m()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.l;
    }

    public final boolean n(com.yunke.common.net.entity.TaskEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        if ((p3.getMaterial() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual("6", p3.getMaterialSource())) || (p3.getMaterial().getMsgs().size() <= 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean o(com.yunke.common.net.entity.TaskEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        if ((p3.getPhrasery() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual("7", p3.getMaterialSource())) || (p3.getPhrasery().getMsgs().size() <= 0))) {
            return 0;
        } else {
            return 1;
        }
    }
}
