package com.yunke.helper.script.gongzhonghao;
public final class GZHBaseUtilScript {
    public static final com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    private static final java.util.Set c;
    public static final int d;

    static GZHBaseUtilScript()
    {
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript();
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c = new java.util.LinkedHashSet();
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.d = 8;
        return;
    }

    private GZHBaseUtilScript()
    {
        return;
    }

    public static synthetic Object i(com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.h(p1, p2);
    }

    public static synthetic Object k(com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.j(p1, p2);
    }

    public static synthetic Object r(com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript p0, Integer p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = Integer.valueOf(1);
        }
        return p0.q(p1, p2);
    }

    public final void a()
    {
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c.clear();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已清除问答项目查看记录");
        return;
    }

    public final Object b(String p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$a)) {
            v2_1 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$a(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$a) p19);
            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v3_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$a) p19).d;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$a) p19).d = (v3_10 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$a v6 = v2_1;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v3_5;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v3_0;
        Object v1_6 = v6.b;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                Object v1_10 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("赞").w0(1);
                v6.a = this;
                v6.d = 1;
                v1_6 = v1_10.l0(1000, v6);
                if (v1_6 != v2_3) {
                    v3_5 = this;
                    Object v1_11 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v1_11 == null) {
                        Object v1_18 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("在看").w0(1);
                        v6.a = v3_5;
                        v6.d = 4;
                        v1_6 = v1_18.l0(1000, v6);
                        if (v1_6 != v2_3) {
                            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v12_1 = v3_5;
                            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v3_14 = ((com.yunke.rpa.uni.UiObject) v1_6);
                            if (v3_14 == null) {
                            } else {
                                v6.a = v12_1;
                                v6.d = 5;
                                if (com.yunke.rpa.uni.UiObject.w(v3_14, 0, 0, v6, 3, 0) != v2_3) {
                                    v3_0 = v12_1;
                                    v6.a = 0;
                                    v6.d = 6;
                                    if (v3_0.p(1500, v6) != v2_3) {
                                    } else {
                                        return v2_3;
                                    }
                                } else {
                                    return v2_3;
                                }
                            }
                        } else {
                            return v2_3;
                        }
                    } else {
                        v6.a = v3_5;
                        v6.d = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v1_11, 0, 0, v6, 3, 0) != v2_3) {
                            v6.a = v3_5;
                            v6.d = 3;
                            if (v3_5.p(1500, v6) != v2_3) {
                            } else {
                                return v2_3;
                            }
                        } else {
                            return v2_3;
                        }
                    }
                } else {
                    return v2_3;
                }
            case 1:
                v3_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 2:
                v3_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v3_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                v3_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 5:
                v3_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final Object c(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$b)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$b(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$b) p5);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$b) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$b) p5).c = (v1_2 - -2147483648);
            }
        }
        int v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            int v5_5 = com.yunke.rpa.api.By.a.q("android.view.View").v("公众号").w0(1);
            v0_2.c = 1;
            v5_1 = v5_5.l0(1000, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v5_1) != null) {
            return 0;
        } else {
            return "没找到公众号";
        }
    }

    public final Object d(String p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$c)) {
            v2_1 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$c(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$c) p20);
            long v3_23 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$c) p20).e;
            if ((v3_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$c) p20).e = (v3_23 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$c v6 = v2_1;
        Object v1_20;
        Object v1_11;
        long v3_10;
        Object v1_36;
        int v4_0;
        long v3_0;
        int v9_1;
        Object v1_1 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                Object v1_49 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v6.a = this;
                v3_0 = p19;
                v6.b = p19;
                v6.e = 1;
                v1_1 = v1_49.l0(2000, v6);
                if (v1_1 != v2_2) {
                    v4_0 = this;
                    Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    if (v1_2 != null) {
                        v6.a = v4_0;
                        v6.b = v3_0;
                        v6.e = 2;
                        if (v1_2.N0(v3_0, v6) != v2_2) {
                            v6.a = v4_0;
                            v6.b = v3_0;
                            v6.e = 3;
                            if (v4_0.p(2000, v6) != v2_2) {
                                Object v1_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                                v6.a = v4_0;
                                v6.b = v3_0;
                                v6.e = 4;
                                v1_1 = v1_9.l0(1000, v6);
                                if (v1_1 != v2_2) {
                                    Object v1_10 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    if (v1_10 == null) {
                                        int v16 = v4_0;
                                        v1_11 = 0;
                                        if (v1_11 != null) {
                                            v6.a = v4_0;
                                            v6.b = v3_0;
                                            v6.e = 6;
                                            if (v4_0.p(2000, v6) != v2_2) {
                                                Object v1_18 = com.yunke.rpa.api.By.a.q("android.view.View").r0("账号,按钮").w0(1);
                                                v6.a = v4_0;
                                                v6.b = v3_0;
                                                v6.e = 7;
                                                v1_1 = v1_18.l0(1000, v6);
                                                if (v1_1 != v2_2) {
                                                    Object v1_19 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                    if (v1_19 == null) {
                                                        v16 = v4_0;
                                                        v1_20 = 0;
                                                        if (v1_20 != null) {
                                                            v6.a = v4_0;
                                                            v6.b = v3_0;
                                                            v6.e = 9;
                                                            if (v4_0.p(2000, v6) != v2_2) {
                                                                Object v1_27 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("公众号").w0(1);
                                                                v6.a = v4_0;
                                                                v6.b = v3_0;
                                                                v6.e = 10;
                                                                v1_1 = v1_27.l0(1000, v6);
                                                                if (v1_1 != v2_2) {
                                                                    Object v1_28 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (v1_28 == null) {
                                                                        v16 = v4_0;
                                                                        v6.a = v4_0;
                                                                        v6.b = v3_0;
                                                                        v6.e = 12;
                                                                        if (v4_0.p(2000, v6) != v2_2) {
                                                                            Object v1_35 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0(v3_0).w0(1);
                                                                            v6.a = v4_0;
                                                                            v6.b = 0;
                                                                            v6.e = 13;
                                                                            v1_1 = v1_35.l0(1000, v6);
                                                                            if (v1_1 != v2_2) {
                                                                                v9_1 = v4_0;
                                                                                long v3_13 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                if (v3_13 == 0) {
                                                                                    v1_36 = 0;
                                                                                    if (v1_36 != null) {
                                                                                        v6.a = 0;
                                                                                        v6.e = 15;
                                                                                        if (v9_1.p(1500, v6) != v2_2) {
                                                                                            return 0;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        return "没找到";
                                                                                    }
                                                                                } else {
                                                                                    v6.a = v9_1;
                                                                                    v6.e = 14;
                                                                                    if (com.yunke.rpa.uni.UiObject.w(v3_13, 0, 0, v6, 3, 0) != v2_2) {
                                                                                        v3_10 = v9_1;
                                                                                        v1_36 = kotlin.Unit.INSTANCE;
                                                                                        v9_1 = v3_10;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v6.a = v4_0;
                                                                        v6.b = v3_0;
                                                                        v6.e = 11;
                                                                        if (com.yunke.rpa.uni.UiObject.w(v1_28, 0, 0, v6, 3, 0) != v2_2) {
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return "没找到账号,按钮";
                                                        }
                                                    } else {
                                                        v6.a = v4_0;
                                                        v6.b = v3_0;
                                                        v6.e = 8;
                                                        if (com.yunke.rpa.uni.UiObject.w(v1_19, 0, 0, v6, 3, 0) != v2_2) {
                                                            v1_20 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "没找到输入框搜索";
                                        }
                                    } else {
                                        v6.a = v4_0;
                                        v6.b = v3_0;
                                        v6.e = 5;
                                        if (com.yunke.rpa.uni.UiObject.w(v1_10, 0, 0, v6, 3, 0) != v2_2) {
                                            v1_11 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return "没找到输入框";
                    }
                } else {
                }
            case 1:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v3_0 = ((String) v6.b);
                v4_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                long v3_15 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_1 = v3_15;
                break;
            case 14:
                v3_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object e(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$d)) {
            v0_3 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$d(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$d) p11);
            long v1_4 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$d) p11).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$d) p11).d = (v1_4 - -2147483648);
            }
        }
        Object v11_6;
        long v1_9;
        com.yunke.rpa.uni.UiObject v9;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$d v4 = v0_3;
        Object v11_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.d;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("搜索").w0(1);
            v4.a = this;
            v4.d = 1;
            v11_1 = v11_5.l0(1000, v4);
            if (v11_1 != v0_1) {
                v9 = this;
                long v1_8 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_8 == 0) {
                    v11_6 = 0;
                    if (v11_6 != null) {
                        v4.a = 0;
                        v4.d = 3;
                        if (v9.p(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "没找到搜索";
                    }
                } else {
                    v4.a = v9;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.w(v1_8, 0, 0, v4, 3, 0) != v0_1) {
                        v1_9 = v9;
                        v11_6 = kotlin.Unit.INSTANCE;
                        v9 = v1_9;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                long v1_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v9 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object f(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$e)) {
            v0_3 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$e(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$e) p9);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$e) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$e) p9).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        kotlin.Unit v9_2;
        kotlin.Unit v9_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v9_2 = 0;
            int v2_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("留言").w0(1);
            v0_3.a = v9_2;
            v0_3.d = 1;
            int v2_7 = v2_6.l0(1000, v0_3);
            if (v2_7 != v1_1) {
                v2_1 = v9_2;
                v9_1 = v2_7;
                if (((com.yunke.rpa.uni.UiObject) v9_1) != null) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    com.yunke.rpa.api.By.a.f();
                    v0_3.a = v2_1;
                    v0_3.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_1 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    v9_2 = (v2_1 + 1);
                    if (v9_2 < 3) {
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object g(kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.script.util.WechatScriptUtil.a.e0(p2);
    }

    public final Object h(com.yunke.repository.db.table.AppInstanceModel p7, kotlin.coroutines.Continuation p8)
    {
        Object v7_2;
        if (p7 == null) {
            v7_2 = 0;
        } else {
            v7_2 = p7.getIndex();
        }
        return com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v7_2, 0, p8, 2, 0);
    }

    public final Object j(com.yunke.repository.db.table.AppInstanceModel p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$f(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object l(com.yunke.rpa.uni.UiObject p5, kotlin.coroutines.Continuation p6)
    {
        long v0_2;
        if (!(p6 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$g)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$g(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$g) p6);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$g) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$g) p6).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.api.By v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v0_2.c = 1;
            v6_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(p5, com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.b, v0_2);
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
        Boolean v5_3 = ((Boolean) v6_1).booleanValue();
        com.yunke.rpa.api.By.a.P0(1500);
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_3);
    }

    public final void m()
    {
        com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4603579539098121011)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), 1500);
        return;
    }

    public final Object n(String p20, kotlin.coroutines.Continuation p21)
    {
        Object v3_1;
        String v1_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$h)) {
            v3_1 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$h(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$h) p21);
            Object v4_16 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$h) p21).h;
            if ((v4_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$h) p21).h = (v4_16 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$h v7 = v3_1;
        Object v2_18;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v5_24;
        int v8_13;
        int v8_15;
        Object v15_1;
        Object v4_12;
        Object v2_0;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_1;
        String v1_1;
        Object v15_5;
        Object v15_6;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v11_1;
        String v1_3;
        Object v15_7;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v5_0;
        Object v4_0;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_6;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v12_1;
        Object v4_3;
        String v1_9;
        Object v2_16;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v12_2;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_10;
        Object v2_1 = v7.f;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                if ((p20 != 0) && (!android.text.TextUtils.isEmpty(p20))) {
                    Object v2_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("留言").w0(1);
                    v7.a = this;
                    v7.b = p20;
                    v7.h = 1;
                    v2_1 = v2_6.l0(1000, v7);
                    if (v2_1 != v3_2) {
                        v15_5 = this;
                        Object v4_9 = ((com.yunke.rpa.uni.UiObject) v2_1);
                        if (v4_9 != null) {
                            v7.a = v15_5;
                            v7.b = v1_0;
                            v7.c = v4_9;
                            v7.h = 2;
                            v2_0 = 0;
                            if (com.yunke.rpa.uni.UiObject.w(v4_9, 0, 0, v7, 3, 0) != v3_2) {
                                v4_3 = v1_0;
                                v1_3 = v4_9;
                                v6_6 = v15_5;
                                v7.a = v6_6;
                                v7.b = v4_3;
                                v7.c = v1_3;
                                v7.h = 3;
                                if (v6_6.p(2000, v7) != v3_2) {
                                    v15_1 = v6_6;
                                    v6_1 = v4_3;
                                    v4_0 = (com.blankj.utilcode.util.g1.i() / 2);
                                    v1_1 = (v1_3.l().top + ((v1_3.l().bottom - v1_3.l().top) / 2));
                                    v7.a = v15_1;
                                    v7.b = v6_1;
                                    v7.c = v2_0;
                                    v7.d = v4_0;
                                    v7.e = v1_1;
                                    v7.h = 4;
                                    if (com.yunke.rpa.api.By.a.P(v4_0, v1_1, v7) != v3_2) {
                                        v7.a = v15_1;
                                        v7.b = v6_1;
                                        v7.d = v4_0;
                                        v7.e = v1_1;
                                        v7.h = 5;
                                        if (v15_1.p(2000, v7) != v3_2) {
                                            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v5_14 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                            v7.a = v15_1;
                                            v7.b = v6_1;
                                            v7.d = v4_0;
                                            v7.e = v1_1;
                                            v7.h = 6;
                                            v5_0 = v5_14.l0(1000, v7);
                                            if (v5_0 != v3_2) {
                                                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v5_15 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                                if (v5_15 != null) {
                                                    v7.a = v15_1;
                                                    v7.b = v6_1;
                                                    v7.d = v4_0;
                                                    v7.e = v1_1;
                                                    v7.h = 7;
                                                    if (v5_15.N0(v6_1, v7) != v3_2) {
                                                        v7.a = v15_1;
                                                        v7.b = v6_1;
                                                        v7.d = v4_0;
                                                        v7.e = v1_1;
                                                        v7.h = 8;
                                                        if (v15_1.p(2000, v7) != v3_2) {
                                                            Object v2_17 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").r(1);
                                                            v7.a = v15_1;
                                                            v7.b = v6_1;
                                                            v7.d = v4_0;
                                                            v7.e = v1_1;
                                                            v7.h = 9;
                                                            v2_1 = v2_17.l0(1000, v7);
                                                            if (v2_1 != v3_2) {
                                                                v15_6 = v6_1;
                                                                v6_10 = v15_1;
                                                                v2_18 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                                                if (v2_18 != null) {
                                                                    if (v2_18 != null) {
                                                                        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v5_29 = (v2_18.l().left + ((v2_18.l().right - v2_18.l().left) / 2));
                                                                        int v8_23 = (v2_18.l().top + ((v2_18.l().bottom - v2_18.l().top) / 2));
                                                                        v7.a = v6_10;
                                                                        v7.b = 0;
                                                                        v7.d = v4_0;
                                                                        v7.e = v1_1;
                                                                        v7.h = 15;
                                                                        if (com.yunke.rpa.api.By.a.P(v5_29, v8_23, v7) != v3_2) {
                                                                            v5_24 = v6_10;
                                                                            Object v2_38 = com.yunke.helper.script.Script.a.n();
                                                                            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_13 = new StringBuilder();
                                                                            v6_13.append("x=");
                                                                            v6_13.append(v4_0);
                                                                            v6_13.append("---y=");
                                                                            v6_13.append(v1_1);
                                                                            v6_13.append("---");
                                                                            com.yunke.util.j.a(v2_38, v6_13.toString());
                                                                            v7.a = v5_24;
                                                                            v7.h = 16;
                                                                            v8_13 = 2000;
                                                                            if (v5_24.p(2000, v7) != v3_2) {
                                                                                v1_9 = v5_24;
                                                                                com.yunke.rpa.api.By.a.f();
                                                                                v2_16 = 0;
                                                                                v7.a = 0;
                                                                                v7.h = 17;
                                                                                if (v1_9.p(v8_13, v7) != v3_2) {
                                                                                    return v2_16;
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return "没找到发送按钮";
                                                                    }
                                                                } else {
                                                                    Object v2_21 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                    v7.a = v6_10;
                                                                    v7.b = v15_6;
                                                                    v7.d = v4_0;
                                                                    v7.e = v1_1;
                                                                    v7.h = 10;
                                                                    v2_1 = v2_21.l0(1000, v7);
                                                                    if (v2_1 != v3_2) {
                                                                        v12_1 = v4_0;
                                                                        v4_12 = v6_10;
                                                                        Object v2_22 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                                                        if (v2_22 != null) {
                                                                            v7.a = v4_12;
                                                                            v7.b = v15_6;
                                                                            v7.c = v2_22;
                                                                            v7.d = v12_1;
                                                                            v7.e = v1_1;
                                                                            v7.h = 11;
                                                                            Object v4_13 = v2_22;
                                                                            if (com.yunke.rpa.uni.UiObject.w(v4_13, 0, 0, v7, 3, 0) != v3_2) {
                                                                                v11_1 = v4_13;
                                                                                v4_0 = v12_1;
                                                                                v12_2 = v15_6;
                                                                                v15_7 = v4_12;
                                                                                v7.a = v15_7;
                                                                                v7.b = v12_2;
                                                                                v7.c = v11_1;
                                                                                v7.d = v4_0;
                                                                                v7.e = v1_1;
                                                                                v7.h = 12;
                                                                                if (v15_7.p(1300, v7) != v3_2) {
                                                                                    v11_1.H0(v12_2);
                                                                                    v7.a = v15_7;
                                                                                    v7.b = 0;
                                                                                    v7.c = 0;
                                                                                    v7.d = v4_0;
                                                                                    v7.e = v1_1;
                                                                                    v7.h = 13;
                                                                                    if (v15_7.p(3000, v7) != v3_2) {
                                                                                        v8_15 = v15_7;
                                                                                        Object v2_32 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").r(1);
                                                                                        v7.a = v8_15;
                                                                                        v7.d = v4_0;
                                                                                        v7.e = v1_1;
                                                                                        v7.h = 14;
                                                                                        v2_1 = v2_32.l0(1000, v7);
                                                                                        if (v2_1 != v3_2) {
                                                                                            v2_18 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                                                                            v6_10 = v8_15;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return "没找到输入框";
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "没找到输入框";
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return "没找到留言";
                        }
                    } else {
                    }
                } else {
                    return "没内容";
                }
            case 1:
                v1_0 = ((String) v7.b);
                Object v4_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v15_5 = v4_6;
                break;
            case 2:
                v1_3 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v4_3 = ((String) v7.b);
                v6_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = 0;
                break;
            case 3:
                v1_3 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v4_3 = ((String) v7.b);
                v6_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = 0;
                break;
            case 4:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v6_1 = ((String) v7.b);
                v15_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                Object v2 = 0;
                break;
            case 5:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v6_1 = ((String) v7.b);
                v15_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2 = 0;
                break;
            case 6:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v6_1 = ((String) v7.b);
                v15_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v5_0 = v2_1;
                break;
            case 7:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v6_1 = ((String) v7.b);
                v15_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 8:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v6_1 = ((String) v7.b);
                v15_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 9:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v15_6 = ((String) v7.b);
                v6_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 10:
                v1_1 = v7.e;
                Object v4_17 = v7.d;
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v12_6 = ((String) v7.b);
                Object v15_11 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_1 = v4_17;
                v4_12 = v15_11;
                v15_6 = v12_6;
                break;
            case 11:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v11_1 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v12_2 = ((String) v7.b);
                v15_7 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 12:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v11_1 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v12_2 = ((String) v7.b);
                v15_7 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 13:
                v1_1 = v7.e;
                v4_0 = v7.d;
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v11_3 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v8_15 = v11_3;
                break;
            case 14:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v8_15 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 15:
                v1_1 = v7.e;
                v4_0 = v7.d;
                v5_24 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 16:
                v1_9 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v8_13 = 2000;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_16 = 0;
                return v2_16;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object o(String p27, String p28, int p29, kotlin.coroutines.Continuation p30)
    {
        String v2_1;
        if (!(p30 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$i)) {
            v2_1 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$i(this, p30);
        } else {
            v2_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$i) p30);
            String v3_9 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$i) p30).j;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$i) p30).j = (v3_9 - -2147483648);
            }
        }
        int v6_0 = v2_1;
        String v23;
        java.util.LinkedHashSet v10_19;
        long v9_23;
        long v9_5;
        java.util.LinkedHashSet v10_1;
        kotlin.Unit v13_10;
        int v6_1;
        kotlin.Unit v5_0;
        java.util.ArrayList v11_14;
        long v9_24;
        String v7_19;
        com.yunke.rpa.uni.UiObject v8_1;
        java.util.ArrayList v11_15;
        String v7_0;
        long v9_25;
        int v12_12;
        java.util.ArrayList v4_0;
        String v3_0;
        com.yunke.rpa.uni.UiObject v8_4;
        java.util.ArrayList v4_1;
        java.util.ArrayList v11_1;
        java.util.LinkedHashSet v10_6;
        com.yunke.rpa.uni.UiObject v8_6;
        long v9_11;
        String v14_0;
        java.util.ArrayList v4_22;
        String v1_2;
        kotlin.Unit v13_0;
        com.yunke.rpa.uni.UiObject v8_27;
        java.util.ArrayList v11_5;
        String v1_4;
        int v12_1;
        java.util.LinkedHashSet v10_11;
        String v14_4;
        kotlin.Unit v13_3;
        java.util.LinkedHashSet v10_13;
        com.yunke.rpa.uni.UiObject v8_13;
        String v3_5;
        int v12_5;
        long v9_1;
        com.yunke.rpa.uni.UiObject v8_34;
        java.util.LinkedHashSet v10_17;
        String v1_1 = v6_0.h;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v15_0 = "android.widget.Button";
        switch (v6_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                this.a();
                v6_0.a = this;
                v1_4 = p27;
                v6_0.b = p27;
                v3_5 = p28;
                v6_0.c = p28;
                v8_13 = p29;
                v6_0.g = p29;
                v6_0.j = 1;
                if (this.f(v6_0) != v2_2) {
                    v10_13 = this;
                    long v9_18 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("留言").w0(1);
                    v6_0.a = v10_13;
                    v6_0.b = v1_4;
                    v6_0.c = v3_5;
                    v6_0.g = v8_13;
                    v6_0.j = 2;
                    long v9_19 = v9_18.l0(1000, v6_0);
                    if (v9_19 != v2_2) {
                        v11_5 = v1_4;
                        v1_1 = v9_19;
                        v12_5 = v10_13;
                        v10_11 = v3_5;
                        v9_11 = v8_13;
                        String v3_7 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v3_7 != null) {
                            v6_0.a = v12_5;
                            v6_0.b = v11_5;
                            v6_0.c = v10_11;
                            v6_0.g = v9_11;
                            v6_0.j = 3;
                            v13_3 = 1;
                            v1_2 = 0;
                            if (com.yunke.rpa.uni.UiObject.w(v3_7, 0, 0, v6_0, 3, 0) != v2_2) {
                                v3_0 = v9_11;
                                v8_6 = v10_11;
                                v9_5 = v11_5;
                                v10_6 = v12_5;
                                v6_0.a = v10_6;
                                v6_0.b = v9_5;
                                v6_0.c = v8_6;
                                v6_0.g = v3_0;
                                v6_0.j = 4;
                                if (v10_6.p(2000, v6_0) != v2_2) {
                                    java.util.ArrayList v4_10 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("关闭").w0(v13_3);
                                    v6_0.a = v10_6;
                                    v6_0.b = v9_5;
                                    v6_0.c = v8_6;
                                    v6_0.g = v3_0;
                                    v6_0.j = 5;
                                    v4_1 = v4_10.l0(1000, v6_0);
                                    if (v4_1 != v2_2) {
                                        if (((com.yunke.rpa.uni.UiObject) v4_1) != null) {
                                            java.util.ArrayList v4_13 = kotlin.text.StringsKt.split$default(v8_6, new String[] {",", "，"}), 0, 0, 6, 0);
                                            kotlin.Unit v5_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_13, 10));
                                            java.util.ArrayList v4_14 = v4_13.iterator();
                                            while (v4_14.hasNext()) {
                                                v5_6.add(kotlin.text.StringsKt.trim(((String) v4_14.next())).toString());
                                            }
                                            v4_0 = new java.util.ArrayList();
                                            kotlin.Unit v5_7 = v5_6.iterator();
                                            while (v5_7.hasNext()) {
                                                String v7_31 = v5_7.next();
                                                if (!kotlin.text.StringsKt.isBlank(((String) v7_31))) {
                                                    v4_0.add(v7_31);
                                                }
                                            }
                                            if (!v4_0.isEmpty()) {
                                                v10_1 = new java.util.LinkedHashSet();
                                                v5_0 = v10_6;
                                                v8_4 = v1_2;
                                                if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c.size() < v3_0) {
                                                    String v7_11 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.view.View").w0(v13_3), 0, v13_3, v1_2);
                                                    if (v7_11 != null) {
                                                        kotlin.Unit v13_5 = new java.util.ArrayList();
                                                        int v30_1 = v1_2;
                                                        String v1_8 = new java.util.ArrayList();
                                                        String v7_12 = v7_11.iterator();
                                                        while(true) {
                                                            java.util.ArrayList v11_12 = "";
                                                            if (!v7_12.hasNext()) {
                                                                break;
                                                            }
                                                            String v20_5;
                                                            String v14_14 = ((com.yunke.rpa.uni.UiObject) v7_12.next());
                                                            String v20_4 = v14_14.Q0();
                                                            if (v20_4 == null) {
                                                                v20_5 = v30_1;
                                                            } else {
                                                                v20_5 = kotlin.text.StringsKt.trim(v20_4).toString();
                                                            }
                                                            if (v20_5 != null) {
                                                                v11_12 = v20_5;
                                                            }
                                                            if (v11_12.length() > 0) {
                                                                v13_5.add(v14_14);
                                                                v1_8.add(v11_12);
                                                            }
                                                            String v14 = 2;
                                                        }
                                                        if (!v13_5.isEmpty()) {
                                                            String v7_15 = ((String) kotlin.collections.CollectionsKt.lastOrNull(v1_8));
                                                            int v12_10 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                            String v14_2 = v1_8.size();
                                                            Object v0_1 = 0;
                                                            while (v0_1 < v14_2) {
                                                                int v28_1 = v14_2;
                                                                String v14_3 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c;
                                                                int v29_1 = v7_15;
                                                                if (v14_3.size() < v3_0) {
                                                                    String v20_2;
                                                                    String v22_1;
                                                                    String v7_18 = ((String) v1_8.get(v0_1));
                                                                    if (!v14_3.contains(v7_18)) {
                                                                        v20_2 = v1_8;
                                                                        v22_1 = v8_4;
                                                                        if ((v4_0 == null) || (!v4_0.isEmpty())) {
                                                                            String v1_10 = v4_0.iterator();
                                                                            while (v1_10.hasNext()) {
                                                                                v23 = v15_0;
                                                                                if (!kotlin.text.StringsKt.contains$default(v7_18, ((String) v1_10.next()), 0, 2, v30_1)) {
                                                                                    v15_0 = v23;
                                                                                    v30_1 = 0;
                                                                                } else {
                                                                                    String v1_12 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c;
                                                                                    v1_12.add(v7_18);
                                                                                    com.yunke.rpa.uni.UiObject v8_23 = com.yunke.helper.script.Script.a;
                                                                                    String v14_7 = v8_23.n();
                                                                                    String v1_13 = v1_12.size();
                                                                                    String v15_3 = new StringBuilder();
                                                                                    com.yunke.helper.script.Script v27_2 = v8_23;
                                                                                    v15_3.append("已记录查看条目，当前记录数=");
                                                                                    v15_3.append(v1_13);
                                                                                    com.yunke.util.j.a(v14_7, v15_3.toString());
                                                                                    if (!v10_1.contains(v7_18)) {
                                                                                        com.yunke.rpa.uni.UiObject v8_18 = ((com.yunke.rpa.uni.UiObject) v13_5.get(v0_1));
                                                                                        v12_10.element = v7_18;
                                                                                        if (v8_18 != null) {
                                                                                            Object v0_4 = ((CharSequence) v12_10.element);
                                                                                            if ((v0_4 != null) && (v0_4.length() != 0)) {
                                                                                                Object v0_8 = (v8_18.l().right + (v8_18.l().right - v8_18.l().left));
                                                                                                String v1_21 = (v8_18.l().top + ((v8_18.l().bottom - v8_18.l().top) / 2));
                                                                                                String v7_27 = com.yunke.helper.script.Script.a.n();
                                                                                                com.yunke.rpa.uni.UiObject v8_28 = v8_18.l();
                                                                                                kotlin.Unit v13_8 = v12_10.element;
                                                                                                String v14_9 = new StringBuilder();
                                                                                                v14_9.append("getView");
                                                                                                v14_9.append(v8_28);
                                                                                                v14_9.append("---x");
                                                                                                v14_9.append(v0_8);
                                                                                                v14_9.append("---y");
                                                                                                v14_9.append(v1_21);
                                                                                                v14_9.append("---text=");
                                                                                                v14_9.append(v13_8);
                                                                                                com.yunke.util.j.a(v7_27, v14_9.toString());
                                                                                                com.yunke.rpa.api.By.a.C0(v0_8, v1_21);
                                                                                                v6_0.a = v5_0;
                                                                                                v6_0.b = v9_5;
                                                                                                v6_0.c = v4_0;
                                                                                                v6_0.d = v10_1;
                                                                                                v6_0.e = "";
                                                                                                v6_0.f = v12_10;
                                                                                                v6_0.g = v3_0;
                                                                                                v6_0.j = 7;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                                                                                    v13_0 = v5_0;
                                                                                                    v8_1 = v12_10;
                                                                                                    v12_1 = v9_5;
                                                                                                    v9_1 = "";
                                                                                                    v11_1 = v4_0;
                                                                                                    Object v0_13 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                                                    v6_0.a = v13_0;
                                                                                                    v6_0.b = v12_1;
                                                                                                    v6_0.c = v11_1;
                                                                                                    v6_0.d = v10_1;
                                                                                                    v6_0.e = v9_1;
                                                                                                    v6_0.f = v8_1;
                                                                                                    v6_0.g = v3_0;
                                                                                                    v6_0.j = 8;
                                                                                                    v1_1 = v0_13.l0(1000, v6_0);
                                                                                                    if (v1_1 != v2_2) {
                                                                                                        String v1_25 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                                        if (v1_25 != null) {
                                                                                                            v1_25.I0(v12_1);
                                                                                                            v6_0.a = v13_0;
                                                                                                            v6_0.b = v12_1;
                                                                                                            v6_0.c = v11_1;
                                                                                                            v6_0.d = v10_1;
                                                                                                            v6_0.e = v9_1;
                                                                                                            v6_0.f = v8_1;
                                                                                                            v6_0.g = v3_0;
                                                                                                            v6_0.j = 9;
                                                                                                            if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                                                                                                v7_19 = v23;
                                                                                                                v14_4 = 1;
                                                                                                                java.util.ArrayList v4_21 = com.yunke.rpa.api.By.a.q(v7_19).n0("发送").w0(1);
                                                                                                                v6_0.a = v13_0;
                                                                                                                v6_0.b = v12_1;
                                                                                                                v6_0.c = v11_1;
                                                                                                                v6_0.d = v10_1;
                                                                                                                v6_0.e = v9_1;
                                                                                                                v6_0.f = v8_1;
                                                                                                                v6_0.g = v3_0;
                                                                                                                v6_0.j = 10;
                                                                                                                v4_22 = v4_21.l0(1000, v6_0);
                                                                                                                if (v4_22 != v2_2) {
                                                                                                                    v11_15 = v6_0;
                                                                                                                    v6_1 = v9_1;
                                                                                                                    v9_24 = v11_1;
                                                                                                                    kotlin.Unit v5_13 = v8_1;
                                                                                                                    com.yunke.rpa.uni.UiObject v8_33 = v10_1;
                                                                                                                    java.util.LinkedHashSet v10_18 = v12_1;
                                                                                                                    int v12_13 = v13_0;
                                                                                                                    java.util.ArrayList v4_23 = ((com.yunke.rpa.uni.UiObject) v4_22);
                                                                                                                    if (v4_23 == null) {
                                                                                                                        v9_25 = v8_33;
                                                                                                                        v12_12 = v10_18;
                                                                                                                        v13_10 = v12_13;
                                                                                                                        v10_19 = v9_24;
                                                                                                                        v8_34 = 0;
                                                                                                                        if (v8_34 != null) {
                                                                                                                            v11_15.a = v13_10;
                                                                                                                            v11_15.b = v12_12;
                                                                                                                            v11_15.c = v10_19;
                                                                                                                            v11_15.d = v9_25;
                                                                                                                            v11_15.e = v6_1;
                                                                                                                            v11_15.f = 0;
                                                                                                                            v11_15.g = v3_0;
                                                                                                                            v11_15.j = 12;
                                                                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v11_15) != v2_2) {
                                                                                                                                v8_4 = v6_1;
                                                                                                                                v4_0 = v10_19;
                                                                                                                                v6_0 = v11_15;
                                                                                                                                v5_0 = v13_10;
                                                                                                                                v10_1 = v9_25;
                                                                                                                                v9_5 = v12_12;
                                                                                                                            } else {
                                                                                                                                return v2_2;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return "没找到发送按钮";
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v11_15.a = v12_13;
                                                                                                                        v11_15.b = v10_18;
                                                                                                                        v11_15.c = v9_24;
                                                                                                                        v11_15.d = v8_33;
                                                                                                                        v11_15.e = v6_1;
                                                                                                                        v11_15.f = v5_13;
                                                                                                                        v11_15.g = v3_0;
                                                                                                                        v11_15.j = 11;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v4_23, 0, 0, v11_15, 3, 0) != v2_2) {
                                                                                                                            v10_17 = v8_33;
                                                                                                                            v8_27 = v5_13;
                                                                                                                            v9_23 = v6_1;
                                                                                                                            v6_0 = v11_15;
                                                                                                                            v12_12 = v10_18;
                                                                                                                            v13_10 = v12_13;
                                                                                                                            v11_14 = v9_24;
                                                                                                                            v10_17.add(v8_27.element);
                                                                                                                            java.util.ArrayList v4_28 = com.yunke.helper.script.Script.a.n();
                                                                                                                            kotlin.Unit v5_14 = v10_17.size();
                                                                                                                            com.yunke.rpa.uni.UiObject v8_38 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c.size();
                                                                                                                            Object v0_18 = new StringBuilder();
                                                                                                                            v0_18.append("发送完成，已发送数=");
                                                                                                                            v0_18.append(v5_14);
                                                                                                                            v0_18.append("，已记录数=");
                                                                                                                            v0_18.append(v8_38);
                                                                                                                            com.yunke.util.j.a(v4_28, v0_18.toString());
                                                                                                                            v8_34 = kotlin.Unit.INSTANCE;
                                                                                                                            v11_15 = v6_0;
                                                                                                                            v6_1 = v9_23;
                                                                                                                            v9_25 = v10_17;
                                                                                                                            v10_19 = v11_14;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            return "没找到输入框";
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        v7_0 = v23;
                                                                                        v14_0 = 1;
                                                                                        Object v0_24 = com.yunke.helper.script.Script.a;
                                                                                        String v1_29 = v0_24.n();
                                                                                        com.yunke.rpa.uni.UiObject v8_41 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.c.size();
                                                                                        java.util.ArrayList v11_17 = new StringBuilder();
                                                                                        v11_17.append("本轮未找到可发送评论，已记录数：");
                                                                                        v11_17.append(v8_41);
                                                                                        com.yunke.util.j.a(v1_29, v11_17.toString());
                                                                                        if ((v29_1 != 0) && (v29_1.length() != 0)) {
                                                                                            v8_4 = v29_1;
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v8_4, v22_1)) {
                                                                                                Object v0_25 = v0_24.n();
                                                                                                String v1_34 = new StringBuilder();
                                                                                                v1_34.append("检测到底部，最后一项内容未变化：");
                                                                                                v1_34.append(v8_4);
                                                                                                com.yunke.util.j.a(v0_25, v1_34.toString());
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            v8_4 = v29_1;
                                                                                        }
                                                                                        v1_2 = 0;
                                                                                        v5_0.m();
                                                                                        v6_0.a = v5_0;
                                                                                        v6_0.b = v9_5;
                                                                                        v6_0.c = v4_0;
                                                                                        v6_0.d = v10_1;
                                                                                        v6_0.e = v8_4;
                                                                                        v6_0.g = v3_0;
                                                                                        v6_0.j = 6;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                                                                            v15_0 = v7_0;
                                                                                            v13_3 = v14_0;
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        String v1_37 = v27_2.n();
                                                                                        com.yunke.rpa.uni.UiObject v8_44 = new StringBuilder();
                                                                                        v8_44.append("已发送过，忽略：");
                                                                                        v8_44.append(v7_18);
                                                                                        com.yunke.util.j.a(v1_37, v8_44.toString());
                                                                                    }
                                                                                }
                                                                            }
                                                                            v23 = v15_0;
                                                                        }
                                                                    } else {
                                                                        String v14_12 = com.yunke.helper.script.Script.a.n();
                                                                        v20_2 = v1_8;
                                                                        String v1_39 = new StringBuilder();
                                                                        v22_1 = v8_4;
                                                                        v1_39.append("已查看过，忽略：");
                                                                        v1_39.append(v7_18);
                                                                        com.yunke.util.j.a(v14_12, v1_39.toString());
                                                                    }
                                                                    v0_1++;
                                                                    v14_2 = v28_1;
                                                                    v7_15 = v29_1;
                                                                    v1_8 = v20_2;
                                                                    v8_4 = v22_1;
                                                                    v15_0 = v23;
                                                                    v30_1 = 0;
                                                                } else {
                                                                    Object v0_29 = com.yunke.helper.script.Script.a.n();
                                                                    String v1_42 = new StringBuilder();
                                                                    v1_42.append("遍历过程中达到最大查看数：");
                                                                    v1_42.append(v3_0);
                                                                    com.yunke.util.j.a(v0_29, v1_42.toString());
                                                                    return v30_1;
                                                                }
                                                            }
                                                            v29_1 = v7_15;
                                                            v22_1 = v8_4;
                                                            v23 = v15_0;
                                                            v8_18 = 0;
                                                        } else {
                                                            return "没找到评论";
                                                        }
                                                    } else {
                                                        return "没找到评论";
                                                    }
                                                } else {
                                                    String v2_8 = com.yunke.helper.script.Script.a.n();
                                                    java.util.ArrayList v4_32 = new StringBuilder();
                                                    v4_32.append("已达到最大查看数：");
                                                    v4_32.append(v3_0);
                                                    com.yunke.util.j.a(v2_8, v4_32.toString());
                                                    return v1_2;
                                                }
                                            } else {
                                                return "过滤关键词为空";
                                            }
                                        } else {
                                            return "没找到关闭";
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return "没找到留言";
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                String v3_4 = v6_0.g;
                com.yunke.rpa.uni.UiObject v8_12 = ((String) v6_0.c);
                long v9_13 = ((String) v6_0.b);
                v10_13 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_13 = v3_4;
                v3_5 = v8_12;
                v1_4 = v9_13;
                break;
            case 2:
                String v3_3 = v6_0.g;
                com.yunke.rpa.uni.UiObject v8_10 = ((String) v6_0.c);
                long v9_10 = ((String) v6_0.b);
                java.util.LinkedHashSet v10_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_5 = v9_10;
                v12_5 = v10_10;
                v9_11 = v3_3;
                v10_11 = v8_10;
                break;
            case 3:
                v3_0 = v6_0.g;
                v8_6 = ((String) v6_0.c);
                v9_5 = ((String) v6_0.b);
                v10_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_3 = 1;
                v1_2 = 0;
                break;
            case 4:
                v3_0 = v6_0.g;
                v8_6 = ((String) v6_0.c);
                v9_5 = ((String) v6_0.b);
                v10_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_3 = 1;
                v1_2 = 0;
                break;
            case 5:
                v3_0 = v6_0.g;
                v8_6 = ((String) v6_0.c);
                v9_5 = ((String) v6_0.b);
                v10_6 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_3 = 1;
                v4_1 = v1_1;
                v1_2 = 0;
                break;
            case 6:
                v3_0 = v6_0.g;
                v8_4 = ((String) v6_0.e);
                long v9_4 = ((java.util.Set) v6_0.d);
                java.util.LinkedHashSet v10_4 = ((java.util.List) v6_0.c);
                java.util.ArrayList v11_4 = ((String) v6_0.b);
                int v12_4 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v10_4;
                v5_0 = v12_4;
                v1_2 = 0;
                v14_0 = 1;
                v10_1 = v9_4;
                v9_5 = v11_4;
                v7_0 = "android.widget.Button";
                String v15 = 10;
                break;
            case 7:
                v3_0 = v6_0.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.f);
                v9_1 = ((String) v6_0.e);
                v10_1 = ((java.util.Set) v6_0.d);
                v11_1 = ((java.util.List) v6_0.c);
                v12_1 = ((String) v6_0.b);
                v13_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23 = "android.widget.Button";
                break;
            case 8:
                v3_0 = v6_0.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.f);
                v9_1 = ((String) v6_0.e);
                v10_1 = ((java.util.Set) v6_0.d);
                v11_1 = ((java.util.List) v6_0.c);
                v12_1 = ((String) v6_0.b);
                v13_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23 = "android.widget.Button";
                break;
            case 9:
                v3_0 = v6_0.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.f);
                v9_1 = ((String) v6_0.e);
                v10_1 = ((java.util.Set) v6_0.d);
                v11_1 = ((java.util.List) v6_0.c);
                v12_1 = ((String) v6_0.b);
                v13_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23 = "android.widget.Button";
                break;
            case 10:
                v3_0 = v6_0.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.f);
                long v9_28 = ((String) v6_0.e);
                v10_1 = ((java.util.Set) v6_0.d);
                java.util.ArrayList v11_19 = ((java.util.List) v6_0.c);
                v12_1 = ((String) v6_0.b);
                v13_0 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_22 = v1_1;
                v11_15 = v6_0;
                v6_1 = v9_28;
                v9_24 = v11_19;
                v14_4 = 1;
                v7_19 = "android.widget.Button";
                break;
            case 11:
                v3_0 = v6_0.g;
                v8_27 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.f);
                v9_23 = ((String) v6_0.e);
                v10_17 = ((java.util.Set) v6_0.d);
                v11_14 = ((java.util.List) v6_0.c);
                v12_12 = ((String) v6_0.b);
                v13_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_4 = 1;
                v7_19 = "android.widget.Button";
                break;
            case 12:
                v3_0 = v6_0.g;
                v8_4 = ((String) v6_0.e);
                long v9_21 = ((java.util.Set) v6_0.d);
                java.util.LinkedHashSet v10_15 = ((java.util.List) v6_0.c);
                java.util.ArrayList v11_9 = ((String) v6_0.b);
                int v12_7 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v10_15;
                v5_0 = v12_7;
                v14_4 = 1;
                v10_1 = v9_21;
                v9_5 = v11_9;
                v7_19 = "android.widget.Button";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v15_0 = v7_19;
        v13_3 = v14_4;
        v1_2 = 0;
    }

    public final Object p(long p5, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$j)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$j(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$j) p7);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$j) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$j) p7).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v7_1 = v0_2.a;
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
        } catch (String v5_4) {
            String v6_2 = com.yunke.helper.script.Script.a.n();
            String v5_5 = v5_4.getMessage();
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("延时异常：");
            v7_3.append(v5_5);
            com.yunke.util.j.a(v6_2, v7_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object q(Integer p29, kotlin.coroutines.Continuation p30)
    {
        Object v1_1;
        Object v2_0;
        if (!(p30 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$k)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$k(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$k) p30);
            Object v2_14 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$k) p30).f;
            if ((v2_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$k) p30).f = (v2_14 - -2147483648);
                v2_0 = this;
            }
        }
        int v4_6;
        int v12_1;
        java.util.ArrayList v11_1;
        Object v0_30;
        int v4_4;
        int v14_4;
        Object v0_13;
        int v5_12;
        java.util.ArrayList v11_3;
        int v4_1;
        Object v0_6 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v9_8 = 0;
        StringBuilder v10_2 = 1;
        switch (v1_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_6);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.b);
                if (p29 == null) {
                    v0_30 = 1;
                } else {
                    v0_30 = p29.intValue();
                }
                v4_6 = new java.util.ArrayList();
                v11_3 = v2_0;
                v1_1.a = v11_3;
                v1_1.b = v4_6;
                v1_1.c = v0_30;
                v1_1.f = v10_2;
                if (v11_3.p(3000, v1_1) != v3_0) {
                    v12_1 = v11_3;
                    v11_1 = v4_6;
                    v4_1 = v0_30;
                    Object v0_2 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v10_2), 0, v10_2, v9_8);
                    if ((v0_2 != null) && (!v0_2.isEmpty())) {
                        String v16_2;
                        Object v0_3 = v0_2.iterator();
                        if (v0_3.hasNext()) {
                            v16_2 = v0_3.next();
                            if (v0_3.hasNext()) {
                                int v14_2 = ((com.yunke.rpa.uni.UiObject) v16_2).l().bottom;
                                do {
                                    int v17_3 = v0_3.next();
                                    int v5_1 = ((com.yunke.rpa.uni.UiObject) v17_3).l().bottom;
                                    if (v14_2 < v5_1) {
                                        v14_2 = v5_1;
                                        v16_2 = v17_3;
                                    }
                                } while(v0_3.hasNext());
                            }
                        } else {
                            v16_2 = v9_8;
                        }
                        Object v0_5 = ((com.yunke.rpa.uni.UiObject) v16_2);
                        if (v0_5 != null) {
                            int v5_3 = v0_5.p();
                            String v6_1 = com.yunke.helper.script.Script.a.n();
                            int v14_3 = v11_1.size();
                            int v15_2 = new StringBuilder();
                            v15_2.append("查找：列表共");
                            v15_2.append(v5_3);
                            v15_2.append("项，正在遍历，已识别");
                            v15_2.append(v14_3);
                            v15_2.append("项");
                            com.yunke.util.j.a(v6_1, v15_2.toString());
                            String v6_2 = 0;
                            while (v6_2 < v5_3) {
                                String v16_3;
                                Object v2_6;
                                String v9_4 = v0_5.o(v6_2);
                                if (v9_4 != null) {
                                    if (v9_4.isVisibleToUser()) {
                                        int v14_6 = com.yunke.rpa.api.By.a;
                                        int v15_6 = v9_4.N(v14_6.q("androidx.recyclerview.widget.RecyclerView").w0(v10_2));
                                        if (v15_6 != 0) {
                                            Object v2_5 = kotlin.collections.CollectionsKt.joinToString$default(v9_4.I(v14_6.q("android.widget.TextView").w0(v10_2)), "", 0, 0, 0, 0, com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$l.a, 30, 0);
                                            if (!v11_1.contains(v2_5)) {
                                                v11_1.add(v2_5);
                                                String v9_7 = com.yunke.helper.script.Script.a.n();
                                                int v14_8 = (v11_1.size() - v10_2);
                                                StringBuilder v10_1 = new StringBuilder();
                                                v16_3 = v5_3;
                                                v10_1.append("第");
                                                v10_1.append(v14_8);
                                                v10_1.append("项，key=");
                                                v10_1.append(v2_5);
                                                com.yunke.util.j.a(v9_7, v10_1.toString());
                                                if (v11_1.size() < v4_1) {
                                                    v2_6 = v1_1;
                                                    if (v6_2 == (v16_3 - 1)) {
                                                        v2_6.a = v12_1;
                                                        v2_6.b = v11_1;
                                                        v2_6.c = v4_1;
                                                        v2_6.f = 8;
                                                        v0_6 = v12_1.l(v0_5, v2_6);
                                                        if (v0_6 != v3_0) {
                                                            v1_1 = v2_6;
                                                            if (((Boolean) v0_6).booleanValue()) {
                                                                v14_4 = 1;
                                                                if (v14_4 != 0) {
                                                                    v5_12 = 0;
                                                                    v1_1.a = v12_1;
                                                                    v1_1.b = v11_1;
                                                                    v1_1.c = v4_1;
                                                                    v1_1.f = 9;
                                                                    if (v12_1.p(1000, v1_1) != v3_0) {
                                                                        v0_30 = v4_1;
                                                                        v4_6 = v11_1;
                                                                        v11_3 = v12_1;
                                                                        v9_8 = v5_12;
                                                                        v10_2 = 1;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动失败，结束遍历");
                                                                return "";
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    Object v0_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                    int v4_2 = v11_1.size();
                                                    int v5_10 = new StringBuilder();
                                                    v5_10.append("点击进入第");
                                                    v5_10.append(v4_2);
                                                    v5_10.append("项：");
                                                    v5_10.append(v2_5);
                                                    v0_12.f(v5_10.toString());
                                                    v1_1.a = v12_1;
                                                    v0_13 = 0;
                                                    v1_1.b = 0;
                                                    v1_1.f = 6;
                                                    String v16_4 = v1_1;
                                                    if (com.yunke.rpa.uni.UiObject.B(v15_6, 0, 0, v16_4, 3, 0) != v3_0) {
                                                        v1_1 = v16_4;
                                                        v4_4 = v12_1;
                                                        v1_1.a = v0_13;
                                                        v1_1.f = 7;
                                                        if (v4_4.p(1000, v1_1) != v3_0) {
                                                            return v0_13;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                String v9_10 = com.yunke.helper.script.Script.a.n();
                                                int v14_11 = new StringBuilder();
                                                v14_11.append("key已存在，跳过：");
                                                v14_11.append(v2_5);
                                                com.yunke.util.j.a(v9_10, v14_11.toString());
                                                if (v6_2 != (v5_3 - 1)) {
                                                    v2_6 = v1_1;
                                                    v16_3 = v5_3;
                                                } else {
                                                    v1_1.a = v12_1;
                                                    v1_1.b = v11_1;
                                                    v1_1.c = v4_1;
                                                    v1_1.f = 5;
                                                    v0_6 = v12_1.l(v0_5, v1_1);
                                                    if (v0_6 != v3_0) {
                                                        if (((Boolean) v0_6).booleanValue()) {
                                                            v14_4 = v10_2;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动失败，结束遍历");
                                                            return "";
                                                        }
                                                    } else {
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到，跳过");
                                            if (v6_2 != (v5_3 - 1)) {
                                            } else {
                                                v1_1.a = v12_1;
                                                v1_1.b = v11_1;
                                                v1_1.c = v4_1;
                                                v1_1.f = 4;
                                                v0_6 = v12_1.l(v0_5, v1_1);
                                                if (v0_6 != v3_0) {
                                                    if (((Boolean) v0_6).booleanValue()) {
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动失败，结束遍历");
                                                        return "";
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                    } else {
                                        String v9_15 = com.yunke.helper.script.Script.a.n();
                                        int v15_10 = new StringBuilder();
                                        v15_10.append("index=");
                                        v15_10.append(v6_2);
                                        v15_10.append(" 不可见，跳过");
                                        com.yunke.util.j.a(v9_15, v15_10.toString());
                                        if (v6_2 != (v5_3 - 1)) {
                                        } else {
                                            v1_1.a = v12_1;
                                            v1_1.b = v11_1;
                                            v1_1.c = v4_1;
                                            v1_1.f = 3;
                                            v0_6 = v12_1.l(v0_5, v1_1);
                                            if (v0_6 != v3_0) {
                                                if (((Boolean) v0_6).booleanValue()) {
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动失败，结束遍历");
                                                    return "";
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                    String v9_18 = com.yunke.helper.script.Script.a.n();
                                    int v15_12 = new StringBuilder();
                                    v15_12.append("index=");
                                    v15_12.append(v6_2);
                                    v15_12.append(" itemAllView为空");
                                    com.yunke.util.j.a(v9_18, v15_12.toString());
                                    if (v6_2 != (v5_3 - 1)) {
                                    } else {
                                        v1_1.a = v12_1;
                                        v1_1.b = v11_1;
                                        v1_1.c = v4_1;
                                        v1_1.f = 2;
                                        v0_6 = v12_1.l(v0_5, v1_1);
                                        if (v0_6 != v3_0) {
                                            if (((Boolean) v0_6).booleanValue()) {
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动失败，结束遍历");
                                                return "";
                                            }
                                        } else {
                                        }
                                    }
                                }
                                v6_2++;
                                v1_1 = v2_6;
                                v5_3 = v16_3;
                                v10_2 = 1;
                            }
                            v14_4 = 0;
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找失败：没找到列表");
                            return "没找到列表";
                        }
                    } else {
                        return "没找到列表";
                    }
                } else {
                }
            case 1:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 2:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 3:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 4:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 5:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 6:
                v4_4 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_13 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_13 = 0;
                return v0_13;
            case 8:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 9:
                v4_1 = v1_1.c;
                v11_1 = ((java.util.List) v1_1.b);
                v12_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v5_12 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object s(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$m)) {
            v0_3 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$m(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$m) p13);
            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$m) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$m) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v11;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_10;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$m v4 = v0_3;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入发现页面");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入发现页面");
            Object v13_9 = com.yunke.rpa.api.By.a.q("TextView").n0("发现").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_9.l0(1000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_9 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_9 != null) {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.w(v1_9, 0, 0, v4, 3, 0) != v0_1) {
                        v1_10 = v11;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_10.p(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return "没找到发现按钮";
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_7 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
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
        return 0;
    }

    public final Object t(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$n)) {
            v0_4 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$n(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$n) p12);
            int v1_9 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$n) p12).d;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$n) p12).d = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$n v4 = v0_4;
        int v1_1;
        int v1_5;
        Object v12_8 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_8);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入公众号页面");
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入公众号页面");
                Object v12_15 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v4.a = this;
                v4.d = 1;
                v12_8 = v12_15.l0(1000, v4);
                if (v12_8 != v0_2) {
                    v1_5 = this;
                    Object v12_16 = ((com.yunke.rpa.uni.UiObject) v12_8);
                    if (v12_16 != null) {
                        v4.a = v1_5;
                        v4.d = 2;
                        if (v12_16.N0("公众号", v4) != v0_2) {
                            v4.a = v1_5;
                            v4.d = 3;
                            if (v1_5.p(2000, v4) != v0_2) {
                                Object v12_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("公众号").w0(1);
                                v4.a = v1_5;
                                v4.d = 4;
                                v12_8 = v12_23.l0(1000, v4);
                                if (v12_8 != v0_2) {
                                    int v10_2 = v1_5;
                                    int v1_13 = ((com.yunke.rpa.uni.UiObject) v12_8);
                                    if (v1_13 != 0) {
                                        v4.a = v10_2;
                                        v4.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.w(v1_13, 0, 0, v4, 3, 0) != v0_2) {
                                            v1_1 = v10_2;
                                            v4.a = 0;
                                            v4.d = 6;
                                            if (v1_1.p(2000, v4) != v0_2) {
                                                return 0;
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        return "没找到公众号按钮";
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return "没找到输入框";
                    }
                } else {
                }
            case 1:
                v1_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 2:
                v1_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 3:
                v1_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 4:
                v1_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 5:
                v1_1 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_8);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object u(kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.E(p2);
    }

    public final Object v(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$o)) {
            v0_3 = new com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$o(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$o) p11);
            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_5 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$o) p11).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$o) p11).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_10;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v9;
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript$o v4 = v0_3;
        Object v11_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入搜索页面");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入搜索页面");
            Object v11_9 = com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout").v("搜索").w0(1);
            v4.a = this;
            v4.d = 1;
            v11_1 = v11_9.l0(1000, v4);
            if (v11_1 != v0_1) {
                v9 = this;
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_9 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_9 != null) {
                    v4.a = v9;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.w(v1_9, 0, 0, v4, 3, 0) != v0_1) {
                        v1_10 = v9;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_10.p(1500, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return "没找到搜索";
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v1_7 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v9 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_10 = ((com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return 0;
    }
}
