package com.yunke.helper.script;
public final class LanTuSettingsManager {
    public static final com.yunke.helper.script.LanTuSettingsManager a;
    private static java.util.Map b;
    public static final int c;

    static LanTuSettingsManager()
    {
        com.yunke.helper.script.LanTuSettingsManager.a = new com.yunke.helper.script.LanTuSettingsManager();
        com.yunke.helper.script.LanTuSettingsManager.b = kotlin.collections.MapsKt.emptyMap();
        com.yunke.helper.script.LanTuSettingsManager.c = 8;
        return;
    }

    private LanTuSettingsManager()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.LanTuSettingsManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f(p1);
    }

    public static final synthetic void b(java.util.Map p0)
    {
        com.yunke.helper.script.LanTuSettingsManager.b = p0;
        return;
    }

    private final Object f(kotlin.coroutines.Continuation p4)
    {
        Object v0_2 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p4), 1);
        v0_2.initCancellability();
        Object v1_3 = com.yunke.common.net.d.H().k();
        v1_3.enqueue(new com.yunke.helper.script.LanTuSettingsManager$getLtSettingInternal$2$1(v0_2));
        v0_2.invokeOnCancellation(new com.yunke.helper.script.LanTuSettingsManager$b(v1_3));
        Object v0_1 = v0_2.getResult();
        if (v0_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p4);
        }
        return v0_1;
    }

    public final void c()
    {
        com.yunke.helper.script.LanTuSettingsManager.b = kotlin.collections.MapsKt.emptyMap();
        return;
    }

    public final java.util.Map d()
    {
        return kotlin.collections.MapsKt.toMap(com.yunke.helper.script.LanTuSettingsManager.b);
    }

    public final Object e(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.LanTuSettingsManager v2_0;
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.LanTuSettingsManager$a)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.LanTuSettingsManager$a(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.LanTuSettingsManager$a) p19);
            com.yunke.helper.script.LanTuSettingsManager v2_2 = ((com.yunke.helper.script.LanTuSettingsManager$a) p19).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.LanTuSettingsManager$a) p19).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        StringBuilder v19_1;
        int v12_0;
        int v4_0;
        int v12_1;
        long v10;
        com.yunke.helper.script.LanTuSettingsManager v13_0;
        String v16;
        int v4_2;
        Exception v0_1 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_1.g;
        StringBuilder v6_4 = 0;
        String v9_2 = 1;
        try {
            if (v4_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_1);
                if (com.yunke.common.net.PrivateDomainAddress.a.g()) {
                    v10 = 2000;
                    v13_0 = v2_0;
                    v4_2 = 0;
                    v12_1 = 3;
                    if (v4_2 > v12_1) {
                        StringBuilder v19_2 = v6_4;
                        Exception v0_25 = new StringBuilder();
                        v0_25.append("岚图设置获取失败，已重试");
                        v0_25.append(v12_1);
                        v0_25.append("次");
                        com.yunke.util.j.c("LanTuSettingsManager", v0_25.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_2);
                    } else {
                        Exception v0_28 = (v4_2 + 1);
                        try {
                            long v14_6 = new StringBuilder();
                            v14_6.append("开始获取岚图设置，第");
                            v14_6.append(v0_28);
                            v14_6.append("次尝试");
                            com.yunke.util.j.a("LanTuSettingsManager", v14_6.toString());
                            v1_1.a = v13_0;
                            v1_1.b = v4_2;
                            v1_1.c = v12_1;
                            v1_1.d = v10;
                            v1_1.g = v9_2;
                            v0_1 = v13_0.f(v1_1);
                        } catch (Exception v0_2) {
                            v19_1 = v6_4;
                            v16 = v9_2;
                            v12_0 = v4_2;
                            v4_0 = v12_1;
                            Exception v0_14 = v0_2.getMessage();
                            StringBuilder v6_3 = new StringBuilder();
                            v6_3.append("获取岚图设置异常: ");
                            v6_3.append(v0_14);
                            com.yunke.util.j.c("LanTuSettingsManager", v6_3.toString());
                            if (v12_0 < v4_0) {
                                v1_1.a = v13_0;
                                v1_1.b = v12_0;
                                v1_1.c = v4_0;
                                v1_1.d = v10;
                                v1_1.g = 3;
                                if (kotlinx.coroutines.DelayKt.delay(v10, v1_1) == v3_0) {
                                }
                            } else {
                                v6_4 = v19_1;
                                v12_1 = v4_0;
                                v9_2 = v16;
                                v4_2 = (v12_0 + 1);
                            }
                        }
                        if (v0_1 != v3_0) {
                            v12_0 = v4_2;
                            v4_0 = v12_1;
                            if (!((Boolean) v0_1).booleanValue()) {
                                if (v12_0 < v4_0) {
                                    Exception v0_5 = (v12_0 + 1);
                                    long v14_2 = (v10 / ((long) 1000));
                                    v19_1 = v6_4;
                                    try {
                                        StringBuilder v6_1 = new StringBuilder();
                                        v16 = v9_2;
                                        try {
                                            v6_1.append("第");
                                            v6_1.append(v0_5);
                                            v6_1.append("次获取失败，");
                                            v6_1.append(v14_2);
                                            v6_1.append("秒后重试");
                                            com.yunke.util.j.a("LanTuSettingsManager", v6_1.toString());
                                            v1_1.a = v13_0;
                                            v1_1.b = v12_0;
                                            v1_1.c = v4_0;
                                            v1_1.d = v10;
                                            v1_1.g = 2;
                                        } catch (Exception v0_2) {
                                        }
                                        if (kotlinx.coroutines.DelayKt.delay(v10, v1_1) == v3_0) {
                                        }
                                    } catch (Exception v0_2) {
                                        v16 = v9_2;
                                    }
                                } else {
                                    v19_1 = v6_4;
                                    v16 = v9_2;
                                }
                            } else {
                                Exception v0_11 = com.yunke.helper.script.LanTuSettingsManager.b.size();
                                long v14_4 = new StringBuilder();
                                v14_4.append("岚图设置获取成功，变量数量: ");
                                v14_4.append(v0_11);
                                com.yunke.util.j.a("LanTuSettingsManager", v14_4.toString());
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_2);
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a("LanTuSettingsManager", "当前不是岚图环境，跳过获取设置");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v4_1 == 1) {
                    v10 = v1_1.d;
                    v4_0 = v1_1.c;
                    v12_0 = v1_1.b;
                    v13_0 = ((com.yunke.helper.script.LanTuSettingsManager) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_1 == 2) {
                        v10 = v1_1.d;
                        v4_0 = v1_1.c;
                        v12_0 = v1_1.b;
                        v13_0 = ((com.yunke.helper.script.LanTuSettingsManager) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    } else {
                        if (v4_1 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v10 = v1_1.d;
                            v4_0 = v1_1.c;
                            v12_0 = v1_1.b;
                            v13_0 = ((com.yunke.helper.script.LanTuSettingsManager) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_1);
                        }
                    }
                }
            }
        } catch (Exception v0_2) {
            v19_1 = v6_4;
        }
        return v3_0;
    }

    public final String g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        return ((String) com.yunke.helper.script.LanTuSettingsManager.b.get(p2));
    }

    public final java.util.Map h()
    {
        return com.yunke.helper.script.LanTuSettingsManager.b;
    }

    public final boolean i(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        return com.yunke.helper.script.LanTuSettingsManager.b.containsKey(p2);
    }
}
