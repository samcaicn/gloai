package com.yunke.helper.ui;
public class WindowNewTaskNotify extends android.widget.FrameLayout {
    android.widget.LinearLayout A;
    private com.yunke.material.ui.CircleImageView B;
    private android.widget.TextView C;
    private android.widget.TextView D;
    private com.yunke.material.ui.CollapsibleTextView3 E;
    private android.widget.ImageView F;
    private final android.os.Handler G;
    private final int H;
    private android.view.View a;
    private int b;
    private int c;
    private android.widget.ImageView d;
    private android.widget.RelativeLayout e;
    private android.widget.LinearLayout f;
    private android.widget.ImageView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.LinearLayout k;
    private android.widget.ImageView l;
    private android.widget.TextView m;
    private android.widget.LinearLayout n;
    private android.widget.LinearLayout o;
    private android.widget.TextView p;
    private android.widget.TextView q;
    private android.widget.TextView r;
    private android.view.View s;
    private android.widget.TextView t;
    private com.yunke.material.ui.CollapsibleTextView u;
    private com.yunke.material.ui.Image9View v;
    android.widget.TextView w;
    private int x;
    private com.yunke.common.net.entity.TaskEntity y;
    android.widget.LinearLayout z;

    public WindowNewTaskNotify(android.content.Context p2)
    {
        super(p2);
        super.G = new android.os.Handler();
        super.H = 1;
        super.j(p2);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.WindowNewTaskNotify p0, android.view.View p1)
    {
        p0.i();
        return;
    }

    static bridge synthetic com.yunke.common.net.entity.TaskEntity b(com.yunke.helper.ui.WindowNewTaskNotify p0)
    {
        return p0.y;
    }

    static bridge synthetic android.os.Handler c(com.yunke.helper.ui.WindowNewTaskNotify p0)
    {
        return p0.G;
    }

