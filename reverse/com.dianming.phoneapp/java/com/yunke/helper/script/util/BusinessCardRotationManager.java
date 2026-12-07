package com.yunke.helper.script.util;
public final class BusinessCardRotationManager {
    public static final com.yunke.helper.script.util.BusinessCardRotationManager a = None;
    private static final String b = "BusinessCardRotationManager";
    private static final String c = "used_business_cards_keys";
    public static final int d;

    static BusinessCardRotationManager()
    {
        com.yunke.helper.script.util.BusinessCardRotationManager.a = new com.yunke.helper.script.util.BusinessCardRotationManager();
        return;
    }

    private BusinessCardRotationManager()
    {
        return;
    }

    private final void a()
    {
        try {
            com.yunke.common.utils.b0.s("used_business_cards_keys", "");
            com.yunke.util.j.a("BusinessCardRotationManager", "清除所有已使用企微信息记录");
            return;
        } catch (String v1_3) {
            String v1_4 = v1_3.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("清除已使用企微信息记录失败: ");
            v2_1.append(v1_4);
            com.yunke.util.j.c("BusinessCardRotationManager", v2_1.toString());
            return;
        }
    }

    private final String b(com.yunke.common.net.WecomModel p3)
    {
        String v0_0 = p3.getNickname();
        String v3_2 = p3.getCompanyName();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_0);
        v1_1.append("_");
        v1_1.append(v3_2);
        return v1_1.toString();
    }

    private final java.util.Set i()
    {
        java.util.Set v0_7 = com.yunke.common.utils.b0.h("used_business_cards_keys", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "usedKeysJson");
        if (v0_7.length() <= 0) {
            return kotlin.collections.SetsKt.emptySet();
        } else {
            java.util.Set v0_3 = ((java.util.Set) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.script.util.BusinessCardRotationManager$getUsedCardKeys$type$1().getType()));
            if (v0_3 != null) {
                return v0_3;
            } else {
                return kotlin.collections.SetsKt.emptySet();
            }
        }
    }

    private final java.util.List k()
    {
        java.util.List v0_0 = "BusinessCardRotationManager";
        java.util.List v1_1 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "it");
        com.yunke.common.net.AutoMaticFriendVerificationModel v3_2 = 0;
        if (v1_1.length() <= 0) {
            v1_1 = 0;
        } else {
        }
        if (v1_1 != null) {
            v3_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) new com.google.gson.Gson().fromJson(v1_1, com.yunke.common.net.AutoMaticFriendVerificationModel));
        }
        if ((v3_2 == null) || (v3_2.getSendCardToWecom() != 0)) {
            if (v3_2 != null) {
                java.util.List v1_4 = v3_2.getWecoms();
                if (v1_4 != null) {
                    return v1_4;
                } else {
                }
            }
            return kotlin.collections.CollectionsKt.emptyList();
        } else {
            com.yunke.util.j.a("BusinessCardRotationManager", "sendCardToWecom 为 0，不启用企微名片功能");
            v0_0 = kotlin.collections.CollectionsKt.emptyList();
            return v0_0;
        }
    }

    private final void l(com.yunke.common.net.WecomModel p5)
    {
        try {
            StringBuilder v1_4 = kotlin.collections.CollectionsKt.toMutableSet(this.i());
            String v5_6 = this.b(p5);
            v1_4.add(v5_6);
            com.yunke.common.utils.b0.s("used_business_cards_keys", new com.google.gson.Gson().toJson(v1_4));
            StringBuilder v1_0 = v1_4.size();
            String v2_2 = new StringBuilder();
            v2_2.append("标记企微信息为已使用: ");
            v2_2.append(v5_6);
            v2_2.append("，已使用数量: ");
            v2_2.append(v1_0);
            com.yunke.util.j.a("BusinessCardRotationManager", v2_2.toString());
            return;
        } catch (String v5_3) {
            String v5_4 = v5_3.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("标记企微信息为已使用失败: ");
            v1_3.append(v5_4);
            com.yunke.util.j.c("BusinessCardRotationManager", v1_3.toString());
            return;
        }
    }

    public static synthetic void p(com.yunke.helper.script.util.BusinessCardRotationManager p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 5;
        }
        p0.o(p1);
        return;
    }

    public final int c()
    {
        return this.k().size();
    }

    public final kotlin.Pair d()
    {
        String v0_0 = this.k();
        if (!v0_0.isEmpty()) {
            String v1_3 = this.i();
            String v3_3 = v0_0.iterator();
            while (v3_3.hasNext()) {
                String v4_1 = v3_3.next();
                if (!v1_3.contains(com.yunke.helper.script.util.BusinessCardRotationManager.a.b(((com.yunke.common.net.WecomModel) v4_1)))) {
                }
                String v4_2 = ((com.yunke.common.net.WecomModel) v4_1);
                if (v4_2 == null) {
                    v4_2 = ((com.yunke.common.net.WecomModel) kotlin.collections.CollectionsKt.first(v0_0));
                }
                String v0_2 = v4_2.getNickname();
                String v1_1 = v4_2.getCompanyName();
                String v3_1 = new StringBuilder();
                v3_1.append("当前企微信息: searchName=");
                v3_1.append(v0_2);
                v3_1.append(", workName=");
                v3_1.append(v1_1);
                com.yunke.util.j.a("BusinessCardRotationManager", v3_1.toString());
                return new kotlin.Pair(v0_2, v1_1);
            }
            v4_1 = 0;
        } else {
            com.yunke.util.j.a("BusinessCardRotationManager", "没有可用的企微信息");
            return new kotlin.Pair("", "");
        }
    }

    public final com.yunke.common.net.WecomModel e()
    {
        com.yunke.common.net.WecomModel v0_0 = this.k();
        String v2_0 = 0;
        if (!v0_0.isEmpty()) {
            String v1_3 = this.i();
            String v4_0 = v0_0.iterator();
            while (v4_0.hasNext()) {
                String v5_1 = v4_0.next();
                if (!v1_3.contains(com.yunke.helper.script.util.BusinessCardRotationManager.a.b(((com.yunke.common.net.WecomModel) v5_1)))) {
                    v2_0 = v5_1;
                    break;
                }
            }
            String v2_1 = ((com.yunke.common.net.WecomModel) v2_0);
            if (v2_1 == null) {
                com.yunke.util.j.a("BusinessCardRotationManager", "所有企微信息已使用完，清除记录重新开始");
                this.a();
                com.yunke.common.net.WecomModel v0_2 = ((com.yunke.common.net.WecomModel) kotlin.collections.CollectionsKt.first(v0_0));
                this.l(v0_2);
                String v2_3 = v0_2.getNickname();
                String v5_2 = v0_2.getCompanyName();
                StringBuilder v6_5 = new StringBuilder();
                v6_5.append("重新开始，使用第一个企微信息: ");
                v6_5.append(v2_3);
                v6_5.append("(");
                v6_5.append(v5_2);
                v6_5.append(")");
                com.yunke.util.j.a("BusinessCardRotationManager", v6_5.toString());
                return v0_2;
            } else {
                this.l(v2_1);
                com.yunke.common.net.WecomModel v0_3 = v2_1.getNickname();
                String v5_3 = v2_1.getCompanyName();
                StringBuilder v6_7 = new StringBuilder();
                v6_7.append("使用企微信息: ");
                v6_7.append(v0_3);
                v6_7.append("(");
                v6_7.append(v5_3);
                v6_7.append(")");
                com.yunke.util.j.a("BusinessCardRotationManager", v6_7.toString());
                return v2_1;
            }
        } else {
            com.yunke.util.j.a("BusinessCardRotationManager", "没有可用的企微信息");
            return 0;
        }
    }

    public final int f()
    {
        return Math.max(0, (this.c() - this.h()));
    }

    public final String g()
    {
        String v0_0 = this.k();
        String v1_0 = v0_0.size();
        StringBuilder v2_2 = this.h();
        String v3_1 = this.f();
        if (!v0_0.isEmpty()) {
            String v4_0 = this.i();
            String v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                String v5_1 = v0_1.next();
                if (!v4_0.contains(com.yunke.helper.script.util.BusinessCardRotationManager.a.b(((com.yunke.common.net.WecomModel) v5_1)))) {
                }
                String v5_2 = ((com.yunke.common.net.WecomModel) v5_1);
                if (v5_2 == null) {
                    StringBuilder v2_1 = new StringBuilder();
                    v2_1.append("所有企微信息已使用完，将重新开始 [总数:");
                    v2_1.append(v1_0);
                    v2_1.append("]");
                    return v2_1.toString();
                } else {
                    String v4_1 = v5_2.getNickname();
                    String v5_3 = v5_2.getCompanyName();
                    StringBuilder v6_5 = new StringBuilder();
                    v6_5.append("下一个企微信息: ");
                    v6_5.append(v4_1);
                    v6_5.append("(");
                    v6_5.append(v5_3);
                    v6_5.append(") [已用:");
                    v6_5.append(v2_2);
                    v6_5.append("/");
                    v6_5.append(v1_0);
                    v6_5.append(", 剩余:");
                    v6_5.append(v3_1);
                    v6_5.append("]");
                    return v6_5.toString();
                }
            }
            v5_1 = 0;
        } else {
            return "无可用企微信息";
        }
    }

    public final int h()
    {
        return this.i().size();
    }

    public final String j()
    {
        String v0_0 = this.i();
        StringBuilder v1_2 = this.k();
        String v2_2 = new java.util.ArrayList();
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            String v3_2 = ((String) v0_3.next());
            String v4_1 = v1_2.iterator();
            do {
                StringBuilder v5_2;
                String v6_1 = 0;
                if (!v4_1.hasNext()) {
                    v5_2 = 0;
                    break;
                } else {
                    v5_2 = v4_1.next();
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.util.BusinessCardRotationManager.a.b(((com.yunke.common.net.WecomModel) v5_2)), v3_2));
            StringBuilder v5_3 = ((com.yunke.common.net.WecomModel) v5_2);
            if (v5_3 != null) {
                String v3_3 = v5_3.getNickname();
                String v4_2 = v5_3.getCompanyName();
                StringBuilder v5_5 = new StringBuilder();
                v5_5.append(v3_3);
                v5_5.append("(");
                v5_5.append(v4_2);
                v5_5.append(")");
                v6_1 = v5_5.toString();
            }
            if (v6_1 != null) {
                v2_2.add(v6_1);
            }
        }
        String v0_1 = kotlin.collections.CollectionsKt.joinToString$default(v2_2, ", ", 0, 0, 0, 0, 0, 62, 0);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("已使用企微信息: ");
        v1_1.append(v0_1);
        return v1_1.toString();
    }

    public final boolean m(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "searchName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "workName");
        String v0_4 = this.k().iterator();
        while (v0_4.hasNext()) {
            StringBuilder v1_0 = v0_4.next();
            String v2_1 = ((com.yunke.common.net.WecomModel) v1_0);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getNickname(), p5)) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getCompanyName(), p6))) {
            }
            StringBuilder v1_1 = ((com.yunke.common.net.WecomModel) v1_0);
            if (v1_1 == null) {
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("未找到匹配的企微信息: searchName=");
                v1_3.append(p5);
                v1_3.append(", workName=");
                v1_3.append(p6);
                com.yunke.util.j.c("BusinessCardRotationManager", v1_3.toString());
                return 0;
            } else {
                this.l(v1_1);
                int v5_4 = v1_1.getNickname();
                String v6_1 = v1_1.getCompanyName();
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append("根据信息标记企微信息为已使用: ");
                v1_5.append(v5_4);
                v1_5.append("(");
                v1_5.append(v6_1);
                v1_5.append(")");
                com.yunke.util.j.a("BusinessCardRotationManager", v1_5.toString());
                return 1;
            }
        }
        v1_0 = 0;
    }

    public final void n()
    {
        this.a();
        com.yunke.util.j.a("BusinessCardRotationManager", "重置已使用企微信息记录");
        return;
    }

    public final void o(int p8)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("开始测试企微信息轮询，测试次数: ");
        v0_1.append(p8);
        com.yunke.util.j.a("BusinessCardRotationManager", v0_1.toString());
        StringBuilder v0_2 = this.g();
        String v2_1 = new StringBuilder();
        v2_1.append("初始状态: ");
        v2_1.append(v0_2);
        com.yunke.util.j.a("BusinessCardRotationManager", v2_1.toString());
        StringBuilder v0_4 = 0;
        while (v0_4 < p8) {
            v0_4++;
            String v2_4 = com.yunke.helper.script.util.BusinessCardRotationManager.a;
            String v3_1 = v2_4.g();
            String v4_1 = new StringBuilder();
            v4_1.append("第");
            v4_1.append(v0_4);
            v4_1.append("次轮询前状态: ");
            v4_1.append(v3_1);
            com.yunke.util.j.a("BusinessCardRotationManager", v4_1.toString());
            String v3_3 = v2_4.e();
            if (v3_3 == null) {
                String v2_6 = new StringBuilder();
                v2_6.append("第");
                v2_6.append(v0_4);
                v2_6.append("次轮询: 无可用企微信息");
                com.yunke.util.j.a("BusinessCardRotationManager", v2_6.toString());
            } else {
                String v2_8 = v2_4.b(v3_3);
                String v4_2 = v3_3.getNickname();
                String v3_5 = v3_3.getCompanyName();
                StringBuilder v6_2 = new StringBuilder();
                v6_2.append("第");
                v6_2.append(v0_4);
                v6_2.append("次轮询: 使用企微信息 ");
                v6_2.append(v4_2);
                v6_2.append("(");
                v6_2.append(v3_5);
                v6_2.append(")，key=");
                v6_2.append(v2_8);
                com.yunke.util.j.a("BusinessCardRotationManager", v6_2.toString());
            }
        }
        String v8_1 = this.g();
        StringBuilder v0_6 = new StringBuilder();
        v0_6.append("测试完成，最终状态: ");
        v0_6.append(v8_1);
        com.yunke.util.j.a("BusinessCardRotationManager", v0_6.toString());
        String v8_3 = this.i();
        StringBuilder v0_8 = new StringBuilder();
        v0_8.append("已使用企微信息keys: ");
        v0_8.append(v8_3);
        com.yunke.util.j.a("BusinessCardRotationManager", v0_8.toString());
        return;
    }
}
