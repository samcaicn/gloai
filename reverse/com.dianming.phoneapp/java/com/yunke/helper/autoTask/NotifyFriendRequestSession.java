package com.yunke.helper.autoTask;
public final class NotifyFriendRequestSession {
    public static final com.yunke.helper.autoTask.NotifyFriendRequestSession a = None;
    private static final String b = "通知好友请求";
    private static final long c = 1800000;
    private static final String d = "请求添加你为朋友";
    private static final int e = 100;
    private static final int f = 50;
    private static volatile long g;
    private static final kotlin.text.Regex h;
    private static final kotlin.text.Regex i;
    public static final int j;

    static NotifyFriendRequestSession()
    {
        com.yunke.helper.autoTask.NotifyFriendRequestSession.a = new com.yunke.helper.autoTask.NotifyFriendRequestSession();
        com.yunke.helper.autoTask.NotifyFriendRequestSession.h = new kotlin.text.Regex("([（(]\\[(图片|视频|表情)\\][）)]|[（(](图片|视频|表情)[）)]|\\[(图片|视频|表情)\\])$");
        com.yunke.helper.autoTask.NotifyFriendRequestSession.i = new kotlin.text.Regex("[（(][^（）()]*[）)]$");
        com.yunke.helper.autoTask.NotifyFriendRequestSession.j = 8;
        return;
    }

    private NotifyFriendRequestSession()
    {
        return;
    }

    public static synthetic void a(StringBuilder p0, int p1)
    {
        com.yunke.helper.autoTask.NotifyFriendRequestSession.m(p0, p1);
        return;
    }

