package com.yunke.helper.script;
public final class XhsPublishingWorksScript {
    public static final com.yunke.helper.script.XhsPublishingWorksScript a;
    public static final int b;

    static XhsPublishingWorksScript()
    {
        com.yunke.helper.script.XhsPublishingWorksScript.a = new com.yunke.helper.script.XhsPublishingWorksScript();
        return;
    }

    private XhsPublishingWorksScript()
    {
        return;
    }

    private final void k()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    private final String l(com.yunke.common.net.entity.XhsSmartEntity p15, com.yunke.repository.db.table.AppInstanceModel p16)
    {
        int v3_1;
        long v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.c(v0_0.n(), "---otherFindToSend--111");
        int v2_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
        com.yunke.helper.script.util.XhsScriptUtil.a.i(v2_2);
        if (p16 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p16.getIndex();
        }
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", v3_1);
        this.k();
        com.yunke.rpa.api.By v5 = com.yunke.rpa.api.By.a;
        v5.P0(2000);
        com.yunke.util.j.c(v0_0.n(), "---otherFindToSend--222");
        long v6_2 = v5.z("发布").P(2000);
        if (v6_2 == 0) {
            com.yunke.util.j.c(v0_0.n(), "---otherFindToSend--333");
            v5.P0(2000);
            v6_2 = v5.z("发布").P(2000);
        }
        com.yunke.util.j.c(v0_0.n(), "---otherFindToSend--444");
        if (v6_2 == 0) {
            long v0_8;
            com.yunke.util.j.c(v0_0.n(), "---otherFindToSend--666--有时候是弹窗界面--");
            long v0_7 = v5.R0("写文字").P(2000);
            if (v0_7 == 0) {
                v0_8 = 0;
            } else {
                com.yunke.rpa.uni.UiObject.s0(v0_7, 0, 0, 2, 0);
                v0_8 = kotlin.Unit.INSTANCE;
            }
            if (v0_8 == 0) {
                return "没有找到发布按钮";
            }
        } else {
            long v0_12;
            com.yunke.rpa.uni.UiObject.s0(v6_2, 0, 0, 2, 0);
            v5.P0(2000);
            com.yunke.util.j.c(v0_0.n(), "---otherFindToSend--555");
            long v0_11 = v5.R0("写文字").P(2000);
            if (v0_11 == 0) {
                v0_12 = 0;
            } else {
                com.yunke.rpa.uni.UiObject.s0(v0_11, 0, 0, 2, 0);
                v0_12 = kotlin.Unit.INSTANCE;
            }
            if (v0_12 == 0) {
                return "没有找到写文字";
            }
        }
        v5.P0(1500);
        com.yunke.rpa.api.By.t0(v5, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
        v5.P0(2000);
        long v0_18 = v5.q("EditText").P(1000);
        if (v0_18 != 0) {
            String v15_1;
            if (android.text.TextUtils.isEmpty(p15.getRemark())) {
                String v1_3 = p15.getGimmick();
                if (v1_3 != null) {
                    v15_1 = v1_3;
                } else {
                    v15_1 = p15.getTitle();
                }
            } else {
                v15_1 = p15.getRemark();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "if (!TextUtils.isEmpty(e…y.gimmick ?: entity.title");
            v0_18.K0(v15_1, 0);
            v5.P0(2000);
            String v15_5 = com.yunke.rpa.uni.BySelector.Q(v5.q("TextView").n0("下一步"), 0, 1, 0);
            if ((v15_5 != null) && (v15_5.H())) {
                com.yunke.rpa.uni.UiObject.s0(v15_5, 0, 0, 2, 0);
                v5.P0(3000);
                return "";
            } else {
                return "暂未找到下一步按钮";
            }
        } else {
            return "查找输入框失败";
        }
    }

    private final void m(String p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p19))) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("publish_xhs_note");
            v3_2.setDuration(0);
            v3_2.setTarget("");
            v3_2.setContent(p19);
            v3_2.setAssId("");
            if (p20 != null) {
                v3_2.setThirdUserId(p20.getAccount());
                v3_2.setThirdUserId(p20.getName());
            }
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
            return;
        } else {
            return;
        }
    }

    static synthetic void n(com.yunke.helper.script.XhsPublishingWorksScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.m(p1, p2);
        return;
    }

    private final void o()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_3);
        v2_1.append("任务");
        v0_1.j(v2_1.toString());
        return;
    }

    public static synthetic String q(com.yunke.helper.script.XhsPublishingWorksScript p0, String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        return p0.p(p1, p2, p3, p4);
    }

    public static synthetic String s(com.yunke.helper.script.XhsPublishingWorksScript p0, String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        return p0.r(p1, p2, p3, p4);
    }

    public static synthetic com.yunke.rpa.uni.UiObject u(com.yunke.helper.script.XhsPublishingWorksScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.t(p1);
    }

    private final void v(int p7)
    {
        if (p7 < 15) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            if (com.yunke.rpa.uni.BySelector.Q(v0_1.z("确认"), 0, 1, 0) == null) {
                v0_1.P0(3000);
                this.v((p7 + 1));
            }
        }
        return;
    }

    public final String a(com.yunke.common.net.entity.XhsSmartEntity p20, com.yunke.repository.db.table.AppInstanceModel p21)
    {
        int v11_0;
        com.yunke.rpa.uni.BySelector v3_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "entity");
        com.yunke.helper.script.XhsPublishingWorksScript v0_7 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.c(v0_7.n(), "---clickAiPhotoText---111");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始选择文字配图");
        int v4_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.BySelector v3_5 = v4_0.q("TextView").n0("文字配图").P(2000);
        long v5_1 = 0;
        if (v3_5 != null) {
            com.yunke.util.j.c(v0_7.n(), "---clickAiPhotoText---333");
            com.yunke.rpa.uni.UiObject.s0(v3_5, 0, 0, 2, 0);
            v4_0.P0(3000);
            if (!v0_7.h()) {
                com.yunke.rpa.uni.BySelector v3_9 = com.yunke.rpa.uni.BySelector.Q(v4_0.q("TextView").n0("收起"), 0, 1, 0);
                if (v3_9 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v3_9, 0, 0, 2, 0);
                }
                long v5_10;
                v4_0.P0(1500);
                com.yunke.rpa.uni.BySelector v3_10 = v4_0.q("TextView");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p20.getInteraction(), "1")) {
                    v5_10 = "写想法";
                } else {
                    v5_10 = "问大家";
                }
                com.yunke.rpa.uni.BySelector v3_14;
                com.yunke.rpa.uni.BySelector v3_13 = v3_10.n0(v5_10).P(1000);
                if (v3_13 == null) {
                    v3_14 = 0;
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v3_13, 0, 0, 2, 0);
                    v3_14 = kotlin.Unit.INSTANCE;
                }
                if (v3_14 != null) {
                    v4_0.P0(1000);
                    v11_0 = 0;
                    v3_3 = 0;
                    com.yunke.rpa.api.By.t0(v4_0, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                    v4_0.P0(2000);
                    long v5_15 = v4_0.q("EditText").P(1000);
                    if (v5_15 != 0) {
                        String v1_1;
                        if (android.text.TextUtils.isEmpty(p20.getRemark())) {
                            String v6_1 = p20.getGimmick();
                            if (v6_1 != null) {
                                v1_1 = v6_1;
                            } else {
                                v1_1 = p20.getTitle();
                            }
                        } else {
                            v1_1 = p20.getRemark();
                        }
                        kotlin.Unit v8_0;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "if (!TextUtils.isEmpty(e…y.gimmick ?: entity.title");
                        v5_15.K0(v1_1, 0);
                        v4_0.P0(2000);
                        v5_1 = 0;
                        String v1_4 = com.yunke.rpa.uni.BySelector.Q(v4_0.q("TextView").n0("收起"), 0, 1, 0);
                        if (v1_4 == null) {
                            v8_0 = 0;
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
                            v8_0 = kotlin.Unit.INSTANCE;
                        }
                        if (v8_0 != null) {
                            v4_0.P0(1000);
                            String v1_7 = com.yunke.rpa.uni.BySelector.Q(v4_0.q("TextView").n0("生成配图"), 0, 1, 0);
                            if ((v1_7 != null) && (v1_7.H())) {
                                com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
                                v4_0.P0(3000);
                            } else {
                                return "暂未找到生成配图按钮";
                            }
                        } else {
                            return "输入异常";
                        }
                    } else {
                        return "查找输入框失败";
                    }
                } else {
                    return "选择类型失败";
                }
            } else {
                return "手动中断";
            }
        } else {
            com.yunke.util.j.c(v0_7.n(), "---clickAiPhotoText---222");
            String v1_10 = this.l(p20, p21);
            if (android.text.TextUtils.isEmpty(v1_10)) {
                v3_3 = 0;
                v11_0 = 0;
            } else {
                return v1_10;
            }
        }
        com.yunke.util.j.c(v0_7.n(), "---clickAiPhotoText---444");
        this.v(1);
        if (com.yunke.rpa.uni.BySelector.Q(v4_0.z("确认"), v5_1, 1, v3_3) != null) {
            kotlin.Unit v8_1;
            boolean v2_10 = com.yunke.rpa.uni.BySelector.Q(v4_0.q("androidx.recyclerview.widget.RecyclerView"), v5_1, 1, v3_3);
            if (!v2_10) {
                v8_1 = v3_3;
            } else {
                int v4_2 = kotlin.random.Random.Default.nextInt(v11_0, 5);
                int v9_0 = v11_0;
                while (v9_0 < v4_2) {
                    com.yunke.helper.accessibility.n.o1(v2_10);
                    com.yunke.rpa.api.By.a.P0(500);
                    v9_0++;
                }
                kotlin.Unit v8_2;
                v2_10.refresh();
                boolean v2_11 = v2_10.o(kotlin.random.Random.Default.nextInt(v11_0, v2_10.p()));
                if (!v2_11) {
                    v8_2 = v3_3;
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v2_11, v11_0, v11_0, 2, v3_3);
                    v8_2 = kotlin.Unit.INSTANCE;
                }
                if (v8_2 != null) {
                    kotlin.Unit v8_3;
                    boolean v2_12 = com.yunke.rpa.api.By.a;
                    v2_12.P0(1000);
                    String v1_14 = v2_12.z("确认").P(2000);
                    if (v1_14 == null) {
                        v8_3 = v3_3;
                    } else {
                        com.yunke.rpa.uni.UiObject.s0(v1_14, v11_0, v11_0, 2, v3_3);
                        v8_3 = kotlin.Unit.INSTANCE;
                    }
                    if (v8_3 != null) {
                        v8_1 = kotlin.Unit.INSTANCE;
                    } else {
                        return "选择确定失败";
                    }
                } else {
                    return "选择配图失败";
                }
            }
            if (v8_1 != null) {
                return "";
            } else {
                return "获取AI配图列表失败";
            }
        } else {
            return "生成图片失败，请重试";
        }
    }

    public final boolean b(int p12)
    {
        if (p12 >= 5) {
            com.yunke.rpa.api.By.a.P0(1500);
        }
        this.d();
        String v0_6 = com.yunke.rpa.api.By.a;
        v0_6.P0(1000);
        String v0_2 = v0_6.q("androidx.recyclerview.widget.RecyclerView").P(2000);
        if (v0_2 != null) {
            com.yunke.rpa.api.By v2_0 = v0_2.p();
            int v3 = 0;
            while (v3 < v2_0) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    com.yunke.rpa.uni.UiObject v6_7;
                    com.yunke.rpa.uni.UiObject v6_4 = new StringBuilder();
                    v6_4.append("index: ");
                    v6_4.append(v3);
                    com.yunke.util.j.d(v6_4.toString());
                    com.yunke.rpa.uni.UiObject v6_6 = v0_2.o(v3);
                    if (v6_6 == null) {
                        v6_7 = 0;
                    } else {
                        v6_7 = v6_6.I(com.yunke.rpa.api.By.a.q("android.widget.ImageView"));
                    }
                    if ((v6_7 != null) && (!v6_7.isEmpty())) {
                        int v8_2 = v6_7.size();
                        StringBuilder v9_1 = new StringBuilder();
                        v9_1.append("--imList--");
                        v9_1.append(v8_2);
                        com.yunke.util.j.d(v9_1.toString());
                        com.yunke.rpa.uni.UiObject v6_10 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v6_7)).u0();
                        if (v6_10 != null) {
                            int v8_4 = v6_10.p();
                            StringBuilder v9_3 = new StringBuilder();
                            v9_3.append("parent.childCount():");
                            v9_3.append(v8_4);
                            com.yunke.util.j.d(v9_3.toString());
                            if (v6_10.p() <= 1) {
                                com.yunke.rpa.uni.UiObject.s0(v6_10, 0, 0, 2, 0);
                                p12--;
                                com.yunke.rpa.api.By.a.P0(500);
                            }
                        }
                    }
                    if (p12 > 0) {
                        com.yunke.rpa.api.By v4_4 = new StringBuilder();
                        v4_4.append("---还剩下--");
                        v4_4.append(p12);
                        com.yunke.util.j.d(v4_4.toString());
                        v3++;
                    } else {
                        com.yunke.util.j.d("---数量到了");
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
            com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
            v2_1.P0(800);
            if (!com.yunke.rpa.uni.UiObject.E0(v0_2, 0, 0, 2, 0)) {
                com.yunke.util.j.d("---找不到了，直接结束把");
            } else {
                v2_1.P0(800);
                com.yunke.util.j.d("---下一页");
                this.b(p12);
            }
        }
        return 0;
    }

    public final boolean c()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        StringBuilder v2_0 = v0_0.q("android.widget.Button").n0("发布笔记").w0(1).P(1000);
        if (v2_0 == null) {
            v2_0 = v0_0.q("android.widget.Button").n0("发布").w0(1).P(1000);
        }
        if (v2_0 == null) {
            v2_0 = v0_0.q("android.widget.Button").n0("发笔记").w0(1).P(1000);
        }
        String v1_4 = 0;
        if (v2_0 == null) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject.s0(v2_0, 0, 0, 2, 0);
            v0_0.P0(1500);
            com.yunke.rpa.uni.UiObject v10_3 = v0_0.q("android.widget.TextView").n0("我的内容无需声明").w0(1).P(3000);
            if (v10_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v10_3, 0, 0, 2, 0);
                v0_0.P0(1500);
                String v0_4 = v0_0.q("android.widget.TextView").n0("确认并发布").w0(1).P(1000);
                if (v0_4 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v0_4, 0, 0, 2, 0);
                }
            }
            String v0_6 = com.yunke.helper.script.Script.a.n();
            if (v10_3 == null) {
                v1_4 = 1;
            }
            StringBuilder v2_10 = new StringBuilder();
            v2_10.append("---nextBtn--");
            v2_10.append(v1_4);
            com.yunke.util.j.c(v0_6, v2_10.toString());
            return 1;
        }
    }

    public final void d()
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "全部", 0, 0, 0, 3000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1998830, 0);
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            return;
        } else {
            com.yunke.rpa.api.By.a.P0(1000);
            this.i();
            return;
        }
    }

    public final boolean e(String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "topic");
        com.yunke.rpa.api.By v0_6 = new StringBuilder();
        v0_6.append("--title");
        v0_6.append(p10);
        v0_6.append("--message");
        v0_6.append(p11);
        com.yunke.util.j.d(v0_6.toString());
        com.yunke.rpa.api.By v0_2 = com.yunke.rpa.api.By.a;
        v0_2.q("android.widget.EditText").P(10000);
        String v1_3 = com.yunke.rpa.uni.BySelector.G(v0_2.q("android.widget.EditText"), 0, 1, 0);
        if ((v1_3 == null) || ((v1_3.isEmpty()) || (v1_3.size() < 2))) {
            return 0;
        } else {
            ((com.yunke.rpa.uni.UiObject) v1_3.get(0)).K0(p10, 0);
            v0_2.P0(1000);
            long v10_2 = ((com.yunke.rpa.uni.UiObject) v1_3.get(1));
            com.yunke.rpa.uni.UiObject.s0(v10_2, 0, 0, 2, 0);
            v0_2.P0(1000);
            String v1_5 = new StringBuilder();
            v1_5.append(p11);
            v1_5.append("\n");
            v10_2.K0(v1_5.toString(), 0);
            if ((!android.text.TextUtils.isEmpty(p12)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "null"))) {
                v0_2.P0(500);
                if (!kotlin.text.StringsKt.startsWith$default(p12, "#", 0, 2, 0)) {
                    String v1_8 = new StringBuilder();
                    v1_8.append("#");
                    v1_8.append(p12);
                    p12 = v1_8.toString();
                }
                android.app.Application v11_8 = new StringBuilder();
                v11_8.append("--topic--");
                v11_8.append(p12);
                com.yunke.util.j.d(v11_8.toString());
                android.app.Application v11_10 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_10, "mContext");
                v10_2.k(p12, v11_10);
            }
            v0_2.P0(800);
            com.yunke.rpa.api.By.h(v0_2, 0, 0, 2, 0);
            return 1;
        }
    }

    public final boolean f(String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "topic");
        if (!this.e(p9, p10, p11)) {
            com.yunke.helper.script.XhsPublishingWorksScript v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(1000);
            if (v0_1.R0("申请获取您的相册内容位置信息").w0(1).P(1000) != null) {
                com.yunke.rpa.uni.UiObject v4_8 = v0_1.q("android.widget.TextView").n0("同意").w0(1).P(500);
                if (v4_8 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v4_8, 0, 0, 2, 0);
                    v0_1.P0(1000);
                    if (com.yunke.helper.script.XhsPublishingWorksScript.a.e(p9, p10, p11)) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public final String g(String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        com.yunke.util.j.d("--editLocation--");
        com.yunke.rpa.api.By v1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.I0(v1, (com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() / 2), (com.blankj.utilcode.util.g1.d() / 2), 500, 1300, 0, 0, 64, 0);
        v1.P0(1000);
        String v0_7 = v1.z("标记地点").m("android.widget.TextView").P(500);
        if (v0_7 != null) {
            com.yunke.rpa.uni.UiObject.s0(v0_7, 0, 0, 2, 0);
            v1.P0(800);
            if (v1.R0("访问位置信息").P(800) == null) {
                String v0_13 = v1.q("android.widget.EditText").P(2000);
                if (v0_13 != null) {
                    v0_13.K0(p14, 0);
                    v1.P0(800);
                    if (!this.h(p14)) {
                        int v14_5;
                        int v14_4 = v1.q("android.widget.TextView").n0("关闭").P(500);
                        if (v14_4 == 0) {
                            v14_5 = 0;
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v14_4, 0, 0, 2, 0);
                            v14_5 = kotlin.Unit.INSTANCE;
                        }
                        if (v14_5 == 0) {
                            com.yunke.rpa.api.By.Q0(v1, 0, 1, 0);
                        }
                    }
                }
            } else {
                return "开启权限后再试";
            }
        }
        return "";
    }

    public final boolean h(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "text");
        int v0_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(2000);
        if (v0_4 != 0) {
            int v2 = v0_4.p();
            int v3 = 0;
            while (v3 < v2) {
                com.yunke.rpa.uni.UiObject v4_0 = v0_4.o(v3);
                if (v4_0 != null) {
                    com.yunke.rpa.uni.UiObject v4_1 = v4_0.N(com.yunke.rpa.api.By.a.R0(p8).m("android.widget.TextView"));
                    if (v4_1 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v4_1, 0, 0, 2, 0);
                        return 1;
                    }
                }
                v3++;
            }
        }
        return 0;
    }

    public final void i()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        String v1_8 = v0_0.q("android.widget.ListView").P(1500);
        if (v1_8 == null) {
            String v1_1 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v1_1.n(), "相册没找到列表111111");
            String v0_1 = v0_0.q("android.widget.TextView");
            String v3_0 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getSaveDownFile()");
            String v0_3 = com.yunke.rpa.uni.BySelector.Q(v0_1.n0(v3_0), 0, 1, 0);
            if (v0_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
                com.yunke.util.j.a(v1_1.n(), "textview点击-----");
            }
            return;
        } else {
            String v0_5 = v1_8.p();
            int v7_2 = 0;
            while (v7_2 < v0_5) {
                com.yunke.rpa.uni.UiObject v8_1 = v1_8.o(v7_2);
                if (v8_1 != null) {
                    com.yunke.rpa.uni.BySelector v9_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                    String v10 = com.yunke.common.b.b();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10, "getSaveDownFile()");
                    com.yunke.rpa.uni.UiObject v8_2 = v8_1.N(v9_1.n0(v10));
                    if (v8_2 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v8_2, 0, 0, 2, 0);
                        String v0_12 = com.yunke.helper.script.Script.a.n();
                        String v1_9 = v8_2.getText();
                        StringBuilder v2_5 = new StringBuilder();
                        v2_5.append("相册点击");
                        v2_5.append(v1_9);
                        com.yunke.util.j.a(v0_12, v2_5.toString());
                        return;
                    }
                }
                v7_2++;
            }
            String v0_6 = com.yunke.rpa.api.By.a;
            v0_6.P0(1000);
            if (!com.yunke.rpa.uni.UiObject.E0(v1_8, 0, 0, 2, 0)) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "相册滑不动了");
                return;
            } else {
                v0_6.P0(2000);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "相册滑动");
                this.i();
                return;
            }
        }
    }

    public final String j(String p5, String p6, String p7)
    {
        android.content.Intent v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        android.app.Application v7_6 = new StringBuilder();
        v7_6.append("---getResult--result:");
        v7_6.append(p6);
        com.yunke.util.j.d(v7_6.toString());
        android.app.Application v0_5 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p5);
        if (!android.text.TextUtils.isEmpty(p6)) {
            v1_3 = -1;
        } else {
            v1_3 = 3;
        }
        android.app.Application v7_3 = com.yunke.util.GsonUtils.a.d(v0_5.doStatus(v1_3));
        android.content.Intent v1_5 = new android.content.Intent();
        v1_5.putExtra("type", 2);
        v1_5.putExtra("body", v7_3);
        v1_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v1_5);
        com.yunke.helper.task.TaskId.clearNewTask(p5);
        return p6;
    }

    public final String p(String p6, int p7, String p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        com.yunke.common.net.entity.AppTaskHistoryInfoContentModel v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskConfig");
        String v7_1 = this.r(p6, p7, p8, p9);
        com.yunke.common.net.entity.AppTaskHistoryModel v9_2 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v9_2.setType("172");
        v9_2.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v1_1 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v1_1.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getXHSPlatform());
        v1_1.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!android.text.TextUtils.isEmpty(v7_1)) {
            v2_3 = 2;
        } else {
            v2_3 = 1;
        }
        v1_1.setStatus(v2_3);
        com.yunke.common.net.entity.AppTaskHistoryInfoContentModel v2_5 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v2_5.setType(1);
        String v0_2 = com.blankj.utilcode.util.n0.w(p6, "remark");
        String v3 = "";
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "JsonUtils.getString(taskConfig, \"remark\") ?: \"\"");
        } else {
            v0_2 = "";
        }
        if ((p8 == null) || (android.text.TextUtils.isEmpty(p8))) {
            p8 = v0_2;
        }
        StringBuilder v6_1 = com.blankj.utilcode.util.n0.w(p6, "topic");
        if (v6_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "JsonUtils.getString(taskConfig, \"topic\") ?: \"\"");
            v3 = v6_1;
        }
        if ((!android.text.TextUtils.isEmpty(v3)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v3))) {
            StringBuilder v6_6 = new StringBuilder();
            v6_6.append(p8);
            v6_6.append("#");
            v6_6.append(v3);
            p8 = v6_6.toString();
        }
        v2_5.setContent(p8);
        v1_1.setContents(kotlin.collections.CollectionsKt.listOf(v2_5));
        v9_2.setInfo(v1_1);
        com.yunke.helper.task.TaskId.putStatsCountModel(v9_2);
        return v7_1;
    }

    public final String r(String p31, int p32, String p33, com.yunke.repository.db.table.AppInstanceModel p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "taskConfig");
        if (p31.length() != 0) {
            void v0_2 = this.o();
            com.yunke.rpa.uni.UiObject v3_1 = com.blankj.utilcode.util.n0.w(p31, "title");
            if (v3_1 == null) {
                v3_1 = "";
            }
            String v5_4 = com.blankj.utilcode.util.n0.w(p31, "remark");
            if (v5_4 == null) {
                v5_4 = "";
            }
            String v6_1 = com.blankj.utilcode.util.n0.w(p31, "topic");
            if (v6_1 == null) {
                v6_1 = "";
            }
            String v7_1 = com.blankj.utilcode.util.n0.w(p31, "taskKey");
            if (v7_1 == null) {
                v7_1 = "";
            }
            String v8_1 = com.blankj.utilcode.util.n0.w(p31, "location");
            if (v8_1 == null) {
                v8_1 = "";
            }
            String v10_10;
            com.yunke.rpa.uni.UiObject v9_12 = com.yunke.util.GsonUtils.a;
            String v10_9 = ((com.yunke.common.net.entity.TaskEntity) v9_12.a(p31, com.yunke.common.net.entity.TaskEntity));
            if (v10_9 == null) {
                v10_10 = 0;
            } else {
                v10_10 = v10_9.getTui();
                if (v10_10 == null) {
                }
            }
            if ((p33 != null) && (!android.text.TextUtils.isEmpty(p33))) {
                v5_4 = p33;
            }
            String v11_1;
            String v12_1 = v0_2.t(p34);
            long v13_15 = com.yunke.helper.script.Script.a;
            int v14_5 = v13_15.n();
            if (v12_1 == null) {
                v11_1 = 0;
            } else {
                v11_1 = 1;
            }
            String v15_4 = new StringBuilder();
            com.yunke.rpa.uni.UiObject v17 = v12_1;
            v15_4.append("---startXhs---");
            v15_4.append(v11_1);
            com.yunke.util.j.c(v14_5, v15_4.toString());
            if (v17 == null) {
                return v0_2.j(v7_1, "获取界面异常", p31);
            } else {
                if (!v13_15.h()) {
                    String v10_6;
                    int v29;
                    com.yunke.util.j.c(v13_15.n(), "---准备开始选择---");
                    String v18 = v3_1;
                    if (v10_10 == null) {
                        com.yunke.util.j.c(v13_15.n(), "---当前是普通小红书发布---");
                        String v4_37 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                        v4_37.a().f("准备开始选择图片/视频");
                        if (!v0_2.b(p32)) {
                            com.yunke.util.j.d("---选择有问题---");
                            if (v13_15.h()) {
                                return v0_2.j(v7_1, "手动中断", p31);
                            }
                        }
                        v4_37.a().f("视频/图片选择完毕");
                        com.yunke.rpa.uni.UiObject v9_3 = com.yunke.rpa.api.By.a;
                        v9_3.P0(1000);
                        boolean v28 = v4_37;
                        String v27 = v5_4;
                        String v10_4 = v9_3.q("android.widget.TextView").v("下一步").P(1000);
                        if (v10_4 != null) {
                            v29 = v13_15;
                            com.yunke.rpa.uni.UiObject.s0(v10_4, 0, 0, 2, 0);
                            v9_3.P0(2000);
                            if (!v29.h()) {
                                String v4_6 = v9_3.q("android.widget.TextView").n0("我知道了").P(1000);
                                if (v4_6 != null) {
                                    com.yunke.rpa.uni.UiObject.s0(v4_6, 0, 0, 2, 0);
                                }
                                String v4_10;
                                v10_6 = "";
                                if (v9_3.T0("图文模版").P(100) == null) {
                                    v4_10 = v9_3;
                                } else {
                                    String v19 = v9_3;
                                    com.yunke.rpa.api.By.t0(v19, (com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2), 0, 0, 8, 0);
                                    v4_10 = v19;
                                    v4_10.P0(1000);
                                }
                                com.yunke.rpa.uni.UiObject v9_6 = v4_10.q("android.widget.TextView").n0("下一步").P(1500);
                                if (v9_6 == null) {
                                    com.yunke.rpa.api.By.h(v4_10, 0, 0, 2, 0);
                                    v4_10.P0(500);
                                    com.yunke.rpa.uni.UiObject v9_9 = v4_10.q("android.widget.TextView").n0("下一步").P(1500);
                                    if (v9_9 != null) {
                                        com.yunke.rpa.uni.UiObject.s0(v9_9, 0, 0, 2, 0);
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject.s0(v9_6, 0, 0, 2, 0);
                                }
                                v4_10.P0(2000);
                                v28.a().f("设置发布页内容");
                                if (!v29.h()) {
                                    if (!v0_2.f(v18, v27, v6_1)) {
                                        return v0_2.j(v7_1, "设置发布页内容失败", p31);
                                    }
                                } else {
                                    return v0_2.j(v7_1, "手动中断", p31);
                                }
                            } else {
                                return v0_2.j(v7_1, "手动中断", p31);
                            }
                        } else {
                            return "找不到下一步按钮";
                        }
                    } else {
                        String v4_18 = v13_15.n();
                        String v5_6 = v9_12.d(v10_10);
                        String v6_3 = new StringBuilder();
                        v6_3.append("---当前是AI配图---tui：");
                        v6_3.append(v5_6);
                        com.yunke.util.j.c(v4_18, v6_3.toString());
                        String v4_19 = v0_2.a(v10_10, p34);
                        if (android.text.TextUtils.isEmpty(v4_19)) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("设置发布页内容");
                            if (!v13_15.h()) {
                                String v4_23 = v10_10.getTitle();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_23, "tui.title");
                                String v5_10 = v10_10.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "tui.content");
                                String v6_5 = v10_10.getTopic();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "tui.topic");
                                if (v0_2.f(v4_23, v5_10, v6_5)) {
                                    v29 = v13_15;
                                    v10_6 = "";
                                } else {
                                    return v0_2.j(v7_1, "设置发布页内容失败", p31);
                                }
                            } else {
                                return v0_2.j(v7_1, "手动中断", p31);
                            }
                        } else {
                            com.yunke.helper.script.XhsPublishingWorksScript v2_3 = v13_15.n();
                            com.yunke.rpa.uni.UiObject v3_7 = new StringBuilder();
                            v3_7.append("---发送失败--");
                            v3_7.append(v4_19);
                            v3_7.append("---");
                            com.yunke.util.j.c(v2_3, v3_7.toString());
                            return v0_2.j(v7_1, v4_19, p31);
                        }
                    }
                    com.yunke.util.j.c(v29.n(), "---图片配图选择完毕，准备填写信息---");
                    if (!v29.h()) {
                        if ((!android.text.TextUtils.isEmpty(v8_1)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "null"))) {
                            String v4_30 = v0_2.g(v8_1);
                            if (android.text.TextUtils.isEmpty(v4_30)) {
                                com.yunke.rpa.api.By.a.P0(1500);
                            } else {
                                return v0_2.j(v7_1, v4_30, p31);
                            }
                        }
                        if (!v29.h()) {
                            if (v0_2.c()) {
                                String v4_34 = com.yunke.rpa.api.By.a;
                                if (v4_34.q("android.widget.TextView").n0("绑定手机号").P(2000) == null) {
                                    if (v4_34.q("android.widget.TextView").n0("根据国家法律规定，必须绑定手机号才能继续").P(500) == null) {
                                        void v0_1 = v0_2.m(p31, p34);
                                        v4_34.P0(1500);
                                        return v0_1.j(v7_1, v10_6, p31);
                                    } else {
                                        return com.yunke.helper.script.XhsPublishingWorksScript.a.j(v7_1, "请绑定手机号后重试", p31);
                                    }
                                } else {
                                    return v0_2.j(v7_1, "请绑定手机号后重试", p31);
                                }
                            } else {
                                return v0_2.j(v7_1, "发布失败", p31);
                            }
                        } else {
                            return v0_2.j(v7_1, "手动中断", p31);
                        }
                    } else {
                        return v0_2.j(v7_1, "手动中断", p31);
                    }
                } else {
                    return v0_2.j(v7_1, "手动中断", p31);
                }
            }
        } else {
            return "";
        }
    }

    public final com.yunke.rpa.uni.UiObject t(com.yunke.repository.db.table.AppInstanceModel p11)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.c(v0_0.n(), "----startXhs---111---");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在启动小红书，请勿操作");
        int v3 = 0;
        if (p11 == null) {
            com.yunke.util.j.c(v0_0.n(), "----startXhs---555---");
            String v7_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.k(v7_1);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
            com.yunke.util.j.c(v0_0.n(), "----startXhs---666---");
            this.k();
        } else {
            com.yunke.util.j.c(v0_0.n(), "----startXhs---222---");
            this.k();
            com.yunke.rpa.api.By v6_5 = com.yunke.rpa.api.By.a;
            String v7_6 = v6_5.z("发布").P(2000);
            com.yunke.rpa.uni.UiObject v8_0 = 0;
            if (v7_6 != null) {
                com.yunke.rpa.uni.UiObject.s0(v7_6, 0, 0, 2, 0);
                v8_0 = kotlin.Unit.INSTANCE;
            }
            if (v8_0 == null) {
                com.yunke.util.j.c(v0_0.n(), "----startXhs---333---");
                com.yunke.rpa.uni.UiObject v8_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "mContext");
                com.yunke.helper.script.util.XhsScriptUtil.a.k(v8_2);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p11.getIndex());
                com.yunke.util.j.c(v0_0.n(), "----startXhs---444---");
                v6_5.P0(2000);
            }
        }
        com.yunke.util.j.c(v0_0.n(), "----startXhs---777---");
        com.yunke.helper.script.util.WeworkScriptUtil.a.o();
        com.yunke.rpa.api.By v6_8 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v8_6 = v6_8.q("androidx.recyclerview.widget.RecyclerView").P(2000);
        if (v8_6 == null) {
            com.yunke.util.j.c(v0_0.n(), "----startXhs---888---");
            android.app.Application v9_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.k(v9_2);
            if (p11 != null) {
                v3 = p11.getIndex();
            }
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", v3);
            v6_8.P0(2000);
            v8_6 = v6_8.q("androidx.recyclerview.widget.RecyclerView").P(2000);
        }
        com.yunke.util.j.c(v0_0.n(), "----startXhs---999---");
        return v8_6;
    }
}