    static bridge synthetic android.widget.TextView d(com.yunke.helper.ui.WindowNewTaskNotify p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.TextView e(com.yunke.helper.ui.WindowNewTaskNotify p0)
    {
        return p0.j;
    }

    static bridge synthetic void f(com.yunke.helper.ui.WindowNewTaskNotify p0)
    {
        p0.i();
        return;
    }

    static synthetic void g(com.yunke.helper.ui.WindowNewTaskNotify p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void h()
    {
        String v3_5;
        this.k.setVisibility(8);
        this.u.g(this.y.getContent(), android.widget.TextView$BufferType.NORMAL);
        this.u.setTextColor(android.graphics.Color.parseColor("#A8A8A8"));
        if (!android.text.TextUtils.isEmpty(this.y.getContent())) {
            v3_5 = 0;
        } else {
            v3_5 = 8;
        }
        this.u.setVisibility(v3_5);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        if (this.y.getTaskType() != null) {
            String v1_52 = this.y.getTaskType();
            v1_52.getClass();
            long v5_0 = -1;
            switch (v1_52.hashCode()) {
                case 49:
                    if (v1_52.equals("1")) {
                        v5_0 = 0;
                    } else {
                    }
                    break;
                case 50:
                    if (v1_52.equals("2")) {
                        v5_0 = 1;
                    } else {
                    }
                    break;
                case 51:
                    if (v1_52.equals("3")) {
                        v5_0 = 2;
                    } else {
                    }
                    break;
                case 52:
                    if (v1_52.equals("4")) {
                        v5_0 = 3;
                    } else {
                    }
                    break;
                case 54:
                    if (v1_52.equals("6")) {
                        v5_0 = 4;
                    } else {
                    }
                    break;
                case 55:
                    if (v1_52.equals("7")) {
                        v5_0 = 5;
                    } else {
                    }
                    break;
                case 56:
                    if (v1_52.equals("8")) {
                        v5_0 = 6;
                    } else {
                    }
                    break;
                case 57:
                    if (v1_52.equals("9")) {
                        v5_0 = 7;
                    } else {
                    }
                    break;
                case 1567:
                    if (v1_52.equals("10")) {
                        v5_0 = 8;
                    } else {
                    }
                    break;
                case 1568:
                    if (v1_52.equals("11")) {
                        v5_0 = 9;
                    } else {
                    }
                    break;
                case 1569:
                    if (v1_52.equals("12")) {
                        v5_0 = 10;
                    } else {
                    }
                    break;
                case 1572:
                    if (v1_52.equals("15")) {
                        v5_0 = 11;
                    } else {
                    }
                    break;
                default:
            }
            android.widget.TextView v0_1;
            switch (v5_0) {
                case 0:
                    v0_1 = "发朋友圈";
                    break;
                case 1:
                    if ((!android.text.TextUtils.isEmpty(this.y.getTaskProgress())) && (Integer.valueOf(this.y.getTaskProgress()).intValue() > 0)) {
                        this.n.setVisibility(0);
                        this.p.setText(this.y.getTaskProgress());
                    }
                    v0_1 = "群发微信好友";
                    break;
                case 2:
                    this.o.setVisibility(0);
                    this.q.setText(String.valueOf(this.y.getDoneQuan()));
                    this.r.setText(String.format(" / %s", new Object[] {Integer.valueOf(this.y.getTaskQuan())})));
                    v0_1 = "加好友任务";
                    break;
                case 3:
                    v0_1 = "群发微信群";
                    break;
                case 4:
                    v0_1 = "标签同步";
                    break;
                case 5:
                    this.o.setVisibility(0);
                    this.q.setText(String.valueOf(this.y.getDoneQuan()));
                    this.r.setText(String.format(" / %s", new Object[] {Integer.valueOf(this.y.getTaskQuan())})));
                    v0_1 = "修改备注";
                    break;
                case 6:
                    this.o.setVisibility(0);
                    this.q.setText(String.valueOf(this.y.getDoneQuan()));
                    this.r.setText(String.format(" / %s", new Object[] {Integer.valueOf(this.y.getTaskQuan())})));
                    v0_1 = "打标签";
                    break;
                case 7:
                    this.o.setVisibility(0);
                    this.q.setText(String.valueOf(this.y.getDoneQuan()));
                    this.r.setText(String.format(" / %s", new Object[] {Integer.valueOf(this.y.getTaskQuan())})));
                    v0_1 = "拉人入群";
                    break;
                case 8:
                    v0_1 = "关联好友";
                    break;
                case 9:
                    v0_1 = "公司奖励客源";
                    break;
                case 10:
                    v0_1 = "企微自动化群发";
                    break;
                case 11:
                    v0_1 = "发视频号";
                    break;
                default:
                    this.i.setVisibility(4);
                    v0_1 = "未知类型";
            }
            this.t.setText(v0_1);
            if (android.text.TextUtils.isEmpty(this.y.getLastShareTimeSelf())) {
                this.w.setVisibility(8);
            } else {
                this.w.setText(String.format("%s分享过", new Object[] {com.yunke.material.common.utils.a.F(com.yunke.material.common.utils.a.M(this.y.getLastShareTimeSelf()))})));
                this.w.setVisibility(0);
            }
            if (android.text.TextUtils.isEmpty(this.y.getLabelsValue())) {
                this.m.setVisibility(8);
            } else {
                this.m.setText(this.y.getLabelsValue());
                this.m.setVisibility(0);
            }
            this.k();
            this.j.setVisibility(8);
            this.i.setVisibility(0);
            return;
        } else {
            return;
        }
    }

    private void i()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_new_task_notify");
        return;
    }

    private void j(android.content.Context p3)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.view.LayoutInflater.from(p3).inflate(2131560547, this);
        this.a = this.findViewById(2131364356);
        this.t = ((android.widget.TextView) this.findViewById(2131365595));
        this.n = ((android.widget.LinearLayout) this.findViewById(2131364357));
        this.o = ((android.widget.LinearLayout) this.findViewById(2131364351));
        this.p = ((android.widget.TextView) this.findViewById(2131365393));
        this.q = ((android.widget.TextView) this.findViewById(2131364977));
        this.r = ((android.widget.TextView) this.findViewById(2131364976));
        this.s = this.findViewById(2131363945);
        this.u = ((com.yunke.material.ui.CollapsibleTextView) this.findViewById(2131365207));
        this.v = ((com.yunke.material.ui.Image9View) this.findViewById(2131363357));
        this.d = ((android.widget.ImageView) this.findViewById(2131363820));
        this.e = ((android.widget.RelativeLayout) this.findViewById(2131366288));
        this.f = ((android.widget.LinearLayout) this.findViewById(2131363987));
        this.k = ((android.widget.LinearLayout) this.findViewById(2131364011));
        this.g = ((android.widget.ImageView) this.findViewById(2131363618));
        this.l = ((android.widget.ImageView) this.findViewById(2131363663));
        this.h = ((android.widget.TextView) this.findViewById(2131365480));
        this.w = ((android.widget.TextView) this.findViewById(2131366042));
        this.i = ((android.widget.TextView) this.findViewById(2131365321));
        this.j = ((android.widget.TextView) this.findViewById(2131365322));
        this.m = ((android.widget.TextView) this.findViewById(2131365457));
        this.b = i3.a.a(p3, 180);
        this.c = i3.a.a(p3, 180);
        this.D = ((android.widget.TextView) this.findViewById(2131365214));
        this.E = ((com.yunke.material.ui.CollapsibleTextView3) this.findViewById(2131365280));
        this.F = ((android.widget.ImageView) this.findViewById(2131363664));
        this.z = ((android.widget.LinearLayout) this.findViewById(2131363960));
        this.A = ((android.widget.LinearLayout) this.findViewById(2131363988));
        this.setOnClickListener(new com.yunke.helper.ui.v9(this));
        this.j.setOnClickListener(new com.yunke.helper.ui.WindowNewTaskNotify$1(this));
        this.i.setOnClickListener(new com.yunke.helper.ui.WindowNewTaskNotify$2(this));
        return;
    }

    private void k()
    {
        if ((!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.y.getType()))) || (android.text.TextUtils.isEmpty(this.y.getVideoUrl()))) {
            if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.y.getType()))) {
                if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.y.getType()))) {
                    this.l.setVisibility(8);
                    this.d.setVisibility(8);
                    this.f.setVisibility(8);
                    this.A.setVisibility(8);
                    this.e.setVisibility(8);
                    this.v.setVisibility(8);
                    return;
                } else {
                    this.d.setVisibility(8);
                    this.e.setVisibility(8);
                    this.v.setVisibility(8);
                    this.l.setVisibility(8);
                    if (!android.text.TextUtils.isEmpty(this.y.getImagePath())) {
                        this.u.setVisibility(8);
                        this.f.setVisibility(8);
                        this.A.setVisibility(0);
                        this.D.setText(this.y.getTitle());
                        this.E.g(this.y.getRemark(), android.widget.TextView$BufferType.NORMAL);
                        com.yunke.common.h.a().i(this.getContext(), this.y.getImagePath(), this.F);
                        return;
                    } else {
                        this.f.setVisibility(0);
                        this.A.setVisibility(8);
                        this.h.setText(this.y.getLinkUrl());
                        com.yunke.common.h.a().i(this.getContext(), this.y.getImagePath(), this.g);
                        return;
                    }
                }
            } else {
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                this.A.setVisibility(8);
                this.e.setVisibility(8);
                if ((this.y.getPics() == null) || (this.y.getPics().size() != 1)) {
                    this.l.setVisibility(8);
                    this.v.setVisibility(0);
                    com.yunke.common.h v0_15 = this.v.getWidth();
                    android.content.Context v1_2 = this.v;
                    java.util.List vtmp19 = this.y.getPics();
                    if (v0_15 <= null) {
                        v0_15 = 400;
                    }
                    v1_2.b(vtmp19, v0_15);
                    return;
                } else {
                    this.v.setVisibility(8);
                    this.l.setVisibility(0);
                    com.yunke.common.h.a().i(this.getContext(), ((String) this.y.getPics().get(0)), this.l);
                    return;
                }
            }
        } else {
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            com.yunke.common.h.a().i(this.getContext(), this.y.getVideoUrl(), this.d);
            this.v.setVisibility(8);
            this.l.setVisibility(8);
            this.f.setVisibility(8);
            this.A.setVisibility(8);
            return;
        }
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p3)
    {
        if (p3.getKeyCode() != 4) {
            return super.dispatchKeyEvent(p3);
        } else {
            this.i();
            return 1;
        }
    }

    public void hideWindowEvent(com.yunke.common.event.HideNewTaskWindowEvent p1)
    {
        this.i();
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
            android.view.animation.Animation v0_1 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_new_wx_task_json", 0), com.yunke.common.net.entity.TaskEntity));
            this.y = v0_1;
            if (v0_1 == null) {
                this.i();
            } else {
                this.h();
            }
        }
        com.yunke.helper.ui.WindowNewTaskNotify$3 v1_0;
        android.view.animation.Animation v0_2 = this.getContext();
        if (p4 != null) {
            v1_0 = 2130772006;
        } else {
            v1_0 = 2130772004;
        }
        android.view.animation.Animation v0_4 = android.view.animation.AnimationUtils.loadAnimation(v0_2, v1_0);
        v0_4.setAnimationListener(new com.yunke.helper.ui.WindowNewTaskNotify$3(this, p4));
        this.a.startAnimation(v0_4);
        return;
    }
}
