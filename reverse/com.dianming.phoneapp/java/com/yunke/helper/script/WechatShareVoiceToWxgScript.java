package com.yunke.helper.script;
public final class WechatShareVoiceToWxgScript {
    public static final com.yunke.helper.script.WechatShareVoiceToWxgScript a;
    private static com.yunke.common.net.entity.WxgVoiceTaskEntity b;
    public static final int c;

    static WechatShareVoiceToWxgScript()
    {
        com.yunke.helper.script.WechatShareVoiceToWxgScript.a = new com.yunke.helper.script.WechatShareVoiceToWxgScript();
        com.yunke.helper.script.WechatShareVoiceToWxgScript.c = 8;
        return;
    }

    private WechatShareVoiceToWxgScript()
    {
        return;
    }

    public static synthetic boolean e(com.yunke.helper.script.WechatShareVoiceToWxgScript p0, String p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.FALSE;
        }
        return p0.d(p1, p2);
    }

    private final com.yunke.rpa.uni.UiObject f(String p8)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(2000);
        com.yunke.rpa.uni.BySelector v3_7 = v0.z("切换到按住说话").P(1000);
        if (v3_7 != null) {
            v3_7.q0();
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将发送语音内容");
        v0.P0(1000);
        String v1_1 = v0.q("android.widget.Button").n0("按住 说话").P(2000);
        if (v1_1 != null) {
            return v1_1;
        } else {
            com.yunke.util.LogUtils.a.c("---找不到说话按钮");
            com.yunke.util.j.d("---找不到说话按钮--重复查找一下");
            int v8_1 = this.g(p8);
            if (v8_1 == 0) {
                v0.f();
                v0.P0(1000);
                v8_1 = 0;
            }
            return v8_1;
        }
    }

    public final String a(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        String v1_8 = new StringBuilder();
        v1_8.append("entity: ");
        v1_8.append(p9);
        com.yunke.util.LogUtils.a.c(v1_8.toString());
        String v9_4 = ((com.yunke.common.net.entity.WxgVoiceTaskEntity) com.yunke.util.GsonUtils.a.a(p9, com.yunke.common.net.entity.WxgVoiceTaskEntity));
        if (v9_4 != null) {
            String v1_2 = v9_4.getFriendWechatId();
            if ((v1_2 != null) && (v1_2.length() != 0)) {
                com.yunke.util.j.d("---chattingSendVoice--");
                String v1_5 = v9_4.getFriendWechatId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "taskEntity.friendWechatId");
                String v1_7 = this.f(v1_5);
                if (v1_7 != null) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在录制语音，请保持周边环境安静");
                    long v2_2 = ((long) ((v9_4.getVoiceDuration() * 1000) + 2000));
                    String v0_10 = new StringBuilder();
                    v0_10.append("---正在录制语音，长按时长--");
                    v0_10.append(v2_2);
                    com.yunke.util.j.d(v0_10.toString());
                    String v0_12 = v1_7.l();
                    String v1_9 = com.yunke.rpa.api.By.a;
                    v1_9.u0(v0_12.centerX(), v0_12.centerY(), v2_2);
                    android.content.Intent v4_3 = new android.content.Intent();
                    v4_3.putExtra("path", v9_4.getVoicePath());
                    v4_3.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.PlayAudioService"));
                    com.yunke.helper.UiApp.mContext.startService(v4_3);
                    v1_9.P0(v2_2);
                    v1_9.P0(1000);
                    v1_9.f();
                    v1_9.P0(1000);
                    String v9_5 = v9_4.getId();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_5);
                    return this.h(v9_5, "发送成功", "1");
                } else {
                    String v9_7 = v9_4.getId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "taskEntity.id");
                    return this.h(v9_7, "找不到说话按钮", "2");
                }
            } else {
                String v9_9 = v9_4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_9);
                return this.h(v9_9, "好友wxid为空", "2");
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(0);
            return this.h(0, "数据解析异常", "2");
        }
    }

    public final boolean b()
    {
        int v0_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("微信").P(1000);
        if (v0_7 != 0) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("跳转消息界面");
            v0_7.q0();
            return 1;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找不到微信图标---");
            return 0;
        }
    }

    public final boolean c()
    {
        String v0_5;
        com.yunke.util.j.d("---findFriendOrClickSearch--");
        String v0_4 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.getFriendRemark();
        }
        String v0_2;
        if (android.text.TextUtils.isEmpty(v0_5)) {
            String v0_1 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
            if (v0_1 == null) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.getFriendNickName();
            }
        } else {
            String v0_3 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
            if (v0_3 == null) {
            } else {
                v0_2 = v0_3.getFriendRemark();
            }
        }
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            com.yunke.rpa.uni.UiObject v2_2 = new StringBuilder();
            v2_2.append("---当前要查找的-");
            v2_2.append(v0_2);
            com.yunke.util.j.d(v2_2.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查找聊天列表好友");
            String v1_1 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("android.widget.ListView"), 0, 1, 0);
            if (v1_1 != null) {
                com.yunke.rpa.uni.UiObject v2_8 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "ID_FROM_BOOK_FRIENG");
                String v1_2 = v1_1.J(v2_8);
                if ((v1_2 != null) && (!v1_2.isEmpty())) {
                    String v1_3 = v1_2.iterator();
                    while (v1_3.hasNext()) {
                        com.yunke.rpa.uni.UiObject v2_12 = ((com.yunke.rpa.uni.UiObject) v1_3.next());
                        String v5_0 = v2_12.getText();
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("---view---");
                        v6_1.append(v5_0);
                        com.yunke.util.LogUtils.a.c(v6_1.toString());
                        if (kotlin.jvm.internal.Intrinsics.areEqual(String.valueOf(v2_12.getText()), v0_2)) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功找到好友，进入聊天界面");
                            com.yunke.util.j.d("---成功找到好友，进入聊天界面...--");
                            v2_12.q0();
                            return 1;
                        }
                    }
                }
            }
            com.yunke.util.j.d("---没找到去搜索好友---");
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将搜索查找好友");
        return 1;
    }

    public final boolean d(String p7, Boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "name");
        com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.api.By.a;
        int v1_6 = v0_3.q("android.widget.EditText").P(1000);
        if (v1_6 != 0) {
            v1_6.J0(p7);
        }
        v0_3.P0(2000);
        com.yunke.rpa.uni.UiObject v0_2 = v0_3.q("android.widget.ListView").P(3000);
        if (v0_2 != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p8, Boolean.TRUE)) {
                int v8_3 = new StringBuilder();
                v8_3.append("微信号: ");
                v8_3.append(p7);
                p7 = v8_3.toString();
            }
            int v2_3 = new StringBuilder();
            v2_3.append("--ss--");
            v2_3.append(p7);
            com.yunke.util.LogUtils.a.c(v2_3.toString());
            int v8_5 = v0_2.p();
            int v2_5 = 0;
            while (v2_5 < v8_5) {
                com.yunke.rpa.uni.UiObject v3_1 = v0_2.o(v2_5);
                if (v3_1 != null) {
                    com.yunke.rpa.uni.UiObject v3_2 = v3_1.N(com.yunke.rpa.api.By.a.R0(p7).m("TextView"));
                    if (v3_2 != null) {
                        v3_2.q0();
                        return 1;
                    }
                }
                v2_5++;
            }
        }
        return 0;
    }

    public final com.yunke.rpa.uni.UiObject g(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "wxid");
        long v1_3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "mContext");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(v1_3);
        String v0_3 = com.yunke.rpa.api.By.a;
        v0_3.P0(2000);
        com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
        v0_3.P0(2000);
        android.app.Application v5 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "mContext");
        com.yunke.helper.script.util.WechatScriptUtil.a.R(v5, "", p7);
        v0_3.P0(2000);
        com.yunke.rpa.uni.UiObject v7_3 = v0_3.z("切换到按住说话").P(1000);
        if (v7_3 != null) {
            v7_3.q0();
        }
        v0_3.P0(1000);
        return v0_3.q("android.widget.Button").n0("按住 说话").P(2000);
    }

    public final String h(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskStatus");
        com.yunke.common.net.request.WxgVoiceResultBody v0_7 = new StringBuilder();
        v0_7.append("--startService--result");
        v0_7.append(p4);
        com.yunke.util.j.d(v0_7.toString());
        return com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.WxgVoiceResultBody().id(p3).taskResultInfo(p4).taskStatus(p5));
    }

    public final boolean i(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        if (p8.length() != 0) {
            int v8_4;
            String v2_9 = new StringBuilder();
            v2_9.append("--ss--");
            v2_9.append(p8);
            com.yunke.util.LogUtils.a.c(v2_9.toString());
            int v8_3 = ((com.yunke.common.net.entity.WxgVoiceTaskEntity) com.yunke.util.GsonUtils.a.a(p8, com.yunke.common.net.entity.WxgVoiceTaskEntity));
            com.yunke.helper.script.WechatShareVoiceToWxgScript.b = v8_3;
            String v0_1 = 0;
            if (v8_3 == 0) {
                v8_4 = 0;
            } else {
                v8_4 = v8_3.getVoicePath();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_4);
            if (v8_4.length() != 0) {
                int v8_7;
                int v8_6 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
                if (v8_6 == 0) {
                    v8_7 = 0;
                } else {
                    v8_7 = Integer.valueOf(v8_6.getVoiceDuration());
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_7);
                if (v8_7.intValue() > 0) {
                    int v8_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v8_10.a().f("正在启动微信...");
                    com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                    String v2_4 = com.yunke.rpa.api.By.a;
                    v2_4.P0(2000);
                    com.yunke.helper.script.util.WechatScriptUtil v5 = com.yunke.helper.script.util.WechatScriptUtil.a;
                    if (v5.k()) {
                        v2_4.P0(2000);
                    }
                    if (v5.h0()) {
                        com.yunke.util.j.d("---成功返回首页--");
                        if (this.b()) {
                            v2_4.P0(1000);
                            com.yunke.util.j.d("---成功点击到消息界面--");
                            if (this.c()) {
                                String v1_1 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
                                if (v1_1 != null) {
                                    v0_1 = v1_1.getId();
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                                this.h(v0_1, "发送成功", "1");
                                com.yunke.util.j.d("---发送完成，即将返回首页...--");
                                v8_10.a().f("发送完成，即将返回首页...");
                                v5.h0();
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            int v8_13 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
                            if (v8_13 != 0) {
                                v0_1 = v8_13.getId();
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                            this.h(v0_1, "未能成功到达消息界面", "2");
                            return 0;
                        }
                    } else {
                        int v8_15 = com.yunke.helper.script.WechatShareVoiceToWxgScript.b;
                        if (v8_15 != 0) {
                            v0_1 = v8_15.getId();
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                        this.h(v0_1, "未能成功返回到首页", "2");
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
