package com.yunke.helper.script;
public final class WechatPublishVideoAccount {
    public static final com.yunke.helper.script.WechatPublishVideoAccount a;
    private static int b;
    public static final int c;

    static WechatPublishVideoAccount()
    {
        com.yunke.helper.script.WechatPublishVideoAccount.a = new com.yunke.helper.script.WechatPublishVideoAccount();
        com.yunke.helper.script.WechatPublishVideoAccount.b = 1;
        com.yunke.helper.script.WechatPublishVideoAccount.c = 8;
        return;
    }

    private WechatPublishVideoAccount()
    {
        return;
    }

    public static synthetic void n(com.yunke.helper.script.WechatPublishVideoAccount p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        p0.m(p1);
        return;
    }

    public static synthetic boolean p(com.yunke.helper.script.WechatPublishVideoAccount p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 30000;
        }
        return p0.o(p1);
    }

    private final void q(String p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p19))) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("publish_wx_channel");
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

    static synthetic void r(com.yunke.helper.script.WechatPublishVideoAccount p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.q(p1, p2);
        return;
    }

    private final void s(String p3, Boolean p4)
    {
        String v3_2;
        StringBuilder v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.common.i.d().getUserId());
        v0_1.setTaskKey(p3);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, Boolean.TRUE)) {
            v3_2 = -1;
        } else {
            v3_2 = 3;
        }
        v0_1.setDoStatus(v3_2);
        String v3_7 = com.yunke.util.GsonUtils.a.d(com.yunke.common.net.d.with().O0(v0_1).execute().body());
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("上传数据---");
        v0_4.append(v3_7);
        com.yunke.util.LogUtils.a.c(v0_4.toString());
        return;
    }

    static synthetic void t(com.yunke.helper.script.WechatPublishVideoAccount p0, String p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        p0.s(p1, p2);
        return;
    }

    public static synthetic boolean w(com.yunke.helper.script.WechatPublishVideoAccount p1, String p2, Integer p3, String p4, boolean p5, com.yunke.repository.db.table.AppInstanceModel p6, com.yunke.repository.model.WechatVideoTaskConfigModel p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = Integer.valueOf(1);
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        return p1.v(p2, p3, p4, p5, p6, p7);
    }

    public static synthetic boolean y(com.yunke.helper.script.WechatPublishVideoAccount p1, String p2, Integer p3, String p4, boolean p5, com.yunke.repository.db.table.AppInstanceModel p6, com.yunke.repository.model.WechatVideoTaskConfigModel p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = Integer.valueOf(1);
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        return p1.x(p2, p3, p4, p5, p6, p7);
    }

    private final void z()
    {
        com.yunke.util.LogUtils.a.c("---waiting---");
        if (!com.yunke.helper.script.Script.a.h()) {
            com.yunke.rpa.api.By v0_3 = com.yunke.rpa.api.By.a;
            long v1_3 = v0_3.q("android.widget.ProgressBar").w0(1).P(50);
            if ((v0_3.S0("请稍候").w0(1).P(50) != null) || (v1_3 != 0)) {
                v0_3.P0(2000);
                this.z();
                return;
            }
        }
        return;
    }

    public final void a()
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        if (!v1_1.f()) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v2_3 = v1_1.q("android.widget.Button").n0("不保留").P(20);
            if (v2_3 == null) {
                v0_0.c("尝试返回 ... 3333");
                v2_3 = v1_1.q("android.widget.Button").n0("取消").P(20);
            }
            if (v2_3 != null) {
                v2_3.q0();
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.BySelector v0_5 = v1_1.q("android.widget.Button").n0("取消").P(20);
            if (v0_5 != null) {
                v0_5.q0();
                return;
            }
        }
        return;
    }

    public final Object b(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.WechatPublishVideoAccount$a)) {
            v0_4 = new com.yunke.helper.script.WechatPublishVideoAccount$a(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.WechatPublishVideoAccount$a) p14);
            Object v1_5 = ((com.yunke.helper.script.WechatPublishVideoAccount$a) p14).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatPublishVideoAccount$a) p14).c = (v1_5 - -2147483648);
            }
        }
        kotlin.Unit v14_13;
        com.yunke.helper.script.WechatPublishVideoAccount$a v4 = v0_4;
        kotlin.Unit v14_5 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_5);
            kotlin.Unit v14_6 = com.yunke.util.LogUtils.a;
            v14_6.c("尝试返回 ... ");
            Object v1_3 = com.yunke.rpa.api.By.a;
            if (!v1_3.f()) {
                v14_6.c("尝试返回 ... 2222");
                kotlin.Unit v14_8 = v1_3.q("android.widget.Button").n0("不保留");
                v4.c = 3;
                v14_5 = v14_8.l0(20, v4);
                if (v14_5 != v0_2) {
                    v14_13 = ((com.yunke.rpa.uni.UiObject) v14_5);
                    if (v14_13 != null) {
                        Object v1_9 = v14_13;
                        if (v1_9 == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v4.c = 5;
                            if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) == v0_2) {
                                return v0_2;
                            }
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("尝试返回 ... 3333");
                        kotlin.Unit v14_17 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("取消");
                        v4.c = 4;
                        v14_5 = v14_17.l0(20, v4);
                        if (v14_5 != v0_2) {
                            v14_13 = ((com.yunke.rpa.uni.UiObject) v14_5);
                        }
                    }
                }
            } else {
                v14_6.c("尝试返回 ... 1111");
                kotlin.Unit v14_10 = v1_3.q("android.widget.Button").n0("取消");
                v4.c = 1;
                v14_5 = v14_10.l0(20, v4);
                if (v14_5 != v0_2) {
                    Object v1_7 = ((com.yunke.rpa.uni.UiObject) v14_5);
                    if (v1_7 == null) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_2) {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_5);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_5);
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_5);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v14_5);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_5);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final boolean c(int p17)
    {
        String v1_7 = new StringBuilder();
        v1_7.append("----choosePhoto------ Initial count: ");
        int v2_1 = p17;
        v1_7.append(p17);
        v1_7.append("----");
        com.yunke.util.LogUtils.a.c(v1_7.toString());
        String v0_6 = com.yunke.rpa.api.By.a;
        v0_6.P0(1500);
        String v1_6 = com.yunke.helper.script.util.WechatChattingManager.a.B();
        String v5_0 = 0;
        if (v1_6 != null) {
            v1_6.q0();
            if (!com.yunke.helper.script.Script.a.h()) {
                com.yunke.rpa.api.By.Q0(v0_6, 0, 1, 0);
                String v1_10 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "getSaveDownFile()");
                String v1_13 = v0_6.R0(v1_10).m("TextView").P(500);
                if (v1_13 != null) {
                    v1_13.q0();
                }
                com.yunke.rpa.api.By.Q0(v0_6, 0, 1, 0);
            } else {
                return 0;
            }
        }
        String v0_8 = v0_6.q("androidx.recyclerview.widget.RecyclerView").P(100);
        if (v0_8 != null) {
            String v1_15 = v0_8.p();
            int v10_0 = 0;
            while (v10_0 < v1_15) {
                com.yunke.helper.script.Script v11 = com.yunke.helper.script.Script.a;
                if (!v11.h()) {
                    String v12_2;
                    String v12_1 = v0_8.o(v10_0);
                    if (v12_1 == null) {
                        v12_2 = v5_0;
                    } else {
                        v12_2 = v12_1.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                    }
                    if (v12_2 != null) {
                        String v13_2 = v11.n();
                        boolean v14_1 = v12_2.n();
                        StringBuilder v15_1 = new StringBuilder();
                        v15_1.append("checkBox.checked() ");
                        v15_1.append(v14_1);
                        com.yunke.util.j.a(v13_2, v15_1.toString());
                        if (!v12_2.n()) {
                            v12_2.q0();
                            com.yunke.rpa.api.By.a.P0(1500);
                            v2_1--;
                            String v5_5 = v11.n();
                            String v12_4 = new StringBuilder();
                            v12_4.append("Decremented count: ");
                            v12_4.append(v2_1);
                            com.yunke.util.j.a(v5_5, v12_4.toString());
                        }
                        if (v2_1 <= 0) {
                            String v0_4 = com.yunke.rpa.api.By.a.q("Button").r0("下一步").P(100);
                            if (v0_4 != null) {
                                v0_4.p0();
                            }
                            com.yunke.util.j.a(v11.n(), "选择完成");
                            return 1;
                        }
                    }
                    v10_0++;
                    v5_0 = 0;
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean d()
    {
        int v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("---clickPushVideo---");
        long v1_1 = com.yunke.rpa.api.By.a;
        v1_1.P0(2000);
        String v2_0 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发表视频", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097054, 0);
        if ((v2_0 != null) && (v2_0.length() != 0)) {
            int v0_2;
            v0_0.c("---clickPushVideo---?????");
            int v0_1 = this.i();
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_1.q0();
                v0_2 = kotlin.Unit.INSTANCE;
            }
            if (v0_2 == 0) {
                return 0;
            }
        }
        v1_1.P0(1000);
        if (v1_1.q("TextView").n0("需完成微信支付实名或者企业机构认证后才可以发表").P(500) != null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean e()
    {
        if (!this.d()) {
            return this.d();
        } else {
            int v0_6 = com.yunke.rpa.api.By.a;
            v0_6.P0(4000);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "再次验证");
            String v1_1 = this.i();
            if (v1_1 == null) {
                return 1;
            } else {
                v1_1.q0();
                v0_6.P0(2000);
                if (v0_6.q("TextView").n0("需完成微信支付实名或者企业机构认证后才可以发表").P(500) != null) {
                    return 0;
                } else {
                    return 1;
                }
            }
        }
    }

    public final boolean f()
    {
        if (!this.g()) {
            return this.g();
        } else {
            com.yunke.rpa.api.By.a.P0(2000);
            return 1;
        }
    }

    public final boolean g()
    {
        com.yunke.util.LogUtils.a.c("---clickPushVideo---");
        com.yunke.rpa.uni.UiObject v0_14 = com.yunke.rpa.api.By.a;
        v0_14.P0(2000);
        Object v3_6 = v0_14.q("android.widget.ImageView").x("视频号").w0(1).P(1000);
        int v5_7 = 0;
        if (v3_6 != null) {
            int v9_11;
            com.yunke.rpa.uni.UiObject v0_15 = v0_14.q("android.widget.Button").v("发表").w0(1).F(2000);
            boolean v7_11 = com.yunke.helper.script.Script.a.n();
            if (v0_15 == null) {
                v9_11 = 0;
            } else {
                v9_11 = Integer.valueOf(v0_15.size());
            }
            int v16_1;
            int v10_1 = new StringBuilder();
            v10_1.append("findSendViewBase==");
            v10_1.append(v9_11);
            com.yunke.util.j.a(v7_11, v10_1.toString());
            if ((v0_15 != null) && (!v0_15.isEmpty())) {
                com.yunke.rpa.uni.UiObject v0_1;
                Object v3_9 = v3_6.l();
                boolean v7_13 = v3_9.top;
                int v9_14 = v3_9.bottom;
                int v10_3 = ((v7_13 + v9_14) / 2);
                boolean v7_17 = kotlin.ranges.RangesKt.coerceAtLeast(((int) (((float) (v9_14 - v7_13)) * 1061997773)), 20);
                if (v0_15.size() != 1) {
                    int v9_20 = new java.util.ArrayList();
                    int v11_10 = v0_15.iterator();
                    while (v11_10.hasNext()) {
                        int v12_10 = v11_10.next();
                        int v13_4 = ((com.yunke.rpa.uni.UiObject) v12_10).l();
                        int v15_0 = v13_4.bottom;
                        int v14_2 = ((v13_4.top + v15_0) / 2);
                        int v16_0 = v5_7;
                        int v5_9 = Math.min(v15_0, v3_9.bottom);
                        int v13_6 = Math.max(v13_4.top, v3_9.top);
                        if ((Math.abs((v14_2 - v10_3)) <= v7_17) || ((v5_9 - v13_6) > 0)) {
                            v9_20.add(v12_10);
                        }
                        v5_7 = v16_0;
                    }
                    v16_1 = v5_7;
                    int v5_27 = new java.util.ArrayList();
                    boolean v7_18 = v9_20.iterator();
                    while (v7_18.hasNext()) {
                        int v11_8 = v7_18.next();
                        if (((com.yunke.rpa.uni.UiObject) v11_8).l().left >= v3_9.right) {
                            v5_27.add(v11_8);
                        }
                    }
                    if (!v5_27.isEmpty()) {
                        v9_20 = v5_27;
                    }
                    boolean v7_0;
                    int v5_28 = v9_20.iterator();
                    if (v5_28.hasNext()) {
                        v7_0 = v5_28.next();
                        if (v5_28.hasNext()) {
                            int v9_4 = Math.abs((((com.yunke.rpa.uni.UiObject) v7_0).l().left - v3_9.right));
                            do {
                                int v11_1 = v5_28.next();
                                int v12_5 = Math.abs((((com.yunke.rpa.uni.UiObject) v11_1).l().left - v3_9.right));
                                if (v9_4 > v12_5) {
                                    v7_0 = v11_1;
                                    v9_4 = v12_5;
                                }
                            } while(v5_28.hasNext());
                        }
                    } else {
                        v7_0 = 0;
                    }
                    Object v3_2 = ((com.yunke.rpa.uni.UiObject) v7_0);
                    if (v3_2 != null) {
                        v0_1 = v3_2;
                    } else {
                        Object v3_4;
                        com.yunke.rpa.uni.UiObject v0_2 = v0_15.iterator();
                        if (v0_2.hasNext()) {
                            v3_4 = v0_2.next();
                            if (v0_2.hasNext()) {
                                int v5_2 = ((com.yunke.rpa.uni.UiObject) v3_4);
                                int v5_6 = Math.abs((((v5_2.l().top + v5_2.l().bottom) / 2) - v10_3));
                                do {
                                    boolean v7_6 = v0_2.next();
                                    int v9_6 = ((com.yunke.rpa.uni.UiObject) v7_6);
                                    int v9_9 = Math.abs((((v9_6.l().top + v9_6.l().bottom) / 2) - v10_3));
                                    if (v5_6 > v9_9) {
                                        v3_4 = v7_6;
                                        v5_6 = v9_9;
                                    }
                                } while(v0_2.hasNext());
                            }
                        } else {
                            v3_4 = 0;
                        }
                        v0_1 = ((com.yunke.rpa.uni.UiObject) v3_4);
                    }
                } else {
                    v0_1 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v0_15));
                    v16_1 = 0;
                }
                if (v0_1 != null) {
                    v0_1.p0();
                    com.yunke.rpa.uni.UiObject v0_5 = com.yunke.helper.script.Script.a;
                    com.yunke.util.j.a(v0_5.n(), "发表视频---findSendView=false");
                    Object v3_8 = com.yunke.rpa.api.By.a;
                    v3_8.P0(2000);
                    int v5_15 = v3_8.q("android.widget.Button").v("发表视频").w0(1).P(2000);
                    if (v5_15 == 0) {
                        v5_15 = com.yunke.rpa.uni.BySelector.Q(v3_8.z("从手机相册选择").w0(1), 0, 1, 0);
                    }
                    if (v5_15 == 0) {
                        v5_15 = com.yunke.rpa.uni.BySelector.Q(v3_8.z("发表视频和图片").w0(1), 0, 1, 0);
                    }
                    if (v5_15 == 0) {
                        v5_15 = com.yunke.rpa.uni.BySelector.Q(v3_8.R0("从手机相册选择").w0(1), 0, 1, 0);
                    }
                    if (v5_15 != 0) {
                        v5_15.q0();
                        com.yunke.util.j.a(v0_5.n(), "发表视频找到了");
                        v3_8.P0(2000);
                        if (v3_8.q("TextView").n0("需完成微信支付实名或者企业机构认证后才可以发表").P(500) == null) {
                            return 1;
                        }
                    } else {
                        int v5_24 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "从手机相册选择", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097054, 0);
                        if ((v5_24 != 0) && (v5_24.length() != 0)) {
                            com.yunke.util.j.a(v0_5.n(), "sendView--找不到");
                            return v16_1;
                        } else {
                            v3_8.P0(2000);
                            return 1;
                        }
                    }
                } else {
                    return v16_1;
                }
            } else {
                v16_1 = 0;
            }
            return v16_1;
        } else {
            return 0;
        }
    }

    public final boolean h()
    {
        com.yunke.util.LogUtils.a.c("---clickVideoItem---");
        String v0_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
        v0_6.a().f("查找视频号");
        com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 100, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2095082, 0);
        String v1_5 = com.yunke.rpa.api.By.a;
        v1_5.P0(1000);
        int v5_1 = 1;
        int v3_7 = com.yunke.rpa.uni.BySelector.G(v1_5.q("TextView").n0("视频号").w0(1), 0, 1, 0);
        if ((v3_7 != 0) && (!v3_7.isEmpty())) {
            ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v3_7)).q0();
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击视频号按钮");
            return 1;
        } else {
            int v3_11 = com.yunke.rpa.uni.BySelector.G(v1_5.q("TextView").n0("视频号和公众号").w0(v5_1), 0, 1, 0);
            if ((v3_11 != 0) && (!v3_11.isEmpty())) {
                ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v3_11)).q0();
                String v0_14 = com.yunke.helper.script.Script.a.n();
                String v1_8 = v3_11.size();
                String v2_17 = new StringBuilder();
                v2_17.append("点击视频号和公众号");
                v2_17.append(v1_8);
                com.yunke.util.j.a(v0_14, v2_17.toString());
                return 1;
            } else {
                String v2_1 = com.yunke.rpa.uni.BySelector.G(v1_5.q("TextView").n0("作品").w0(v5_1), 0, v5_1, 0);
                if ((v2_1 != null) && (!v2_1.isEmpty())) {
                    ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v2_1)).q0();
                    v1_5.P0(2000);
                    String v0_3 = com.yunke.helper.script.Script.a;
                    int v3_1 = v0_3.n();
                    String v2_2 = v2_1.size();
                    StringBuilder v9_1 = new StringBuilder();
                    v9_1.append("点击作品");
                    v9_1.append(v2_2);
                    com.yunke.util.j.a(v3_1, v9_1.toString());
                    String v2_8 = v1_5.q("android.view.View").v("视频号").w0(1).P(2000);
                    if (v2_8 != null) {
                        v2_8.q0();
                        int v3_3 = (com.blankj.utilcode.util.g1.i() - (v2_8.l().right - v2_8.l().left));
                        int v4_6 = (v2_8.l().top + ((v2_8.l().bottom - v2_8.l().top) / 2));
                        v1_5.r0(v3_3, v4_6);
                        v1_5.P0(2000);
                        String v0_4 = v0_3.n();
                        String v1_2 = new StringBuilder();
                        v1_2.append("x=");
                        v1_2.append(v3_3);
                        v1_2.append("---y=");
                        v1_2.append(v4_6);
                        com.yunke.util.j.a(v0_4, v1_2.toString());
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    v0_6.a().f("暂未开通视频号");
                    return 0;
                }
            }
        }
    }

    public final com.yunke.rpa.uni.UiObject i()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        boolean v1_6 = v0_0.z("头像").P(100);
        if (v1_6) {
            int v3_3 = com.yunke.util.LogUtils.a;
            v3_3.c("---头像---");
            boolean v1_1 = v1_6.l();
            int v4_1 = com.blankj.utilcode.util.g1.i();
            int v5_3 = v0_0.q("androidx.appcompat.app.a").v("视频").P(200);
            if (v5_3 != 0) {
                v3_3.c("---视频---");
                com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.uni.BySelector.G(v0_0.q("android.widget.FrameLayout").h(v1_1.left, v1_1.bottom, ((v4_1 * 2) / 3), v5_3.l().top), 0, 1, 0);
                if ((v0_3 != null) && (!v0_3.isEmpty())) {
                    return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v0_3));
                }
            }
        }
        return 0;
    }

    public final com.yunke.rpa.uni.UiObject j(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "str");
        com.yunke.rpa.uni.BySelector v0_2 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_1 = v0_2.q("Button").n0(p7).w0(1).P(500);
        if (v2_1 != null) {
            return v2_1;
        } else {
            return v0_2.q("Button").v(p7).w0(1).P(500);
        }
    }

    public final com.yunke.rpa.uni.UiObject k(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "str");
        String v0_1 = 1;
        com.yunke.rpa.uni.UiObject v5_2 = com.yunke.rpa.api.By.a.q("android.view.View").v(p5).w0(1).P(500);
        String v1_2 = com.yunke.helper.script.Script.a.n();
        if (v5_2 != null) {
            v0_1 = 0;
        }
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("view==");
        v2_1.append(v0_1);
        com.yunke.util.j.a(v1_2, v2_1.toString());
        return v5_2;
    }

    public final boolean l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        if (!com.yunke.helper.script.Script.a.h()) {
            return 0;
        } else {
            this.s(p2, Boolean.FALSE);
            return 1;
        }
    }

    public final void m(String p9)
    {
        if (com.yunke.helper.script.WechatPublishVideoAccount.p(this, 0, 1, 0)) {
            String v0_2 = com.yunke.rpa.api.By.a;
            long v1_3 = v0_2.q("android.widget.TextView").n0("分享到朋友圈").w0(1).P(1000);
            if (v1_3 != 0) {
                v1_3.q0();
                v0_2.P0(1500);
                if ((p9 != null) && (p9.length() != 0)) {
                    String v6_4 = v0_2.q("android.widget.EditText").w0(1).P(1000);
                    if (v6_4 == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到朋友圈编辑框，沿用默认文案");
                    } else {
                        v6_4.q0();
                        v0_2.P0(1500);
                        v6_4.H0(p9);
                        v0_2.P0(3000);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "朋友圈自定义文案已填入");
                    }
                }
                String v9_9 = v0_2.q("android.widget.Button").n0("发表").w0(1).P(1000);
                if (v9_9 != null) {
                    v9_9.q0();
                    v0_2.P0(1500);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "转发完成");
                    return;
                }
            }
        }
        return;
    }

    public final boolean o(long p11)
    {
        String v0_0 = System.currentTimeMillis();
        while ((System.currentTimeMillis() - v0_0) < p11) {
            com.yunke.rpa.uni.UiObject v2_0 = com.yunke.helper.script.Script.a;
            if (!v2_0.h()) {
                long v3_0 = com.yunke.rpa.api.By.a;
                v3_0.P0(2000);
                int v5_3 = v3_0.q("android.widget.TextView").n0("转发").w0(1).P(500);
                com.yunke.rpa.uni.UiObject v4_6 = v3_0.q("android.widget.TextView").n0("评论").w0(1).P(500);
                if ((v5_3 == 0) || (v4_6 == null)) {
                    com.yunke.rpa.uni.UiObject v2_7 = com.yunke.rpa.uni.BySelector.Q(v3_0.q("Button").o0("不再提醒"), 0, 1, 0);
                    if (v2_7 != null) {
                        v2_7.q0();
                    }
                } else {
                    long v11_2 = v2_0.n();
                    String v12_2 = new StringBuilder();
                    v12_2.append("isSendToOther 命中：转发=");
                    v12_2.append(1);
                    v12_2.append(", 评论=");
                    v12_2.append(1);
                    com.yunke.util.j.a(v11_2, v12_2.toString());
                    v5_3.q0();
                    v3_0.P0(1500);
                    return 1;
                }
            } else {
                return 0;
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "isSendToOther 超时未同时查到转发与评论");
        return 0;
    }

    public final boolean u(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "topic");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "message");
        com.yunke.util.LogUtils v0_2 = com.yunke.util.LogUtils.a;
        v0_2.c("----setRemark----");
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v1_1.q("android.widget.Button").n0("完成").P(500);
        if (v2_2 == null) {
            v2_2 = v1_1.q("android.widget.TextView").n0("完成").P(500);
        }
        if (v2_2 != null) {
            v2_2.q0();
            v1_1.P0(2000);
        }
        com.yunke.rpa.uni.UiObject v2_10 = v1_1.q("android.widget.EditText").n0("添加描述更容易被推荐").P(200);
        if (v2_10 == null) {
            v0_2.c("----editView==null----");
            return 0;
        } else {
            if (!com.yunke.helper.script.Script.a.h()) {
                v2_10.s();
                v1_1.P0(2500);
                String v5 = "";
                if ((p9.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", p9))) {
                    String v9_4;
                    if (!kotlin.text.StringsKt.startsWith$default(p9, "#", 0, 2, 0)) {
                        StringBuilder v3_6 = new StringBuilder();
                        v3_6.append("#");
                        v3_6.append(p9);
                        v3_6.append(" ");
                        v9_4 = v3_6.toString();
                    } else {
                        StringBuilder v3_8 = new StringBuilder();
                        v3_8.append(p9);
                        v3_8.append(" ");
                        v9_4 = v3_8.toString();
                    }
                    StringBuilder v3_10 = new StringBuilder();
                    v3_10.append("");
                    v3_10.append(v9_4);
                    v5 = v3_10.toString();
                }
                if (p10.length() > 0) {
                    String v9_7 = new StringBuilder();
                    v9_7.append(v5);
                    v9_7.append(p10);
                    v5 = v9_7.toString();
                }
                String v9_9 = new StringBuilder();
                v9_9.append("----content----");
                v9_9.append(v5);
                v0_2.c(v9_9.toString());
                v2_10.H0(v5);
                v1_1.P0(3000);
                return 1;
            } else {
                return 0;
            }
        }
    }

    public final boolean v(String p10, Integer p11, String p12, boolean p13, com.yunke.repository.db.table.AppInstanceModel p14, com.yunke.repository.model.WechatVideoTaskConfigModel p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskConfig");
        if (com.yunke.helper.util.g.P()) {
            com.yunke.common.net.entity.AppTaskHistoryInfoContentModel v15_1;
            boolean v10_2 = this.x(p10, p11, p12, p13, p14, p15);
            com.yunke.common.net.entity.AppTaskHistoryModel v11_2 = new com.yunke.common.net.entity.AppTaskHistoryModel();
            v11_2.setType("173");
            v11_2.setCount(1);
            com.yunke.common.net.entity.AppTaskHistoryInfoModel v13_2 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
            v13_2.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWechatPlatform());
            v13_2.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
            if (!v10_2) {
                v15_1 = 2;
            } else {
                v15_1 = 1;
            }
            v13_2.setStatus(v15_1);
            com.yunke.common.net.entity.AppTaskHistoryInfoContentModel v15_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
            v15_3.setType(1);
            java.util.List v12_5 = com.blankj.utilcode.util.n0.w(p10, "topic");
            if ((v12_5 == null) || ((kotlin.text.StringsKt.isBlank(v12_5)) || (kotlin.jvm.internal.Intrinsics.areEqual(v12_5, "null")))) {
                v12_5 = 0;
            }
            String v4_0 = "";
            if (v12_5 == null) {
                v12_5 = "";
            }
            String v3_0 = com.blankj.utilcode.util.n0.w(p10, "remark");
            if ((v3_0 == null) || ((kotlin.text.StringsKt.isBlank(v3_0)) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "null")))) {
                v3_0 = 0;
            }
            if (v3_0 == null) {
                v3_0 = "";
            }
            if (v12_5.length() > 0) {
                java.util.List v12_6;
                if (!kotlin.text.StringsKt.startsWith$default(v12_5, "#", 0, 2, 0)) {
                    StringBuilder v14_6 = new StringBuilder();
                    v14_6.append("#");
                    v14_6.append(v12_5);
                    v14_6.append(" ");
                    v12_6 = v14_6.toString();
                } else {
                    StringBuilder v14_8 = new StringBuilder();
                    v14_8.append(v12_5);
                    v14_8.append(" ");
                    v12_6 = v14_8.toString();
                }
                StringBuilder v14_10 = new StringBuilder();
                v14_10.append("");
                v14_10.append(v12_6);
                v4_0 = v14_10.toString();
            }
            if (v3_0.length() > 0) {
                java.util.List v12_9 = new StringBuilder();
                v12_9.append(v4_0);
                v12_9.append(v3_0);
                v4_0 = v12_9.toString();
            }
            v15_3.setContent(v4_0);
            v13_2.setContents(kotlin.collections.CollectionsKt.listOf(v15_3));
            v11_2.setInfo(v13_2);
            com.yunke.helper.task.TaskId.putStatsCountModel(v11_2);
            return v10_2;
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return 0;
        }
    }

    public final boolean x(String p18, Integer p19, String p20, boolean p21, com.yunke.repository.db.table.AppInstanceModel p22, com.yunke.repository.model.WechatVideoTaskConfigModel p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskConfig");
        if (p18.length() != 0) {
            com.yunke.repository.db.table.AppInstanceModel v2_0 = com.blankj.utilcode.util.n0.w(p18, "topic");
            if ((v2_0 == null) || ((kotlin.text.StringsKt.isBlank(v2_0)) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "null")))) {
                v2_0 = 0;
            }
            int v6_2 = "";
            if (v2_0 == null) {
                v2_0 = "";
            }
            String v7_1 = com.blankj.utilcode.util.n0.w(p18, "remark");
            if ((v7_1 == null) || ((kotlin.text.StringsKt.isBlank(v7_1)) || (kotlin.jvm.internal.Intrinsics.areEqual(v7_1, "null")))) {
                v7_1 = 0;
            }
            if (v7_1 == null) {
                v7_1 = "";
            }
            if ((p20 != null) && (!android.text.TextUtils.isEmpty(p20))) {
                v7_1 = p20;
            }
            if ((p19 == null) || (p19.intValue() <= 1)) {
                String v9_11 = 1;
            } else {
                v9_11 = p19.intValue();
            }
            com.yunke.rpa.api.By v11_0;
            com.yunke.helper.script.WechatPublishVideoAccount.b = v9_11;
            String v10 = com.blankj.utilcode.util.n0.w(p18, "taskKey");
            if (p23 == null) {
                v11_0 = 0;
            } else {
                v11_0 = p23.getToShareContent();
                if ((v11_0 == null) || ((kotlin.text.StringsKt.isBlank(v11_0)) || (kotlin.jvm.internal.Intrinsics.areEqual(v11_0, "null")))) {
                }
            }
            if (v11_0 != null) {
                v6_2 = v11_0;
            }
            boolean v4_2;
            if (p23 == null) {
                v4_2 = 0;
            } else {
                v4_2 = p23.isToShare();
            }
            boolean v4_3 = kotlin.jvm.internal.Intrinsics.areEqual(v4_2, "1");
            if (p21) {
                com.yunke.helper.util.g.Q(com.yunke.helper.UiApp.mContext);
            }
            com.yunke.rpa.api.By v11_3 = com.yunke.rpa.api.By.a;
            v11_3.P0(2000);
            String v14_2 = com.yunke.helper.script.util.WechatScriptUtil.a;
            if (v14_2.k()) {
                v11_3.P0(2000);
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10, "taskKey");
            if (!this.l(v10)) {
                if (v14_2.h0()) {
                    if (!this.l(v10)) {
                        this.h();
                        String v9_0 = this.f();
                        if (v9_0 == null) {
                            v9_0 = this.e();
                        }
                        if (v9_0 == null) {
                            this.s(v10, Boolean.FALSE);
                            return 0;
                        } else {
                            String v9_1 = com.yunke.util.LogUtils.a;
                            v9_1.c("---可以正常发布---");
                            void v0_1 = this.z();
                            String v3_3 = v11_3.q("TextView").n0("从相册选择").w0(1).P(100);
                            if (v3_3 == null) {
                                String v3_7 = com.yunke.rpa.uni.BySelector.Q(v11_3.q("TextView").n0("相册"), 0, 1, 0);
                                if (v3_7 != null) {
                                    v3_7.q0();
                                }
                            } else {
                                String v3_4 = v3_3.u0();
                                if (v3_4 == null) {
                                } else {
                                    v3_4.q0();
                                }
                            }
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("选择视频...");
                            if (!v0_1.l(v10)) {
                                if (!v0_1.c(com.yunke.helper.script.WechatPublishVideoAccount.b)) {
                                    v0_1.l(v10);
                                    return 0;
                                } else {
                                    v9_1.c("---视频正常选择完成---");
                                    void v0_2 = v0_1.z();
                                    v11_3.P0(2000);
                                    String v3_18 = v11_3.q("android.widget.Button").n0("完成").w0(1).P(500);
                                    if (v3_18 == null) {
                                        v3_18 = v11_3.q("android.widget.TextView").n0("完成").w0(1).P(500);
                                    }
                                    if (v3_18 != null) {
                                        v3_18.p0();
                                    }
                                    com.yunke.rpa.uni.UiObject v15_1;
                                    String v5_3 = com.yunke.helper.script.Script.a;
                                    String v9_2 = v5_3.n();
                                    if (v3_18 != null) {
                                        v15_1 = 0;
                                    } else {
                                        v15_1 = 1;
                                    }
                                    StringBuilder v12_6 = new StringBuilder();
                                    v12_6.append("uiObject==");
                                    v12_6.append(v15_1);
                                    com.yunke.util.j.a(v9_2, v12_6.toString());
                                    if (v3_18 == null) {
                                        String v9_5 = v11_3.R0("完整视频").w0(1).P(500);
                                        if (v9_5 == null) {
                                            v9_5 = v11_3.z("完整视频").w0(1).P(500);
                                        }
                                        if (v9_5 != null) {
                                            v9_5.p0();
                                        }
                                        String v9_6;
                                        String v3_26 = v5_3.n();
                                        if (v9_5 != null) {
                                            v9_6 = 0;
                                        } else {
                                            v9_6 = 1;
                                        }
                                        StringBuilder v12_10 = new StringBuilder();
                                        v12_10.append("wz==");
                                        v12_10.append(v9_6);
                                        com.yunke.util.j.a(v3_26, v12_10.toString());
                                    }
                                    v11_3.P0(2500);
                                    if (!v0_2.l(v10)) {
                                        if (!v0_2.u(v2_0, v7_1)) {
                                            v0_2 = v0_2.s(v10, Boolean.FALSE);
                                        }
                                        com.yunke.repository.db.table.AppInstanceModel v2_7 = v11_3.q("TextView").n0("发表").w0(1).P(2000);
                                        if (v2_7 == null) {
                                            com.yunke.repository.db.table.AppInstanceModel v2_12 = v11_3.q("Button").n0("发表").w0(1).P(500);
                                            if (v2_12 != null) {
                                                v2_12.q0();
                                            }
                                        } else {
                                            v2_7.q0();
                                        }
                                        v11_3.P0(3000);
                                        com.yunke.repository.db.table.AppInstanceModel v2_14 = v0_2.j("无需添加并发表");
                                        if (v2_14 == null) {
                                            v2_14 = v0_2.j("完成并发表");
                                            if (v2_14 != null) {
                                                String v7_3 = v0_2.k("无需标注");
                                                if (v7_3 == null) {
                                                    v7_3 = v0_2.k("个人观点，仅供参考");
                                                }
                                                if (v7_3 != null) {
                                                    v7_3.p0();
                                                }
                                                String v7_5;
                                                v11_3.P0(2000);
                                                String v9_8 = v5_3.n();
                                                if (v7_3 != null) {
                                                    v7_5 = 0;
                                                } else {
                                                    v7_5 = 1;
                                                }
                                                StringBuilder v12_17 = new StringBuilder();
                                                v12_17.append("chooseView==");
                                                v12_17.append(v7_5);
                                                com.yunke.util.j.a(v9_8, v12_17.toString());
                                            }
                                        }
                                        if (v2_14 == null) {
                                            v2_14 = v0_2.j("直接发表");
                                        }
                                        if (v2_14 == null) {
                                            v2_14 = v11_3.T0("发表").w0(1).P(500);
                                            if (v2_14 == null) {
                                                v2_14 = v11_3.B("发表").w0(1).P(500);
                                            }
                                        }
                                        String v5_4;
                                        String v3_29 = v5_3.n();
                                        if (v2_14 != null) {
                                            v5_4 = 0;
                                        } else {
                                            v5_4 = 1;
                                        }
                                        String v7_8 = new StringBuilder();
                                        v7_8.append("btn==");
                                        v7_8.append(v5_4);
                                        com.yunke.util.j.a(v3_29, v7_8.toString());
                                        if (v2_14 != null) {
                                            v2_14.q0();
                                        }
                                        if (!v0_2.l(v10)) {
                                            void v0_3 = v0_2.s(v10, Boolean.TRUE);
                                            com.yunke.helper.task.TaskId.clearNewTask(v10);
                                            void v0_4 = v0_3.q(p18, p22);
                                            if (v4_3) {
                                                v0_4.m(v6_2);
                                            }
                                            return 1;
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                }
                            } else {
                                return 0;
                            }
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
        } else {
            return 0;
        }
    }
}
