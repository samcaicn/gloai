package com.yunke.live.data;
public final class LiveRepository {
    public final kotlin.c a;

    public LiveRepository()
    {
        this.a = kotlin.d.a(com.yunke.live.data.LiveRepository$liveApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.live.data.b a(com.yunke.live.data.LiveRepository p0)
    {
        return p0.c();
    }

    public final Object b(kotlin.coroutines.c p10)
    {
        Object[] v0_2;
        if (!(p10 instanceof com.yunke.live.data.LiveRepository$checkLoginStatus$1)) {
            v0_2 = new com.yunke.live.data.LiveRepository$checkLoginStatus$1(this, p10);
        } else {
            v0_2 = ((com.yunke.live.data.LiveRepository$checkLoginStatus$1) p10);
            String v1_3 = ((com.yunke.live.data.LiveRepository$checkLoginStatus$1) p10).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.data.LiveRepository$checkLoginStatus$1) p10).label = (v1_3 - -2147483648);
            }
        }
        com.yunke.live.data.LiveRepository$checkLoginStatus$3 v10_1 = v0_2.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        boolean v2_0 = v0_2.label;
        int v5 = 0;
        try {
            if (!v2_0) {
                kotlin.e.b(v10_1);
                com.yunke.live.data.LiveRepository$checkLoginStatus$3 v10_2 = kotlinx.coroutines.x0.b();
                boolean v2_2 = new com.yunke.live.data.LiveRepository$checkLoginStatus$2(this, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v10_2, v2_2, v0_2) != v1_1) {
                    v5 = 1;
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 == 1) {
                    kotlin.e.b(v10_1);
                } else {
                    if (v2_0 != 2) {
                        boolean v9_8 = new IllegalStateException;
                        v9_8("call to \'resume\' before \'invoke\' with coroutine");
                        throw v9_8;
                    } else {
                        kotlin.e.b(v10_1);
                    }
                }
            }
        } catch (boolean v9_3) {
            boolean v2_3 = v9_3.getCode();
            Object[] v7_1 = new StringBuilder();
            v7_1.append("登录态检查失败 code=");
            v7_1.append(v2_3);
            Object[] v7_2 = new Object[0];
            timber.log.Timber.a.t(v9_3, v7_1.toString(), v7_2);
            com.yunke.live.data.LiveRepository$checkLoginStatus$3 v10_5 = j2.a.a;
            if (!v10_5.g(v9_3.getCode())) {
                if (!v10_5.f(v9_3.getCode())) {
                }
            } else {
                boolean v9_6 = kotlinx.coroutines.x0.b();
                com.yunke.live.data.LiveRepository$checkLoginStatus$3 v10_7 = new com.yunke.live.data.LiveRepository$checkLoginStatus$3(0);
                v0_2.label = 2;
                if (kotlinx.coroutines.g.e(v9_6, v10_7, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } catch (boolean v9_2) {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.t(v9_2, "登录态检查异常", v0_3);
        }
        return d4.a.a(v5);
    }

    public final com.yunke.live.data.b c()
    {
        return ((com.yunke.live.data.b) this.a.getValue());
    }

    public final Object d(String p6, kotlin.coroutines.c p7)
    {
        com.yunke.live.data.LiveRepository$startRoom$1 v0_2;
        if (!(p7 instanceof com.yunke.live.data.LiveRepository$startRoom$1)) {
            v0_2 = new com.yunke.live.data.LiveRepository$startRoom$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.data.LiveRepository$startRoom$1) p7);
            Object v1_2 = ((com.yunke.live.data.LiveRepository$startRoom$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.data.LiveRepository$startRoom$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.data.LiveRepository$startRoom$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlinx.coroutines.h0 v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.live.data.LiveRepository$startRoom$2 v2_2 = new com.yunke.live.data.LiveRepository$startRoom$2(this, p6, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v7_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }

    public final Object e(String p6, kotlin.coroutines.c p7)
    {
        com.yunke.live.data.LiveRepository$stopRoom$1 v0_2;
        if (!(p7 instanceof com.yunke.live.data.LiveRepository$stopRoom$1)) {
            v0_2 = new com.yunke.live.data.LiveRepository$stopRoom$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.data.LiveRepository$stopRoom$1) p7);
            Object v1_2 = ((com.yunke.live.data.LiveRepository$stopRoom$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.data.LiveRepository$stopRoom$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.data.LiveRepository$stopRoom$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlinx.coroutines.h0 v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.live.data.LiveRepository$stopRoom$2 v2_2 = new com.yunke.live.data.LiveRepository$stopRoom$2(this, p6, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v7_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }

    public final Object f(com.yunke.live.model.response.EndLive p6, kotlin.coroutines.c p7)
    {
        com.yunke.live.data.LiveRepository$uploadEndLive$1 v0_2;
        if (!(p7 instanceof com.yunke.live.data.LiveRepository$uploadEndLive$1)) {
            v0_2 = new com.yunke.live.data.LiveRepository$uploadEndLive$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.data.LiveRepository$uploadEndLive$1) p7);
            Object v1_2 = ((com.yunke.live.data.LiveRepository$uploadEndLive$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.data.LiveRepository$uploadEndLive$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.data.LiveRepository$uploadEndLive$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                int v4_1 = new Object[0];
                timber.log.Timber.a.a("uploadEndLive", v4_1);
                kotlinx.coroutines.h0 v7_3 = kotlinx.coroutines.x0.b();
                com.yunke.live.data.LiveRepository$uploadEndLive$2 v2_3 = new com.yunke.live.data.LiveRepository$uploadEndLive$2(this, p6, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v7_3, v2_3, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }

    public final Object g(String p6, int p7, kotlin.coroutines.c p8)
    {
        com.yunke.live.data.LiveRepository$uploadEndTask$1 v0_2;
        if (!(p8 instanceof com.yunke.live.data.LiveRepository$uploadEndTask$1)) {
            v0_2 = new com.yunke.live.data.LiveRepository$uploadEndTask$1(this, p8);
        } else {
            v0_2 = ((com.yunke.live.data.LiveRepository$uploadEndTask$1) p8);
            Object v1_2 = ((com.yunke.live.data.LiveRepository$uploadEndTask$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.data.LiveRepository$uploadEndTask$1) p8).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.data.LiveRepository$uploadEndTask$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v8_1);
                kotlinx.coroutines.h0 v8_2 = kotlinx.coroutines.x0.b();
                com.yunke.live.data.LiveRepository$uploadEndTask$2 v2_2 = new com.yunke.live.data.LiveRepository$uploadEndTask$2(this, p6, p7, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v8_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(v8_1);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }
}
