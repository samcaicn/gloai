package com.yunke.helper.ui;
public class WindowNewWwTaskNotify extends android.widget.FrameLayout {
    private android.view.View a;
    private int b;
    private int c;
    private android.widget.ImageView d;
    private android.widget.RelativeLayout e;
    private android.widget.LinearLayout f;
    private android.widget.ImageView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.LinearLayout j;
    private android.widget.ImageView k;
    private android.widget.TextView l;
    private android.widget.LinearLayout m;
    private android.widget.LinearLayout n;
    private android.widget.TextView o;
    private android.widget.TextView p;
    private android.widget.TextView q;
    private android.view.View r;
    private android.widget.TextView s;
    private com.yunke.material.ui.CollapsibleTextView t;
    private com.yunke.material.ui.Image9View u;
    android.widget.TextView v;
    private int w;
    private com.yunke.common.net.entity.TaskEntity x;
    private final int y;

    public WindowNewWwTaskNotify(android.content.Context p2)
    {
        super(p2);
        super.y = 1;
        super.g(p2);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.WindowNewWwTaskNotify p0, android.view.View p1)
    {
        p0.f();
        return;
    }

    static bridge synthetic com.yunke.common.net.entity.TaskEntity b(com.yunke.helper.ui.WindowNewWwTaskNotify p0)
    {
        return p0.x;
    }

    static bridge synthetic void c(com.yunke.helper.ui.WindowNewWwTaskNotify p0)
    {
        p0.f();
        return;
    }

