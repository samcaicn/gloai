package com.yunke.helper.ui;
public class RestoreFriendsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.LinearLayout c;
    private android.widget.LinearLayout d;
    private android.widget.CheckBox e;
    private com.yunke.helper.ui.AccurateRecoveFriendRecyclerAdapter f;
    private androidx.recyclerview.widget.RecyclerView g;
    private android.widget.TextView h;
    private int i;
    private int j;
    private int k;

    public RestoreFriendsActivity()
    {
        this.i = 0;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.RestoreFriendsActivity p3)
    {
        p3.getClass();
        com.yunke.common.net.d.with().T0(new com.yunke.common.net.request.GetFriendSetBody().setSelected("2").setType("3")).enqueue(new com.yunke.helper.ui.RestoreFriendsActivity$1(p3));
        return;
    }

    static bridge synthetic android.widget.CheckBox K(com.yunke.helper.ui.RestoreFriendsActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView L(com.yunke.helper.ui.RestoreFriendsActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic com.yunke.helper.ui.AccurateRecoveFriendRecyclerAdapter M(com.yunke.helper.ui.RestoreFriendsActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic int N(com.yunke.helper.ui.RestoreFriendsActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic int O(com.yunke.helper.ui.RestoreFriendsActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic void P(com.yunke.helper.ui.RestoreFriendsActivity p0, int p1)
    {
        p0.k = p1;
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.RestoreFriendsActivity p0, int p1)
    {
        p0.j = p1;
        return;
    }

    static bridge synthetic void R(com.yunke.helper.ui.RestoreFriendsActivity p0, java.util.List p1)
    {
        p0.S(p1);
        return;
    }

    private void S(java.util.List p2)
    {
        com.yunke.common.net.d.with().R(p2).enqueue(new com.yunke.helper.ui.RestoreFriendsActivity$8(this));
        return;
    }

    private void T(android.app.Activity p3)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(79)).enqueue(new com.yunke.helper.ui.RestoreFriendsActivity$4(this));
        return;
    }

    private androidx.recyclerview.widget.RecyclerView$ItemDecoration U()
    {
        com.yunke.view.DividerLine v0_1 = new com.yunke.view.DividerLine(1);
        v0_1.b(1);
        v0_1.a(-2236963);
        return v0_1;
    }

    private void V(java.util.List p3)
    {
        new android.app.AlertDialog$Builder(this).setTitle("提示").setMessage("删除数据后无法恢复，请确定是否删除").setPositiveButton("确定", new com.yunke.helper.ui.RestoreFriendsActivity$7(this, p3)).setNegativeButton("取消", new com.yunke.helper.ui.RestoreFriendsActivity$6(this)).create().show();
        return;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        retrofit2.Call v0_27 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_27;
        v0_27.a(this, "恢复好友");
        this.b = ((android.widget.TextView) this.findViewById(2131364536));
        this.c = ((android.widget.LinearLayout) this.findViewById(2131363927));
        this.d = ((android.widget.LinearLayout) this.findViewById(2131363958));
        this.e = ((android.widget.CheckBox) this.findViewById(2131362073));
        this.h = ((android.widget.TextView) this.findViewById(2131362173));
        this.e.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.b.setOnClickListener(this);
        retrofit2.Call v0_23 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.g = v0_23;
        v0_23.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        this.refresh();
        this.T(this);
        retrofit2.Call v0_26 = new com.yunke.helper.ui.RestoreFriendsActivity$2(this, this);
        this.f = v0_26;
        this.g.setAdapter(v0_26);
        this.g.addItemDecoration(this.U());
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(79).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.RestoreFriendsActivity$3(this));
        }
        return;
    }

    public void onClick(android.view.View p5)
    {
        switch (p5.getId()) {
            case 2131362073:
                if (!this.e.isChecked()) {
                    this.i = 0;
                    this.h.setText("已选择项（0）");
                } else {
                    this.i = this.f.a().size();
                    String v5_30 = this.h;
                    int v0_14 = new StringBuilder();
                    v0_14.append("已选择项（");
                    v0_14.append(this.f.a().size());
                    v0_14.append("/");
                    v0_14.append(this.f.a().size());
                    v0_14.append("）");
                    v5_30.setText(v0_14.toString());
                }
                String v5_4 = this.f.a().iterator();
                while (v5_4.hasNext()) {
                    ((com.yunke.common.net.entity.RecoverFriendListEntity) v5_4.next()).setSelect(this.e.isChecked());
                }
                this.f.notifyDataSetChanged();
                return;
            case 2131363927:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        String v5_16 = this.j;
                        if (v5_16 != 1) {
                            if (v5_16 != 2) {
                                if (v5_16 != null) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 79).show();
                                return;
                            }
                        }
                    }
                    com.yunke.common.utils.f.c(this);
                    com.yunke.helper.w0.a().c(new com.yunke.helper.ui.w5(this));
                }
            case 2131363958:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if ((com.yunke.common.utils.b0.n()) || (this.j != 2)) {
                        String v5_10 = new java.util.ArrayList();
                        int v0_7 = this.f.a().iterator();
                        while (v0_7.hasNext()) {
                            String v1_10 = ((com.yunke.common.net.entity.RecoverFriendListEntity) v0_7.next());
                            if (v1_10.isSelect()) {
                                v5_10.add(v1_10.getCustomerId());
                            }
                        }
                        if (v5_10.size() <= 0) {
                            com.yunke.helper.util.f.a("请选择需要删除的好友");
                            return;
                        } else {
                            this.V(v5_10);
                            return;
                        }
                    } else {
                        new com.yunke.helper.s0(this, 0, 79).show();
                        return;
                    }
                }
            case 2131364536:
                this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.RestoreSettingSendMessageActivity));
                return;
            default:
        }
        return;
    }

    protected void onDestroy()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        this.i = 0;
        super.onDestroy();
        return;
    }

    public void onSetTitleText(com.yunke.helper.event.RecoverTitleTextEvent p6)
    {
        if (!p6.isCount()) {
            this.i = (this.i - 1);
        } else {
            this.i = (this.i + 1);
        }
        if (this.i != this.f.a().size()) {
            if (this.e.isChecked()) {
                this.e.setChecked(0);
            }
            android.widget.TextView v6_6 = this.h;
            String v0_3 = new StringBuilder();
            v0_3.append("已选择项（");
            v0_3.append(this.i);
            v0_3.append("/");
            v0_3.append(this.f.a().size());
            v0_3.append("）");
            v6_6.setText(v0_3.toString());
            return;
        } else {
            this.e.setChecked(1);
            android.widget.TextView v6_9 = this.h;
            String v0_6 = new StringBuilder();
            v0_6.append("已选择项（");
            v0_6.append(this.f.a().size());
            v0_6.append("/");
            v0_6.append(this.f.a().size());
            v0_6.append("）");
            v6_9.setText(v0_6.toString());
            return;
        }
    }

    protected void refresh()
    {
        com.yunke.common.net.d.with().h1().enqueue(new com.yunke.helper.ui.RestoreFriendsActivity$5(this));
        return;
    }

    protected int setContentId()
    {
        return 2131558650;
    }
}
