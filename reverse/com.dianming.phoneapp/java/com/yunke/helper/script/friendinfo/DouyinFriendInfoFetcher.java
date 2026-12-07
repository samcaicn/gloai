package com.yunke.helper.script.friendinfo;
public final class DouyinFriendInfoFetcher implements com.yunke.helper.script.friendinfo.FriendInfoFetcher {
    public static final com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher a;
    public static final int b;

    static DouyinFriendInfoFetcher()
    {
        com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher.a = new com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher();
        return;
    }

    private DouyinFriendInfoFetcher()
    {
        return;
    }

    public static final synthetic Object c(com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher p0, com.yunke.helper.script.friendinfo.FetchContext p1, String p2, String p3, String p4, kotlin.coroutines.Continuation p5)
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

    private final Object f(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$b)) {
            v0_3 = new com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$b(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$b) p5);
            StringBuilder v1_4 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$b) p5).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$b) p5).c = (v1_4 - -2147483648);
            }
        }
        kotlin.Pair v5_1 = v0_3.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_3.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v5_1);
                v0_3.c = 1;
                v5_1 = com.yunke.helper.script.wechat.WechatLastMessageScript.a.R(v0_3);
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
        } catch (kotlin.Pair v5_5) {
            String v0_5 = com.yunke.helper.script.Script.a.n();
            kotlin.Pair v5_6 = v5_5.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("抖音获取好友信息异常：");
            v1_3.append(v5_6);
            com.yunke.util.j.c(v0_5, v1_3.toString());
            return kotlin.TuplesKt.to("", "");
        }
        return ((kotlin.Pair) v5_1);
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
        kotlin.Unit v15_2 = com.yunke.helper.script.wechat.WechatGetFriendInfoScript.a.d(p15.g(), p15.h(), new com.yunke.common.net.entity.WindowWebVariables(v4_0, v5_0, p16, p17, 0, 0, p18, "douyin", 48, 0), p19);
        if (v15_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v15_2;
        }
    }

    public Object a(com.yunke.helper.script.friendinfo.FetchContext p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$c)) {
            v0_3 = new com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$c(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$c) p11);
            com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher v1_4 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$c) p11).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$c) p11).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher v1_2;
        com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$c v6 = v0_3;
        int v11_2 = v6.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher v1_1 = v6.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            v6.a = this;
            v6.b = p10;
            v6.e = 1;
            v11_2 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v6);
            if (v11_2 != v0_1) {
                v1_2 = this;
                if (((Boolean) v11_2).booleanValue()) {
                    v6.a = v1_2;
                    v6.b = p10;
                    v6.e = 2;
                    v11_2 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.V(v6);
                    if (v11_2 != v0_1) {
                        int v11_7 = ((com.yunke.repository.model.TiktokSendActionModel) v11_2);
                        String v3_3 = v1_2.e(v11_7.getName(), v11_7.getId());
                        if (v3_3.length() != 0) {
                            String v4_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            String v5_0 = v11_7.getName();
                            int v11_8 = v11_7.getId();
                            StringBuilder v7_1 = new StringBuilder();
                            v7_1.append("抖音登录人：name=");
                            v7_1.append(v5_0);
                            v7_1.append(", id=");
                            v7_1.append(v11_8);
                            v7_1.append(", alias=");
                            v7_1.append(v3_3);
                            v4_4.f(v7_1.toString());
                            v6.a = 0;
                            v6.b = 0;
                            v6.e = 3;
                            if (v1_2.g(p10, v3_3, "", "", v6) == v0_1) {
                                return v0_1;
                            }
                        } else {
                            return "登录人信息获取失败";
                        }
                    }
                } else {
                    return "返回抖音首页失败";
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.helper.script.friendinfo.FetchContext) v6.b);
                v1_2 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher) v6.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v1_1 == 2) {
                    p10 = ((com.yunke.helper.script.friendinfo.FetchContext) v6.b);
                    v1_2 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher) v6.a);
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
        if (!(p25 instanceof com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$a)) {
            v2_1 = new com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$a(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$a) p25);
            Object v3_12 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$a) p25).j;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$a) p25).j = (v3_12 - -2147483648);
            }
        }
        String v9_3;
        String v11_4;
        com.yunke.helper.script.friendinfo.FetchContext v5_0;
        String v6_0;
        Object v3_1;
        String v6_2;
        Object v3_3;
        String v6_3;
        String v15_0;
        String v14_1;
        Object v3_7;
        String v7_0;
        com.yunke.helper.script.friendinfo.FetchContext v13_0;
        String v7_1;
        Object v1_5;
        String v9_0;
        String v11_1;
        com.yunke.helper.script.friendinfo.FetchContext v4_0;
        String v0_5;
        com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher$a v8 = v2_1;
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
                        if (v3_3.g(v4_0, v5_0, v6_2, v7_1, v8) == v2_2) {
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
                    String v0_4 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v8);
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
                            v1_1 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.V(v8);
                            if (v1_1 != v2_2) {
                                Object v1_10 = ((com.yunke.repository.model.TiktokSendActionModel) v1_1);
                                String v0_10 = v11_4.e(v1_10.getName(), v1_10.getId());
                                String v6_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                String v12_1 = v1_10.getName();
                                Object v1_11 = v1_10.getId();
                                com.yunke.helper.script.friendinfo.FetchContext v13_10 = new StringBuilder();
                                v13_10.append("抖音登录人：name=");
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
                                return "返回抖音首页失败";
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
                String v11_0 = this.f(v8);
                if (v11_0 != v2_2) {
                    v11_1 = v1_5;
                    v1_1 = v11_0;
                    v15_0 = this;
                    v14_1 = "";
                    Object v1_2 = ((kotlin.Pair) v1_1);
                    v6_0 = ((String) v1_2.component1());
                    Object v1_4 = ((String) v1_2.component2());
                    v7_0 = v15_0.e(v6_0, v1_4);
                    String v12_0 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v9_2 = new StringBuilder();
                    v9_2.append("抖音好友：name=");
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
                v15_0 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher) v8.a);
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
                    v15_0 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher) v8.a);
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
                        v11_4 = ((com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher) v8.a);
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
