package com.yunke.helper;
public class c0 implements com.yunke.helper.a0$i {
    private static final java.util.List a;

    static c0()
    {
        com.yunke.helper.c0.a = new java.util.ArrayList();
        return;
    }

    public c0()
    {
        return;
    }

    static bridge synthetic void A0(com.yunke.helper.c0 p0)
    {
        p0.C0();
        return;
    }

    private void B0()
    {
        try {
            com.yunke.helper.assistreply.AssistOverlayCoordinator.a.s();
        } catch (Exception) {
        }
        return;
    }

    private void C0()
    {
        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
        return;
    }

    public static void D0(java.util.List p1)
    {
        java.util.List v0 = com.yunke.helper.c0.a;
        v0.clear();
        v0.addAll(p1);
        return;
    }

    public static synthetic void z0()
    {
        try {
            com.hjq.window.n.m("task_execute_log");
            com.hjq.window.n.J("task_execute_log");
            com.hjq.window.n.m("script_task_cancel");
            com.hjq.window.n.J("script_task_cancel");
            return;
        } catch (String v0_3) {
            String v1_3 = new StringBuilder();
            v1_3.append("关闭语音任务悬浮窗失败: ");
            v1_3.append(v0_3.getMessage());
            com.yunke.util.j.c("LibTaskListner", v1_3.toString());
            return;
        }
    }

