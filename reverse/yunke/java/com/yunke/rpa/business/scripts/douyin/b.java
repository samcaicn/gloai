package com.yunke.rpa.business.scripts.douyin;
public final class b {
    public final java.util.List a;

    public b()
    {
        this.a = kotlin.collections.o.m(new String[] {"和粉丝聊两句呗", "活动暂不满足展示要求，已自动隐藏", "为你点赞了, 查看资料卡"}));
        return;
    }

    public static final Object a(com.yunke.rpa.business.scripts.douyin.b p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeNoMarginSheetBaseDialog$1 v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeNoMarginSheetBaseDialog$1)) {
            v0_1 = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeNoMarginSheetBaseDialog$1(p5, p6);
        } else {
            v0_1 = ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeNoMarginSheetBaseDialog$1) p6);
            long v1_6 = ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeNoMarginSheetBaseDialog$1) p6).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeNoMarginSheetBaseDialog$1) p6).label = (v1_6 - -2147483648);
            }
        }
        Object v5_1 = v0_1.result;
        timber.log.Timber$a v6_1 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = v0_1.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(v5_1);
                Object v5_3 = com.yunke.rpa.util.By.a.x("我知道了");
                v0_1.label = 1;
                v5_1 = v5_3.v(200, v0_1);
                if (v5_1 != v6_1) {
                    Object v5_4 = ((com.yunke.rpa.model.UiObject) v5_1);
                    if (v5_4 != null) {
                        com.yunke.rpa.util.By.a.d(v5_4.unwrap());
                        Object[] v3_3 = new Object[0];
                        timber.log.Timber.a.a("点击 我知道了", v3_3);
                        v0_1.label = 2;
                        if (kotlinx.coroutines.DelayKt.b(1000, v0_1) == v6_1) {
                            return v6_1;
                        }
                    }
                } else {
                    return v6_1;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(v5_1);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(v5_1);
                    }
                }
            }
        } catch (Object v5_10) {
            timber.log.Timber.a.s(v5_10);
        }
        return kotlin.l.a;
    }

    public static final Object b(com.yunke.rpa.business.scripts.douyin.b p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeRoomCenterDialog$1 v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeRoomCenterDialog$1)) {
            v0_1 = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeRoomCenterDialog$1(p5, p6);
        } else {
            v0_1 = ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeRoomCenterDialog$1) p6);
            long v1_6 = ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeRoomCenterDialog$1) p6).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeRoomCenterDialog$1) p6).label = (v1_6 - -2147483648);
            }
        }
        Object v5_1 = v0_1.result;
        timber.log.Timber$a v6_1 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = v0_1.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(v5_1);
                Object v5_3 = com.yunke.rpa.util.By.a.x("我知道了");
                v0_1.label = 1;
                v5_1 = v5_3.v(200, v0_1);
                if (v5_1 != v6_1) {
                    Object v5_4 = ((com.yunke.rpa.model.UiObject) v5_1);
                    if (v5_4 != null) {
                        com.yunke.rpa.util.By.a.d(v5_4.unwrap());
                        Object[] v3_3 = new Object[0];
                        timber.log.Timber.a.a("点击 我知道了", v3_3);
                        v0_1.label = 2;
                        if (kotlinx.coroutines.DelayKt.b(1000, v0_1) == v6_1) {
                            return v6_1;
                        }
                    }
                } else {
                    return v6_1;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(v5_1);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(v5_1);
                    }
                }
            }
        } catch (Object v5_10) {
            timber.log.Timber.a.s(v5_10);
        }
        return kotlin.l.a;
    }

    public static final Object c(com.yunke.rpa.business.scripts.douyin.b p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeTestLiveDialog$1 v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeTestLiveDialog$1)) {
            v0_1 = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeTestLiveDialog$1(p5, p6);
        } else {
            v0_1 = ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeTestLiveDialog$1) p6);
            long v1_6 = ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeTestLiveDialog$1) p6).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$closeTestLiveDialog$1) p6).label = (v1_6 - -2147483648);
            }
        }
        Object v5_1 = v0_1.result;
        timber.log.Timber$a v6_1 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = v0_1.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(v5_1);
                Object v5_3 = com.yunke.rpa.util.By.a.x("稍后再试");
                v0_1.label = 1;
                v5_1 = v5_3.v(200, v0_1);
                if (v5_1 != v6_1) {
                    Object v5_4 = ((com.yunke.rpa.model.UiObject) v5_1);
                    if (v5_4 != null) {
                        com.yunke.rpa.util.By.a.d(v5_4.unwrap());
                        Object[] v3_3 = new Object[0];
                        timber.log.Timber.a.a("点击 稍后再试", v3_3);
                        v0_1.label = 2;
                        if (kotlinx.coroutines.DelayKt.b(1000, v0_1) == v6_1) {
                            return v6_1;
                        }
                    }
                } else {
                    return v6_1;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(v5_1);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(v5_1);
                    }
                }
            }
        } catch (Object v5_10) {
            timber.log.Timber.a.s(v5_10);
        }
        return kotlin.l.a;
    }
}
