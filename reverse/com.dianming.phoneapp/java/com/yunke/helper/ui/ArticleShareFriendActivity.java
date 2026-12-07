package com.yunke.helper.ui;
public class ArticleShareFriendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.helper.ui.databinding.ActivityActicleShareFriendBinding a;
    private java.util.ArrayList b;
    private java.util.ArrayList c;
    private com.yunke.helper.ui.LabelSelectAdapter d;
    private int e;
    private java.util.List f;

    public ArticleShareFriendActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivityActicleShareFriendBinding J(com.yunke.helper.ui.ArticleShareFriendActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic java.util.List K(com.yunke.helper.ui.ArticleShareFriendActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic int L(com.yunke.helper.ui.ArticleShareFriendActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic void M(com.yunke.helper.ui.ArticleShareFriendActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    static bridge synthetic void N(com.yunke.helper.ui.ArticleShareFriendActivity p0)
    {
        p0.R();
        return;
    }

    static bridge synthetic String O(com.yunke.helper.ui.ArticleShareFriendActivity p0)
    {
        return p0.T();
    }

    static bridge synthetic void P(com.yunke.helper.ui.ArticleShareFriendActivity p0, String p1)
    {
        p0.V(p1);
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.ArticleShareFriendActivity p0, com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p1, String p2, String p3, int p4)
    {
        p0.W(p1, p2, p3, p4);
        return;
    }

    private void R()
    {
        com.yunke.helper.ui.LabelSelectAdapter v0_1 = new androidx.transition.AutoTransition();
        v0_1.setDuration(200);
        v0_1.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.a.clTop, v0_1);
        this.d.i();
        this.d.notifyDataSetChanged();
        return;
    }

    private void S()
    {
        java.util.ArrayList v0_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            v1_2.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.ArticleShareFriendActivity$4(this).getType())));
        }
        this.c = new java.util.ArrayList();
        if (v1_2.size() > 0) {
            this.c.addAll(v1_2);
        }
        return;
    }

    private String T()
    {
        String v0_1 = new StringBuilder();
        int v1_5 = this.d.c().iterator();
        while (v1_5.hasNext()) {
            int v2_2 = ((com.yunke.helper.task.data.LabelEntity) v1_5.next());
            if (v2_2.getFlag().booleanValue()) {
                v0_1.append(v2_2.getLabelName());
                v0_1.append(",");
            }
        }
        if (android.text.TextUtils.isEmpty(v0_1)) {
            return "";
        } else {
            return v0_1.substring(0, (v0_1.length() - 1));
        }
    }

    private String U()
    {
        String v0_3 = this.b.iterator();
        while (v0_3.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v1_0 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void V(String p5)
    {
        this.a.rv.setVisibility(4);
        int v0_6 = new androidx.transition.AutoTransition();
        v0_6.setDuration(200);
        v0_6.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.a.clTop, v0_6);
        int v0_3 = new java.util.ArrayList();
        java.util.Iterator v1_4 = this.d.b().iterator();
        while (v1_4.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v2_2 = ((com.yunke.helper.task.data.LabelEntity) v1_4.next());
            if ((!android.text.TextUtils.isEmpty(v2_2.getLabelName())) && (v2_2.getLabelName().contains(p5))) {
                v0_3.add(v2_2);
            }
        }
        this.d.h(v0_3);
        this.d.notifyDataSetChanged();
        this.a.rv.setVisibility(0);
        return;
    }

    private void W(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p3, String p4, String p5, int p6)
    {
        com.yunke.common.net.entity.TaskEntity v0_1 = new com.yunke.common.net.entity.TaskEntity();
        v0_1.setImagePath(p3.getImagePath());
        v0_1.setRemark(p3.getContent());
        v0_1.setContent(p3.getRemark());
        v0_1.setTitle(p3.getTitle());
        v0_1.setType(4);
        com.yunke.helper.script.entity.WechatSendFileEntity v3_4 = new com.yunke.helper.script.entity.WechatSendFileEntity();
        v3_4.setLabels(p5);
        v3_4.setLabelSelector(p4);
        v3_4.setStartIndex(p6);
        com.yunke.helper.ui.task.TaskDataUtils.a.L(v0_1, v3_4);
        this.finish();
        return;
    }

    public void SelectAllLabel(com.yunke.material.LabelSelectEvent p2)
    {
        this.a.checkbox.setChecked(p2.isFlag());
        return;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.refresh();
        this.a.tvFriendAll.setOnClickListener(this);
        this.a.tvFriendLabel.setOnClickListener(this);
        this.a.tvNoFriendLabel.setOnClickListener(this);
        this.a.clRefreshLabel.setOnClickListener(this);
        this.a.tvSendCount.setOnClickListener(this);
        this.a.clAll.setOnClickListener(this);
        this.a.btn.setOnClickListener(this);
        android.widget.EditText v0_12 = new java.util.ArrayList();
        this.b = v0_12;
        v0_12.add(this.a.tvFriendAll);
        this.a.tvFriendAll.setSelected(1);
        this.b.add(this.a.tvFriendLabel);
        this.b.add(this.a.tvNoFriendLabel);
        this.e = 1;
        this.S();
        android.widget.EditText v0_19 = new com.yunke.helper.ui.ArticleShareFriendActivity$1(this, this);
        this.d = v0_19;
        v0_19.j(this.c);
        this.a.rv.setAdapter(this.d);
        this.a.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        this.a.editSearch.addTextChangedListener(new com.yunke.helper.ui.ArticleShareFriendActivity$2(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        switch (p7.getId()) {
            case 2131361952:
                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
                    android.widget.TextView v7_4 = Integer.max(0, (this.e - 1));
                    String v0_2 = this.U();
                    androidx.constraintlayout.widget.ConstraintLayout v1_0 = this.f;
                    if ((v1_0 == null) || (v1_0.size() <= 0)) {
                    } else {
                        java.util.List v3_1 = new StringBuilder();
                        v3_1.append("---当前执行的---");
                        v3_1.append(com.yunke.util.GsonUtils.a.d(this.f.get(0)));
                        com.yunke.util.LogUtils.a.c(v3_1.toString());
                        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.f.get(0)).getImagePath())) {
                            String v2_2;
                            androidx.constraintlayout.widget.ConstraintLayout v1_10 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.f.get(0));
                            if (!"0".equals(v0_2)) {
                                v2_2 = this.T();
                            } else {
                                v2_2 = "";
                            }
                            this.W(v1_10, v0_2, v2_2, v7_4);
                        } else {
                            com.bumptech.glide.b.I(this).D().y1(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.f.get(0)).getImagePath()).r1(new com.yunke.helper.ui.ArticleShareFriendActivity$6(this, v0_2, v7_4)).E1();
                            return;
                        }
                    }
                } else {
                }
            case 2131362243:
                android.widget.TextView v7_32 = this.a.checkbox;
                v7_32.setChecked((v7_32.isChecked() ^ 1));
                this.d.a(this.a.checkbox.isChecked());
                return;
            case 2131362574:
                android.widget.TextView v7_28 = new java.util.HashMap();
                v7_28.put("extra_mass_send_material_list", com.yunke.util.GsonUtils.a.d(this.f));
                if (!com.yunke.helper.task.m4.B3(this, "ArticleShareFriendActivity", v7_28)) {
                } else {
                    this.finish();
                    return;
                }
            case 2131365354:
            case 2131365356:
            case 2131365613:
                String v0_4 = this.b.iterator();
                while (v0_4.hasNext()) {
                    int v4_3;
                    java.util.List v3_7 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_4.next());
                    if (v3_7 != p7) {
                        v4_3 = 0;
                    } else {
                        v4_3 = 1;
                    }
                    v3_7.setSelected(v4_3);
                }
                String v0_5 = this.a;
                if (p7 != v0_5.tvFriendAll) {
                    if (p7 != v0_5.tvFriendLabel) {
                        if (p7 != v0_5.tvNoFriendLabel) {
                        } else {
                            v0_5.clRefreshLabel.setVisibility(0);
                            this.a.clLabelSetting.setVisibility(0);
                            this.a.groupSendCountSetting.setVisibility(8);
                            this.a.tvLabelTitle.setText("选择屏蔽标签");
                            return;
                        }
                    } else {
                        v0_5.clRefreshLabel.setVisibility(0);
                        this.a.clLabelSetting.setVisibility(0);
                        this.a.groupSendCountSetting.setVisibility(8);
                        this.a.tvLabelTitle.setText("选择可见标签");
                        return;
                    }
                } else {
                    v0_5.clRefreshLabel.setVisibility(8);
                    this.a.clLabelSetting.setVisibility(8);
                    this.a.groupSendCountSetting.setVisibility(0);
                    return;
                }
            case 2131365850:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", "从第1个微信好友开始群发").f(new com.yunke.helper.ui.ArticleShareFriendActivity$5(this)).show();
                return;
            default:
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    protected void onResume()
    {
        super.onResume();
        if (this.d != null) {
            com.yunke.helper.ui.LabelSelectAdapter v0_2 = this.c;
            if ((v0_2 != null) && (v0_2.size() == 0)) {
                this.S();
                this.d.j(this.c);
                this.d.notifyDataSetChanged();
            }
        }
        return;
    }

    protected void refresh()
    {
        java.util.List v0_0 = this.getIntent();
        if (v0_0 != null) {
            com.google.gson.Gson v1_4 = v0_0.getStringExtra("title");
            if ((v1_4 != null) && (!v1_4.isEmpty())) {
                this.a.titleBar.a(this, v1_4);
            }
            java.util.List v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_0.getStringExtra("extra_mass_send_material_list"), new com.yunke.helper.ui.ArticleShareFriendActivity$3(this).getType()));
            if (v0_3 != null) {
                this.f = v0_3;
            }
        }
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityActicleShareFriendBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
