package com.yunke.helper.script.util;
public final class AjkScriptUtil {
    public static final com.yunke.helper.script.util.AjkScriptUtil a = None;
    public static final String b = "com.anjuke.android.newbroker";
    public static final String c = "com.anjuke.android.newbroker:id/";
    public static final String d = "com.anjuke.android.newbroker:id/badge";
    public static final String e = "com.anjuke.android.newbroker:id/talkListView";
    public static final String f = "com.anjuke.android.newbroker:id/text_message";
    public static final String g = "com.anjuke.android.newbroker:id/right_head";
    public static final String h = "com.anjuke.android.newbroker:id/tagChoiceRecyclerView";
    public static final String i = "com.anjuke.android.newbroker:id/tagSelectedLineTextView";
    public static final String j = "com.anjuke.android.newbroker:id/ll_housing_all";
    public static final String k = "com.anjuke.android.newbroker:id/topCustomerMainView";
    public static final int l;

    static AjkScriptUtil()
    {
        com.yunke.helper.script.util.AjkScriptUtil.a = new com.yunke.helper.script.util.AjkScriptUtil();
        return;
    }

    private AjkScriptUtil()
    {
        return;
    }

    public final Object a(String p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.util.AjkScriptUtil$a)) {
            v0_3 = new com.yunke.helper.script.util.AjkScriptUtil$a(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.util.AjkScriptUtil$a) p14);
            com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.helper.script.util.AjkScriptUtil$a) p14).e;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.AjkScriptUtil$a) p14).e = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.util.AjkScriptUtil$a v4 = v0_3;
        com.yunke.rpa.uni.UiObject v1_6;
        com.yunke.helper.script.util.AjkScriptUtil v10;
        Object v13_1;
        Object v13_5;
        Object v14_1 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_1);
                Object v14_13 = com.yunke.rpa.api.By.a.q("ImageButton").X("search");
                v4.a = this;
                v4.b = p13;
                v4.e = 1;
                v14_1 = v14_13.l0(2000, v4);
                if (v14_1 != v0_1) {
                    v10 = this;
                    com.yunke.rpa.uni.UiObject v1_18 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    if (v1_18 != null) {
                        v4.a = v10;
                        v4.b = p13;
                        v4.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_18, 0, 0, v4, 2, 0) != v0_1) {
                            v1_6 = v10;
                            v4.a = v1_6;
                            v4.b = p13;
                            v4.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                Object v14_19 = com.yunke.rpa.api.By.a.q("EditText");
                                v4.a = v1_6;
                                v4.b = p13;
                                v4.e = 4;
                                v14_1 = v14_19.l0(3000, v4);
                                if (v14_1 != v0_1) {
                                    Object v14_2 = ((com.yunke.rpa.uni.UiObject) v14_1);
                                    if (v14_2 != null) {
                                        v14_2.K0(p13, 0);
                                        Object v14_4 = com.yunke.helper.script.Script.a.n();
                                        int v2_4 = new StringBuilder();
                                        v2_4.append("--name--");
                                        v2_4.append(p13);
                                        com.yunke.util.j.c(v14_4, v2_4.toString());
                                        v4.a = v1_6;
                                        v4.b = p13;
                                        v4.e = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                            Object v14_8 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                            v4.a = v1_6;
                                            v4.b = p13;
                                            v4.e = 6;
                                            v14_1 = v14_8.l0(5000, v4);
                                            if (v14_1 != v0_1) {
                                                Object v14_9 = v1_6;
                                                com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) v14_1);
                                                if (v1_2 == null) {
                                                    v13_1 = 0;
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v1_3 = v1_2.N(com.yunke.rpa.api.By.a.q("TextView").n0(p13));
                                                    if (v1_3 != null) {
                                                        v4.a = v14_9;
                                                        v4.b = 0;
                                                        v4.e = 7;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 2, 0) != v0_1) {
                                                            v13_5 = v14_9;
                                                            v4.a = v13_5;
                                                            v4.e = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                                v13_1 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v0_1;
                                                            }
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        return "暂未查找到用户";
                                                    }
                                                }
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        return "搜索输入框查找失败";
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return "顶部搜索按钮查找失败";
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p13 = ((String) v4.b);
                com.yunke.rpa.uni.UiObject v1_13 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                v10 = v1_13;
                break;
            case 2:
                p13 = ((String) v4.b);
                v1_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 3:
                p13 = ((String) v4.b);
                v1_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 4:
                p13 = ((String) v4.b);
                v1_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 5:
                p13 = ((String) v4.b);
                v1_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 6:
                p13 = ((String) v4.b);
                v1_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 7:
                v13_5 = ((com.yunke.helper.script.util.AjkScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v13_1 != null) {
            return 0;
        } else {
            return "搜索结果列表查找失败";
        }
    }

    public final void b()
    {
        String v0_1 = com.yunke.helper.accessibility.n.W("com.anjuke.android.newbroker:id/text_message");
        if (v0_1 == null) {
            return;
        } else {
            String v1_8 = com.yunke.helper.script.Script.a.n();
            String v2_6 = v0_1.size();
            String v3_0 = new StringBuilder();
            v3_0.append("----当前页面---");
            v3_0.append(v2_6);
            v3_0.append("--条");
            com.yunke.util.j.c(v1_8, v3_0.toString());
            String v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                String v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v0_2.next());
                String v2_3 = com.yunke.helper.script.Script.a.n();
                String v1_3 = v1_2.getText();
                if (v1_3 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "item.text?:\"\"");
                } else {
                    v1_3 = "";
                }
                com.yunke.util.j.c(v2_3, String.valueOf(v1_3));
            }
            return;
        }
    }

    public final Object c(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.util.AjkScriptUtil$b)) {
            v0_2 = new com.yunke.helper.script.util.AjkScriptUtil$b(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.util.AjkScriptUtil$b) p8);
            Object v1_2 = ((com.yunke.helper.script.util.AjkScriptUtil$b) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.AjkScriptUtil$b) p8).d = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v2_3;
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v2_0 = v0_2.d;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            Object v8_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"首页", "微聊", "客源", "新房", "我的"}));
            if ((v8_4 == null) || (!v8_4.isEmpty())) {
                v2_3 = v8_4.iterator();
                if (v2_3.hasNext()) {
                    Object v8_12 = com.yunke.rpa.api.By.a.q("TextView").n0(((String) v2_3.next()));
                    v0_2.a = v2_3;
                    v0_2.d = 1;
                    v8_1 = v8_12.l0(20, v0_2);
                    if (v8_1 == v1_1) {
                        return v1_1;
                    } else {
                        if (v8_1 == null) {
                            v3_0 = 0;
                        }
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_3 = ((java.util.Iterator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public final Object d(kotlin.coroutines.Continuation p20)
    {
        Object v2_1;
        if (!(p20 instanceof com.yunke.helper.script.util.AjkScriptUtil$c)) {
            v2_1 = new com.yunke.helper.script.util.AjkScriptUtil$c(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.util.AjkScriptUtil$c) p20);
            Object v3_2 = ((com.yunke.helper.script.util.AjkScriptUtil$c) p20).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.AjkScriptUtil$c) p20).e = (v3_2 - -2147483648);
            }
        }
        int v4_4;
        int v4_1;
        int v1_8;
        int v13_5;
        Object v7_9;
        Object v7_5;
        int v13_6;
        int v8_4;
        Object v7_19;
        int v13_2;
        int v1_4 = v2_1.c;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v7_14 = 15;
        int v8_8 = "----当前已经到达首页-----";
        switch (v2_1.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v2_1.a = this;
                v2_1.e = 1;
                v1_4 = this.c(v2_1);
                if (v1_4 != v3_1) {
                    v4_4 = this;
                    if (!((Boolean) v1_4).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回首页，请勿操作");
                        v13_6 = v4_4;
                        v4_1 = 0;
                        if (v4_1 > v7_14) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                v2_1.a = v13_6;
                                v2_1.b = v4_1;
                                v2_1.e = 2;
                                v1_4 = v13_6.c(v2_1);
                                if (v1_4 != v3_1) {
                                    if (!((Boolean) v1_4).booleanValue()) {
                                        if ((v4_1 == 5) || ((v4_1 == 10) || (v4_1 == v7_14))) {
                                            v1_8 = v8_8;
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---Retry opening WeChat---");
                                            com.yunke.helper.utils.AppUtils.a.n("com.anjuke.android.newbroker");
                                            Object v7_4 = com.yunke.rpa.api.By.a.R0("始终允许打开");
                                            v2_1.a = v13_6;
                                            v2_1.b = v4_1;
                                            v2_1.e = 3;
                                            v7_5 = v7_4.l0(500, v2_1);
                                            if (v7_5 != v3_1) {
                                                v8_4 = v13_6;
                                                int v13_1 = ((com.yunke.rpa.uni.UiObject) v7_5);
                                                if (v13_1 == 0) {
                                                    v13_6 = v8_4;
                                                    v2_1.a = v13_6;
                                                    v2_1.b = v4_1;
                                                    v2_1.e = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                        v2_1.a = v13_6;
                                                        v2_1.b = v4_1;
                                                        v2_1.e = 8;
                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("安居客", 0, v2_1) != v3_1) {
                                                            v2_1.a = v13_6;
                                                            v2_1.b = v4_1;
                                                            v2_1.e = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                                v4_1++;
                                                                v8_8 = v1_8;
                                                                v7_14 = 15;
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v2_1.a = v8_4;
                                                    v2_1.b = v4_1;
                                                    v2_1.e = 4;
                                                    Object v16_0 = v2_1;
                                                    if (com.yunke.rpa.uni.UiObject.B(v13_1, 0, 0, v16_0, 2, 0) != v3_1) {
                                                        v13_2 = v8_4;
                                                        v2_1 = v16_0;
                                                        Object v7_8 = com.yunke.rpa.api.By.a.R0("打开");
                                                        v2_1.a = v13_2;
                                                        v2_1.b = v4_1;
                                                        v2_1.e = 5;
                                                        v7_9 = v7_8.l0(200, v2_1);
                                                        if (v7_9 != v3_1) {
                                                            v8_4 = v13_2;
                                                            int v13_4 = ((com.yunke.rpa.uni.UiObject) v7_9);
                                                            if (v13_4 == 0) {
                                                            } else {
                                                                v2_1.a = v8_4;
                                                                v2_1.b = v4_1;
                                                                v2_1.e = 6;
                                                                Object v16_1 = v2_1;
                                                                if (com.yunke.rpa.uni.UiObject.B(v13_4, 0, 0, v16_1, 2, 0) != v3_1) {
                                                                    v13_5 = v8_4;
                                                                    v2_1 = v16_1;
                                                                    v8_4 = v13_5;
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---开始返回首页---");
                                            com.yunke.rpa.uni.BySelector v14_8 = com.yunke.rpa.api.By.a.q("TextView").n0("我知道了");
                                            v2_1.a = v13_6;
                                            v2_1.b = v4_1;
                                            v2_1.e = 10;
                                            v1_8 = v8_8;
                                            v7_19 = v14_8.l0(-1, v2_1);
                                            if (v7_19 != v3_1) {
                                                Object v16_2;
                                                int v8_9 = v13_6;
                                                int v13_8 = ((com.yunke.rpa.uni.UiObject) v7_19);
                                                if (v13_8 == 0) {
                                                    v16_2 = v2_1;
                                                    kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0));
                                                } else {
                                                    v2_1.a = v8_9;
                                                    v2_1.b = v4_1;
                                                    v2_1.e = 11;
                                                    v16_2 = v2_1;
                                                    if (com.yunke.rpa.uni.UiObject.B(v13_8, 0, 0, v16_2, 2, 0) == v3_1) {
                                                    }
                                                }
                                                v13_6 = v8_9;
                                                v2_1 = v16_2;
                                                v2_1.a = v13_6;
                                                v2_1.b = v4_1;
                                                v2_1.e = 12;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), v8_8);
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----当前已经到达首页-----");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                v4_4 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 2:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v7_5 = v1_4;
                v1_8 = "----当前已经到达首页-----";
                break;
            case 4:
                v4_1 = v2_1.b;
                v13_2 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_8 = "----当前已经到达首页-----";
                break;
            case 5:
                v4_1 = v2_1.b;
                v13_2 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v7_9 = v1_4;
                v1_8 = "----当前已经到达首页-----";
                break;
            case 6:
                v4_1 = v2_1.b;
                v13_5 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_8 = "----当前已经到达首页-----";
                break;
            case 7:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_8 = "----当前已经到达首页-----";
                break;
            case 8:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_8 = "----当前已经到达首页-----";
                break;
            case 9:
            case 12:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_8 = "----当前已经到达首页-----";
                break;
            case 10:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v7_19 = v1_4;
                v1_8 = "----当前已经到达首页-----";
                break;
            case 11:
                v4_1 = v2_1.b;
                v13_6 = ((com.yunke.helper.script.util.AjkScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_8 = "----当前已经到达首页-----";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final void e(android.content.Context p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        try {
            String v0_6 = new android.content.Intent();
            v0_6.setAction("com.android.link.anjuke.getChatPreference");
            v0_6.setPackage("com.anjuke.android.newbroker");
            v0_6.putExtra("user_id", p4);
            v0_6.putExtra("user_source", p5);
            v0_6.addFlags(32);
            p3.sendBroadcast(v0_6);
            String v0_2 = new StringBuilder();
            v0_2.append("发送获取聊天偏好广播: userId=");
            v0_2.append(p4);
            v0_2.append(", userSource=");
            v0_2.append(p5);
            com.yunke.util.LogUtils.a.c(v0_2.toString());
            return;
        } catch (String v3_2) {
            String v3_3 = v3_2.getMessage();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("发送广播失败: ");
            v5_2.append(v3_3);
            com.yunke.util.LogUtils.a.c(v5_2.toString());
            return;
        }
    }

    public final void f(android.app.Application p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "application");
        try {
            StringBuilder v1_4 = new android.content.Intent();
            v1_4.setAction("com.android.link.anjuke.heart");
            v1_4.setPackage("com.anjuke.android.newbroker");
            v1_4.addFlags(32);
            p4.sendBroadcast(v1_4);
            com.yunke.util.j.c("发送移动经纪人心跳", "发送心跳广播成功");
            return;
        } catch (String v4_2) {
            String v4_3 = v4_2.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("发送心跳广播失败: ");
            v1_2.append(v4_3);
            com.yunke.util.j.c("发送移动经纪人心跳", v1_2.toString());
            return;
        }
    }

    public final Object g(String p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.script.util.AjkScriptUtil$d)) {
            v0_3 = new com.yunke.helper.script.util.AjkScriptUtil$d(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.util.AjkScriptUtil$d) p12);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.util.AjkScriptUtil$d) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.AjkScriptUtil$d) p12).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.AjkScriptUtil$d v4 = v0_3;
        String v12_2 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_2);
                if (com.yunke.helper.accessibility.n.I("android.widget.ListView") != null) {
                    String v12_9 = com.yunke.rpa.api.By.a.q("EditText");
                    v4.a = p11;
                    v4.d = 2;
                    v12_2 = v12_9.l0(3000, v4);
                    if (v12_2 != v0_1) {
                        String v12_10 = ((com.yunke.rpa.uni.UiObject) v12_2);
                        if (v12_10 != null) {
                            v12_10.K0(p11, 0);
                            v4.a = 0;
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(800, v4) != v0_1) {
                                Object v11_16 = com.yunke.rpa.api.By.a.q("TextView").n0("发送").r(1);
                                v4.d = 4;
                                v12_2 = v11_16.l0(2000, v4);
                                if (v12_2 != v0_1) {
                                    com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v12_2);
                                    if (v1_7 != null) {
                                        v4.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--回复成功---");
                                            v4.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                return 0;
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        return "发送按钮查找失败";
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return "聊天输入框查找失败";
                        }
                    } else {
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--等待3秒---");
                    v4.a = p11;
                    v4.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v4) != v0_1) {
                    } else {
                    }
                }
            case 1:
                p11 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 2:
                p11 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_2);
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final void h(android.content.Context p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "thirdFriendId");
        String v9_2 = ((java.util.List) com.blankj.utilcode.util.k0.i(p9, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
        if (v9_2 != null) {
            com.yunke.helper.script.util.AjkScriptUtil v0_3 = ((com.yunke.repository.db.model.MsgContent) kotlin.collections.CollectionsKt.first(v9_2)).getAnswer();
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                String v10_1 = kotlin.text.StringsKt.split$default(p10, new String[] {"&&"}), 0, 0, 6, 0);
                if (v10_1.size() >= 2) {
                    String v1_4 = ((String) v10_1.get(0));
                    String v9_5 = ((com.yunke.repository.db.model.MsgContent) kotlin.collections.CollectionsKt.first(v9_2)).getAnswer();
                    if (v9_5 == null) {
                        v9_5 = "";
                    }
                    com.yunke.helper.script.util.AjkScriptUtil.a.i(p8, v1_4, v9_5, ((String) v10_1.get(1)));
                }
            }
        }
        return;
    }

    public final boolean i(android.content.Context p8, String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "username");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userSource");
        com.yunke.util.j.c("发送移动经纪人消息", "准备发消息---");
        String v0_3;
        android.content.Intent v5_1 = new android.content.Intent();
        v5_1.setAction("com.android.link.anjuke.sendText");
        v5_1.setPackage("com.anjuke.android.newbroker");
        v5_1.putExtra("username", p9);
        v5_1.putExtra("content", p10);
        String v0_2 = kotlin.text.StringsKt.toIntOrNull(p11);
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.intValue();
        }
        v5_1.putExtra("userSource", v0_3);
        v5_1.addFlags(32);
        p8.sendBroadcast(v5_1);
        int v8_5 = new StringBuilder();
        v8_5.append("发送广播成功: username=");
        v8_5.append(p9);
        v8_5.append(", content=");
        v8_5.append(p10);
        v8_5.append(", userSource=");
        v8_5.append(p11);
        com.yunke.util.j.c("发送移动经纪人消息", v8_5.toString());
        return 1;
    }
}
