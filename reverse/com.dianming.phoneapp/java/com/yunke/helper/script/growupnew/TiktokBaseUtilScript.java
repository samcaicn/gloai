package com.yunke.helper.script.growupnew;
public final class TiktokBaseUtilScript {
    public static final com.yunke.helper.script.growupnew.TiktokBaseUtilScript a;
    private static long b;
    public static final int c;

    static TiktokBaseUtilScript()
    {
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a = new com.yunke.helper.script.growupnew.TiktokBaseUtilScript();
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript.c = 8;
        return;
    }

    private TiktokBaseUtilScript()
    {
        return;
    }

    public final Object a(String p7, kotlin.coroutines.Continuation p8)
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - com.yunke.helper.script.growupnew.TiktokBaseUtilScript.b) > 1000) {
            com.yunke.helper.script.growupnew.TiktokBaseUtilScript.b = v0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object b(String p7, java.util.List p8, kotlin.coroutines.Continuation p9)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Iterator v8_1 = p8.iterator();
            String v0 = p7;
            while (v8_1.hasNext()) {
                v0 = kotlin.text.StringsKt.replace$default(v0, ((String) v8_1.next()), "", 0, 4, 0);
            }
            return v0;
        } else {
            return "";
        }
    }

    public final Object c(kotlin.coroutines.Continuation p4)
    {
        com.blankj.utilcode.util.g1.c();
        kotlin.Unit v4_3 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("checkVideo scroll=");
        v1_1.append(v4_3);
        com.yunke.util.j.a(v0_2, v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final Object d(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript$a v0_2;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.TiktokBaseUtilScript$a)) {
            v0_2 = new com.yunke.helper.script.growupnew.TiktokBaseUtilScript$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript$a) p7);
            Object v1_2 = ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object e(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.growupnew.TiktokBaseUtilScript$b)) {
            v0_3 = new com.yunke.helper.script.growupnew.TiktokBaseUtilScript$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript$b) p13);
            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_6 = ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript$b) p13).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript$b) p13).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v11;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_11;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript$b v4 = v0_3;
        Boolean v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入首页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入首页");
            Boolean v13_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页").v("首页，按钮").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_10.l0(1000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_10 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_10 != null) {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 2, 0) != v0_1) {
                        v1_11 = v11;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_11.d(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_8 = ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_8;
            } else {
                if (v1_1 == 2) {
                    v1_11 = ((com.yunke.helper.script.growupnew.TiktokBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }
}
