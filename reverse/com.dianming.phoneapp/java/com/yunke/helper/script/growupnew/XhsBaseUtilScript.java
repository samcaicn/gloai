package com.yunke.helper.script.growupnew;
public final class XhsBaseUtilScript {
    public static final com.yunke.helper.script.growupnew.XhsBaseUtilScript a;
    public static final int b;

    static XhsBaseUtilScript()
    {
        com.yunke.helper.script.growupnew.XhsBaseUtilScript.a = new com.yunke.helper.script.growupnew.XhsBaseUtilScript();
        return;
    }

    private XhsBaseUtilScript()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.growupnew.XhsBaseUtilScript$a)) {
            v0_3 = new com.yunke.helper.script.growupnew.XhsBaseUtilScript$a(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.XhsBaseUtilScript$a) p12);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.growupnew.XhsBaseUtilScript$a) p12).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XhsBaseUtilScript$a) p12).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XhsBaseUtilScript$a v4 = v0_3;
        Boolean v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入首页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入首页");
            Boolean v12_9 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").v("首页").w0(1);
            v4.c = 1;
            v12_1 = v12_9.l0(1000, v4);
            if (v12_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_7 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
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
