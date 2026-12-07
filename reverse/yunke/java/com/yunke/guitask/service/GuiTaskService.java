package com.yunke.guitask.service;
public class GuiTaskService extends android.app.Service {
    public static final com.yunke.guitask.service.GuiTaskService$Companion Companion;
    public final String a;
    public final kotlinx.coroutines.m0 b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final java.util.List e;
    public String f;
    public String g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public int l;
    public String m;
    public volatile com.yunke.guitask.service.TaskResult n;
    public final android.os.RemoteCallbackList o;
    public final com.yunke.guitask.service.GuiTaskService$a p;
    public final kotlin.c q;
    public final String r;
    public final String s;

    static GuiTaskService()
    {
        com.yunke.guitask.service.GuiTaskService.Companion = new com.yunke.guitask.service.GuiTaskService$Companion(0);
        return;
    }

    public GuiTaskService()
    {
        this.a = "GuiTaskService";
        this.b = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.x0.c()));
        this.c = kotlin.d.a(com.yunke.guitask.service.GuiTaskService$apiService$2.INSTANCE);
        this.d = kotlin.d.a(new com.yunke.guitask.service.GuiTaskService$actionExecutor$2(this));
        this.e = new java.util.ArrayList();
        this.f = "";
        this.g = "";
        this.h = 1;
        this.j = 20;
        this.o = new android.os.RemoteCallbackList();
        this.p = new com.yunke.guitask.service.GuiTaskService$a(this);
        this.q = kotlin.d.a(new com.yunke.guitask.service.GuiTaskService$notificationManager$2(this));
        this.r = "You are a GUI agent. You are given a task and your action history, with screenshots. You need to perform the next action to complete the task. \n## Output Format\n```\nThought: ...\nAction: ...\n```\nEvery response MUST contain exactly one Action line in the Action Space format. Never reply with only screen description, product summary, or analysis text.\n\n## Action Space\nclick(point=\'<point>x1 y1</point>\')\nlong_press(point=\'<point>x1 y1</point>\')\ntype(content=\'\') #If you want to submit your input, use \"\\\\n\" at the end of `content`.\nscroll(start_box=\'<point>x1 y1</point>\', direction=\'down or up or right or left\')\nopen_app(app_name=\\\'\\\')\nopen_app_detail(app_name=\\\'\\\')\nforce_stop_app(app_name=\\\'\\\')\ndrag(start_point=\'<point>x1 y1</point>\', end_point=\'<point>x2 y2</point>\')\npress_home()\npress_back()\nfinished(content=\'xxx\') # Use escape characters \\\\\', \\\\\", and \\\\n in content part to ensure we can parse the content in normal python string format.\n\n## Note\n- Use Chinese in `Thought` part.\n- 打开某app请使用open_app action，不要用click action.\n- 强制停止某app请直接使用force_stop_app action，不要用open_app_detail action.\n- Write a small plan and finally summarize your next action (with its target element) in one sentence in `Thought` part.\n- 禁止只描述界面、罗列商品或整理页面信息；每轮必须给出可执行的 Action。\n- 若目标已达成、无法继续或确认失败，必须调用 finished(content=\'...\')，不得用自然语言代替 Action。\n- Do NOT output captions, product lists, or UI summaries without an Action line.\n\n## User Instruction\n";
        this.s = "上一次回复无法解析为有效 Action。请严格按以下格式重新输出，且只能输出这一段，不要描述界面或整理商品信息：\nThought: <一句中文，说明下一步要点哪个控件>\nAction: <必须是 Action Space 中的函数调用，例如 click(point=\'<point>x y</point>\') 或 finished(content=\'成功\')>\n若任务已完成或无法继续，直接使用 finished(content=\'...\')。";
        return;
    }

    public static synthetic Object A(com.yunke.guitask.service.GuiTaskService p0, String p1, String p2, kotlin.coroutines.c p3)
    {
        return p0.C(p0.u(p1, p2), p3);
    }

    public static synthetic Object D(com.yunke.guitask.service.GuiTaskService p0, java.util.List p1, kotlin.coroutines.c p2)
    {
        return p0.Q(p1, p2);
    }

    public static synthetic Object R(com.yunke.guitask.service.GuiTaskService p17, java.util.List p18, kotlin.coroutines.c p19)
    {
        String v2_1;
        com.yunke.guitask.window.AIWindowLogUtils v1_0 = p17;
        if (!(p19 instanceof com.yunke.guitask.service.GuiTaskService$processNonStreamResponse$1)) {
            v2_1 = new com.yunke.guitask.service.GuiTaskService$processNonStreamResponse$1(p17, p19);
        } else {
            v2_1 = ((com.yunke.guitask.service.GuiTaskService$processNonStreamResponse$1) p19);
            String v3_14 = ((com.yunke.guitask.service.GuiTaskService$processNonStreamResponse$1) p19).label;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.service.GuiTaskService$processNonStreamResponse$1) p19).label = (v3_14 - -2147483648);
            }
        }
        String v0_9 = v2_1.result;
        String v3_11 = kotlin.coroutines.intrinsics.a.e();
        Object[] v4_3 = v2_1.label;
        try {
            if (v4_3 == null) {
                kotlin.e.b(v0_9);
                java.util.List v10_0;
                String v0_16 = com.yunke.base.data.d.a;
                Object[] v4_4 = v0_16.l();
                if (v4_4 == null) {
                    v10_0 = "";
                } else {
                    Object[] v4_5 = v4_4.getCompany();
                    if (v4_5 != null) {
                        v10_0 = v4_5;
                    } else {
                    }
                }
                String v12;
                String v0_17 = v0_16.l();
                if (v0_17 == null) {
                    v12 = "";
                } else {
                    String v0_18 = v0_17.getUserId();
                    if (v0_18 != null) {
                        v12 = v0_18;
                    } else {
                    }
                }
                com.yunke.guitask.api.GuiTaskRequest v8_1 = new com.yunke.guitask.api.GuiTaskRequest(0, p18, 0, 0, new com.yunke.guitask.api.MetaData(v10_0, p17.m, v12, 0, 8, 0), 13, 0);
                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("等待AI响应");
                String v0_21 = p17.F();
                v2_1.L$0 = p17;
                v2_1.label = 1;
                v0_9 = v0_21.a(v8_1, v2_1);
                if (v0_9 == v3_11) {
                    return v3_11;
                }
            } else {
                if (v4_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_0 = ((com.yunke.guitask.service.GuiTaskService) v2_1.L$0);
                    kotlin.e.b(v0_9);
                }
            }
        } catch (String v0_13) {
            String v3_12 = new Object[0];
            timber.log.Timber.a.v(v1_0.J()).f(v0_13, "非流式响应处理失败", v3_12);
            com.yunke.guitask.window.AIWindowLogUtils v1_4 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
            String v0_14 = v0_13.getMessage();
            String v2_8 = new StringBuilder();
            v2_8.append("请求失败: ");
            v2_8.append(v0_14);
            v1_4.d(v2_8.toString());
            return 0;
        }
        String v0_24 = ((com.yunke.guitask.api.GuiTaskResponse) v0_9);
        if (v0_24.getError() == null) {
            String v2_16;
            String v2_12 = v0_24.getChoices();
            if (v2_12 == null) {
                v2_16 = 0;
            } else {
                String v2_14 = ((com.yunke.guitask.api.Choice) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_12));
                if (v2_14 == null) {
                } else {
                    String v2_15 = v2_14.getMessage();
                    if (v2_15 == null) {
                    } else {
                        v2_16 = v2_15.getContent();
                    }
                }
            }
            if (v2_16 != null) {
                if (v2_16.length() != 0) {
                    String v3_0;
                    String v0_1 = v0_24.getMetadata();
                    if (v0_1 == null) {
                        v3_0 = 0;
                    } else {
                        v3_0 = v0_1.getConversation_id();
                    }
                    if ((v3_0 != null) && (v0_1.getConversation_id().length() > 0)) {
                        v1_0.m = v0_1.getConversation_id();
                    }
                    String v0_4 = timber.log.Timber.a.v(v1_0.J());
                    String v3_6 = new StringBuilder();
                    v3_6.append("非流式响应完成，完整内容: ");
                    v3_6.append(v2_16);
                    Object[] v4_1 = new Object[0];
                    v0_4.a(v3_6.toString(), v4_1);
                    com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("正在解析操作指令");
                    return v2_16;
                } else {
                }
            }
            com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("API返回空内容");
            return 0;
        } else {
            String v0_11;
            String v0_10 = v0_24.getError();
            if (v0_10 == null) {
                v0_11 = "未知错误";
            } else {
                v0_11 = v0_10.getMessage();
                if (v0_11 == null) {
                }
            }
            String v2_4 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
            String v3_10 = new StringBuilder();
            v3_10.append("API错误: ");
            v3_10.append(v0_11);
            v2_4.d(v3_10.toString());
            return 0;
        }
    }

    public static final synthetic int a(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.guitask.service.TaskResult b(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.n;
    }

    public static final synthetic String c(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.f;
    }

    public static final synthetic int d(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.j;
    }

    public static final synthetic java.util.List e(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.e;
    }

    public static final synthetic boolean f(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.h;
    }

    public static final synthetic String g(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.I();
    }

    public static final synthetic android.os.RemoteCallbackList h(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.o;
    }

    public static final synthetic boolean i(com.yunke.guitask.service.GuiTaskService p0)
    {
        return p0.k;
    }

    public static final synthetic Object j(com.yunke.guitask.service.GuiTaskService p0, String p1, kotlin.coroutines.c p2)
    {
        return p0.N(p1, p2);
    }

    public static final synthetic Object k(com.yunke.guitask.service.GuiTaskService p0, String p1, kotlin.coroutines.c p2)
    {
        return p0.P(p1, p2);
    }

    public static final synthetic void l(com.yunke.guitask.service.GuiTaskService p0, int p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void m(com.yunke.guitask.service.GuiTaskService p0, int p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void n(com.yunke.guitask.service.GuiTaskService p0, com.yunke.guitask.service.TaskResult p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void o(com.yunke.guitask.service.GuiTaskService p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void p(com.yunke.guitask.service.GuiTaskService p0, int p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void q(com.yunke.guitask.service.GuiTaskService p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void r(com.yunke.guitask.service.GuiTaskService p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void s(com.yunke.guitask.service.GuiTaskService p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public final Object B(kotlin.coroutines.c p5)
    {
        this.e.add(new com.yunke.guitask.api.d("user", this.s));
        java.util.List v0_5 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
        String v1_4 = this.l;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Action格式纠错重试 (");
        v2_1.append(v1_4);
        v2_1.append("/2)");
        v0_5.b(v2_1.toString());
        return this.C(kotlin.collections.CollectionsKt___CollectionsKt.F0(this.e), p5);
    }

    public Object C(java.util.List p1, kotlin.coroutines.c p2)
    {
        return com.yunke.guitask.service.GuiTaskService.D(this, p1, p2);
    }

    public final com.yunke.guitask.action.ActionExecutor E()
    {
        return ((com.yunke.guitask.action.ActionExecutor) this.d.getValue());
    }

    public final com.yunke.guitask.api.g F()
    {
        return ((com.yunke.guitask.api.g) this.c.getValue());
    }

    public final android.app.NotificationManager G()
    {
        return ((android.app.NotificationManager) this.q.getValue());
    }

    public Class H()
    {
        return com.yunke.guitask.service.GuiTaskService;
    }

    public final String I()
    {
        if (!this.k) {
            if ((this.i != 0) || (this.f.length() != 0)) {
                if ((this.i <= 0) || (this.n == null)) {
                    String v0_2 = this.i;
                    if (v0_2 <= null) {
                        return 0;
                    } else {
                        String v3_2 = this.j;
                        StringBuilder v1_1 = new StringBuilder();
                        v1_1.append("正在执行第 ");
                        v1_1.append(v0_2);
                        v1_1.append("/");
                        v1_1.append(v3_2);
                        v1_1.append(" 轮");
                        return v1_1.toString();
                    }
                } else {
                    String v3_5 = this.n;
                    if (v3_5 != null) {
                        String v3_6 = v3_5.getMessage();
                        if (v3_6 != null) {
                            return v3_6;
                        }
                    }
                    return "任务已完成";
                }
            } else {
                return "空闲";
            }
        } else {
            return "任务已停止";
        }
    }

    public String J()
    {
        return this.a;
    }

    public final boolean K(com.yunke.guitask.api.BaseMessage p2)
    {
        if (!(p2 instanceof com.yunke.guitask.api.d)) {
            if (!(p2 instanceof com.yunke.guitask.api.MessageList)) {
                return 0;
            } else {
                return kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.guitask.api.MessageList) p2).getRole(), "assistant");
            }
        } else {
            return kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.guitask.api.d) p2).getRole(), "assistant");
        }
    }

    public final void L()
    {
        timber.log.Timber$b v0_0 = this.e;
        int v1_6 = new java.util.ArrayList();
        timber.log.Timber$b v0_4 = v0_0.iterator();
        java.util.Iterator v3_8 = 0;
        while (v0_4.hasNext()) {
            boolean v4_12 = v0_4.next();
            String v7_1 = (v3_8 + 1);
            if (v3_8 < null) {
                kotlin.collections.o.s();
            }
            java.util.Iterator v3_7;
            boolean v4_13 = ((com.yunke.guitask.api.BaseMessage) v4_12);
            if (!(v4_13 instanceof com.yunke.guitask.api.MessageList)) {
                v3_7 = 0;
            } else {
                boolean v4_14 = ((com.yunke.guitask.api.MessageList) v4_13);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_14.getRole(), "user")) {
                } else {
                    boolean v4_15 = v4_14.getContentList();
                    if ((!v4_15) || (!v4_15.isEmpty())) {
                        boolean v4_16 = v4_15.iterator();
                        while (v4_16.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.guitask.api.ContentItem) v4_16.next()).getType(), "image_url")) {
                                v3_7 = Integer.valueOf(v3_8);
                            }
                        }
                    }
                }
            }
            if (v3_7 != null) {
                v1_6.add(v3_7);
            }
            v3_8 = v7_1;
        }
        if (v1_6.size() > 5) {
            timber.log.Timber$b v0_3 = kotlin.collections.CollectionsKt___CollectionsKt.u0(kotlin.collections.CollectionsKt___CollectionsKt.W(v1_6, 5));
            java.util.Iterator v3_10 = timber.log.Timber.a.v(this.J());
            int v1_7 = v1_6.size();
            boolean v4_18 = v0_3.size();
            String v7_3 = new StringBuilder();
            v7_3.append("截图user超限: ");
            v7_3.append(v1_7);
            v7_3.append("，删除最早 ");
            v7_3.append(v4_18);
            v7_3.append(" 轮");
            boolean v4_19 = new Object[0];
            v3_10.a(v7_3.toString(), v4_19);
            timber.log.Timber$b v0_5 = v0_3.iterator();
            while (v0_5.hasNext()) {
                int v1_4 = ((Number) v0_5.next()).intValue();
                java.util.Iterator v3_2 = (v1_4 + 1);
                if ((v3_2 < this.e.size()) && (this.K(((com.yunke.guitask.api.BaseMessage) this.e.get(v3_2))))) {
                    this.e.remove(v3_2);
                }
                this.e.remove(v1_4);
                java.util.Iterator v3_5 = timber.log.Timber.a.v(this.J());
                boolean v4_10 = new StringBuilder();
                v4_10.append("删除过期截图轮次，user索引: ");
                v4_10.append(v1_4);
                boolean v4_11 = new Object[0];
                v3_5.a(v4_10.toString(), v4_11);
            }
            int v1_13;
            timber.log.Timber$b v0_6 = this.e;
            if ((v0_6 == null) || (!v0_6.isEmpty())) {
                timber.log.Timber$b v0_7 = v0_6.iterator();
                v1_13 = 0;
                while (v0_7.hasNext()) {
                    java.util.Iterator v3_13 = ((com.yunke.guitask.api.BaseMessage) v0_7.next());
                    if ((v3_13 instanceof com.yunke.guitask.api.MessageList)) {
                        java.util.Iterator v3_14 = ((com.yunke.guitask.api.MessageList) v3_13);
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_14.getRole(), "user")) {
                            java.util.Iterator v3_15 = v3_14.getContentList();
                            if ((v3_15 == null) || (!v3_15.isEmpty())) {
                                java.util.Iterator v3_16 = v3_15.iterator();
                                while (v3_16.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.guitask.api.ContentItem) v3_16.next()).getType(), "image_url")) {
                                        v1_13++;
                                        if (v1_13 >= 0) {
                                            break;
                                        }
                                        kotlin.collections.o.r();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                v1_13 = 0;
            }
            timber.log.Timber$b v0_9 = timber.log.Timber.a.v(this.J());
            String v9_1 = this.e.size();
            java.util.Iterator v3_1 = new StringBuilder();
            v3_1.append("限制后历史消息数: ");
            v3_1.append(v9_1);
            v3_1.append("，包含截图的user消息数: ");
            v3_1.append(v1_13);
            int v1_1 = new Object[0];
            v0_9.a(v3_1.toString(), v1_1);
            return;
        } else {
            return;
        }
    }

    public final void M(com.yunke.guitask.service.TaskResult p8)
    {
        int v0_1 = this.o.beginBroadcast();
        int v2 = 0;
        while (v2 < v0_1) {
            try {
                ((com.yunke.guitask.service.c) this.o.getBroadcastItem(v2)).p(p8);
                android.os.RemoteException v3_3 = timber.log.Timber.a.v(this.J());
                timber.log.Timber$b v4_2 = new StringBuilder();
                v4_2.append("通知任务结果回调 ");
                v4_2.append(v2);
                String v5_1 = new Object[0];
                v3_3.a(v4_2.toString(), v5_1);
            } catch (android.os.RemoteException v3_4) {
                Object[] v6 = new Object[0];
                timber.log.Timber.a.v(this.J()).f(v3_4, "通知任务结果回调失败", v6);
            } catch (Throwable v8_1) {
                this.o.finishBroadcast();
                throw v8_1;
            }
            v2++;
        }
        this.o.finishBroadcast();
        return;
    }

    public final Object N(String p19, kotlin.coroutines.c p20)
    {
        long v3_1;
        kotlin.l v0_0 = this;
        String v1_0 = p19;
        if (!(p20 instanceof com.yunke.guitask.service.GuiTaskService$processFullContent$1)) {
            v3_1 = new com.yunke.guitask.service.GuiTaskService$processFullContent$1(this, p20);
        } else {
            v3_1 = ((com.yunke.guitask.service.GuiTaskService$processFullContent$1) p20);
            int v4_11 = ((com.yunke.guitask.service.GuiTaskService$processFullContent$1) p20).label;
            if ((v4_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.service.GuiTaskService$processFullContent$1) p20).label = (v4_11 - -2147483648);
            }
        }
        kotlin.l v0_9;
        int v12_1;
        String v1_14;
        kotlinx.coroutines.m0 v2_3 = v3_1.result;
        int v4_2 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.guitask.service.GuiTaskService$processFullContent$2 v5_5 = v3_1.label;
        if (v5_5 == null) {
            kotlin.e.b(v2_3);
            if (p19.length() != 0) {
                kotlinx.coroutines.m0 v2_22 = timber.log.Timber.a;
                com.yunke.guitask.service.GuiTaskService$processFullContent$2 v5_10 = v2_22.v(this.J());
                int v12_4 = new StringBuilder();
                v12_4.append("处理完整内容: ");
                v12_4.append(p19);
                int v13_2 = new Object[0];
                v5_10.a(v12_4.toString(), v13_2);
                com.yunke.guitask.service.GuiTaskService$processFullContent$2 v5_14 = com.yunke.guitask.window.AIWindowLogUtils.Companion;
                int v12_6 = v5_14.getInstance();
                int v13_4 = new StringBuilder();
                v13_4.append("思考: ");
                v13_4.append(p19);
                v12_6.b(v13_4.toString());
                int v12_7 = this.y(p19);
                if ((v12_7.length() > 0) && (this.h)) {
                    v5_14.getInstance().c(v12_7);
                }
                this.t(p19);
                v5_14.getInstance().b("正在解析Action");
                v12_1 = com.yunke.guitask.action.a.a.b(p19);
                if (v12_1 != 0) {
                    this.l = 0;
                    String v1_20 = v2_22.v(this.J());
                    kotlinx.coroutines.m0 v2_40 = v12_1.getAction();
                    String v8_4 = v12_1.getParams();
                    int v13_11 = new StringBuilder();
                    v13_11.append("解析的Action: ");
                    v13_11.append(v2_40);
                    v13_11.append(", 参数: ");
                    v13_11.append(v8_4);
                    String v8_5 = new Object[0];
                    v1_20.a(v13_11.toString(), v8_5);
                    String v1_21 = v5_14.getInstance();
                    kotlinx.coroutines.m0 v2_43 = v12_1.getAction();
                    com.yunke.guitask.service.GuiTaskService$processFullContent$2 v5_0 = new StringBuilder();
                    v5_0.append("操作: ");
                    v5_0.append(v2_43);
                    v1_21.b(v5_0.toString());
                    if (!this.h) {
                        String v1_13 = v0_0.E();
                        v3_1.L$0 = v0_0;
                        v3_1.L$1 = v12_1;
                        v3_1.label = 4;
                        v2_3 = v1_13.f(v12_1, v3_1);
                        if (v2_3 != v4_2) {
                            v1_14 = v0_0;
                            v0_9 = v12_1;
                        } else {
                            return v4_2;
                        }
                    } else {
                        com.yunke.guitask.window.TaskExecuteWindow.a.b();
                        v3_1.L$0 = this;
                        v3_1.L$1 = v12_1;
                        v3_1.label = 3;
                        if (kotlinx.coroutines.DelayKt.b(50, v3_1) != v4_2) {
                        }
                    }
                } else {
                    if (this.k) {
                        com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("无法解析Action");
                        int v6_11 = v0_0.f;
                        String v8_2 = v0_0.i;
                        kotlinx.coroutines.m0 v2_10 = new StringBuilder();
                        v2_10.append("无法解析Action: ");
                        v2_10.append(v1_0);
                        v0_0.n = new com.yunke.guitask.service.TaskResult(0, v6_11, "无法解析Action", v8_2, v2_10.toString());
                        String v1_10 = v0_0.n;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
                        v0_0.M(v1_10);
                        v0_0.stopSelf();
                        return kotlin.l.a;
                    } else {
                        int v6_1 = this.l;
                        if (v6_1 >= 2) {
                            com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("无法解析Action");
                            v6_11 = v0_0.f;
                            v8_2 = v0_0.i;
                            v2_10 = new StringBuilder();
                            v2_10.append("无法解析Action: ");
                            v2_10.append(v1_0);
                            v0_0.n = new com.yunke.guitask.service.TaskResult(0, v6_11, "无法解析Action", v8_2, v2_10.toString());
                            v1_10 = v0_0.n;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
                            v0_0.M(v1_10);
                            v0_0.stopSelf();
                            return kotlin.l.a;
                        } else {
                            this.l = (v6_1 + 1);
                            kotlinx.coroutines.m0 v2_1 = v2_22.v(this.J());
                            int v6_4 = this.l;
                            int v7_1 = new StringBuilder();
                            v7_1.append("无法解析Action，发起格式纠错重试 ");
                            v7_1.append(v6_4);
                            v7_1.append("/2，原内容: ");
                            v7_1.append(p19);
                            int v7_2 = new Object[0];
                            v2_1.r(v7_1.toString(), v7_2);
                            kotlinx.coroutines.m0 v2_2 = v5_14.getInstance();
                            com.yunke.guitask.service.GuiTaskService$processFullContent$2 v5_1 = this.l;
                            int v6_8 = new StringBuilder();
                            v6_8.append("无法解析Action，正在重试(");
                            v6_8.append(v5_1);
                            v6_8.append("/2)");
                            v2_2.d(v6_8.toString());
                            v3_1.L$0 = this;
                            v3_1.L$1 = p19;
                            v3_1.label = 1;
                            v2_3 = this.B(v3_1);
                            if (v2_3 != v4_2) {
                                kotlinx.coroutines.m0 v2_5 = ((String) v2_3);
                                if ((v2_5 != null) && (v2_5.length() != 0)) {
                                    v3_1.L$0 = 0;
                                    v3_1.L$1 = 0;
                                    v3_1.label = 2;
                                    if (v0_0.N(v2_5, v3_1) != v4_2) {
                                        return kotlin.l.a;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("API返回空内容");
                v0_0.n = new com.yunke.guitask.service.TaskResult(0, v0_0.f, "API返回空内容", this.i, "API返回空内容");
                String v1_7 = this.n;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
                this.M(v1_7);
                this.stopSelf();
                return kotlin.l.a;
            }
        } else {
            if (v5_5 == 1) {
                kotlin.l v0_3 = ((String) v3_1.L$1);
                String v1_9 = ((com.yunke.guitask.service.GuiTaskService) v3_1.L$0);
                kotlin.e.b(v2_3);
                v1_0 = v0_3;
                v0_0 = v1_9;
            } else {
                if (v5_5 == 2) {
                    kotlin.e.b(v2_3);
                    return kotlin.l.a;
                } else {
                    if (v5_5 == 3) {
                        kotlin.l v0_8 = ((com.yunke.guitask.api.ParsedAction) v3_1.L$1);
                        String v1_12 = ((com.yunke.guitask.service.GuiTaskService) v3_1.L$0);
                        kotlin.e.b(v2_3);
                        v12_1 = v0_8;
                        v0_0 = v1_12;
                    } else {
                        if (v5_5 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_9 = ((com.yunke.guitask.api.ParsedAction) v3_1.L$1);
                            v1_14 = ((com.yunke.guitask.service.GuiTaskService) v3_1.L$0);
                            kotlin.e.b(v2_3);
                        }
                    }
                }
            }
        }
        kotlinx.coroutines.m0 v2_12 = ((Boolean) v2_3).booleanValue();
        if (v1_14.h) {
            com.yunke.guitask.window.TaskExecuteWindow.a.c();
        }
        if (v2_12 == null) {
            kotlinx.coroutines.m0 v2_14 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
            long v3_8 = v0_9.getAction();
            int v4_6 = new StringBuilder();
            v4_6.append(v3_8);
            v4_6.append(" 执行失败");
            v2_14.d(v4_6.toString());
        } else {
            kotlinx.coroutines.m0 v2_17 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
            long v3_11 = v0_9.getAction();
            int v4_8 = new StringBuilder();
            v4_8.append(v3_11);
            v4_8.append(" 执行成功");
            v2_17.b(v4_8.toString());
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_9.getAction(), "finished")) {
            if (!v1_14.k) {
                kotlinx.coroutines.m0 v2_26;
                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("准备下一轮");
                kotlin.l v0_13 = v0_9.getAction();
                long v3_17 = 5000;
                switch (v0_13.hashCode()) {
                    case -1573756604:
                        v2_26 = "open_app_detail";
                        v0_13.equals(v2_26);
                        v3_17 = 3000;
                    case -907680051:
                        if (v0_13.equals("scroll")) {
                            v3_17 = 3500;
                        }
                        break;
                    case -504325460:
                        if (v0_13.equals("open_app")) {
                        }
                        break;
                    case -326696768:
                        if (v0_13.equals("long_press")) {
                        }
                        break;
                    case -88919616:
                        v2_26 = "swipe_up";
                        break;
                    case 3091764:
                        v2_26 = "drag";
                        break;
                    case 3575610:
                        if (v0_13.equals("type")) {
                            v3_17 = 2500;
                        }
                        break;
                    case 94750088:
                        if (!v0_13.equals("click")) {
                        } else {
                        }
                        break;
                    case 447091335:
                        v2_26 = "swipe_down";
                        break;
                    case 928292664:
                        if (v0_13.equals("force_stop_app")) {
                            v3_17 = 1000;
                        }
                        break;
                    default:
                }
                kotlinx.coroutines.g.b(v1_14.b, 0, 0, new com.yunke.guitask.service.GuiTaskService$processFullContent$3(v3_17, v1_14, 0), 3, 0);
            } else {
                kotlinx.coroutines.m0 v2_32 = new Object[0];
                timber.log.Timber.a.v(v1_14.J()).a("任务已停止，不再进行下一轮", v2_32);
                return kotlin.l.a;
            }
        } else {
            com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("任务完成");
            kotlin.l v0_25 = ((String) v0_9.getParams().get("content"));
            if (v0_25 == null) {
                v0_25 = "任务已完成";
            } else {
                if (v0_25.length() <= 0) {
                    v0_25 = 0;
                }
                if (v0_25 == null) {
                }
            }
            com.yunke.guitask.service.GuiTaskService$processFullContent$2 v5_11 = v0_25;
            android.widget.Toast.makeText(v1_14, v5_11, 1).show();
            v1_14.n = new com.yunke.guitask.service.TaskResult(1, v1_14.f, v5_11, v1_14.i, 0);
            kotlin.l v0_27 = v1_14.n;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_27);
            v1_14.M(v0_27);
            kotlinx.coroutines.g.b(v1_14.b, 0, 0, new com.yunke.guitask.service.GuiTaskService$processFullContent$2(v1_14, 0), 3, 0);
        }
        return kotlin.l.a;
    }

    public final void O(String p9)
    {
        if (this.f.length() == 0) {
            this.f = p9;
        }
        if (this.h) {
            com.yunke.guitask.window.TaskExecuteWindow.a.d(this, this.g, p9);
        }
        kotlinx.coroutines.g.b(this.b, 0, 0, new com.yunke.guitask.service.GuiTaskService$processGuiTask$1(this, p9, 0), 3, 0);
        return;
    }

    public final Object P(String p14, kotlin.coroutines.c p15)
    {
        com.yunke.guitask.service.TaskResult v0_4;
        if (!(p15 instanceof com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$1)) {
            v0_4 = new com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$1(this, p15);
        } else {
            v0_4 = ((com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$1) p15);
            int v1_3 = ((com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$1) p15).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$1) p15).label = (v1_3 - -2147483648);
            }
        }
        String v15_5 = v0_4.result;
        int v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_6 = v0_4.label;
        if (v2_6 == null) {
            kotlin.e.b(v15_5);
            if (!this.k) {
                String v15_13 = this.i;
                if (v15_13 < this.j) {
                    this.i = (v15_13 + 1);
                    String v15_16 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
                    String v2_9 = this.i;
                    long v10_0 = this.j;
                    StringBuilder v11_1 = new StringBuilder();
                    v11_1.append("第 ");
                    v11_1.append(v2_9);
                    v11_1.append("/");
                    v11_1.append(v10_0);
                    v11_1.append(" 轮");
                    v15_16.b(v11_1.toString());
                    if (!this.h) {
                        String v15_1 = com.yunke.base.utils.q.a;
                        String v2_0 = v15_1.c(this);
                        if (v2_0 != null) {
                            String v15_2 = v15_1.f(v2_0);
                            if (v15_2.getFirst() != null) {
                                String v15_3 = v15_2.getFirst();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v15_3);
                                String v15_4 = ((String) v15_3);
                                if (this.h) {
                                    com.yunke.guitask.window.TaskExecuteWindow.a.c();
                                }
                                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("正在分析任务");
                                v0_4.L$0 = this;
                                v0_4.L$1 = 0;
                                v0_4.label = 4;
                                v15_5 = this.z(p14, v15_4, v0_4);
                                if (v15_5 != v1_1) {
                                    String v15_10 = ((String) v15_5);
                                    if (v15_10 == null) {
                                        com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("获取响应失败");
                                        this.n = new com.yunke.guitask.service.TaskResult(0, this.f, "获取响应失败", this.i, "获取API响应失败");
                                        com.yunke.guitask.service.TaskResult v14_14 = this.n;
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v14_14);
                                        this.M(v14_14);
                                        this.stopSelf();
                                        return kotlin.l.a;
                                    } else {
                                        v0_4.L$0 = 0;
                                        v0_4.label = 5;
                                        if (this.N(v15_10, v0_4) == v1_1) {
                                            return v1_1;
                                        }
                                    }
                                }
                            } else {
                                com.yunke.guitask.service.TaskResult v14_2 = kotlinx.coroutines.x0.b();
                                String v15_7 = new com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$3(this, 0);
                                v0_4.L$0 = this;
                                v0_4.L$1 = 0;
                                v0_4.label = 3;
                                if (kotlinx.coroutines.g.e(v14_2, v15_7, v0_4) != v1_1) {
                                    com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("截屏失败， 任务结束");
                                    this.n = new com.yunke.guitask.service.TaskResult(0, this.f, "截屏失败", this.i, "截屏失败，任务结束");
                                    com.yunke.guitask.service.TaskResult v14_11 = this.n;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_11);
                                    this.M(v14_11);
                                    this.T();
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            com.yunke.guitask.service.TaskResult v14_4 = kotlinx.coroutines.x0.b();
                            String v15_9 = new com.yunke.guitask.service.GuiTaskService$processGuiTaskInternal$2(this, 0);
                            v0_4.L$0 = this;
                            v0_4.L$1 = 0;
                            v0_4.label = 2;
                            if (kotlinx.coroutines.g.e(v14_4, v15_9, v0_4) != v1_1) {
                                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("截屏失败， 任务结束");
                                this.n = new com.yunke.guitask.service.TaskResult(0, this.f, "截屏失败", this.i, "截屏失败，任务结束");
                                com.yunke.guitask.service.TaskResult v14_8 = this.n;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v14_8);
                                this.M(v14_8);
                                this.T();
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        com.yunke.guitask.window.TaskExecuteWindow.a.b();
                        v0_4.L$0 = this;
                        v0_4.L$1 = p14;
                        v0_4.label = 1;
                        if (kotlinx.coroutines.DelayKt.b(100, v0_4) != v1_1) {
                        }
                    }
                } else {
                    com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("已达到最大轮数限制");
                    String v2_14 = this.f;
                    int v4_6 = this.i;
                    com.yunke.guitask.service.TaskResult v14_18 = this.j;
                    String v15_22 = new StringBuilder();
                    v15_22.append("已达到最大轮数限制 (");
                    v15_22.append(v14_18);
                    v15_22.append(")");
                    this.n = new com.yunke.guitask.service.TaskResult(0, v2_14, "已达到最大轮数限制", v4_6, v15_22.toString());
                    com.yunke.guitask.service.TaskResult v14_20 = this.n;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_20);
                    this.M(v14_20);
                    this.T();
                    return kotlin.l.a;
                }
            } else {
                com.yunke.guitask.service.TaskResult v14_23 = new Object[0];
                timber.log.Timber.a.v(this.J()).a("任务已停止，不再执行", v14_23);
                return kotlin.l.a;
            }
        } else {
            if (v2_6 == 1) {
                p14 = ((String) v0_4.L$1);
                this = ((com.yunke.guitask.service.GuiTaskService) v0_4.L$0);
                kotlin.e.b(v15_5);
            } else {
                if (v2_6 == 2) {
                    this = ((com.yunke.guitask.service.GuiTaskService) v0_4.L$0);
                    kotlin.e.b(v15_5);
                    com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("截屏失败， 任务结束");
                    this.n = new com.yunke.guitask.service.TaskResult(0, this.f, "截屏失败", this.i, "截屏失败，任务结束");
                    v14_8 = this.n;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_8);
                    this.M(v14_8);
                    this.T();
                    return kotlin.l.a;
                } else {
                    if (v2_6 == 3) {
                        this = ((com.yunke.guitask.service.GuiTaskService) v0_4.L$0);
                        kotlin.e.b(v15_5);
                        com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("截屏失败， 任务结束");
                        this.n = new com.yunke.guitask.service.TaskResult(0, this.f, "截屏失败", this.i, "截屏失败，任务结束");
                        v14_11 = this.n;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v14_11);
                        this.M(v14_11);
                        this.T();
                        return kotlin.l.a;
                    } else {
                        if (v2_6 == 4) {
                            this = ((com.yunke.guitask.service.GuiTaskService) v0_4.L$0);
                            kotlin.e.b(v15_5);
                        } else {
                            if (v2_6 != 5) {
                                kotlin.l v13_10 = new IllegalStateException;
                                v13_10("call to \'resume\' before \'invoke\' with coroutine");
                                throw v13_10;
                            } else {
                                kotlin.e.b(v15_5);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public Object Q(java.util.List p1, kotlin.coroutines.c p2)
    {
        return com.yunke.guitask.service.GuiTaskService.R(this, p1, p2);
    }

    public final void S(String p1)
    {
        this.m = p1;
        return;
    }

    public final void T()
    {
        if (!this.k) {
            this.k = 1;
            com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("任务已停止");
            this.e.clear();
            this.l = 0;
            if (this.n == null) {
                this.n = new com.yunke.guitask.service.TaskResult(0, this.f, "任务已停止", this.i, "用户主动停止");
                int v0_4 = this.n;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                this.M(v0_4);
            }
            kotlinx.coroutines.g.b(this.b, 0, 0, new com.yunke.guitask.service.GuiTaskService$stopTask$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return this.p;
    }

    public void onCreate()
    {
        super.onCreate();
        this.x();
        this.startForeground(1001, this.w("任务运行中...", ""));
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        kotlinx.coroutines.n0.c(this.b, 0, 1, 0);
        this.G().cancel(1001);
        if (this.h) {
            com.yunke.guitask.window.TaskExecuteWindow.a.a();
        }
        this.o.kill();
        this.e.clear();
        this.f = "";
        this.g = "";
        this.i = 0;
        this.k = 0;
        this.m = 0;
        return;
    }

    public int onStartCommand(android.content.Intent p6, int p7, int p8)
    {
        String v8_0;
        if (p6 == 0) {
            v8_0 = 0;
        } else {
            v8_0 = p6.getAction();
        }
        if (v8_0 != null) {
            String v1_2 = v8_0.hashCode();
            if (v1_2 == -2088039611) {
                if (v8_0.equals("com.yunke.guitask.STOP_TASK")) {
                    this.T();
                }
            } else {
                if ((v1_2 == -1758432225) && (v8_0.equals("com.yunke.guitask.START_TASK"))) {
                    String v8_3 = p6.getStringExtra("task_description");
                    String v1_1 = "";
                    if (v8_3 == null) {
                        v8_3 = "";
                    }
                    boolean v2_2 = p6.getStringExtra("task_title");
                    if (v2_2) {
                        v1_1 = v2_2;
                    }
                    boolean v2_4 = p6.getBooleanExtra("show_floating_window", 1);
                    int v6_3 = p6.getIntExtra("max_rounds", 0);
                    if (v8_3.length() <= 0) {
                        com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("缺少必要参数");
                        this.stopSelf();
                    } else {
                        this.i = 0;
                        this.k = 0;
                        this.m = 0;
                        this.e.clear();
                        this.l = 0;
                        this.h = v2_4;
                        if (v1_1.length() <= 0) {
                            v1_1 = v8_3;
                        }
                        this.g = v1_1;
                        if (v6_3 <= 0) {
                            v6_3 = 20;
                        }
                        this.j = v6_3;
                        this.O(v8_3);
                    }
                }
            }
        }
        return 1;
    }

    public final void t(String p3)
    {
        this.e.add(new com.yunke.guitask.api.d("assistant", p3));
        timber.log.Timber$b v3_3 = timber.log.Timber.a.v(this.J());
        String v2_2 = this.e.size();
        Object[] v0_2 = new StringBuilder();
        v0_2.append("添加assistant响应到历史，当前历史消息数: ");
        v0_2.append(v2_2);
        Object[] v0_5 = new Object[0];
        v3_3.a(v0_2.toString(), v0_5);
        return;
    }

    public java.util.List u(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "currentScreenshot");
        if (this.e.isEmpty()) {
            this.e.add(new com.yunke.guitask.api.d("system", this.v(p7)));
        }
        this.e.add(new com.yunke.guitask.api.MessageList("user", kotlin.collections.n.e(new com.yunke.guitask.api.ContentItem("image_url", 0, new com.yunke.guitask.api.ImageUrl(p8), 2, 0))));
        this.L();
        timber.log.Timber$b v7_5 = timber.log.Timber.a.v(this.J());
        String v8_5 = this.e.size();
        Object[] v0_7 = new StringBuilder();
        v0_7.append("构建消息列表（含历史），总消息数: ");
        v0_7.append(v8_5);
        Object[] v0_9 = new Object[0];
        v7_5.a(v0_7.toString(), v0_9);
        return kotlin.collections.CollectionsKt___CollectionsKt.F0(this.e);
    }

    public String v(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userInstruction");
        String v1_1 = this.r;
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(v1_1);
        v0_2.append(p2);
        return v0_2.toString();
    }

    public final android.app.Notification w(String p4, String p5)
    {
        android.app.Notification v3_7 = new androidx.core.app.NotificationCompat$Builder(this, "gui_task_channel").setContentTitle(p4).setContentText(p5).setSmallIcon(com.yunke.guitask.R$mipmap.ic_notify).setContentIntent(android.app.PendingIntent.getActivity(this, 0, new android.content.Intent(this, com.yunke.guitask.MainActivity), 201326592)).setOngoing(1).setPriority(-1).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "build(...)");
        return v3_7;
    }

    public final void x()
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel("gui_task_channel", "GUI任务处理", 2);
        v0_1.setDescription("显示GUI任务处理状态");
        this.G().createNotificationChannel(v0_1);
        return;
    }

    public final String y(String p9)
    {
        String v9_10 = java.util.regex.Pattern.compile("Thought\\s*:\\s*(.*?)(?=\\n\\s*Action\\s*:|$)", 34).matcher(p9);
        if (!v9_10.find()) {
            return "";
        } else {
            int v2_0;
            String v9_1 = v9_10.group(1);
            if (v9_1 == null) {
                v2_0 = "";
            } else {
                String v9_3 = kotlin.text.StringsKt__StringsKt.T0(v9_1).toString();
                if (v9_3 != null) {
                    v2_0 = v9_3;
                } else {
                }
            }
            String v9_6 = kotlin.text.StringsKt__StringsKt.T0(kotlin.text.t.B(v2_0, "```", "", 0, 4, 0)).toString();
            if (v9_6.length() <= 100) {
                return v9_6;
            } else {
                String v9_8 = kotlin.text.v.d1(v9_6, 100);
                StringBuilder v0_9 = new StringBuilder();
                v0_9.append(v9_8);
                v0_9.append("...");
                return v0_9.toString();
            }
        }
    }

    public Object z(String p1, String p2, kotlin.coroutines.c p3)
    {
        return com.yunke.guitask.service.GuiTaskService.A(this, p1, p2, p3);
    }
}
