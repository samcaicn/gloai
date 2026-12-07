package com.yunke.helper.script.gongzhonghao;
public final class GZHSocialMediaScriptKt {

    public static final synthetic Object access$isArticleDetailPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.isArticleDetailPage(p0);
    }

    public static final synthetic Object access$isDiscoverPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.isDiscoverPage(p0);
    }

    public static final synthetic Object access$isGZHDetailPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.isGZHDetailPage(p0);
    }

    public static final synthetic Object access$isSearchPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.isSearchPage(p0);
    }

    private static final Object isArticleDetailPage(kotlin.coroutines.Continuation p9)
    {
        IllegalStateException v0_2;
        if (!(p9 instanceof com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$a)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$a(p9);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$a) p9);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$a) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$a) p9).c = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.c;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("赞").w0(1);
            v0_2.c = 1;
            v9_1 = v9_5.l0(300, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_6 = ((com.yunke.rpa.uni.UiObject) v9_1);
                com.yunke.rpa.uni.BySelector v2_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("在看").w0(1);
                v0_2.a = v9_6;
                v0_2.c = 2;
                IllegalStateException v0_3 = v2_5.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v9_6;
                    v9_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        if ((v0_4 == null) && (((com.yunke.rpa.uni.UiObject) v9_1) == null)) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    private static final Object isDiscoverPage(kotlin.coroutines.Continuation p9)
    {
        IllegalStateException v0_2;
        if (!(p9 instanceof com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$b)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$b(p9);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$b) p9);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$b) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$b) p9).c = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.c;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_5 = com.yunke.rpa.api.By.a.q("TextView").n0("发现").w0(1);
            v0_2.c = 1;
            v9_1 = v9_5.l0(300, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_6 = ((com.yunke.rpa.uni.UiObject) v9_1);
                com.yunke.rpa.uni.BySelector v2_6 = com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout").v("搜索").w0(1);
                v0_2.a = v9_6;
                v0_2.c = 2;
                IllegalStateException v0_3 = v2_6.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v9_6;
                    v9_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v9_1) == null)) {
            v6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6);
    }

    private static final Object isGZHDetailPage(kotlin.coroutines.Continuation p9)
    {
        IllegalStateException v0_2;
        if (!(p9 instanceof com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$c)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$c(p9);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$c) p9);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$c) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$c) p9).c = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.c;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("搜索").w0(1);
            v0_2.c = 1;
            v9_1 = v9_5.l0(300, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_6 = ((com.yunke.rpa.uni.UiObject) v9_1);
                com.yunke.rpa.uni.BySelector v2_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                v0_2.a = v9_6;
                v0_2.c = 2;
                IllegalStateException v0_3 = v2_5.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v9_6;
                    v9_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        if ((v0_4 == null) && (((com.yunke.rpa.uni.UiObject) v9_1) == null)) {
            v6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6);
    }

    private static final Object isSearchPage(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$d)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$d(p6);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$d) p6);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$d) p6).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt$d) p6).b = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.b;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            Boolean v6_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
            v0_2.b = 1;
            v6_1 = v6_4.l0(300, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v6_1) == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public static final Object startGZHSocialMediaScript(String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScript.a.a(p1, p2, p3);
    }

    public static synthetic Object startGZHSocialMediaScript$default(String p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 0;
        }
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.startGZHSocialMediaScript(p0, p1, p2);
    }
}
