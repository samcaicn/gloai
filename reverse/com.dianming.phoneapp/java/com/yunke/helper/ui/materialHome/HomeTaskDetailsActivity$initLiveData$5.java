package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$5(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p7)
    {
        int v0_4 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v2 = 0;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        String v4_0;
        boolean v3_8 = "";
        if (p7 == null) {
            v4_0 = "";
        } else {
            v4_0 = p7;
        }
        v0_4.tvStatus.setText(v4_0);
        int v0_3 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        if (p7 != null) {
            v3_8 = p7;
        }
        v0_3.tvStatusType.setText(v3_8);
        if (p7 != null) {
            boolean v3_9 = p7.hashCode();
            if (v3_9 == 23777272) {
                if (!p7.equals("已停止")) {
                    boolean v3_13;
                    com.lihang.ShadowLayout v7_25 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(this.a).o().getValue());
                    if (v7_25 == null) {
                        v3_13 = 0;
                    } else {
                        v3_13 = v7_25.getTaskTypeQ();
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_13, "6")) && (kotlin.jvm.internal.Intrinsics.areEqual(v7_25.getTaskType(), "2"))) {
                        boolean v3_17 = v7_25.getConditionContents();
                        if ((!v3_17) || (v3_17.isEmpty())) {
                            com.lihang.ShadowLayout v7_13 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
                            if (v7_13 != null) {
                                v2 = v7_13;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.slBtn.setVisibility(4);
                            return;
                        }
                    }
                    boolean v3_19;
                    if (v7_25 == null) {
                        v3_19 = 0;
                    } else {
                        v3_19 = v7_25.getTaskType();
                    }
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_19, "3")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_25.getTaskStatus(), "3")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_25.getDoStatus(), "3")))) {
                        boolean v3_0;
                        if (v7_25 == null) {
                            v3_0 = 0;
                        } else {
                            v3_0 = v7_25.getTaskType();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "18")) {
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v7_25.getTaskStatus(), "3")) || (kotlin.jvm.internal.Intrinsics.areEqual(v7_25.getDoStatus(), "3"))) {
                                com.lihang.ShadowLayout v7_7 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
                                if (v7_7 != null) {
                                    v2 = v7_7;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v2.slBtn.setVisibility(4);
                                return;
                            }
                        } else {
                            boolean v3_2;
                            if (v7_25 == null) {
                                v3_2 = 0;
                            } else {
                                v3_2 = v7_25.getTaskType();
                            }
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2, "19")) {
                            } else {
                                boolean v3_4;
                                if (v7_25 == null) {
                                    v3_4 = 0;
                                } else {
                                    v3_4 = v7_25.getTaskType();
                                }
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_4, "21")) {
                                }
                            }
                        }
                        com.lihang.ShadowLayout v7_4 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
                        if (v7_4 != null) {
                            v2 = v7_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.slBtn.setVisibility(0);
                        return;
                    } else {
                        com.lihang.ShadowLayout v7_10 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
                        if (v7_10 != null) {
                            v2 = v7_10;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.slBtn.setVisibility(4);
                        return;
                    }
                }
            } else {
                if (v3_9 == 23845801) {
                    if (!p7.equals("已失效")) {
                    }
                } else {
                    if ((v3_9 != 26156917) || (!p7.equals("未开始"))) {
                    }
                }
            }
            com.lihang.ShadowLayout v7_19 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
            if (v7_19 != null) {
                v2 = v7_19;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.slBtn.setVisibility(4);
            return;
        }
    }
}
