package com.yunke.helper.ui;
 class FloatWindowUtil$1 implements android.view.View$OnClickListener {
    final synthetic android.view.View a;
    final synthetic com.yunke.helper.ui.FloatWindowUtil b;

    FloatWindowUtil$1(com.yunke.helper.ui.FloatWindowUtil p1, android.view.View p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p6)
    {
        com.yunke.util.j.d("taskControl.setOnClickListener");
        if (com.yunke.helper.ui.FloatWindowUtil.G(this.b) == null) {
            com.yunke.util.j.d("--runnn--nullll");
            com.yunke.helper.task.TaskId.get().mTaskKey = 0;
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            com.yunke.util.j.d("perform click control button");
            String v0_5 = 2131232162;
            if (!com.yunke.helper.ui.FloatWindowUtil.I(this.b)) {
                com.yunke.helper.task.TaskId.get().mTaskWaiting = 1;
                if ((com.yhao.floatwindow.d.g("fl_bottom_progress") == null) || (!com.yhao.floatwindow.d.g("fl_bottom_progress").h())) {
                    this.b.s0();
                }
                if (!com.yunke.helper.a0.Q(com.yunke.helper.ui.FloatWindowUtil.H(this.b))) {
                    if ((!com.yunke.helper.task.TaskId.get().mStartFromWindow) && ((com.yunke.helper.action.WechatCurrentActivity.w()) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) && (!com.yunke.helper.BackToMainUiService.c())))) {
                        com.yunke.helper.BackToMainUiService.d(com.yunke.helper.ui.FloatWindowUtil.E(this.b));
                        return;
                    }
                } else {
                    ((android.widget.ImageView) this.a.findViewById(2131363787)).setImageResource(2131232162);
                    com.yunke.helper.ui.FloatWindowUtil v6_61 = com.yunke.helper.ui.FloatWindowUtil.H(this.b);
                    if (v6_61 == 26) {
                        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                            this.b.z0("请选择进入一个微信群，再点开始");
                            return;
                        }
                    } else {
                        if ((v6_61 == 53) || (v6_61 == 61)) {
                            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                                this.b.z0("选择一个聊天页面，将开始按钮对准自己发送的小程序卡片再点击开始");
                                return;
                            }
                        } else {
                            if ((v6_61 == 68) || (v6_61 == 148)) {
                                if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                                    this.b.z0("请前往【好友聊天界面】，再点开始");
                                    return;
                                }
                            } else {
                                switch (v6_61) {
                                    case 40:
                                        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                            this.b.z0("请前往【好友详情界面】，再点开始");
                                            return;
                                        }
                                    case 41:
                                    case 42:
                                        if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) && (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsUserUI"))) {
                                            this.b.z0("请前往【朋友圈或相册列表页】，再点开始");
                                            return;
                                        }
                                    default:
                                }
                            }
                        }
                    }
                }
            }
            if (com.yunke.helper.ui.FloatWindowUtil.F(this.b)) {
                com.yunke.helper.ui.FloatWindowUtil.J(this.b, 0);
            }
            com.yunke.helper.ui.FloatWindowUtil v6_12 = this.b;
            com.yunke.helper.ui.FloatWindowUtil.K(v6_12, (com.yunke.helper.ui.FloatWindowUtil.I(v6_12) ^ 1));
            com.yunke.helper.ui.FloatWindowUtil.I(this.b);
            if (!com.yunke.helper.ui.FloatWindowUtil.I(this.b)) {
                com.yunke.util.j.d("click button stopTask");
                try {
                    com.yunke.util.j.c("wxz", "------手动点击按钮，中断任务-----");
                    com.yunke.helper.a0.n().p().e0();
                    com.yunke.helper.task.m4.j5();
                } catch (com.yunke.helper.ui.FloatWindowUtil v6_21) {
                    throw new RuntimeException(v6_21);
                }
            } else {
                com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
                com.yunke.helper.ui.FloatWindowUtil.G(this.b).run();
                com.yunke.helper.task.TaskId.get().mStartFromWindow = 0;
                com.yunke.helper.ui.FloatWindowUtil v6_29 = com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent(com.yunke.helper.action.WechatCurrentActivity.j().i());
                if ((v6_29 != null) && (com.yunke.helper.ui.FloatWindowUtil.E(this.b) != null)) {
                    com.yunke.util.j.d("start run task");
                    com.yunke.helper.HandleAccessibilityEventService.a(com.yunke.helper.ui.FloatWindowUtil.E(this.b), v6_29);
                }
            }
            if (com.yunke.helper.ui.FloatWindowUtil.I(this.b)) {
                v0_5 = 2131232163;
            }
            ((android.widget.ImageView) this.a.findViewById(2131363787)).setImageResource(v0_5);
            if (com.yunke.helper.ui.FloatWindowUtil.I(this.b)) {
                this.b.y0();
            }
            this.b.m0();
            return;
        }
    }
}
