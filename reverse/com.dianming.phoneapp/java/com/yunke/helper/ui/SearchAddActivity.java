package com.yunke.helper.ui;
public class SearchAddActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener, com.yunke.view.TitlebarUI$a {
    public static final String o = "extra_condition";
    private static final String p = "wxz-import";
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.CheckBox d;
    private android.widget.TextView e;
    private com.yunke.common.net.request.GetClueFriendBody f;
    private androidx.recyclerview.widget.RecyclerView g;
    private com.yunke.helper.ui.SearchAddFriendRecyclerAdapter h;
    private int i;
    private com.yunke.helper.ui.ImportLoadingDialog j;
    private boolean k;
    private boolean l;
    private int m;
    private com.yunke.common.net.g n;

    public SearchAddActivity()
    {
        this.i = 1;
        return;
    }

    public static synthetic void J(Void p0)
    {
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.SearchAddActivity p8)
    {
        p8.getClass();
        try {
            android.database.Cursor v1 = p8.getContentResolver().query(android.provider.ContactsContract$Data.CONTENT_URI, 0, 0, 0, 0);
        } catch (Exception) {
            if (v1 == null) {
                return;
            } else {
                v1.close();
                return;
            }
        } catch (Throwable v0) {
            int v8_2 = v0;
            if (v1 != null) {
                v1.close();
            }
            throw v8_2;
        }
        while ((v1 != null) && (v1.moveToNext())) {
            v1.getString(v1.getColumnIndex("_id"));
            v1.getString(v1.getColumnIndex("raw_contact_id"));
            v1.getString(v1.getColumnIndex("mimetype"));
            v1.getString(v1.getColumnIndex("data1"));
            v1.getString(v1.getColumnIndex("data7"));
        }
        if (v1 == null) {
            return;
        } else {
            v1.close();
            return;
        }
    }

    public static synthetic void L(com.yunke.helper.ui.SearchAddActivity p0, Void p1)
    {
        if (!p0.U().l) {
            com.yunke.helper.util.f.a("清理失败");
            return;
        } else {
            com.yunke.helper.util.f.a("清理完成");
            return;
        }
    }

    public static synthetic void M(com.yunke.helper.ui.SearchAddActivity p11, java.util.List p12)
    {
        p11.getClass();
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            String v12_3 = p12.iterator();
        } catch (Exception) {
            return;
        }
        while (v12_3.hasNext()) {
            android.content.ContentProviderOperation v4_4 = ((com.yunke.common.net.entity.ClueFriendEntity) v12_3.next());
            String v5_1 = v4_4.getUserName();
            try {
                android.content.ContentProviderOperation v4_6 = com.yunke.common.utils.d.b(v4_4.getPhone());
            } catch (Exception) {
                v4_6 = 0;
            }
            if (!android.text.TextUtils.isEmpty(v4_6)) {
                if (!p11.Z(v4_6)) {
                    int v7_2 = v3_1.size();
                    v3_1.add(android.content.ContentProviderOperation.newInsert(android.provider.ContactsContract$RawContacts.CONTENT_URI).withValue("account_type", 0).withValue("account_name", 0).withYieldAllowed(1).build());
                    String v6_5 = android.provider.ContactsContract$Data.CONTENT_URI;
                    v3_1.add(android.content.ContentProviderOperation.newInsert(v6_5).withValueBackReference("raw_contact_id", v7_2).withValue("mimetype", "vnd.android.cursor.item/name").withValue("data1", v5_1).withYieldAllowed(1).build());
                    v3_1.add(android.content.ContentProviderOperation.newInsert(v6_5).withValueBackReference("raw_contact_id", v7_2).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", v4_6).withValue("data2", Integer.valueOf(2)).withValue("data3", "").withYieldAllowed(1).build());
                    v3_1.add(android.content.ContentProviderOperation.newInsert(v6_5).withValueBackReference("raw_contact_id", v7_2).withValue("mimetype", "vnd.android.cursor.item/organization").withValue("data7", "wxz-import").withYieldAllowed(1).build());
                } else {
                }
            } else {
            }
        }
        if (v3_1.size() == 0) {
            return;
        } else {
            java.util.Arrays.toString(p11.getContentResolver().applyBatch("com.android.contacts", v3_1));
            return;
        }
    }

