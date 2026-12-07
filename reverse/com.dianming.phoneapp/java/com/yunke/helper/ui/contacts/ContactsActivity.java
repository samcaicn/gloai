package com.yunke.helper.ui.contacts;
public class ContactsActivity extends com.yunke.view.YunkeBaseActivity {
    private static boolean l = False;
    private com.yunke.view.TitlebarUI a;
    private com.yunke.material.ui.PTRefresh b;
    private androidx.recyclerview.widget.RecyclerView c;
    private com.yunke.helper.ui.contacts.adapter.ContactsAdapter d;
    private com.yunke.helper.utils.l e;
    private androidx.constraintlayout.widget.ConstraintLayout f;
    private java.util.List g;
    private android.widget.CheckBox h;
    private int i;
    private int j;
    com.chad.library.adapter.base.listener.OnItemChildClickListener k;

    static ContactsActivity()
    {
        return;
    }

    public ContactsActivity()
    {
        this.i = 1;
        this.j = 10000;
        this.k = new com.yunke.helper.ui.contacts.ContactsActivity$4(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.contacts.ContactsActivity p1, android.view.View p2)
    {
        p1.getClass();
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.contacts.NotContactsActivity));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.contacts.ContactsActivity p1, android.view.View p2)
    {
        p1.getClass();
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.contacts.ContactsScreeningActivity));
        return;
    }

    static bridge synthetic android.widget.CheckBox L(com.yunke.helper.ui.contacts.ContactsActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic java.util.List M(com.yunke.helper.ui.contacts.ContactsActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic androidx.constraintlayout.widget.ConstraintLayout N(com.yunke.helper.ui.contacts.ContactsActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic com.yunke.helper.ui.contacts.adapter.ContactsAdapter O(com.yunke.helper.ui.contacts.ContactsActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic boolean P()
    {
        return com.yunke.helper.ui.contacts.ContactsActivity.l;
    }

    static bridge synthetic void Q(boolean p0)
    {
        com.yunke.helper.ui.contacts.ContactsActivity.l = p0;
        return;
    }

    private java.util.List R(java.util.List p9)
    {
        String v0_1 = new java.util.HashSet();
        com.yunke.common.net.entity.ContactsEntity v1_4 = new java.util.ArrayList();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        int v4_6 = 0;
        while (v4_6 < p9.size()) {
            com.yunke.common.net.entity.ContactsEntity v5_6;
            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.ContactsEntity) p9.get(v4_6)).getCustomerName())) {
                v5_6 = "#";
            } else {
                v5_6 = com.yunke.helper.utils.m.b(((com.yunke.common.net.entity.ContactsEntity) p9.get(v4_6)).getCustomerName()).substring(0, 1).toUpperCase();
            }
            if (!v5_6.matches("[A-Z]")) {
                ((com.yunke.common.net.entity.ContactsEntity) p9.get(v4_6)).setLetters("#");
            } else {
                ((com.yunke.common.net.entity.ContactsEntity) p9.get(v4_6)).setLetters(v5_6.toUpperCase());
            }
            new com.google.gson.Gson().toJson(p9.get(v4_6));
            if (v0_1.add(((com.yunke.common.net.entity.ContactsEntity) p9.get(v4_6)).getCellPhone())) {
                v1_4.add(((com.yunke.common.net.entity.ContactsEntity) p9.get(v4_6)));
            }
            v4_6++;
        }
        java.util.Collections.sort(v1_4, this.e);
        java.util.Iterator v9_2 = v1_4.iterator();
        String v0_2 = "";
        while (v9_2.hasNext()) {
            com.yunke.common.net.entity.ContactsEntity v1_3 = ((com.yunke.common.net.entity.ContactsEntity) v9_2.next());
            if (!android.text.TextUtils.equals(v0_2, v1_3.getLetters())) {
                v0_2 = v1_3.getLetters();
                int v4_3 = new com.yunke.helper.entity.ContactsMultiEntity();
                v4_3.setType(0);
                v4_3.setTitle(v1_3.getLetters());
                v2_1.add(v4_3);
            }
            int v4_5 = new com.yunke.helper.entity.ContactsMultiEntity();
            v4_5.setType(1);
            v4_5.setTitle(v1_3.getLetters());
            v4_5.setData(v1_3);
            v2_1.add(v4_5);
        }
        return v2_1;
    }

    private void S()
    {
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.b = ((com.yunke.material.ui.PTRefresh) this.findViewById(2131364699));
        this.c = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364400));
        this.b.setOnRefreshListener(new com.yunke.helper.ui.contacts.a(this));
        this.findViewById(2131363265).setOnClickListener(new com.yunke.helper.ui.contacts.ContactsActivity$1(this));
        android.view.View v0_10 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131363244));
        this.f = v0_10;
        v0_10.setVisibility(8);
        this.findViewById(2131363736).setOnClickListener(new com.yunke.helper.ui.contacts.b(this));
        this.findViewById(2131365617).setOnClickListener(new com.yunke.helper.ui.contacts.c(this));
        return;
    }

    private void T()
    {
        return;
    }

    private void U()
    {
        android.widget.CheckBox v0_1 = new com.yunke.helper.ui.contacts.adapter.ContactsAdapter();
        this.d = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131365984}));
        this.d.setOnItemChildClickListener(this.k);
        this.d.setAnimationEnable(1);
        this.d.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        this.c.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        this.c.addItemDecoration(new com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b(0).g());
        android.widget.CheckBox v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.helper.ui.contacts.ContactsActivity$3 v1_3 = androidx.core.content.ContextCompat.getDrawable(this, 2131232649);
        java.util.Objects.requireNonNull(v1_3);
        v0_7.setDrawable(v1_3);
        this.c.addItemDecoration(v0_7);
        this.c.setAdapter(this.d);
        this.findViewById(2131365508).setOnClickListener(new com.yunke.helper.ui.contacts.ContactsActivity$2(this));
        android.widget.CheckBox v0_13 = ((android.widget.CheckBox) this.findViewById(2131362078));
        this.h = v0_13;
        v0_13.setOnClickListener(new com.yunke.helper.ui.contacts.ContactsActivity$3(this));
        return;
    }

    protected void initView()
    {
        this.S();
        this.a.a(this, "我的客户");
        this.e = new com.yunke.helper.utils.l();
        this.U();
        return;
    }

    protected void refresh()
    {
        this.b.setRefreshing(1);
        this.i = 1;
        this.j = 10000;
        this.g = new java.util.ArrayList();
        com.yunke.helper.ui.contacts.adapter.ContactsAdapter v0_3 = 0;
        while (v0_3 < 10) {
            java.util.List v1_5 = new com.yunke.common.net.entity.ContactsEntity();
            java.util.List v2_1 = new StringBuilder();
            v2_1.append("1761225649");
            v2_1.append(v0_3);
            v1_5.setCellPhone(v2_1.toString());
            java.util.List v2_4 = new StringBuilder();
            v2_4.append("张");
            v2_4.append(v0_3);
            v1_5.setCustomerName(v2_4.toString());
            java.util.List v2_7 = new StringBuilder();
            v2_7.append("云客");
            v2_7.append(v0_3);
            v1_5.setCompany(v2_7.toString());
            java.util.List v2_10 = new StringBuilder();
            v2_10.append("1234");
            v2_10.append(v0_3);
            v1_5.setUserKey(v2_10.toString());
            this.g.add(v1_5);
            v0_3++;
        }
        this.d.setNewInstance(this.R(this.g));
        return;
    }

    protected int setContentId()
    {
        return 2131558541;
    }
}