    public void A(String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8)
    {
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.e(p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public void B(android.content.Context p3, String p4, String p5)
    {
        if (p3 == null) {
            p3 = com.yunke.helper.UiApp.mContext;
        }
        if (p3 == null) {
            com.yunke.util.j.d("---startPushSnsContentService--启动失败");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.helper.service.PushSnsContentService);
            v0_1.putExtra("type", p4);
            v0_1.putExtra("id", p5);
            p3.startService(v0_1);
            return;
        }
    }

    public void C(int p2, String p3, String p4)
    {
        com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p3).doStatus(3).num(0)).enqueue(new com.yunke.helper.c0$t(this));
        com.yunke.helper.task.data.k.l.clear();
        return;
    }

    public boolean D()
    {
        return com.yunke.helper.mqtt.AiTaskQueueManager.a.t();
    }

    public String E()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.yunke.common.utils.b0.h("key_share_app_url", ""));
        v0_1.append(com.yunke.common.i.d().getUserId());
        return v0_1.toString();
    }

    public void F(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().p0(p2);
        return;
    }

    public void G(int p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().t0(p2);
        return;
    }

    public void H(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().u0(p2);
        return;
    }

    public void I(String p5, java.util.List p6, String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p5)) && ((!android.text.TextUtils.isEmpty(p7)) && (p6 != null))) {
            java.util.Iterator v6_1 = p6.iterator();
            while (v6_1.hasNext()) {
                com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p5).materialKey(((String) v6_1.next())).doStatus(2).num(1).remark(p7)).enqueue(new com.yunke.helper.c0$h(this));
            }
        }
        return;
    }

    public void J(android.content.Context p7, String p8, String p9, android.graphics.Bitmap p10, String p11)
    {
        com.yunke.helper.vip.c.d(p7).o(p7, p8, p9, p10, p11);
        return;
    }

    public int K(String p6)
    {
        int v6_1 = com.yhao.floatwindow.d.g(p6);
        if ((v6_1 != 0) && (v6_1.c() != null)) {
            int[] v2 = new int[2];
            v6_1.c().getLocationOnScreen(v2);
            int v4_0 = v2[1];
            v2[0] = v4_0;
            int v4_1 = (v4_0 + v6_1.c().getHeight());
            v2[1] = v4_1;
            return ((v2[0] + v4_1) / 2);
        } else {
            return 0;
        }
    }

    public boolean L(android.content.Context p1, String p2, boolean p3)
    {
        if (p3 == null) {
            return com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.j(p1, p2);
        } else {
            return com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.h(p1);
        }
    }

    public void M(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().X(p2);
        return;
    }

    public void N(String p2)
    {
        com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.f().k(p2);
        return;
    }

    public void O(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().M0(p2);
        return;
    }

    public void P(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().W(p2);
        return;
    }

    public void Q(String p2)
    {
        com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.f().l(p2);
        return;
    }

    public void R(String p3, String p4)
    {
        com.yunke.common.net.d.with().o(new com.yunke.common.net.request.TaskCloseBody().taskType(p3).taskTypeQ(p4)).enqueue(new com.yunke.helper.c0$s(this));
        return;
    }

    public void S(String p2)
    {
        com.yunke.helper.ui.WeWorkFloatWindowUtil.c().e(p2);
        return;
    }

    public void T(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().A0(p2);
        return;
    }

    public void U(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().R0(p2);
        return;
    }

    public void V(String p17, Integer p18, String p19, String p20, String p21, boolean p22, String p23, String p24)
    {
        boolean v7_22 = new StringBuilder();
        v7_22.append("----------------onTaskCompleteCheckTaskKey Joe =添加好友   taskKey=");
        v7_22.append(p17);
        v7_22.append(" addFriendId=");
        v7_22.append(p18);
        v7_22.append(" friendKey=");
        v7_22.append(p19);
        v7_22.append(" securityFriendKey=");
        v7_22.append(p20);
        v7_22.append("  status");
        v7_22.append(p21);
        v7_22.append("  isLastOne=");
        v7_22.append(p22);
        v7_22.append("  mBreak=");
        v7_22.append(com.yunke.helper.task.TaskId.get().mBreak);
        v7_22.append("  nikeName=");
        v7_22.append(p23);
        v7_22.append("  myWxid=");
        String v14_0 = p24;
        v7_22.append(p24);
        com.yunke.util.j.c("wxz", v7_22.toString());
        com.yunke.helper.task.TaskId.get();
        if (com.yunke.helper.task.TaskId.get().autoRun) {
            boolean v7_16 = new StringBuilder();
            v7_16.append("----------------onTaskCompleteCheckTaskKey =添加好友   taskKey=");
            v7_16.append(p17);
            v7_16.append(" friendKey=");
            v7_16.append(p19);
            v7_16.append(" securityFriendKey=");
            v7_16.append(p20);
            v7_16.append("  status");
            v7_16.append(p21);
            v7_16.append("  isLastOne=");
            v7_16.append(p22);
            v7_16.append("  mBreak=");
            v7_16.append(com.yunke.helper.task.TaskId.get().mBreak);
            com.yunke.util.j.c("wxz", v7_16.toString());
        } else {
            if (android.text.TextUtils.isEmpty(p17)) {
                return;
            }
        }
        int v8_1 = 0;
        if ((!com.yunke.helper.task.TaskId.get().mBreak) && (!com.yunke.helper.task.TaskId.get().mCancel)) {
            if (!com.yunke.helper.task.TaskId.get().autoRun) {
                if ((com.yunke.helper.task.TaskId.assertTaskId(113)) || (com.yunke.helper.task.TaskId.assertTaskId(58))) {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.F1(com.yunke.helper.UiApp.mContext, com.yunke.helper.task.TaskId.get().mTaskKey, 1);
                }
                com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
                com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
                boolean v7_3 = new StringBuilder();
                v7_3.append("调用添加好友任务完成的接口, status： ");
                v7_3.append(p21);
                v7_3.append(" ,friendKey: ");
                v7_3.append(p19);
                com.yunke.util.j.c("wxz", v7_3.toString());
                if (p22) {
                    boolean v7_5 = com.yunke.common.net.PrivateDomainAddress.a;
                    if ((!v7_5.a()) && (!v7_5.w(com.yunke.common.net.d.h(), "yoncsp.cn"))) {
                        v8_1 = 1;
                    }
                }
                retrofit2.Call v4_2;
                com.yunke.common.net.request.TaskCompleteBody v3_3 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).friendKey(p19).securityFriendKey(p20).friendStatus(p21).userId(com.yunke.common.i.d().getUserId()).taskKey(p17);
                if (v8_1 == 0) {
                    v4_2 = 2;
                } else {
                    v4_2 = 3;
                }
                com.yunke.common.net.request.TaskCompleteBody v3_6 = v3_3.doStatus(v4_2).num(1).friendNickname(p23);
                if (p24.isEmpty()) {
                    v14_0 = "";
                }
                com.yunke.common.net.request.TaskCompleteBody v3_7 = v3_6.setWechatNumber(v14_0);
                if (p22) {
                    com.yunke.util.j.c("wxz", "后一个,上传完成");
                    com.yunke.common.net.d.with().O0(v3_7).enqueue(new com.yunke.helper.c0$n(this, p17, p19, v3_7));
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "不是最后一个，去启动Service调接口");
                    android.content.Intent v1_3 = new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.service.TaskCompleteService);
                    android.content.Context v2_4 = new android.os.Bundle();
                    v2_4.putSerializable("data", v3_7);
                    v1_3.putExtras(v2_4);
                    com.yunke.helper.a0.n().p().a().startService(v1_3);
                    return;
                }
            } else {
                com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.UiApp.mContext).getTaskAddFriendDao().taskAddFriendUpdateTaskStatus(p18.intValue(), p21, new java.util.Date().getTime());
                android.content.Intent v1_8 = new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.TaskManagerService);
                v1_8.putExtra("type", 1);
                com.yunke.helper.a0.n().p().a().startService(v1_8);
                return;
            }
        } else {
            if (!com.yunke.helper.task.TaskId.get().autoRun) {
                com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).setHosting(com.yunke.util.TaskAutoManager.a.k()).taskKey(p17).doStatus(-1).num(0)).enqueue(new com.yunke.helper.c0$m(this));
                return;
            } else {
                com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.UiApp.mContext).getTaskAddFriendDao().taskAddFriendUpdateTaskStatus(p18.intValue(), p21, new java.util.Date().getTime());
                return;
            }
        }
    }

    public boolean W(String p2)
    {
        return com.yunke.helper.ui.FloatWindowUtil.Q().e0(p2);
    }

    public void X(String p2, int p3)
    {
        this.B0();
        com.yunke.helper.ui.FloatWindowUtil.Q().K0(p2, p3);
        return;
    }

    public void Y(String p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(2).num(1).remark(p5)).enqueue(new com.yunke.helper.c0$i(this));
            return;
        } else {
            return;
        }
    }

    public void Z(String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.BackgroundRefreshService);
        v0_1.putExtra("materialKey", p4);
        v0_1.putExtra("configType", 3);
        com.yunke.helper.UiApp.mContext.startService(v0_1);
        return;
    }

    public android.content.Context a()
    {
        return com.yunke.helper.UiApp.mContext;
    }

    public void a0()
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().V();
        if (!com.yunke.helper.ui.FloatWindowUtil.Q().V()) {
            android.view.View v0_4 = com.yhao.floatwindow.d.f();
            if (v0_4 != null) {
                android.view.View v0_1 = v0_4.c();
                if (v0_1 != null) {
                    v0_1.performClick();
                }
            }
        }
        return;
    }

    public void b(String p2, String p3)
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.p2(p2, p3);
        return;
    }

    public void b0()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.S1();
        return;
    }

    public void c(String p4, String p5, String p6)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.common.net.g v0_4 = new StringBuilder();
            v0_4.append("Auto开始上传: taskKey:  ");
            v0_4.append(p4);
            v0_4.append("  qwFriendId: ");
            v0_4.append(p5);
            v0_4.append("  friendStatus: ");
            v0_4.append(p6);
            com.yunke.util.j.c("wxz", v0_4.toString());
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p4).setQwFriendId(p5).friendStatus(p6)).enqueue(new com.yunke.helper.c0$q(this));
            return;
        } else {
            return;
        }
    }

    public void c0(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().z0(p2);
        return;
    }

    public void d(String p5, String p6, String p7, String p8)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            int v0_11;
            int v0_12 = new StringBuilder();
            v0_12.append("--onMassSendFriendForSearchTask---fiendStatus");
            v0_12.append(p6);
            v0_12.append("phone");
            v0_12.append(p7);
            v0_12.append("wechat");
            v0_12.append(p8);
            com.yunke.util.j.c("wxz", v0_12.toString());
            if ((!"3".equals(p6)) && ((!"7".equals(p6)) && ((!"8".equals(p6)) && (!"9".equals(p6))))) {
                v0_11 = 0;
            } else {
                v0_11 = 1;
            }
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p5).doStatus(2).friendStatus(p6).setPhone(p7).setWechat(p8).num(v0_11)).enqueue(new com.yunke.helper.c0$k(this));
            return;
        } else {
            return;
        }
    }

    public void d0(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.mqtt.AiTaskQueueManager.a.q(p2);
            return;
        } else {
            return;
        }
    }

    public String e(String p2, String p3)
    {
        String v2_1 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a.g(p2, p3);
        if (v2_1 == null) {
            v2_1 = "";
        }
        return v2_1;
    }

    public void e0()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_bottom_progress");
        return;
    }

    public void f(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().x0(p2);
        return;
    }

    public void f0(String p3, String p4)
    {
        com.yunke.helper.autoTask.TaskWindowsManager.a.m(com.yunke.helper.UiApp.mContext, p3, p4);
        return;
    }

    public void g(String p2, android.content.Context p3)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V(p2, p3);
        return;
    }

    public void g0(String p2, String p3)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().N(p2, p3);
        return;
    }

    public void h(String p4, String p5, int p6, String p7, int p8, boolean p9)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if ((!com.yunke.helper.task.TaskId.get().mBreak) && (!com.yunke.helper.task.TaskId.get().mCancel)) {
                com.yunke.common.net.g v0_1 = com.yunke.common.net.d.with();
                retrofit2.Call v4_4 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p4).newId(p5).newStatus(p6).oldRemark(p7);
                if (p9) {
                    p8 = 3;
                }
                v0_1.O0(v4_4.doStatus(p8)).enqueue(new com.yunke.helper.c0$p(this));
                return;
            } else {
                com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p4).newId(0).newStatus(0).oldRemark(0).doStatus(-1)).enqueue(new com.yunke.helper.c0$o(this));
                return;
            }
        } else {
            return;
        }
    }

    public void h0(Boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().q0(p2.booleanValue());
        return;
    }

    public void i(String p5, java.util.List p6)
    {
        if ((!com.yunke.helper.task.TaskId.get().mBreak) && (!com.yunke.helper.task.TaskId.get().mCancel)) {
            int v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        int v2_4;
        com.yunke.common.net.g v1 = com.yunke.common.net.d.with();
        retrofit2.Call v5_1 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p5);
        if (v0_4 == 0) {
            v2_4 = 3;
        } else {
            v2_4 = -1;
        }
        retrofit2.Call v5_2 = v5_1.doStatus(v2_4);
        if (v0_4 != 0) {
            p6 = 0;
        }
        v1.O0(v5_2.setBatchNews(p6)).enqueue(new com.yunke.helper.c0$r(this));
        return;
    }

    public void i0(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().P0(p2);
        return;
    }

    public void j(android.content.Context p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.helper.ui.task.TaskDataUtils.a.z(p2, p3);
        }
        return;
    }

    public void j0(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().Q0(p2);
        return;
    }

    public void k(android.content.Context p2)
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil.a.e(p2);
        return;
    }

    public void k0(Float p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().S0(p2);
        return;
    }

    public void l(String p3, String p4, String p5, boolean p6, boolean p7, String p8)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("关联好友上传状态：  String key:  ");
        v0_1.append(p3);
        v0_1.append("  id:  ");
        v0_1.append(p4);
        v0_1.append("  status: ");
        v0_1.append(p5);
        v0_1.append("  mBreak: ");
        v0_1.append(p6);
        v0_1.append("  isLastOne:  ");
        v0_1.append(p7);
        v0_1.append("   remark: ");
        v0_1.append(p8);
        com.yunke.util.j.c("wxz", v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (p6 != null) {
                com.yunke.util.j.c("wxz", "-----LZH---中断");
                com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p3).doStatus(-1)).enqueue(new com.yunke.helper.c0$l(this));
                return;
            } else {
                retrofit2.Call v6_11;
                com.yunke.common.net.request.TaskCompleteBody v5_6 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p3).setCusId(p4).friendStatus(p5);
                if (p7 == null) {
                    v6_11 = 2;
                } else {
                    v6_11 = 3;
                }
                com.yunke.common.net.request.TaskCompleteBody v5_9 = v5_6.doStatus(v6_11).setRemark(p8).num(1);
                com.yunke.common.net.d.with().O0(v5_9).enqueue(new com.yunke.helper.c0$j(this, p3, p4, v5_9));
                return;
            }
        } else {
            return;
        }
    }

    public void l0(Boolean p2)
    {
        com.yunke.helper.ui.workmanager.MqttScheduler.a.d(p2.booleanValue());
        return;
    }

    public void m(String p5, java.util.List p6)
    {
        com.yunke.util.j.c("wxz", "--onTaskMassageSendFriendPutRemark---");
        if ((p6 != null) && ((p6.size() != 0) && (!android.text.TextUtils.isEmpty(p5)))) {
            String v0_2 = new StringBuilder();
            v0_2.append("--onTaskMassageSendFriendPutRemark---size");
            v0_2.append(p6.size());
            com.yunke.util.j.c("wxz", v0_2.toString());
            String v0_5 = new StringBuilder();
            com.yunke.common.net.g v1_1 = p6.iterator();
            while (v1_1.hasNext()) {
                v0_5.append(((String) v1_1.next()));
                v0_5.append("|&|");
            }
            String v0_6 = v0_5.toString();
            if (v0_6.endsWith("|&|")) {
                v0_6 = v0_6.substring(0, (v0_6.length() - 3));
            }
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p5).doStatus(2).remark(v0_6).num(p6.size())).enqueue(new com.yunke.helper.c0$v(this));
            return;
        } else {
            com.yunke.util.j.c("wxz", "--onTaskMassageSendFriendPutRemark---reeeeee");
            return;
        }
    }

    public void m0(String p2, String p3)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().N(p2, p3);
        return;
    }

    public void n(String p3)
    {
        com.yunke.helper.ui.FloatWindowUtils v1_0 = com.yhao.floatwindow.d.g("fl_bottom_progress");
        if ((v1_0 != null) && (v1_0.h())) {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_bottom_progress");
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b().f(p3);
        return;
    }

    public void n0(android.app.Activity p1)
    {
        com.yunke.helper.WxIdConfigService.i(p1);
        return;
    }

    public void o(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R(p2);
        return;
    }

    public void o0(String p2)
    {
        this.B0();
        com.umeng.analytics.MobclickAgent.onEvent(this.a(), p2);
        return;
    }

    public void p(android.content.Context p7, String p8, String p9, String p10, String p11)
    {
        com.yunke.helper.vip.d.b(p7).f(p7, p8, p9, p10, p11);
        return;
    }

    public void p0(boolean p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().O0(p2);
        return;
    }

    public void q(android.content.Context p3)
    {
        com.yunke.helper.utils.CrashLogUploadSyncManager.a.g(p3, 2);
        return;
    }

    public void q0(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(2).num(0)).enqueue(new com.yunke.helper.c0$u(this));
            return;
        } else {
            return;
        }
    }

    public void r()
    {
        com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil.a.f();
        return;
    }

    public void r0(String p2, int p3)
    {
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a(p2, p3);
        return;
    }

    public void s(String p2, int p3)
    {
        this.B0();
        com.yunke.helper.ui.WeWorkFloatWindowUtil.c().h(p2, p3);
        return;
    }

    public String s0(boolean p1)
    {
        if (p1 == null) {
            return com.yunke.helper.vip.c.b;
        } else {
            return "wx0a85c1f6e0d438a7";
        }
    }

    public void t(boolean p1)
    {
        if (p1 == null) {
            com.yunke.helper.ui.wxWindows.FloatWindowManager.a.h();
            return;
        } else {
            com.yunke.helper.ui.wxWindows.FloatWindowManager.a.B();
            return;
        }
    }

    public void t0(int p2, Runnable p3)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().J0(p2, p3);
        return;
    }

    public void u(android.content.Context p3, String p4)
    {
        if (p3 == null) {
            p3 = com.yunke.helper.UiApp.mContext;
        }
        if (p3 == null) {
            com.yunke.util.j.d("---startPushSnsContentService--启动失败");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.helper.service.PushSnsContentService);
            v0_1.putExtra("body", p4);
            v0_1.putExtra("type", "0");
            p3.startService(v0_1);
            return;
        }
    }

    public void u0(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().n0(p2);
        return;
    }

    public void v(String p2, String p3, int p4)
    {
        com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.f().j(p2, p3, p4);
        return;
    }

    public void v0(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().P(p2);
        return;
    }

    public void w()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.b0());
        return;
    }

    public boolean w0()
    {
        return com.yunke.helper.j.c().d();
    }

    public void x(android.content.Context p3)
    {
        if (p3 == null) {
            p3 = com.yunke.helper.UiApp.mContext;
        }
        if (p3 == null) {
            com.yunke.util.j.d("---startTaskTimeOutService--启动失败");
            return;
        } else {
            p3.startService(new android.content.Intent(p3, com.yunke.helper.service.TaskTimeoutRetryService));
            return;
        }
    }

    public void x0(int p10, String p11, boolean p12, String p13, java.util.List p14)
    {
        com.yunke.common.net.request.TaskCompleteBody v0_0 = com.yunke.util.GsonUtils.a;
        v0_0.d(p14);
        boolean v1_7 = new StringBuilder();
        v1_7.append("---------stop任务 onTaskCompleteCheckTaskKey taskId=");
        v1_7.append(p10);
        v1_7.append(" taskKey=");
        v1_7.append(p11);
        v1_7.append(" taskBreak=");
        v1_7.append(p12);
        v1_7.append(" batchNews=");
        v1_7.append(v0_0.d(p14));
        com.yunke.util.j.c("wxz", v1_7.toString());
        if (!android.text.TextUtils.isEmpty(p11)) {
            if (p12 == null) {
                com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
                com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
            }
            com.yunke.util.j.c("wxz", "---------stop任务 onTaskCompleteCheckTaskKey ");
            int v5 = 2;
            int v6 = -1;
            if (p10 == 4) {
                if (p12 == null) {
                    com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
                }
                if (p14 == null) {
                    if ((!"根据微信改版，请至少存在两排标签".equals(p13)) && (!p13.contains("您已达到 每小时最多可发送的消息人数限制"))) {
                        com.yunke.helper.ui.FloatWindowUtil v10_49 = com.yunke.common.net.d.with();
                        String v14_49 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11);
                        if (p12 == null) {
                            if (com.yunke.helper.task.data.x.u()) {
                                v5 = 3;
                            }
                        } else {
                            v5 = -1;
                        }
                        v10_49.O0(v14_49.doStatus(v5)).enqueue(new com.yunke.helper.c0$b(this, p13, p11));
                    } else {
                        com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                        return;
                    }
                } else {
                    com.yunke.helper.ui.FloatWindowUtil v10_59 = com.yunke.common.net.d.with();
                    com.yunke.helper.c0$a v11_1 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).newId(0);
                    if (p12 == null) {
                        if (com.yunke.helper.task.data.x.u()) {
                            v5 = 3;
                        }
                    } else {
                        v5 = -1;
                    }
                    com.yunke.helper.c0$a v11_2 = v11_1.doStatus(v5);
                    if (p12 != null) {
                        p14 = 0;
                    }
                    v10_59.O0(v11_2.setBatchNews(p14)).enqueue(new com.yunke.helper.c0$a(this));
                }
                com.yunke.helper.task.data.k.l.clear();
            } else {
                if (p10 != 5) {
                    if ((p10 != 35) && (p10 != 43)) {
                        int v8 = 0;
                        if ((p10 == 58) || (p10 == 64)) {
                            if ((p12 != null) || (p13.contains("最多限制"))) {
                                com.yunke.helper.task.TaskId.get().mBreak = 1;
                                com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                            }
                            com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                            com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                            return;
                        } else {
                            if (p10 == 85) {
                                if (p12 == null) {
                                    com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
                                }
                                com.yunke.helper.ui.FloatWindowUtil v10_45 = com.yunke.common.net.d.with();
                                com.yunke.common.net.request.TaskCompleteBody vtmp20 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).num((p12 ^ 1));
                                if (p12 == null) {
                                    v6 = 3;
                                }
                                v10_45.O0(vtmp20.doStatus(v6)).enqueue(new com.yunke.helper.c0$x(this, p13, p11));
                                com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                return;
                            } else {
                                if (p10 == 89) {
                                    com.yunke.helper.ui.FloatWindowUtil v10_8 = com.yunke.common.net.d.with();
                                    com.yunke.common.net.request.TaskCompleteBody vtmp88 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).num((p12 ^ 1));
                                    if (p12 == null) {
                                        v6 = 3;
                                    }
                                    v10_8.O0(vtmp88.doStatus(v6)).enqueue(new com.yunke.helper.c0$y(this, p13, p11));
                                    com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                    com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                    return;
                                } else {
                                    if (p10 == 97) {
                                        com.yunke.helper.ui.FloatWindowUtil v10_10 = com.yunke.common.net.d.with();
                                        String v14_11 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11);
                                        if (p12 == null) {
                                            v8 = com.yunke.helper.task.data.w.v();
                                        }
                                        String v14_12 = v14_11.num(v8);
                                        if (p12 == null) {
                                            v6 = 3;
                                        }
                                        v10_10.O0(v14_12.doStatus(v6)).enqueue(new com.yunke.helper.c0$z(this, p13, p11));
                                        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                        return;
                                    } else {
                                        if (p10 == 127) {
                                            if (p12 != null) {
                                                com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).doStatus(-1)).enqueue(new com.yunke.helper.c0$e(this));
                                            } else {
                                                com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).doStatus(3)).enqueue(new com.yunke.helper.c0$d(this));
                                            }
                                            com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                                            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                            com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                            return;
                                        } else {
                                            if (p10 != 161) {
                                                if ((p10 == 38) || (p10 == 39)) {
                                                    if (p12 == null) {
                                                        com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
                                                    }
                                                    boolean v1_4;
                                                    com.yunke.common.net.request.TaskCompleteBody vtmp35 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p11).num((p12 ^ 1)).remark("转发朋友圈");
                                                    if (p12 == null) {
                                                        v1_4 = 3;
                                                    } else {
                                                        v1_4 = -1;
                                                    }
                                                    com.yunke.helper.ui.FloatWindowUtil v10_23 = vtmp35.doStatus(v1_4);
                                                    v0_0.d(v10_23);
                                                    boolean v1_6 = new StringBuilder();
                                                    v1_6.append("---------stop任务 onTaskCompleteCheckTaskKey 准备发起请求");
                                                    v1_6.append(v0_0.d(v10_23));
                                                    com.yunke.util.j.c("wxz", v1_6.toString());
                                                    com.yunke.helper.ui.FloatWindowUtil v10_26 = com.yunke.common.net.d.with();
                                                    String v14_25 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).num((p12 ^ 1)).remark("转发朋友圈");
                                                    if (p12 == null) {
                                                        v6 = 3;
                                                    }
                                                    v10_26.O0(v14_25.doStatus(v6)).enqueue(new com.yunke.helper.c0$w(this, p13, p11));
                                                    com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                    com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                    return;
                                                } else {
                                                    if (p10 == 133) {
                                                        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).doStatus(3)).enqueue(new com.yunke.helper.c0$c(this));
                                                        com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                                                        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                        return;
                                                    } else {
                                                        if (p10 == 134) {
                                                            if ((p12 == null) && (!com.yunke.helper.task.data.a1.p())) {
                                                                v6 = 3;
                                                            }
                                                            com.yunke.helper.ui.FloatWindowUtil v10_33 = new StringBuilder();
                                                            v10_33.append("任务中断或者到达了时间上限  status:  ");
                                                            v10_33.append(v6);
                                                            v10_33.append(" key: ");
                                                            v10_33.append(p11);
                                                            com.yunke.util.j.c("wxz", v10_33.toString());
                                                            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).doStatus(v6)).enqueue(new com.yunke.helper.c0$f(this));
                                                            com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                                                            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                            com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                            return;
                                                        } else {
                                                            switch (p10) {
                                                                case 114:
                                                                case 115:
                                                                case 116:
                                                                    com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                                                                    com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                                    com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                                    return;
                                                                case 117:
                                                                    if (p14 == null) {
                                                                        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                                        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                                        return;
                                                                    } else {
                                                                        com.yunke.helper.ui.FloatWindowUtil v10_39 = com.yunke.common.net.d.with();
                                                                        com.yunke.common.net.request.TaskCompleteBody v0_23 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11).newId(0);
                                                                        if (p12 == null) {
                                                                            if (com.yunke.helper.task.data.a0.q().isEmpty()) {
                                                                                v5 = 3;
                                                                            }
                                                                        } else {
                                                                            v5 = -1;
                                                                        }
                                                                        com.yunke.common.net.request.TaskCompleteBody v0_24 = v0_23.doStatus(v5);
                                                                        if (p12 != null) {
                                                                            p14 = 0;
                                                                        }
                                                                        v10_39.O0(v0_24.setBatchNews(p14)).enqueue(new com.yunke.helper.c0$a0(this));
                                                                        com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                                                                        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                                        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                                        return;
                                                                    }
                                                                default:
                                                                    switch (p10) {
                                                                        case 156:
                                                                        case 159:
                                                                            break;
                                                                        case 156:
                                                                        case 159:
                                                                            break;
                                                                        default:
                                                                            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                                                            com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                                                            return;
                                                                    }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            com.yunke.helper.ui.FloatWindowUtil v10_48 = com.yunke.common.net.d.with();
                                            String v14_44 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.common.i.d().getUserId()).taskKey(p11);
                                            if (p12 == null) {
                                                v6 = 3;
                                            }
                                            v10_48.O0(v14_44.doStatus(v6)).enqueue(new com.yunke.helper.c0$g(this));
                                            com.yunke.helper.ui.FloatWindowUtil.Q().N(p13, p11);
                                            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
                                            com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
            com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
            return;
        } else {
            return;
        }
    }

    public void y(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().w0(p2);
        return;
    }

    public void y0(String p2)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().o0(p2);
        return;
    }

    public void z(String p2)
    {
        com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.f().h(p2);
        return;
    }
}