    static synthetic void d(com.yunke.helper.ui.WindowNewWwTaskNotify p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void e()
    {
        String v3_6;
        this.j.setVisibility(8);
        this.t.g(this.x.getContent(), android.widget.TextView$BufferType.NORMAL);
        this.t.setTextColor(android.graphics.Color.parseColor("#A8A8A8"));
        if (!android.text.TextUtils.isEmpty(this.x.getContent())) {
            v3_6 = 0;
        } else {
            v3_6 = 8;
        }
        this.t.setVisibility(v3_6);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        String v1_17 = this.x.getTaskType();
        v1_17.getClass();
        String v3_7 = -1;
        switch (v1_17.hashCode()) {
            case 49:
                if (v1_17.equals("1")) {
                    v3_7 = 0;
                } else {
                }
                break;
            case 50:
                if (v1_17.equals("2")) {
                    v3_7 = 1;
                } else {
                }
                break;
            case 51:
                if (v1_17.equals("3")) {
                    v3_7 = 2;
                } else {
                }
                break;
            case 53:
                if (v1_17.equals("5")) {
                    v3_7 = 3;
                } else {
                }
                break;
            case 1568:
                if (v1_17.equals("11")) {
                    v3_7 = 4;
                } else {
                }
                break;
            case 1569:
                if (v1_17.equals("12")) {
                    v3_7 = 5;
                } else {
                }
                break;
            case 1572:
                if (v1_17.equals("15")) {
                    v3_7 = 6;
                } else {
                }
                break;
            default:
        }
        android.widget.TextView v0_10;
        switch (v3_7) {
            case 0:
                v0_10 = "发朋友圈";
                break;
            case 1:
                if ((!android.text.TextUtils.isEmpty(this.x.getTaskProgress())) && (Integer.valueOf(this.x.getTaskProgress()).intValue() > 0)) {
                    this.m.setVisibility(0);
                    this.o.setText(this.x.getTaskProgress());
                }
                v0_10 = "群发客户";
                break;
            case 2:
                this.n.setVisibility(0);
                this.p.setText(String.valueOf(this.x.getDoneQuan()));
                this.q.setText(String.format(" / %s", new Object[] {Integer.valueOf(this.x.getTaskQuan())})));
                v0_10 = "加好友任务";
                break;
            case 3:
                v0_10 = "群发客户群";
                break;
            case 4:
                v0_10 = "公司奖励客源";
                break;
            case 5:
                v0_10 = "企微自动化群发";
                break;
            case 6:
                v0_10 = "发视频号";
                break;
            default:
                this.i.setVisibility(4);
                v0_10 = "未知类型";
        }
        this.s.setText(v0_10);
        if (android.text.TextUtils.isEmpty(this.x.getLastShareTimeSelf())) {
            this.v.setVisibility(8);
        } else {
            this.v.setText(String.format("%s分享过", new Object[] {com.yunke.material.common.utils.a.F(com.yunke.material.common.utils.a.M(this.x.getLastShareTimeSelf()))})));
            this.v.setVisibility(0);
        }
        if (android.text.TextUtils.isEmpty(this.x.getLabelsValue())) {
            this.l.setVisibility(8);
        } else {
            this.l.setText(this.x.getLabelsValue());
            this.l.setVisibility(0);
        }
        this.h();
        return;
    }

    private void f()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_window_new_task_ww_notify");
        return;
    }

    private void g(android.content.Context p3)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.view.LayoutInflater.from(p3).inflate(2131560547, this);
        this.a = this.findViewById(2131364356);
        this.s = ((android.widget.TextView) this.findViewById(2131365595));
        this.m = ((android.widget.LinearLayout) this.findViewById(2131364357));
        this.n = ((android.widget.LinearLayout) this.findViewById(2131364351));
        this.o = ((android.widget.TextView) this.findViewById(2131365393));
        this.p = ((android.widget.TextView) this.findViewById(2131364977));
        this.q = ((android.widget.TextView) this.findViewById(2131364976));
        this.r = this.findViewById(2131363945);
        this.t = ((com.yunke.material.ui.CollapsibleTextView) this.findViewById(2131365207));
        this.u = ((com.yunke.material.ui.Image9View) this.findViewById(2131363357));
        this.d = ((android.widget.ImageView) this.findViewById(2131363820));
        this.e = ((android.widget.RelativeLayout) this.findViewById(2131366288));
        this.f = ((android.widget.LinearLayout) this.findViewById(2131363987));
        this.j = ((android.widget.LinearLayout) this.findViewById(2131364011));
        this.g = ((android.widget.ImageView) this.findViewById(2131363618));
        this.k = ((android.widget.ImageView) this.findViewById(2131363663));
        this.h = ((android.widget.TextView) this.findViewById(2131365480));
        this.v = ((android.widget.TextView) this.findViewById(2131366042));
        this.i = ((android.widget.TextView) this.findViewById(2131365321));
        this.l = ((android.widget.TextView) this.findViewById(2131365457));
        ((android.widget.TextView) this.findViewById(2131364978)).setText("手机号总个数");
        this.b = i3.a.a(p3, 180);
        this.c = i3.a.a(p3, 180);
        this.setOnClickListener(new com.yunke.helper.ui.w9(this));
        this.i.setOnClickListener(new com.yunke.helper.ui.WindowNewWwTaskNotify$1(this));
        return;
    }

    private void h()
    {
        if (!this.x.getTaskType().equals("12")) {
            if ((!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.x.getType()))) || (android.text.TextUtils.isEmpty(this.x.getVideoUrl()))) {
                if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.x.getType()))) {
                    if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.x.getType()))) {
                        this.k.setVisibility(8);
                        this.d.setVisibility(8);
                        this.f.setVisibility(8);
                        this.e.setVisibility(8);
                        this.u.setVisibility(8);
                        return;
                    } else {
                        if (!"2".equals(this.x.getTaskTypeQ())) {
                            this.d.setVisibility(8);
                            this.e.setVisibility(8);
                            this.u.setVisibility(8);
                            this.k.setVisibility(8);
                            this.f.setVisibility(0);
                            this.h.setText(this.x.getLinkUrl());
                            return;
                        } else {
                            this.k.setVisibility(8);
                            this.d.setVisibility(8);
                            this.f.setVisibility(8);
                            this.e.setVisibility(8);
                            this.u.setVisibility(8);
                            this.t.setVisibility(0);
                            this.t.g(this.x.getUrlContent(), android.widget.TextView$BufferType.NORMAL);
                            return;
                        }
                    }
                } else {
                    this.d.setVisibility(8);
                    this.f.setVisibility(8);
                    this.e.setVisibility(8);
                    if ((this.x.getPics() == null) || (this.x.getPics().size() != 1)) {
                        this.k.setVisibility(8);
                        this.u.setVisibility(0);
                        android.widget.TextView v0_9 = this.u.getWidth();
                        String v1_0 = this.u;
                        java.util.List vtmp21 = this.x.getPics();
                        if (v0_9 <= null) {
                            v0_9 = 400;
                        }
                        v1_0.b(vtmp21, v0_9);
                        return;
                    } else {
                        this.u.setVisibility(8);
                        this.k.setVisibility(0);
                        com.yunke.common.h.a().i(this.getContext(), ((String) this.x.getPics().get(0)), this.k);
                        return;
                    }
                }
            } else {
                this.d.setVisibility(0);
                this.e.setVisibility(0);
                com.yunke.common.h.a().l(this.getContext(), this.x.getVideoUrl(), this.d);
                this.u.setVisibility(8);
                this.k.setVisibility(8);
                this.f.setVisibility(8);
                return;
            }
        } else {
            this.k.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(8);
            this.e.setVisibility(8);
            this.u.setVisibility(8);
            return;
        }
    }

    private void i()
    {
        int v0_1 = com.yunke.helper.ui.WindowNewWwTaskNotify$3.a[com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.x.getType()).ordinal()];
        if (v0_1 == 2) {
            this.l();
            return;
        } else {
            if (v0_1 == 3) {
                this.k();
                return;
            } else {
                if (v0_1 == 4) {
                    this.m();
                    return;
                } else {
                    if (v0_1 == 5) {
                        this.j();
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private void j()
    {
        this.f();
        String v2 = this.x.getImagePath();
        String v3 = this.x.getLinkUrl();
        String v4 = this.x.getTitle();
        String v5 = this.x.getRemark();
        int v1_0 = 1;
        if (this.x.getIsAutoTran() != 1) {
            v1_0 = 0;
        }
        com.yunke.helper.task.m4.X1(0, v2, v3, v4, v5, 1, v1_0, "", this.x.getSearchType(), 0, this.x);
        return;
    }

    private void k()
    {
        return;
    }

    private void l()
    {
        this.f();
        java.util.ArrayList v6_1 = new java.util.ArrayList();
        if ((java.util.Objects.equals(this.x.getIsCondition(), "5")) && (!android.text.TextUtils.isEmpty(this.x.getCondition()))) {
            v6_1.addAll(com.yunke.helper.ui.task.TaskDataUtils.a.w(this.x.getCondition()));
        }
        String v1_2 = this.x.getContent();
        int v2_0 = 1;
        if (this.x.getIsAutoTran() != 1) {
            v2_0 = 0;
        }
        com.yunke.helper.task.m4.Y1(0, v1_2, 1, v2_0, "", this.x.getSearchType(), v6_1, 1, this.x);
        return;
    }

    private void m()
    {
        com.yunke.material.h.f().k(this.x.getVideoUrl()).g(this.x.getContent()).h(this.x.getSearchType()).i();
        return;
    }

    public void hideWindowEvent(com.yunke.common.event.HideNewTaskWindowEvent p1)
    {
        this.f();
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public void setVisibility(int p4)
    {
        if (p4 == null) {
            super.setVisibility(p4);
            android.view.animation.Animation v0_1 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_new_ww_task_json", 0), com.yunke.common.net.entity.TaskEntity));
            this.x = v0_1;
            if (v0_1 == null) {
                this.f();
            } else {
                this.e();
            }
        }
        com.yunke.helper.ui.WindowNewWwTaskNotify$2 v1_0;
        android.view.animation.Animation v0_2 = this.getContext();
        if (p4 != null) {
            v1_0 = 2130772006;
        } else {
            v1_0 = 2130772004;
        }
        android.view.animation.Animation v0_4 = android.view.animation.AnimationUtils.loadAnimation(v0_2, v1_0);
        v0_4.setAnimationListener(new com.yunke.helper.ui.WindowNewWwTaskNotify$2(this, p4));
        this.a.startAnimation(v0_4);
        return;
    }
}
