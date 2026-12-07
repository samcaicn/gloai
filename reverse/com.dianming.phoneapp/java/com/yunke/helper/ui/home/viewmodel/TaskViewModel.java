package com.yunke.helper.ui.home.viewmodel;
public final class TaskViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private int a;
    private int b;
    private final com.yunke.helper.utils.MutableLiveDataStatus c;

    static TaskViewModel()
    {
        return;
    }

    public TaskViewModel()
    {
        this.a = 1;
        this.b = 10;
        this.c = new com.yunke.helper.utils.MutableLiveDataStatus();
        return;
    }

    public static final synthetic java.util.List a(com.yunke.helper.ui.home.viewmodel.TaskViewModel p0, java.util.ArrayList p1)
    {
        return p0.b(p1);
    }

    private final java.util.List b(java.util.ArrayList p11)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1 = p11.size();
        int v2 = 0;
        while (v2 < v1) {
            com.yunke.helper.entity.TaskMultiEntity v3_1 = new com.yunke.helper.entity.TaskMultiEntity();
            int v4_4 = ((com.yunke.common.net.entity.TaskEntity) p11.get(v2)).getTaskType();
            if (v4_4 != 0) {
                int v5_0 = v4_4.hashCode();
                switch (v5_0) {
                    case 49:
                        if (v4_4.equals("1")) {
                            int v4_18 = ((com.yunke.common.net.entity.TaskEntity) p11.get(v2)).getType();
                            if (v4_18 == 1) {
                                v3_1.setType(1);
                            } else {
                                if (v4_18 != 2) {
                                    if (v4_18 == 3) {
                                        v3_1.setType(3);
                                        v3_1.setTaskEntity(((com.yunke.common.net.entity.TaskEntity) p11.get(v2)));
                                        v0_1.add(v3_1);
                                        v2++;
                                    } else {
                                        if ((v4_18 == 4) || (v4_18 == 8)) {
                                            v3_1.setType(4);
                                        } else {
                                            if (v4_18 != 9) {
                                                v3_1.setType(7);
                                            }
                                        }
                                    }
                                }
                                v3_1.setType(2);
                            }
                        }
                        break;
                    case 50:
                        if (v4_4.equals("2")) {
                        }
                        break;
                    case 51:
                        if (v4_4.equals("3")) {
                            v3_1.setType(6);
                        }
                        break;
                    case 52:
                        if (v4_4.equals("4")) {
                            if (((com.yunke.common.net.entity.TaskEntity) p11.get(v2)).getType() != 8) {
                                v3_1.setType(5);
                            } else {
                                v3_1.setType(4);
                            }
                        }
                        break;
                    case 53:
                        if (v4_4.equals("5")) {
                        }
                        break;
                    case 54:
                        if (v4_4.equals("6")) {
                        }
                        break;
                    default:
                        switch (v5_0) {
                            case 1567:
                                if (v4_4.equals("10")) {
                                }
                                break;
                            case 1568:
                                if (v4_4.equals("11")) {
                                }
                                break;
                            case 1569:
                                if (v4_4.equals("12")) {
                                    v3_1.setType(7);
                                }
                                break;
                            case 1570:
                                if (v4_4.equals("13")) {
                                }
                                break;
                            case 1571:
                                if (v4_4.equals("14")) {
                                }
                                break;
                            default:
                        }
                        v3_1.setType(1);
                }
            }
        }
        return v0_1;
    }

    public static synthetic void e(com.yunke.helper.ui.home.viewmodel.TaskViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus c()
    {
        return this.c;
    }

    public final void d(boolean p3)
    {
        com.yunke.util.LogUtils.a.c("-------------Joe  =loadTaskData");
        Integer v1_5 = Integer.valueOf(1);
        if (p3 == null) {
            this.a = (this.a + 1);
        } else {
            this.a = 1;
        }
        this.c.setStart();
        com.yunke.common.net.d.with().b0(new com.yunke.common.net.request.TaskNewBody().isPageAble(v1_5).queryStatus(v1_5).pageNum(Integer.valueOf(this.a)).pageSize(Integer.valueOf(this.b))).enqueue(new com.yunke.helper.ui.home.viewmodel.TaskViewModel$loadTaskData$1(this));
        return;
    }

    public final int getPageNum()
    {
        return this.a;
    }

    public final int getPageSize()
    {
        return this.b;
    }

    public final void setPageNum(int p1)
    {
        this.a = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.b = p1;
        return;
    }
}
