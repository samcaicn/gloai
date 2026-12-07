package com.yunke.helper.ui;
public class AccurateGuestActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private int f;
    private androidx.recyclerview.widget.RecyclerView g;
    private com.yunke.helper.ui.AccurateGuestRecyclerAdapter h;
    private android.widget.CheckBox i;

    public AccurateGuestActivity()
    {
        this.f = 1;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AccurateGuestActivity p1, android.view.View p2)
    {
        p1.getClass();
        new com.yunke.helper.p0(p1, p1.h.a()).show();
        return;
    }

    static bridge synthetic android.widget.CheckBox K(com.yunke.helper.ui.AccurateGuestActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic com.yunke.helper.ui.AccurateGuestRecyclerAdapter L(com.yunke.helper.ui.AccurateGuestActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.AccurateGuestActivity p0)
    {
        return p0.e;
    }

    private androidx.recyclerview.widget.RecyclerView$ItemDecoration N()
    {
        com.yunke.view.DividerLine v0_1 = new com.yunke.view.DividerLine(1);
        v0_1.b(1);
        v0_1.a(-2236963);
        return v0_1;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        androidx.recyclerview.widget.RecyclerView v0_27 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_27;
        v0_27.a(this, "精选客源");
        this.b = ((android.widget.TextView) this.findViewById(2131362797));
        this.d = ((android.widget.TextView) this.findViewById(2131361888));
        this.c = ((android.widget.TextView) this.findViewById(2131363374));
        this.i = ((android.widget.CheckBox) this.findViewById(2131363351));
        this.e = ((android.widget.TextView) this.findViewById(2131365037));
        this.d.setOnClickListener(new com.yunke.helper.ui.a(this));
        this.c.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.refresh();
        this.i.setOnClickListener(new com.yunke.helper.ui.AccurateGuestActivity$1(this));
        androidx.recyclerview.widget.RecyclerView v0_24 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.g = v0_24;
        v0_24.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_26 = new com.yunke.helper.ui.AccurateGuestActivity$2(this, this);
        this.h = v0_26;
        this.g.setAdapter(v0_26);
        this.g.addItemDecoration(this.N());
        return;
    }

    public void onClick(android.view.View p3)
    {
        java.util.Iterator v3_1 = p3.getId();
        if (v3_1 == 2131362797) {
            this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.PushCardActivity));
            return;
        } else {
            if (v3_1 == 2131363374) {
                this.f = (this.f + 1);
                this.i.setChecked(0);
                java.util.Iterator v3_7 = this.h.a().iterator();
                while (v3_7.hasNext()) {
                    com.yunke.common.net.entity.GuestEntity v0_4 = ((com.yunke.common.net.entity.GuestEntity) v3_7.next());
                    this.i.isChecked();
                    v0_4.setSelected(this.i.isChecked());
                }
                com.yunke.common.utils.f.c(this);
                this.refresh();
                return;
            } else {
                return;
            }
        }
    }

    protected void onDestroy()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDestroy();
        return;
    }

    public void onTvAllSetText(com.yunke.helper.event.ChooseChecxEvent p5)
    {
        android.widget.TextView v5_7 = this.h.a().iterator();
        int v1_4 = 0;
        while (v5_7.hasNext()) {
            if (((com.yunke.common.net.entity.GuestEntity) v5_7.next()).isSelected()) {
                v1_4++;
            }
        }
        if (v1_4 != 20) {
            this.i.setChecked(0);
            android.widget.TextView v5_3 = this.e;
            String v0_1 = new StringBuilder();
            v0_1.append("全选（");
            v0_1.append(v1_4);
            v0_1.append("）");
            v5_3.setText(v0_1.toString());
            return;
        } else {
            this.i.setChecked(1);
            android.widget.TextView v5_6 = this.e;
            String v0_5 = new StringBuilder();
            v0_5.append("取消（");
            v0_5.append(this.h.a().size());
            v0_5.append("）");
            v5_6.setText(v0_5.toString());
            return;
        }
    }

    protected void refresh()
    {
        com.yunke.common.net.d.with().C0(this.f, com.yunke.common.i.d().getUserId()).enqueue(new com.yunke.helper.ui.AccurateGuestActivity$3(this));
        return;
    }

    protected int setContentId()
    {
        return 2131558446;
    }
}