    private final java.util.List j()
    {
        java.util.ArrayList v0_10 = com.yunke.common.utils.b0.h("key_notify_passive_friend_names", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            java.util.ArrayList v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.autoTask.NotifyFriendRequestSession$loadNames$list$1().getType()));
            if (v0_2 != null) {
                java.util.ArrayList v0_3 = kotlin.collections.CollectionsKt.toMutableList(v0_2);
                if (v0_3 != null) {
                    return v0_3;
                } else {
                }
            }
            return new java.util.ArrayList();
        } else {
            return new java.util.ArrayList();
        }
    }

    private static final void m(StringBuilder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$sb");
        if (((126976 > p2) || (p2 >= 129792)) && (((9728 > p2) || (p2 >= 10176)) && ((p2 != 65039) && (p2 != 8205)))) {
            p1.appendCodePoint(p2);
        }
        return;
    }

    private final void p(java.util.List p3)
    {
        try {
            com.yunke.common.utils.b0.s("key_notify_passive_friend_names", new com.google.gson.Gson().toJson(p3));
            return;
        } catch (String v3_3) {
            String v3_4 = v3_3.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("人名Store：保存异常=");
            v0_2.append(v3_4);
            com.yunke.util.j.c("通知好友请求", v0_2.toString());
            return;
        }
    }

    private final void q(java.util.List p12)
    {
        if (p12.size() > 100) {
            String v2_0 = kotlin.collections.CollectionsKt.joinToString$default(p12.subList(0, 50), ",", 0, 0, 0, 0, 0, 62, 0);
            p12.subList(0, 50).clear();
            String v0_2 = p12.size();
            String v1_2 = new StringBuilder();
            v1_2.append("人名Store：超过100 条，裁掉最早50 条（");
            v1_2.append(v2_0);
            v1_2.append("），剩余=");
            v1_2.append(v0_2);
            com.yunke.util.j.a("通知好友请求", v1_2.toString());
        }
        this.p(p12);
        return;
    }

    public final declared_synchronized boolean b(String p7)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "null")) {
                int v0_5 = this.j();
                StringBuilder v2_0 = v0_5.iterator();
                while (v2_0.hasNext()) {
                    String v3_1 = v2_0.next();
                    if (com.yunke.helper.autoTask.NotifyFriendRequestSession.a.i(((String) v3_1), p7)) {
                    }
                    String v3_2 = ((String) v3_1);
                    if (v3_2 == null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
                        v0_5.add(p7);
                        this.q(v0_5);
                        int v0_1 = v0_5.size();
                        StringBuilder v2_2 = new StringBuilder();
                        v2_2.append("人名Store：新增[");
                        v2_2.append(p7);
                        v2_2.append("]，当前数量=");
                        v2_2.append(v0_1);
                        com.yunke.util.j.a("通知好友请求", v2_2.toString());
                        return 1;
                    } else {
                        StringBuilder v2_4 = new StringBuilder();
                        v2_4.append("人名Store：[");
                        v2_4.append(p7);
                        v2_4.append("] 已存在（匹配[");
                        v2_4.append(v3_2);
                        v2_4.append("]），跳过");
                        com.yunke.util.j.a("通知好友请求", v2_4.toString());
                        return 0;
                    }
                }
                v3_1 = 0;
            } else {
            }
        }
        return 0;
    }

    public final com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel c()
    {
        if (!this.h()) {
            return com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.a;
        } else {
            return com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.b;
        }
    }

    public final declared_synchronized void d()
    {
        if (!this.j().isEmpty()) {
            com.yunke.common.utils.b0.s("key_notify_passive_friend_names", "");
            com.yunke.util.j.a("通知好友请求", "人名Store：验证完成，已清空");
        }
        return;
    }

    public final declared_synchronized boolean e()
    {
        Throwable v0_0 = this.h();
        com.yunke.helper.autoTask.NotifyFriendRequestSession.g = 0;
        String v2_2 = new StringBuilder();
        v2_2.append("会话消费：本次是否通知启动=");
        v2_2.append(v0_0);
        com.yunke.util.j.a("通知好友请求", v2_2.toString());
        return v0_0;
    }

    public final String f(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p6);
            String v6_9 = kotlin.text.StringsKt.trim(p6).toString();
            if (kotlin.text.StringsKt.endsWith$default(v6_9, "请求添加你为朋友", 0, 2, 0)) {
                String v6_3 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSuffix(v6_9, "请求添加你为朋友")).toString();
                do {
                    int v0_2 = kotlin.text.Regex.find$default(com.yunke.helper.autoTask.NotifyFriendRequestSession.h, v6_3, 0, 2, 0);
                    if (v0_2 != 0) {
                        String v6_4 = v6_3.substring(0, v0_2.getRange().getFirst());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "this as java.lang.String…ing(startIndex, endIndex)");
                        v6_3 = kotlin.text.StringsKt.trim(v6_4).toString();
                    } else {
                        int v0_7 = kotlin.text.Regex.find$default(com.yunke.helper.autoTask.NotifyFriendRequestSession.i, v6_3, 0, 2, 0);
                        if ((v0_7 != 0) && (v0_7.getRange().getFirst() > 0)) {
                            String v6_6 = v6_3.substring(0, v0_7.getRange().getFirst());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "this as java.lang.String…ing(startIndex, endIndex)");
                            v6_3 = kotlin.text.StringsKt.trim(v6_6).toString();
                        }
                        if (v6_3.length() != 0) {
                            return v6_3;
                        } else {
                            return 0;
                        }
                    }
                } while(v6_3.length() != 0);
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final java.util.List g()
    {
        return this.j();
    }

    public final boolean h()
    {
        if ((com.yunke.helper.autoTask.NotifyFriendRequestSession.g == 0) || ((System.currentTimeMillis() - com.yunke.helper.autoTask.NotifyFriendRequestSession.g) >= 1800000)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean i(String p5, String p6)
    {
        int v5_1 = this.l(p5);
        String v6_1 = this.l(p6);
        if ((v5_1.length() != 0) && (v6_1.length() != 0)) {
            if ((!kotlin.text.StringsKt.contains$default(v5_1, v6_1, 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v6_1, v5_1, 0, 2, 0))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final declared_synchronized void k()
    {
        com.yunke.helper.autoTask.NotifyFriendRequestSession.g = System.currentTimeMillis();
        com.yunke.util.j.a("通知好友请求", "会话标记：通知启动会话已建立");
        return;
    }

    public final String l(String p17)
    {
        if (!android.text.TextUtils.isEmpty(p17)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p17);
            String v0_1 = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(p17, "（", "(", 0, 4, 0), "）", ")", 0, 4, 0);
            String v2_2 = new StringBuilder();
            v0_1.codePoints().forEach(new com.yunke.helper.autoTask.l(v2_2));
            String v0_3 = v2_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "sb.toString()");
            return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(new kotlin.text.Regex("\\[[^\\]]*\\]").replace(v0_3, ""), " ", "", 0, 4, 0), "　", "", 0, 4, 0), "\n", "", 0, 4, 0), "\r", "", 0, 4, 0)).toString();
        } else {
            return "";
        }
    }

    public final declared_synchronized void n(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "null")) {
                int v0_4 = this.j();
                String v1_0 = v0_4.size();
                kotlin.collections.CollectionsKt.removeAll(v0_4, new com.yunke.helper.autoTask.NotifyFriendRequestSession$a(p5));
                if (v0_4.size() != v1_0) {
                    this.p(v0_4);
                    int v0_1 = v0_4.size();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("人名Store：核销[");
                    v2_4.append(p5);
                    v2_4.append("]，剩余=");
                    v2_4.append(v0_1);
                    com.yunke.util.j.a("通知好友请求", v2_4.toString());
                }
                return;
            } else {
            }
        }
        return;
    }

    public final declared_synchronized void o()
    {
        if (com.yunke.helper.autoTask.NotifyFriendRequestSession.g != 0) {
            com.yunke.helper.autoTask.NotifyFriendRequestSession.g = 0;
            com.yunke.util.j.a("通知好友请求", "会话标记：已回收");
        }
        return;
    }
}