    public static synthetic void N(com.yunke.helper.ui.SearchAddActivity p7)
    {
        android.database.Cursor v0_1 = p7.getContentResolver().query(android.provider.ContactsContract$Data.CONTENT_URI, new String[] {"raw_contact_id"}), "mimetype = \'vnd.android.cursor.item/organization\' and data7 = \'wxz-import\'", 0, 0);
        if ((v0_1 != null) && ((v0_1.getCount() > 0) && (v0_1.moveToFirst()))) {
            do {
                boolean v1_4 = v0_1.getLong(v0_1.getColumnIndex("raw_contact_id"));
                java.util.ArrayList v3_1 = new java.util.ArrayList();
                v3_1.add(android.content.ContentProviderOperation.newDelete(android.content.ContentUris.withAppendedId(android.provider.ContactsContract$RawContacts.CONTENT_URI, v1_4)).withYieldAllowed(1).build());
                p7.getContentResolver().applyBatch("com.android.contacts", v3_1);
            } while(v0_1.moveToNext());
            v0_1.close();
        }
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.SearchAddActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        if (!p2.k) {
            com.yunke.common.net.entity.ClueFriendEntity v0_0;
            java.util.Iterator v3_1 = p2.e;
            if (!p4) {
                v0_0 = "全选(0)";
            } else {
                com.yunke.common.net.entity.ClueFriendEntity v0_5 = new StringBuilder();
                v0_5.append("取消(");
                v0_5.append(p2.h.a().size());
                v0_5.append(")");
                v0_0 = v0_5.toString();
            }
            v3_1.setText(v0_0);
            java.util.Iterator v3_4 = p2.h.a().iterator();
            while (v3_4.hasNext()) {
                ((com.yunke.common.net.entity.ClueFriendEntity) v3_4.next()).setSelected(p4);
            }
            p2.h.notifyDataSetChanged();
        }
        return;
    }

    static bridge synthetic com.yunke.helper.ui.ImportLoadingDialog P(com.yunke.helper.ui.SearchAddActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic com.yunke.helper.ui.SearchAddFriendRecyclerAdapter Q(com.yunke.helper.ui.SearchAddActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.helper.ui.SearchAddActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic void S(com.yunke.helper.ui.SearchAddActivity p0)
    {
        p0.V();
        return;
    }

    static bridge synthetic void T(com.yunke.helper.ui.SearchAddActivity p0, java.util.List p1)
    {
        p0.Y(p1);
        return;
    }

    private void U()
    {
        com.yunke.common.utils.f.a();
        return;
    }

    private void V()
    {
        this.d0();
        this.l = 1;
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.a6(this)).c(new com.yunke.helper.ui.b6(this));
        return;
    }

    private void W()
    {
        return;
    }

    private retrofit2.Retrofit X()
    {
        retrofit2.Retrofit$Builder v1_11 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.d.b().d()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(60, v1_11).readTimeout(60, v1_11).writeTimeout(60, v1_11).addInterceptor(com.yunke.net.d.b().e()).addInterceptor(new com.yunke.common.net.h()).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    private void Y(java.util.List p3)
    {
        this.j.b();
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.x5(this, p3)).c(new com.yunke.helper.ui.y5());
        return;
    }

    private boolean Z(String p9)
    {
        int v0_0 = 0;
        try {
            android.content.ContentResolver v2 = this.getContentResolver();
            android.net.Uri v3_2 = new StringBuilder();
            v3_2.append("data1 = \'");
            v3_2.append(p9);
            v3_2.append("\'");
            android.database.Cursor v1 = v2.query(android.provider.ContactsContract$Data.CONTENT_URI, 0, v3_2.toString(), 0, 0);
        } catch (Exception) {
            if (v1 != null) {
                v1.close();
            }
            return 0;
        } catch (int v0_1) {
            int v9_1 = v0_1;
            if (v1 != null) {
                v1.close();
            }
            throw v9_1;
        }
        if ((v1 != null) && (v1.getCount() > 0)) {
            v0_0 = 1;
        }
        if (v1 != null) {
            v1.close();
        }
        return v0_0;
    }

    private androidx.recyclerview.widget.RecyclerView$ItemDecoration a0()
    {
        com.yunke.view.DividerLine v0_1 = new com.yunke.view.DividerLine(1);
        v0_1.b(1);
        v0_1.a(-2236963);
        return v0_1;
    }

    private void b0()
    {
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.z5(this));
        return;
    }

    private void c0(android.content.Context p3)
    {
        new android.app.AlertDialog$Builder(p3).setTitle("清理通讯录").setMessage("一键清理导入通讯录的数据，不会删除你手机通讯录中正常的联系人，请放心使用").setPositiveButton("确定", new com.yunke.helper.ui.SearchAddActivity$5(this)).setNegativeButton("取消", new com.yunke.helper.ui.SearchAddActivity$4(this)).create().show();
        return;
    }

    private void d0()
    {
        com.yunke.common.utils.f.c(this);
        return;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        androidx.recyclerview.widget.RecyclerView v0_27 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_27;
        v0_27.a(this, "搜索加人");
        this.a.setRightText("清理通讯录");
        this.a.setTitleClickListener(this);
        this.c = ((android.widget.TextView) this.findViewById(2131361886));
        this.b = ((android.widget.TextView) this.findViewById(2131363374));
        this.d = ((android.widget.CheckBox) this.findViewById(2131363351));
        this.e = ((android.widget.TextView) this.findViewById(2131365037));
        this.d.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.f = ((com.yunke.common.net.request.GetClueFriendBody) this.getIntent().getSerializableExtra("extra_condition"));
        this.d.setOnCheckedChangeListener(new com.yunke.helper.ui.c6(this));
        androidx.recyclerview.widget.RecyclerView v0_26 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.g = v0_26;
        v0_26.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_29 = new com.yunke.helper.ui.SearchAddActivity$2(this, this);
        this.h = v0_29;
        this.g.setAdapter(v0_29);
        this.g.addItemDecoration(this.a0());
        return;
    }

    public void onClick(android.view.View p4)
    {
        retrofit2.Call v4_1 = p4.getId();
        if (v4_1 == 2131361886) {
            if (com.yunke.helper.f0.a()) {
                retrofit2.Call v4_12 = this.h.a();
                java.util.ArrayList v0_1 = new java.util.ArrayList();
                retrofit2.Call v4_2 = v4_12.iterator();
                while (v4_2.hasNext()) {
                    com.yunke.helper.ui.SearchAddActivity$1 v1_4 = ((com.yunke.common.net.entity.ClueFriendEntity) v4_2.next());
                    if (v1_4.isSelected()) {
                        v0_1.add(v1_4);
                    }
                }
                if (v0_1.size() > 0) {
                    retrofit2.Call v4_5 = new com.yunke.helper.ui.ImportLoadingDialog(this);
                    this.j = v4_5;
                    v4_5.show();
                    com.yunke.common.net.d.with().z(v0_1).enqueue(new com.yunke.helper.ui.SearchAddActivity$1(this, v0_1));
                }
            }
        } else {
            if (v4_1 == 2131363374) {
                this.i = (this.i + 1);
                this.refresh();
                return;
            }
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onItemSelect(com.yunke.common.event.ItemSelectEvent p7)
    {
        int v7_1 = this.h.a();
        int v0_2 = v7_1.iterator();
        int v2 = 0;
        while (v0_2.hasNext()) {
            if (((com.yunke.common.net.entity.ClueFriendEntity) v0_2.next()).isSelected()) {
                v2++;
            }
        }
        android.widget.CheckBox v3_2;
        String v5;
        int v0_0 = this.e;
        if (v2 != v7_1.size()) {
            v3_2 = new StringBuilder();
            v5 = "全选(";
        } else {
            v3_2 = new StringBuilder();
            v5 = "取消(";
        }
        v3_2.append(v5);
        v3_2.append(v2);
        v3_2.append(")");
        v0_0.setText(v3_2.toString());
        int v0_1 = 1;
        this.k = 1;
        if (v2 != v7_1.size()) {
            v0_1 = 0;
        }
        this.d.setChecked(v0_1);
        this.k = 0;
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        return;
    }

    public void onTitleRightClick(android.view.View p1)
    {
        this.c0(this);
        return;
    }

    protected void refresh()
    {
        if (this.f != null) {
            com.yunke.helper.ui.RequestLoadingDialog v0_2 = new com.yunke.helper.ui.RequestLoadingDialog(this);
            v0_2.show();
            if (this.n == null) {
                this.n = ((com.yunke.common.net.g) this.X().create(com.yunke.common.net.g));
            }
            this.n.U0(this.f.pageNum(this.i)).enqueue(new com.yunke.helper.ui.SearchAddActivity$3(this, v0_2));
        }
        return;
    }

    protected int setContentId()
    {
        return 2131558656;
    }
}
