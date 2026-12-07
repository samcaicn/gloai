package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$2(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskEntity p15)
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----数据恢复到------");
        if (p15 == null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "22")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "23")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "24")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "29")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "30"))))))) {
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_40 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p15, "it");
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.c0(v0_40, p15);
            }
        } else {
            if ((com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.L(this.a)) && ((kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "15")) && (kotlin.jvm.internal.Intrinsics.areEqual(p15.getIsCondition(), "1")))) {
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.T(this.a, 0);
                if (p15.getTui().getAiGenerateStatus() == 2) {
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this.a)) {
                        this.a.a1(p15, this.a);
                        return;
                    }
                    return;
                }
            }
            String v8_22 = com.yunke.util.GsonUtils.a.d(p15);
            String v11_3 = new StringBuilder();
            v11_3.append("-----数据恢复到------");
            v11_3.append(v8_22);
            v0_0.c(v11_3.toString());
            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.g0(this.a, p15);
            int v1_25 = p15.getTaskType();
            if (v1_25 == 0) {
                v0_0.c("----默认---");
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.V(this.a, p15);
            } else {
                String v8_23 = v1_25.hashCode();
                if (v8_23 == 1629) {
                    if (v1_25.equals("30")) {
                        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.o0(this.a, p15);
                    }
                } else {
                    if (v8_23 == 1634) {
                        if (!v1_25.equals("35")) {
                        }
                    } else {
                        switch (v8_23) {
                            case 49:
                                if (v1_25.equals("1")) {
                                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.Z(this.a, p15);
                                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.b0(this.a, p15);
                                }
                            case 50:
                                if (v1_25.equals("2")) {
                                }
                                break;
                            case 51:
                                if (v1_25.equals("3")) {
                                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.S(this.a, p15);
                                }
                                break;
                            case 52:
                                if (v1_25.equals("4")) {
                                }
                                break;
                            case 53:
                                if (v1_25.equals("5")) {
                                }
                                break;
                            default:
                                switch (v8_23) {
                                    case 1572:
                                        if (v1_25.equals("15")) {
                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_15 = p15.getIsCondition();
                                            if (v0_15 != null) {
                                                switch (v0_15.hashCode()) {
                                                    case 49:
                                                        if (v0_15.equals("1")) {
                                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.n0(this.a);
                                                        }
                                                        break;
                                                    case 50:
                                                        if (v0_15.equals("2")) {
                                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.e0(this.a, p15);
                                                        }
                                                        break;
                                                    case 51:
                                                        if (v0_15.equals("3")) {
                                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.i0(this.a);
                                                        }
                                                        break;
                                                    default:
                                                }
                                            }
                                        }
                                        break;
                                    case 1573:
                                        if (!v1_25.equals("16")) {
                                        }
                                        break;
                                    case 1574:
                                        if (v1_25.equals("17")) {
                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.j0(this.a, p15);
                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_4 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(this.a);
                                            int v1_2 = p15.getTaskKey();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "it.taskKey");
                                            v0_4.t(v1_2);
                                        }
                                        break;
                                    case 1575:
                                        if (v1_25.equals("18")) {
                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.W(this.a, p15);
                                        }
                                        break;
                                    case 1576:
                                        if (v1_25.equals("19")) {
                                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.X(this.a, p15);
                                        }
                                        break;
                                    default:
                                        switch (v8_23) {
                                            case 1599:
                                                if (v1_25.equals("21")) {
                                                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.p0(this.a, p15);
                                                }
                                                break;
                                            case 1600:
                                                if (v1_25.equals("22")) {
                                                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.h0(this.a, p15);
                                                }
                                                break;
                                            case 1601:
                                                if (v1_25.equals("23")) {
                                                }
                                                break;
                                            case 1602:
                                                if (v1_25.equals("24")) {
                                                }
                                                break;
                                            case 1603:
                                                if (v1_25.equals("25")) {
                                                }
                                                break;
                                            case 1604:
                                                if (v1_25.equals("26")) {
                                                }
                                                break;
                                            case 1605:
                                                if (v1_25.equals("27")) {
                                                }
                                                break;
                                            case 1606:
                                                if (v1_25.equals("28")) {
                                                }
                                                break;
                                            case 1607:
                                                if (v1_25.equals("29")) {
                                                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.a0(this.a, p15);
                                                }
                                                break;
                                            default:
                                                switch (v8_23) {
                                                    case 1660:
                                                        if (v1_25.equals("40")) {
                                                        }
                                                        break;
                                                    case 1661:
                                                        if (v1_25.equals("41")) {
                                                        }
                                                        break;
                                                    case 1662:
                                                        if (v1_25.equals("42")) {
                                                        }
                                                        break;
                                                    case 1663:
                                                        if (v1_25.equals("43")) {
                                                        }
                                                        break;
                                                    default:
                                                }
                                        }
                                        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.k0(this.a, p15);
                                }
                        }
                        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.Y(this.a, p15);
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskType(), "35")) {
                        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_7 = p15.getTaskTypeQ();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "it.taskTypeQ");
                        if ((v0_7.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p15.getTaskTypeQ(), "5"))) {
                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.e0(this.a, p15);
                            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.d0(this.a, p15);
                        }
                    }
                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.m0(this.a, p15);
                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.l0(this.a, p15);
                }
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
