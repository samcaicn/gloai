package com.yunke.helper.autoTask;
public final class AiGetAppSettingUtil {
    public static final com.yunke.helper.autoTask.AiGetAppSettingUtil a;
    public static final int b;

    static AiGetAppSettingUtil()
    {
        com.yunke.helper.autoTask.AiGetAppSettingUtil.a = new com.yunke.helper.autoTask.AiGetAppSettingUtil();
        return;
    }

    private AiGetAppSettingUtil()
    {
        return;
    }

    public static synthetic boolean A(com.yunke.helper.autoTask.AiGetAppSettingUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        return p0.z(p1);
    }

    private final java.util.List a()
    {
        java.util.List v0_4 = com.yunke.common.utils.b0.h("KEY_PLATFORMS_MORE_SEND_GET_SETTING", "");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            java.util.List v0_2 = ((com.yunke.common.net.entity.PlatformsMessageMqttAllEntity) new com.google.gson.Gson().fromJson(v0_4, new com.yunke.helper.autoTask.AiGetAppSettingUtil$getAllAppSetting$settingModel$1().getType()));
            if (v0_2 != null) {
                if (v0_2.getGlobalSwitch() != 0) {
                    return v0_2.getPlatforms();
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

    private final com.yunke.repository.model.MsgReplyConfigsEntity b(String p6)
    {
        java.util.Iterator v0_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
        Object v2 = 0;
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            java.util.Iterator v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != null) {
                java.util.Iterator v0_3 = v0_2.f();
                if (v0_3 != null) {
                    java.util.Iterator v0_4 = v0_3.getMsgReplyConfigs();
                    if (v0_4 != null) {
                        java.util.Iterator v0_5 = v0_4.iterator();
                        while (v0_5.hasNext()) {
                            Object v1_2 = v0_5.next();
                            boolean v3_1 = ((com.yunke.repository.model.MsgReplyConfigsEntity) v1_2);
                            if (v3_1) {
                                boolean v3_2 = v3_1.getPlatform();
                                if ((v3_2) && (kotlin.text.StringsKt.equals(v3_2, p6, 1) == 1)) {
                                    v2 = v1_2;
                                    break;
                                }
                            }
                        }
                        v2 = ((com.yunke.repository.model.MsgReplyConfigsEntity) v2);
                    }
                }
            } else {
                return 0;
            }
        }
        return v2;
    }

    private final com.yunke.common.net.entity.PlatformConfig d(String p6)
    {
        Object v1 = 0;
        if (!android.text.TextUtils.isEmpty(p6)) {
            java.util.Iterator v0_1 = this.a();
            if (v0_1 != null) {
                java.util.Iterator v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    Object v2_1 = v0_2.next();
                    boolean v3_1 = ((com.yunke.common.net.entity.PlatformConfig) v2_1);
                    if (v3_1) {
                        boolean v3_2 = v3_1.getPlatformCode();
                        if ((v3_2) && (kotlin.text.StringsKt.equals(v3_2, p6, 1) == 1)) {
                            v1 = v2_1;
                            break;
                        }
                    }
                }
                v1 = ((com.yunke.common.net.entity.PlatformConfig) v1);
            }
            return v1;
        } else {
            return 0;
        }
    }

    public static synthetic String n(com.yunke.helper.autoTask.AiGetAppSettingUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.m(p1);
    }

    public static synthetic String t(com.yunke.helper.autoTask.AiGetAppSettingUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.s(p1);
    }

