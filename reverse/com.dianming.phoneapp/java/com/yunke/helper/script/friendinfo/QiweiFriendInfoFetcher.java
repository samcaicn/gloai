package com.yunke.helper.script.friendinfo;
public final class QiweiFriendInfoFetcher implements com.yunke.helper.script.friendinfo.FriendInfoFetcher {
    public static final com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher a;
    public static final int b;

    static QiweiFriendInfoFetcher()
    {
        com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher.a = new com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher();
        return;
    }

    private QiweiFriendInfoFetcher()
    {
        return;
    }

    public static final synthetic Object c(com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher p0, com.yunke.helper.script.friendinfo.FetchContext p1, String p2, String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return p0.g(p1, p2, p3, p4, p5);
    }

    private final String e(String p2, String p3)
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

    private final Object f(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$a)) {
            v0_2 = new com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$a) p11);
            String v1_9 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$a) p11).c;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$a) p11).c = (v1_9 - -2147483648);
            }
        }
        kotlin.Pair v11_1 = v0_2.a;
        String v1_8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_2.c;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            kotlin.Pair v11_11 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
            v0_2.c = 1;
            v11_1 = v11_11.l0(2000, v0_2);
            if (v11_1 == v1_8) {
                return v1_8;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        kotlin.Pair v11_14 = ((com.yunke.rpa.uni.UiObject) v11_1);
        if (v11_14 != null) {
            String v4_9;
            kotlin.Pair v11_16 = v11_14.l().top;
            String v1_13 = com.yunke.rpa.api.By.a.q("TextView").w0(1).F(2000);
            String v2_0 = 0;
            if (v1_13 == null) {
                v4_9 = 0;
            } else {
                v4_9 = new java.util.ArrayList();
                String v1_14 = v1_13.iterator();
                while (v1_14.hasNext()) {
                    String v5_5 = v1_14.next();
                    if (((com.yunke.rpa.uni.UiObject) v5_5).l().bottom <= (v11_16 + 10)) {
                        v4_9.add(v5_5);
                    }
                }
            }
            if (v4_9 == null) {
                v4_9 = kotlin.collections.CollectionsKt.emptyList();
            }
            String v1_16 = new java.util.ArrayList();
            String v4_11 = v4_9.iterator();
            while (v4_11.hasNext()) {
                String v5_4 = v4_11.next();
                if (((com.yunke.rpa.uni.UiObject) v5_4).Q0().length() > 0) {
                    v1_16.add(v5_4);
                }
            }
            String v4_13 = com.yunke.helper.script.Script.a.n();
            String v5_8 = v1_16.size();
            int v6_13 = new StringBuilder();
            v6_13.append("企微好友信息 候选数=");
            v6_13.append(v5_8);
            v6_13.append(" listTop=");
            v6_13.append(v11_16);
            com.yunke.util.j.c(v4_13, v6_13.toString());
            kotlin.Pair v11_20 = kotlin.collections.CollectionsKt.take(v1_16, 5).iterator();
            while (v11_20.hasNext()) {
                String v4_4 = ((com.yunke.rpa.uni.UiObject) v11_20.next());
                String v5_3 = com.yunke.helper.script.Script.a.n();
                int v6_1 = v4_4.Q0();
                int v7_2 = v4_4.l().top;
                String v4_6 = v4_4.l().bottom;
                int v8_2 = new StringBuilder();
                v8_2.append("  候选: text=");
                v8_2.append(v6_1);
                v8_2.append(" top=");
                v8_2.append(v7_2);
                v8_2.append(" bottom=");
                v8_2.append(v4_6);
                com.yunke.util.j.c(v5_3, v8_2.toString());
            }
            String v1_6;
            kotlin.Pair v11_23 = kotlin.collections.CollectionsKt.sortedWith(v1_16, new com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$fetchChattingTopNameAndCompany$$inlined$sortedBy$1());
            String v1_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(v11_23, 0));
            if (v1_3 == null) {
                v1_6 = 0;
            } else {
                String v1_4 = v1_3.Q0();
                if (v1_4 == null) {
                } else {
                    String v1_5 = new kotlin.text.Regex("\\(\\d+\\)\\s*$").replace(v1_4, "");
                    if (v1_5 == null) {
                    } else {
                        v1_6 = kotlin.text.StringsKt.trim(v1_5).toString();
                    }
                }
            }
            if (v1_6 == null) {
                v1_6 = "";
            }
            kotlin.Pair v11_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(v11_23, 1));
            if (v11_3 != null) {
                v2_0 = v11_3.Q0();
            }
            String v3_0;
            if (v2_0 != null) {
                v3_0 = v2_0;
            } else {
                v3_0 = "";
            }
            return kotlin.TuplesKt.to(v1_6, kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(v3_0, "＠", "", 0, 4, 0)).toString());
        } else {
            return kotlin.TuplesKt.to("", "");
        }
    }

    private final Object g(com.yunke.helper.script.friendinfo.FetchContext p15, String p16, String p17, String p18, kotlin.coroutines.Continuation p19)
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
        kotlin.Unit v15_2 = com.yunke.helper.script.wechat.WechatGetFriendInfoScript.a.d(p15.g(), p15.h(), new com.yunke.common.net.entity.WindowWebVariables(v4_0, v5_0, p16, p17, 0, 0, p18, "qiwei", 48, 0), p19);
        if (v15_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v15_2;
        }
    }

    public Object a(com.yunke.helper.script.friendinfo.FetchContext p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$c)) {
            v0_3 = new com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$c(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$c) p11);
            com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher v1_5 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$c) p11).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$c) p11).e = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher v1_3;
        String v4_0 = v0_3;
        String v11_2 = v4_0.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher v1_1 = v4_0.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            v4_0.a = this;
            v4_0.b = p10;
            v4_0.e = 1;
            v11_2 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4_0, 3, 0);
            if (v11_2 != v0_1) {
                v1_3 = this;
                if (((Boolean) v11_2).booleanValue()) {
                    v4_0.a = v1_3;
                    v4_0.b = p10;
                    v4_0.e = 2;
                    v11_2 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a.D(v4_0);
                    if (v11_2 != v0_1) {
                        String v11_6 = ((com.yunke.repository.model.TiktokSendActionModel) v11_2);
                        Object v10_9 = v11_6.getEnterprise();
                        if (v10_9.length() == 0) {
                            v10_9 = v11_6.getId();
                        }
                        String v3_4 = v1_3.e(v11_6.getName(), v10_9);
                        if (v3_4.length() != 0) {
                            String v5_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            String v11_7 = v11_6.getName();
                            com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$c v6_2 = new StringBuilder();
                            v6_2.append("企微登录人：name=");
                            v6_2.append(v11_7);
                            v6_2.append(", company=");
                            v6_2.append(v10_9);
                            v6_2.append(", alias=");
                            v6_2.append(v3_4);
                            v5_4.f(v6_2.toString());
                            v4_0.a = 0;
                            v4_0.b = 0;
                            v4_0.e = 3;
                            if (v1_3.g(p10, v3_4, "", "", v4_0) == v0_1) {
                                return v0_1;
                            }
                        } else {
                            return "登录人信息获取失败";
                        }
                    }
                } else {
                    return "返回企微首页失败";
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.helper.script.friendinfo.FetchContext) v4_0.b);
                v1_3 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v1_1 == 2) {
                    p10 = ((com.yunke.helper.script.friendinfo.FetchContext) v4_0.b);
                    v1_3 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher) v4_0.a);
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
        if (!(p25 instanceof com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$b)) {
            v2_1 = new com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$b(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$b) p25);
            Object v3_11 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$b) p25).j;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher$b) p25).j = (v3_11 - -2147483648);
            }
        }
        int v5_4;
        Object v3_1;
        com.yunke.helper.script.friendinfo.FetchContext v7_7;
        Object v3_6;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v4_2;
        Object v1_5;
        Object v3_2;
        com.yunke.helper.script.friendinfo.FetchContext v7_0;
        int v5_1;
        String v8_1;
        int v5_2;
        String v0_4;
        String v15_0;
        String v12_0;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v4_5;
        String v14_0;
        String v11_0;
        com.yunke.helper.script.friendinfo.FetchContext v7_11;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v6_0 = v2_1;
        Object v1_1 = v6_0.h;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_4 = v6_0.j;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Object v1_16 = kotlin.text.StringsKt.split$default(p24.h(), new String[] {","}), 0, 0, 6, 0);
            Object v3_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_16, 10));
            Object v1_17 = v1_16.iterator();
            while (v1_17.hasNext()) {
                v3_10.add(kotlin.text.StringsKt.trim(((String) v1_17.next())).toString());
            }
            Object v1_20 = kotlin.collections.CollectionsKt.listOf(new String[] {"4", "5", "6", "7"}));
            if ((v1_20 == null) || (!v1_20.isEmpty())) {
                Object v1_21 = v1_20.iterator();
                while (v1_21.hasNext()) {
                    if (v3_10.contains(((String) v1_21.next()))) {
                        v1_5 = 1;
                    }
                }
                v1_5 = 0;
            }
            com.yunke.helper.script.friendinfo.FetchContext v7_19 = kotlin.collections.CollectionsKt.listOf(new String[] {"1", "2", "3"}));
            if ((v7_19 == null) || (!v7_19.isEmpty())) {
                com.yunke.helper.script.friendinfo.FetchContext v7_20 = v7_19.iterator();
                while (v7_20.hasNext()) {
                    if (v3_10.contains(((String) v7_20.next()))) {
                        v3_1 = 1;
                    }
                }
                v3_1 = 0;
            }
            if (v1_5 == null) {
                v7_0 = p24;
                v15_0 = this;
                v11_0 = "";
                v12_0 = "";
                v14_0 = "";
                String v0_3 = v7_0;
                if (v3_1 == null) {
                    v4_2 = v0_3;
                    v5_2 = v11_0;
                    v7_7 = v12_0;
                    v3_2 = v15_0;
                    if ((v5_2.length() != 0) || (v14_0.length() != 0)) {
                        v6_0.a = 0;
                        v6_0.b = 0;
                        v6_0.c = 0;
                        v6_0.d = 0;
                        v6_0.e = 0;
                        v6_0.j = 4;
                        if (v3_2.g(v4_2, v5_2, v14_0, v7_7, v6_0) == v2_2) {
                            return v2_2;
                        }
                    } else {
                        return "好友信息获取失败";
                    }
                } else {
                    v6_0.a = v15_0;
                    v6_0.b = v0_3;
                    v6_0.c = v14_0;
                    v6_0.d = v12_0;
                    v6_0.e = v11_0;
                    v6_0.f = v1_5;
                    v6_0.j = 2;
                    Object v3_5 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v6_0, 3, 0);
                    if (v3_5 != v2_2) {
                        v5_4 = v0_3;
                        v0_4 = v1_5;
                        v1_1 = v3_5;
                        v3_6 = v12_0;
                        v4_5 = v14_0;
                        v7_11 = v15_0;
                        if (((Boolean) v1_1).booleanValue()) {
                            v6_0.a = v7_11;
                            v6_0.b = v5_4;
                            v6_0.c = v4_5;
                            v6_0.d = v3_6;
                            v6_0.e = 0;
                            v6_0.j = 3;
                            v1_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a.D(v6_0);
                            if (v1_1 != v2_2) {
                                Object v1_10 = ((com.yunke.repository.model.TiktokSendActionModel) v1_1);
                                String v0_8 = v1_10.getEnterprise();
                                if (v0_8.length() == 0) {
                                    v0_8 = v1_10.getId();
                                }
                                v11_0 = v7_11.e(v1_10.getName(), v0_8);
                                String v8_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                Object v1_11 = v1_10.getName();
                                String v12_4 = new StringBuilder();
                                v12_4.append("企微登录人：name=");
                                v12_4.append(v1_11);
                                v12_4.append(", company=");
                                v12_4.append(v0_8);
                                v12_4.append(", alias=");
                                v12_4.append(v11_0);
                                v8_10.f(v12_4.toString());
                                v7_7 = v3_6;
                                v3_2 = v7_11;
                                v14_0 = v4_5;
                                v4_2 = v5_4;
                                v5_2 = v11_0;
                            }
                        } else {
                            if ((v0_4 != null) && (v4_5.length() != 0)) {
                            } else {
                                return "返回企微首页失败";
                            }
                        }
                    }
                }
            } else {
                v6_0.a = this;
                v7_0 = p24;
                v6_0.b = p24;
                v6_0.c = "";
                v6_0.f = v1_5;
                v6_0.g = v3_1;
                v6_0.j = 1;
                int v5_0 = this.f(v6_0);
                if (v5_0 != v2_2) {
                    v5_1 = v1_5;
                    v1_1 = v5_0;
                    v15_0 = this;
                    v8_1 = "";
                    Object v1_2 = ((kotlin.Pair) v1_1);
                    String v11_2 = ((String) v1_2.component1());
                    Object v1_4 = ((String) v1_2.component2());
                    String v12_1 = v15_0.e(v11_2, v1_4);
                    String v14_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v4_1 = new StringBuilder();
                    v4_1.append("企微好友：name=");
                    v4_1.append(v11_2);
                    v4_1.append(", company=");
                    v4_1.append(v1_4);
                    v4_1.append(", alias=");
                    v4_1.append(v12_1);
                    v14_1.f(v4_1.toString());
                    v1_5 = v5_1;
                    v14_0 = v12_1;
                    v12_0 = v11_2;
                    v11_0 = v8_1;
                }
            }
        } else {
            if (v3_4 == 1) {
                v3_1 = v6_0.g;
                v5_1 = v6_0.f;
                com.yunke.helper.script.friendinfo.FetchContext v7_6 = ((String) v6_0.c);
                String v8_3 = ((com.yunke.helper.script.friendinfo.FetchContext) v6_0.b);
                v15_0 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_1 = v7_6;
                v7_0 = v8_3;
            } else {
                if (v3_4 == 2) {
                    Object v3_7 = v6_0.f;
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend v4_7 = ((String) v6_0.e);
                    int v5_6 = ((String) v6_0.d);
                    com.yunke.helper.script.friendinfo.FetchContext v7_10 = ((String) v6_0.c);
                    String v8_6 = ((com.yunke.helper.script.friendinfo.FetchContext) v6_0.b);
                    v15_0 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                    v0_4 = v3_7;
                    v11_0 = v4_7;
                    v3_6 = v5_6;
                    v4_5 = v7_10;
                    v5_4 = v8_6;
                } else {
                    if (v3_4 == 3) {
                        v3_6 = ((String) v6_0.d);
                        v4_5 = ((String) v6_0.c);
                        v5_4 = ((com.yunke.helper.script.friendinfo.FetchContext) v6_0.b);
                        v7_11 = ((com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher) v6_0.a);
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
