package com.yunke.helper.script.bilibili;
public final class BiliBiliSocialMediaScriptKt {

    public static final synthetic Object access$hasContentTypeTab(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.hasContentTypeTab(p0);
    }

    public static final synthetic Object access$isContentDetailPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.isContentDetailPage(p0);
    }

    public static final synthetic Object access$isMinePage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.isMinePage(p0);
    }

    public static final synthetic Object access$isSearchPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.isSearchPage(p0);
    }

    public static final synthetic Object access$isUserProfilePage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.isUserProfilePage(p0);
    }

    private static final Object hasContentTypeTab(kotlin.coroutines.Continuation p6)
    {
        int v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$a)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$a(p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$a) p6);
            com.yunke.rpa.uni.BySelector v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$a) p6).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$a) p6).b = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1 = v0_2.a;
        com.yunke.rpa.uni.BySelector v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.b;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            Boolean v6_4 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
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
        Boolean v6_7 = ((com.yunke.rpa.uni.UiObject) v6_1);
        if (v6_7 != null) {
            com.yunke.rpa.uni.BySelector v1_3 = com.yunke.rpa.api.By.a;
            if ((v6_7.N(v1_3.R0("视频").w0(1)) == null) && (v6_7.N(v1_3.R0("图文").w0(1)) == null)) {
                v3_0 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private static final Object isContentDetailPage(kotlin.coroutines.Continuation p10)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p10 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$b)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$b(p10);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$b) p10);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$b) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$b) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v1_3;
        com.yunke.rpa.uni.UiObject v0_4;
        com.yunke.rpa.uni.UiObject v2_8;
        Boolean v10_1 = v0_2.c;
        com.yunke.rpa.uni.UiObject v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.d;
        int v8 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_5 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("点赞").w0(1);
            v0_2.d = 1;
            v10_1 = v10_5.l0(300, v0_2);
            if (v10_1 != v1_1) {
                Boolean v10_6 = ((com.yunke.rpa.uni.UiObject) v10_1);
                com.yunke.rpa.uni.UiObject v2_5 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("收藏").w0(1);
                v0_2.a = v10_6;
                v0_2.d = 2;
                com.yunke.rpa.uni.UiObject v2_6 = v2_5.l0(300, v0_2);
                if (v2_6 != v1_1) {
                    v2_8 = v10_6;
                    v10_1 = v2_6;
                    Boolean v10_7 = ((com.yunke.rpa.uni.UiObject) v10_1);
                    com.yunke.rpa.uni.BySelector v3_6 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("评论").w0(1);
                    v0_2.a = v2_8;
                    v0_2.b = v10_7;
                    v0_2.d = 3;
                    com.yunke.rpa.uni.UiObject v0_3 = v3_6.l0(300, v0_2);
                    if (v0_3 != v1_1) {
                        v1_3 = v10_7;
                        v10_1 = v0_3;
                        v0_4 = v2_8;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_8 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                        v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        if ((v0_4 == null) && ((v1_3 == null) && (((com.yunke.rpa.uni.UiObject) v10_1) == null))) {
            v8 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    private static final Object isMinePage(kotlin.coroutines.Continuation p11)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p11 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$c)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$c(p11);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$c) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$c) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$c) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v1_3;
        com.yunke.rpa.uni.UiObject v0_4;
        com.yunke.rpa.uni.UiObject v2_7;
        Boolean v11_1 = v0_2.c;
        com.yunke.rpa.uni.UiObject v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.d;
        int v8 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("手机号登录/注册").w0(1);
            v0_2.d = 1;
            v11_1 = v11_5.l0(300, v0_2);
            if (v11_1 != v1_1) {
                Boolean v11_6 = ((com.yunke.rpa.uni.UiObject) v11_1);
                com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/nick_name").w0(1);
                v0_2.a = v11_6;
                v0_2.d = 2;
                com.yunke.rpa.uni.UiObject v2_5 = v2_4.l0(300, v0_2);
                if (v2_5 != v1_1) {
                    v2_7 = v11_6;
                    v11_1 = v2_5;
                    Boolean v11_7 = ((com.yunke.rpa.uni.UiObject) v11_1);
                    com.yunke.rpa.uni.BySelector v3_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("点击设置昵称").w0(1);
                    v0_2.a = v2_7;
                    v0_2.b = v11_7;
                    v0_2.d = 3;
                    com.yunke.rpa.uni.UiObject v0_3 = v3_4.l0(300, v0_2);
                    if (v0_3 != v1_1) {
                        v1_3 = v11_7;
                        v11_1 = v0_3;
                        v0_4 = v2_7;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_7 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                        v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        if ((v0_4 == null) && ((v1_3 == null) && (((com.yunke.rpa.uni.UiObject) v11_1) == null))) {
            v8 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    private static final Object isSearchPage(kotlin.coroutines.Continuation p9)
    {
        IllegalStateException v0_2;
        if (!(p9 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$d)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$d(p9);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$d) p9);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$d) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$d) p9).c = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.c;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
            v0_2.c = 1;
            v9_1 = v9_4.l0(300, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                com.yunke.rpa.uni.BySelector v2_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                v0_2.a = v9_5;
                v0_2.c = 2;
                IllegalStateException v0_3 = v2_5.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v9_5;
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

    private static final Object isUserProfilePage(kotlin.coroutines.Continuation p9)
    {
        IllegalStateException v0_2;
        if (!(p9 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$e)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$e(p9);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$e) p9);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$e) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$e) p9).c = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.c;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_5 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("主页").w0(1);
            v0_2.c = 1;
            v9_1 = v9_5.l0(300, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_6 = ((com.yunke.rpa.uni.UiObject) v9_1);
                com.yunke.rpa.uni.BySelector v2_5 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("投稿").w0(1);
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
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v9_1) == null)) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public static final Object startBiliBiliSocialMediaScript(String p4, com.yunke.repository.db.table.AppInstanceModel p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$f v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$f)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$f(p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$f) p6);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$f) p6).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt$f) p6).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (!android.text.TextUtils.isEmpty(p4)) {
                com.yunke.helper.newScript.core.ScriptResult v6_4 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript(p4, p5);
                v0_2.b = 1;
                v6_1 = v6_4.n(v0_2);
                if (v6_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return "失败";
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v6_1).a();
    }

    public static synthetic Object startBiliBiliSocialMediaScript$default(String p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 0;
        }
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.startBiliBiliSocialMediaScript(p0, p1, p2);
    }
}