    private final boolean y(String p9)
    {
        java.util.ArrayList v0_3 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.c();
        if (v0_3 != null) {
            java.util.ArrayList v0_8 = v0_3.f();
            if (v0_8 != null) {
                boolean v2_4 = v0_8.getPlatform();
                if (v2_4) {
                    if (v2_4.length() != 0) {
                        java.util.ArrayList v0_4 = kotlin.text.StringsKt.split$default(v2_4, new String[] {","}), 0, 0, 6, 0);
                        boolean v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_4, 10));
                        java.util.ArrayList v0_5 = v0_4.iterator();
                        while (v0_5.hasNext()) {
                            v2_1.add(kotlin.text.StringsKt.trim(((String) v0_5.next())).toString());
                        }
                        java.util.ArrayList v0_7 = new java.util.ArrayList();
                        boolean v2_2 = v2_1.iterator();
                        while (v2_2.hasNext()) {
                            Object v3_5 = v2_2.next();
                            if (((String) v3_5).length() > 0) {
                                v0_7.add(v3_5);
                            }
                        }
                        if (!v0_7.isEmpty()) {
                            return v0_7.contains(p9);
                        } else {
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                }
            }
        }
        return 1;
    }

    public final boolean B()
    {
        if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(1) > 0) {
            if (this.y("qw")) {
                String v4_0;
                com.yunke.repository.model.MsgReplyConfigsEntity v0_1 = this.i();
                boolean v3 = this.j();
                if (v0_1 == null) {
                    v4_0 = 0;
                } else {
                    v4_0 = 1;
                }
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("--isWeWorkMoToQuick--");
                v5_1.append(v4_0);
                v5_1.append("-----");
                v5_1.append(v3);
                com.yunke.util.j.d(v5_1.toString());
                if ((v0_1 == null) || (!v3)) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                com.yunke.util.j.d("--isWeWorkMoToQuick--机器人绑定平台不含qw，不去执行企微托管服务---");
                return 0;
            }
        } else {
            com.yunke.util.j.d("--isWeWorkMoToQuick--当前不在时间范围或者配置有问题，不去执行托管服务---");
            return 0;
        }
    }

    public final boolean C()
    {
        if ((!com.yunke.common.utils.b0.b("key_motorola", 0)) || (!this.f())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean D()
    {
        if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(1) > 0) {
            if (this.y("wechat")) {
                String v4_0;
                com.yunke.repository.model.MsgReplyConfigsEntity v0_1 = this.p();
                boolean v3 = this.q();
                if (v0_1 == null) {
                    v4_0 = 0;
                } else {
                    v4_0 = 1;
                }
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("--isWxMoToQuick--");
                v5_1.append(v4_0);
                v5_1.append("-----");
                v5_1.append(v3);
                com.yunke.util.j.d(v5_1.toString());
                if ((v0_1 == null) || (!v3)) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                com.yunke.util.j.d("--isWxMoToQuick--机器人绑定平台不含wechat，不去执行微信托管服务---");
                return 0;
            }
        } else {
            com.yunke.util.j.d("--isWxMoToQuick--当前不在时间范围或者配置有问题，不去执行托管服务---");
            return 0;
        }
    }

    public final boolean E()
    {
        if ((!com.yunke.common.utils.b0.b("key_motorola", 0)) || (!this.q())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.common.net.entity.PlatformConfig c()
    {
        return this.d("ks");
    }

    public final com.yunke.common.net.entity.PlatformConfig e()
    {
        return this.d("qq");
    }

    public final boolean f()
    {
        int v0_0 = this.h();
        if ((v0_0 == 0) || (v0_0.getQuickReceive() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean g()
    {
        int v0_0 = this.h();
        if ((v0_0 == 0) || (v0_0.getQuickSend() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.common.net.entity.PlatformConfig h()
    {
        return this.d("qywx");
    }

    public final com.yunke.repository.model.MsgReplyConfigsEntity i()
    {
        return this.b("2");
    }

    public final boolean j()
    {
        int v0_0 = this.h();
        if ((v0_0 == 0) || (v0_0.getQuickReceive() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.common.net.entity.PlatformConfig k()
    {
        return this.d("tiktok");
    }

    public final com.yunke.common.net.entity.PlatformConfig l()
    {
        return this.d("whatsapp");
    }

    public final String m(boolean p2)
    {
        if (p2 == null) {
            String v2_4 = this.i();
            if (v2_4 == null) {
                return 0;
            } else {
                return v2_4.getReceiveContentType();
            }
        } else {
            if (this.h() != null) {
                String v2_2 = this.i();
                if (v2_2 == null) {
                    return 0;
                } else {
                    return v2_2.getReceiveContentType();
                }
            } else {
                return 0;
            }
        }
    }

    public final com.yunke.common.net.entity.PlatformConfig o()
    {
        return this.d("wechat");
    }

    public final com.yunke.repository.model.MsgReplyConfigsEntity p()
    {
        return this.b("1");
    }

    public final boolean q()
    {
        int v0_0 = this.o();
        if ((v0_0 == 0) || (v0_0.getQuickReceive() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean r()
    {
        int v0_0 = this.o();
        if ((v0_0 == 0) || (v0_0.getQuickSend() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final String s(boolean p2)
    {
        if (p2 == null) {
            String v2_4 = this.p();
            if (v2_4 == null) {
                return 0;
            } else {
                return v2_4.getReceiveContentType();
            }
        } else {
            if (this.o() != null) {
                String v2_2 = this.p();
                if (v2_2 == null) {
                    return 0;
                } else {
                    return v2_2.getReceiveContentType();
                }
            } else {
                return 0;
            }
        }
    }

    public final com.yunke.common.net.entity.PlatformConfig u()
    {
        return this.d("wechatv");
    }

    public final com.yunke.common.net.entity.PlatformConfig v()
    {
        return this.d("xhs");
    }

    public final boolean w()
    {
        if (!com.yunke.common.utils.b0.b("key_motorola", 0)) {
            return 0;
        } else {
            int v0_4 = this.o();
            com.yunke.common.net.entity.PlatformConfig v2 = this.h();
            if ((v0_4 != 0) || (v2 != null)) {
                if (((v0_4 != 0) && (v0_4.getQuickReceive() != 1)) || ((v2 != null) && (v2.getQuickReceive() != 1))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        }
    }

    public final boolean x()
    {
        new java.util.ArrayList();
        boolean v0_7 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            boolean v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_7, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2) {
                if (v0_2.f() != null) {
                    boolean v0_5;
                    boolean v0_4 = v0_2.f();
                    if (!v0_4) {
                        v0_5 = 0;
                    } else {
                        v0_5 = v0_4.getOcclusionStatus();
                    }
                    return kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "1");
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

    public final boolean z(boolean p7)
    {
        if ((p7 == null) || (!this.x())) {
            String v7_1 = com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0);
            if ((v7_1 != null) && (!v7_1.isEmpty())) {
                com.yunke.util.j.a("AutoTaskQueueService", "isShowWindows--有任务");
                return 1;
            } else {
                String v7_5 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
                if ((v7_5 != null) && (!v7_5.isEmpty())) {
                    if ((v7_5 == null) || (!v7_5.isEmpty())) {
                        String v2_2 = v7_5.iterator();
                        while (v2_2.hasNext()) {
                            boolean v4_2 = ((String) v2_2.next());
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_2, "qw")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_2, "wechat"))) {
                                return 1;
                            }
                        }
                    }
                    if (this.w()) {
                        String v7_7 = com.yunke.util.GsonUtils.a.d(v7_5);
                        StringBuilder v1_3 = new StringBuilder();
                        v1_3.append("微信/企微平台都已开启快速收发，退出服务getPrivateList=");
                        v1_3.append(v7_7);
                        com.yunke.util.j.a("AutoTaskQueueService", v1_3.toString());
                        return 0;
                    }
                }
                return 1;
            }
        } else {
            com.yunke.util.j.a("AutoTaskQueueService", "isShowWindows-遮挡");
            return 1;
        }
    }
}
