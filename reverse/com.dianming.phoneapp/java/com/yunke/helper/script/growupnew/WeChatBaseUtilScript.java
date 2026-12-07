package com.yunke.helper.script.growupnew;
public final class WeChatBaseUtilScript {
    public static final com.yunke.helper.script.growupnew.WeChatBaseUtilScript a;
    public static final int b;

    static WeChatBaseUtilScript()
    {
        com.yunke.helper.script.growupnew.WeChatBaseUtilScript.a = new com.yunke.helper.script.growupnew.WeChatBaseUtilScript();
        return;
    }

    private WeChatBaseUtilScript()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.WeChatBaseUtilScript$a)) {
            v0_3 = new com.yunke.helper.script.growupnew.WeChatBaseUtilScript$a(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WeChatBaseUtilScript$a) p7);
            int v1_3 = ((com.yunke.helper.script.growupnew.WeChatBaseUtilScript$a) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatBaseUtilScript$a) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        boolean v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            Object v0_8;
            java.util.Iterator v7_9 = v7_8.iterator();
            if (v7_9.hasNext()) {
                v0_8 = v7_9.next();
                if (v7_9.hasNext()) {
                    int v2_6 = ((com.yunke.rpa.uni.UiObject) v0_8).l().bottom;
                    do {
                        boolean v3_2 = v7_9.next();
                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v3_2).l().bottom;
                        if (v2_6 < v4_4) {
                            v0_8 = v3_2;
                            v2_6 = v4_4;
                        }
                    } while(v7_9.hasNext());
                }
            } else {
                v0_8 = 0;
            }
            Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_8);
            if (v0_9 != null) {
                return v0_9;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object b(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.growupnew.WeChatBaseUtilScript$b)) {
            v0_3 = new com.yunke.helper.script.growupnew.WeChatBaseUtilScript$b(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WeChatBaseUtilScript$b) p12);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.growupnew.WeChatBaseUtilScript$b) p12).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatBaseUtilScript$b) p12).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WeChatBaseUtilScript$b v4 = v0_3;
        Boolean v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入发现页面");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入发现页面");
            Boolean v12_9 = com.yunke.rpa.api.By.a.q("TextView").n0("发现").w0(1);
            v4.c = 1;
            v12_1 = v12_9.l0(1000, v4);
            if (v12_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_7 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }
}
