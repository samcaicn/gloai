package com.yunke.helper.script.friendinfo;
public final class XhsFriendInfoFetcher implements com.yunke.helper.script.friendinfo.FriendInfoFetcher {
    public static final com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher a;
    public static final int b;

    static XhsFriendInfoFetcher()
    {
        com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher.a = new com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher();
        return;
    }

    private XhsFriendInfoFetcher()
    {
        return;
    }

    public static final synthetic Object c(com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher p0, com.yunke.helper.script.friendinfo.FetchContext p1, String p2, String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return p0.k(p1, p2, p3, p4, p5);
    }

    private final String f(String p2, String p3)
    {
        if ((p2.length() <= 0) || (p3.length() <= 0)) {
            if (p2.length() <= 0) {
                if (p3.length() <= 0) {
                    return "";
                } else {
                    return p3;
                }
            } else {
                return p2;
            }
        } else {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p2);
            v0_2.append("@");
            v0_2.append(p3);
            return v0_2.toString();
        }
    }

    private final Object g(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$a)) {
            v0_3 = new com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$a(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$a) p12);
            String v1_2 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$a) p12).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$a) p12).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Pair v12_3 = v0_3.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_2 = v0_3.c;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            kotlin.Pair v12_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("小红书号：");
            v0_3.c = 1;
            v12_3 = v12_7.l0(3000, v0_3);
            if (v12_3 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v12_3);
            }
        }
        kotlin.Pair v12_10 = ((com.yunke.rpa.uni.UiObject) v12_3);
        String v0_1 = "";
        if (v12_10 != null) {
            String v1_5 = v12_10.Q0().toString().substring(5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "this as java.lang.String).substring(startIndex)");
            String v1_7 = kotlin.text.StringsKt.trim(v1_5).toString();
            kotlin.Pair v12_12 = v12_10.l().top;
            Object v2_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).F(2000);
            if (v2_9 == null) {
                v2_9 = kotlin.collections.CollectionsKt.emptyList();
            }
            boolean v4_4 = new java.util.ArrayList();
            Object v2_10 = v2_9.iterator();
            while(true) {
                int v6_0 = 0;
                if (!v2_10.hasNext()) {
                    break;
                }
                String v8_1;
                int v5_0 = v2_10.next();
                com.yunke.rpa.uni.UiObject v7_1 = ((com.yunke.rpa.uni.UiObject) v5_0);
                String v8_0 = v7_1.Q0();
                if (v8_0 == null) {
                    v8_1 = 0;
                } else {
                    v8_1 = v8_0.toString();
                }
                if (v8_1 == null) {
                    v8_1 = "";
                }
                if ((v8_1.length() > 0) && ((!kotlin.text.StringsKt.startsWith$default(v8_1, "小红书号：", 0, 2, 0)) && (v7_1.l().bottom <= v12_12))) {
                    v4_4.add(v5_0);
                }
            }
            Object v2_0;
            kotlin.Pair v12_13 = v4_4.iterator();
            if (v12_13.hasNext()) {
                v2_0 = v12_13.next();
                if (v12_13.hasNext()) {
                    int v3_0 = ((com.yunke.rpa.uni.UiObject) v2_0).l().bottom;
                    do {
                        boolean v4_5 = v12_13.next();
                        int v5_6 = ((com.yunke.rpa.uni.UiObject) v4_5).l().bottom;
                        if (v3_0 < v5_6) {
                            v2_0 = v4_5;
                            v3_0 = v5_6;
                        }
                    } while(v12_13.hasNext());
                }
            } else {
                v2_0 = 0;
            }
            Object v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
            if (v2_1 != null) {
                kotlin.Pair v12_1 = v2_1.Q0();
                if (v12_1 != null) {
                    v6_0 = v12_1.toString();
                }
            }
            if (v6_0 != 0) {
                v0_1 = v6_0;
            }
            return kotlin.TuplesKt.to(v0_1, v1_7);
        } else {
            return kotlin.TuplesKt.to("", "");
        }
    }

    private final Object h(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$c)) {
            v2_1 = new com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$c(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$c) p18);
            kotlin.Pair v3_6 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$c) p18).f;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$c) p18).f = (v3_6 - -2147483648);
            }
        }
        try {
            kotlin.Pair v9_1;
            int v11_0;
            String v2_2;
            kotlin.Pair v0_11;
            String v14_1;
            kotlin.Pair v3_2;
            String v2_4;
            String v4_0;
            int v18_1;
            String v4_1;
            kotlin.Pair v0_4 = v2_1.d;
            kotlin.Pair v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int v5_1 = -1;
            long v6_1 = 2000;
            switch (v2_1.f) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    kotlin.Pair v0_22 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v2_1.a = this;
                    v2_1.f = 1;
                    v0_4 = v0_22.l0(2000, v2_1);
                    if (v0_4 != v3_1) {
                        v4_1 = this;
                        v0_11 = ((com.yunke.rpa.uni.UiObject) v0_4);
                        if (v0_11 != null) {
                            v14_1 = v2_1;
                            v2_2 = (v0_11.p() - 1);
                            if (v5_1 >= v2_2) {
                                return kotlin.TuplesKt.to("", "");
                            } else {
                                kotlin.Pair v9_7 = v0_11.o(v2_2);
                                if ((v9_7 != null) && (v9_7.isVisibleToUser())) {
                                    int v11_8 = v4_1.i(v9_7);
                                    if (v11_8 != 0) {
                                        if (v4_1.j(v11_8)) {
                                            v14_1.a = v4_1;
                                            v14_1.b = v0_11;
                                            v14_1.c = v2_2;
                                            v14_1.f = 2;
                                            if (com.yunke.rpa.uni.UiObject.w(v11_8, 0, 0, v14_1, 2, 0) != v3_1) {
                                                v9_1 = v0_11;
                                                v11_0 = v4_1;
                                                v4_0 = v2_2;
                                                v2_1 = v14_1;
                                                v2_1.a = v11_0;
                                                v2_1.b = v9_1;
                                                v2_1.c = v4_0;
                                                v2_1.f = 3;
                                                if (kotlinx.coroutines.DelayKt.delay(v6_1, v2_1) != v3_1) {
                                                    v2_1.a = v11_0;
                                                    v2_1.b = v9_1;
                                                    v2_1.c = v4_0;
                                                    v2_1.f = 4;
                                                    v0_4 = v11_0.g(v2_1);
                                                    if (v0_4 != v3_1) {
                                                        kotlin.Pair v0_5 = ((kotlin.Pair) v0_4);
                                                        int v12_1 = ((String) v0_5.component1());
                                                        kotlin.Pair v0_7 = ((String) v0_5.component2());
                                                        v18_1 = v5_1;
                                                        if (v12_1.length() <= 0) {
                                                            if (v0_7.length() <= 0) {
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                v2_1.a = v11_0;
                                                                v2_1.b = v9_1;
                                                                v2_1.c = v4_0;
                                                                v2_1.f = 6;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                                    v14_1 = v2_1;
                                                                    v2_2 = v4_0;
                                                                    v0_11 = v9_1;
                                                                    v4_1 = v11_0;
                                                                    v2_2--;
                                                                    v5_1 = v18_1;
                                                                    v6_1 = 2000;
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                        v2_1.a = v12_1;
                                                        v2_1.b = v0_7;
                                                        v2_1.f = 5;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                            v3_2 = v0_7;
                                                            v2_4 = v12_1;
                                                            return kotlin.TuplesKt.to(v2_4, v3_2);
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                    }
                                }
                                v18_1 = v5_1;
                            }
                        } else {
                            return kotlin.TuplesKt.to("", "");
                        }
                    } else {
                        return v3_1;
                    }
                case 1:
                    v4_1 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    break;
                case 2:
                    v4_0 = v2_1.c;
                    v9_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v11_0 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    break;
                case 3:
                    v4_0 = v2_1.c;
                    v9_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v11_0 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    break;
                case 4:
                    v4_0 = v2_1.c;
                    v9_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v11_0 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    break;
                case 5:
                    v3_2 = ((String) v2_1.b);
                    v2_4 = ((String) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    return kotlin.TuplesKt.to(v2_4, v3_2);
                case 6:
                    v4_0 = v2_1.c;
                    v9_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v11_0 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    v18_1 = -1;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (kotlin.Pair v0_14) {
        }
        String v2_6 = com.yunke.helper.script.Script.a.n();
        kotlin.Pair v0_15 = v0_14.getMessage();
        kotlin.Pair v3_4 = new StringBuilder();
        v3_4.append("小红书获取好友信息异常：");
        v3_4.append(v0_15);
        com.yunke.util.j.c(v2_6, v3_4.toString());
        return kotlin.TuplesKt.to("", "");
    }

    private final com.yunke.rpa.uni.UiObject i(com.yunke.rpa.uni.UiObject p5)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = p5.N(v0_0.q("android.widget.ImageView").x("头像").w0(1));
        if (v2_0 != null) {
            return v2_0;
        } else {
            return p5.N(v0_0.q("android.widget.ImageView").w0(1));
        }
    }

    private final boolean j(com.yunke.rpa.uni.UiObject p3)
    {
        if (p3 != 0) {
            if (p3.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final Object k(com.yunke.helper.script.friendinfo.FetchContext p15, String p16, String p17, String p18, kotlin.coroutines.Continuation p19)
    {
        Object v0_1 = kotlin.text.StringsKt.split$default(p15.h(), new String[] {","}), 0, 0, 6, 0);
        String v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_1, 10));
        Object v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            v1_1.add(kotlin.text.StringsKt.trim(((String) v0_2.next())).toString());
        }
        String v4_0;
        if (!v1_1.contains("1")) {
            v4_0 = "";
        } else {
            Object v0_6 = com.yunke.login.l0.C().userId;
            if (v0_6 != null) {
                v4_0 = v0_6;
            }
        }
        String v5_0;
        if (!v1_1.contains("2")) {
            v5_0 = "";
        } else {
            Object v0_10 = com.yunke.login.l0.C().phone;
            if (v0_10 != null) {
                v5_0 = v0_10;
            }
        }
        kotlin.Unit v15_2 = com.yunke.helper.script.wechat.WechatGetFriendInfoScript.a.d(p15.g(), p15.h(), new com.yunke.common.net.entity.WindowWebVariables(v4_0, v5_0, p16, p17, 0, 0, p18, "xhs", 48, 0), p19);
        if (v15_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v15_2;
        }
    }

    public Object a(com.yunke.helper.script.friendinfo.FetchContext p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$d)) {
            v0_3 = new com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$d(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$d) p11);
            com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher v1_4 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$d) p11).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$d) p11).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher v1_2;
        com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$d v6 = v0_3;
        int v11_2 = v6.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher v1_1 = v6.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            v6.a = this;
            v6.b = p10;
            v6.e = 1;
            v11_2 = com.yunke.helper.script.util.XhsScriptUtil.a.h(v6);
            if (v11_2 != v0_1) {
                v1_2 = this;
                if (((Boolean) v11_2).booleanValue()) {
                    v6.a = v1_2;
                    v6.b = p10;
                    v6.e = 2;
                    v11_2 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.a.E(v6);
                    if (v11_2 != v0_1) {
                        int v11_7 = ((com.yunke.repository.model.TiktokSendActionModel) v11_2);
                        String v3_3 = v1_2.f(v11_7.getName(), v11_7.getId());
                        if (v3_3.length() != 0) {
                            String v4_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            String v5_0 = v11_7.getName();
                            int v11_8 = v11_7.getId();
                            StringBuilder v7_1 = new StringBuilder();
                            v7_1.append("小红书登录人：name=");
                            v7_1.append(v5_0);
                            v7_1.append(", id=");
                            v7_1.append(v11_8);
                            v7_1.append(", alias=");
                            v7_1.append(v3_3);
                            v4_4.f(v7_1.toString());
                            v6.a = 0;
                            v6.b = 0;
                            v6.e = 3;
                            if (v1_2.k(p10, v3_3, "", "", v6) == v0_1) {
                                return v0_1;
                            }
                        } else {
                            return "登录人信息获取失败";
                        }
                    }
                } else {
                    return "返回小红书首页失败";
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.helper.script.friendinfo.FetchContext) v6.b);
                v1_2 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v6.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v1_1 == 2) {
                    p10 = ((com.yunke.helper.script.friendinfo.FetchContext) v6.b);
                    v1_2 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v6.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_2);
                    }
                }
            }
        }
        return "";
    }

    public Object b(com.yunke.helper.script.friendinfo.FetchContext p24, kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$b)) {
            v2_1 = new com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$b(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$b) p25);
            Object v3_12 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$b) p25).j;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$b) p25).j = (v3_12 - -2147483648);
            }
        }
        String v6_3;
        String v6_2;
        String v14_1;
        String v11_1;
        com.yunke.helper.script.friendinfo.FetchContext v5_0;
        String v6_0;
        com.yunke.helper.script.friendinfo.FetchContext v13_0;
        String v7_1;
        String v0_5;
        Object v3_7;
        Object v1_5;
        String v9_0;
        Object v3_3;
        String v7_0;
        String v11_4;
        String v15_0;
        Object v3_1;
        com.yunke.helper.script.friendinfo.FetchContext v4_0;
        String v9_3;
        com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher$b v8 = v2_1;
        Object v1_1 = v8.h;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_4 = v8.j;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Object v1_17 = kotlin.text.StringsKt.split$default(p24.h(), new String[] {","}), 0, 0, 6, 0);
            Object v3_11 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_17, 10));
            Object v1_18 = v1_17.iterator();
            while (v1_18.hasNext()) {
                v3_11.add(kotlin.text.StringsKt.trim(((String) v1_18.next())).toString());
            }
            Object v1_21 = kotlin.collections.CollectionsKt.listOf(new String[] {"4", "5", "6", "7"}));
            if ((v1_21 == null) || (!v1_21.isEmpty())) {
                Object v1_22 = v1_21.iterator();
                while (v1_22.hasNext()) {
                    if (v3_11.contains(((String) v1_22.next()))) {
                        v1_5 = 1;
                    }
                }
                v1_5 = 0;
            }
            com.yunke.helper.script.friendinfo.FetchContext v13_17 = kotlin.collections.CollectionsKt.listOf(new String[] {"1", "2", "3"}));
            if ((v13_17 == null) || (!v13_17.isEmpty())) {
                com.yunke.helper.script.friendinfo.FetchContext v13_18 = v13_17.iterator();
                while (v13_18.hasNext()) {
                    if (v3_11.contains(((String) v13_18.next()))) {
                        v3_1 = 1;
                    }
                }
                v3_1 = 0;
            }
            if (v1_5 == null) {
                v13_0 = p24;
                v15_0 = this;
                v6_0 = "";
                v7_0 = "";
                v9_0 = "";
                if (v3_1 == null) {
                    v7_1 = v6_0;
                    v6_2 = v7_0;
                    v5_0 = v9_0;
                    v4_0 = v13_0;
                    v3_3 = v15_0;
                    if ((v5_0.length() != 0) || (v6_2.length() != 0)) {
                        v8.a = 0;
                        v8.b = 0;
                        v8.c = 0;
                        v8.d = 0;
                        v8.e = 0;
                        v8.j = 4;
                        if (v3_3.k(v4_0, v5_0, v6_2, v7_1, v8) == v2_2) {
                            return v2_2;
                        }
                    } else {
                        return "好友信息获取失败";
                    }
                } else {
                    v8.a = v15_0;
                    v8.b = v13_0;
                    v8.c = v7_0;
                    v8.d = v6_0;
                    v8.e = v9_0;
                    v8.f = v1_5;
                    v8.j = 2;
                    String v0_4 = com.yunke.helper.script.util.XhsScriptUtil.a.h(v8);
                    if (v0_4 != v2_2) {
                        v1_1 = v0_4;
                        v0_5 = v1_5;
                        v3_7 = v6_0;
                        v6_3 = v9_0;
                        v9_3 = v13_0;
                        v11_4 = v15_0;
                        if (((Boolean) v1_1).booleanValue()) {
                            v8.a = v11_4;
                            v8.b = v9_3;
                            v8.c = v7_0;
                            v8.d = v3_7;
                            v8.e = 0;
                            v8.j = 3;
                            v1_1 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.a.E(v8);
                            if (v1_1 != v2_2) {
                                Object v1_10 = ((com.yunke.repository.model.TiktokSendActionModel) v1_1);
                                String v0_10 = v11_4.f(v1_10.getName(), v1_10.getId());
                                String v6_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                String v12_1 = v1_10.getName();
                                Object v1_11 = v1_10.getId();
                                com.yunke.helper.script.friendinfo.FetchContext v13_10 = new StringBuilder();
                                v13_10.append("小红书登录人：name=");
                                v13_10.append(v12_1);
                                v13_10.append(", id=");
                                v13_10.append(v1_11);
                                v13_10.append(", alias=");
                                v13_10.append(v0_10);
                                v6_7.f(v13_10.toString());
                                v5_0 = v0_10;
                                v6_2 = v7_0;
                                v4_0 = v9_3;
                                v7_1 = v3_7;
                                v3_3 = v11_4;
                            }
                        } else {
                            if ((v0_5 != null) && (v7_0.length() != 0)) {
                                v5_0 = v6_3;
                            } else {
                                return "返回小红书首页失败";
                            }
                        }
                    }
                }
            } else {
                v8.a = this;
                v13_0 = p24;
                v8.b = p24;
                v8.c = "";
                v8.f = v1_5;
                v8.g = v3_1;
                v8.j = 1;
                String v11_0 = this.h(v8);
                if (v11_0 != v2_2) {
                    v11_1 = v1_5;
                    v1_1 = v11_0;
                    v15_0 = this;
                    v14_1 = "";
                    Object v1_2 = ((kotlin.Pair) v1_1);
                    v6_0 = ((String) v1_2.component1());
                    Object v1_4 = ((String) v1_2.component2());
                    v7_0 = v15_0.f(v6_0, v1_4);
                    String v12_0 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v9_2 = new StringBuilder();
                    v9_2.append("小红书好友：name=");
                    v9_2.append(v6_0);
                    v9_2.append(", id=");
                    v9_2.append(v1_4);
                    v9_2.append(", alias=");
                    v9_2.append(v7_0);
                    v12_0.f(v9_2.toString());
                    v1_5 = v11_1;
                    v9_0 = v14_1;
                }
            }
        } else {
            if (v3_4 == 1) {
                v3_1 = v8.g;
                v11_1 = v8.f;
                com.yunke.helper.script.friendinfo.FetchContext v13_6 = ((String) v8.c);
                String v14_3 = ((com.yunke.helper.script.friendinfo.FetchContext) v8.b);
                v15_0 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_1 = v13_6;
                v13_0 = v14_3;
            } else {
                if (v3_4 == 2) {
                    Object v3_8 = v8.f;
                    String v9_5 = ((String) v8.e);
                    String v11_3 = ((String) v8.d);
                    com.yunke.helper.script.friendinfo.FetchContext v13_8 = ((String) v8.c);
                    String v14_5 = ((com.yunke.helper.script.friendinfo.FetchContext) v8.b);
                    v15_0 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v8.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                    v0_5 = v3_8;
                    v6_3 = v9_5;
                    v3_7 = v11_3;
                    v7_0 = v13_8;
                    v9_3 = v14_5;
                } else {
                    if (v3_4 == 3) {
                        v3_7 = ((String) v8.d);
                        v7_0 = ((String) v8.c);
                        v9_3 = ((com.yunke.helper.script.friendinfo.FetchContext) v8.b);
                        v11_4 = ((com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher) v8.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v3_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_1);
                        }
                    }
                }
            }
        }
        return "";
    }
}
