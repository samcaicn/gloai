package com.yunke.helper.citypicker;
public class CityPickerDialogFragment extends androidx.fragment.app.DialogFragment implements android.text.TextWatcher, android.view.View$OnClickListener, com.yunke.helper.citypicker.view.SideIndexBar$a, com.yunke.helper.citypicker.adapter.a {
    private android.view.View a;
    private androidx.recyclerview.widget.RecyclerView b;
    private android.view.View c;
    private android.widget.TextView d;
    private com.yunke.helper.citypicker.view.SideIndexBar e;
    private android.widget.EditText f;
    private android.widget.TextView g;
    private android.widget.ImageView h;
    private androidx.recyclerview.widget.LinearLayoutManager i;
    private com.yunke.helper.citypicker.adapter.CityListAdapter j;
    private java.util.List k;
    private java.util.List l;
    private java.util.List m;
    private com.yunke.helper.citypicker.db.DBManager n;
    private int o;
    private int p;
    private boolean q;
    private int r;
    private int s;
    private com.yunke.helper.citypicker.adapter.b t;

    public CityPickerDialogFragment()
    {
        this.q = 0;
        this.r = 2132082975;
        return;
    }

    static bridge synthetic com.yunke.helper.citypicker.adapter.CityListAdapter m(com.yunke.helper.citypicker.CityPickerDialogFragment p0)
    {
        return p0.j;
    }

    static bridge synthetic com.yunke.helper.citypicker.adapter.b n(com.yunke.helper.citypicker.CityPickerDialogFragment p0)
    {
        return p0.t;
    }

    private void o()
    {
        java.util.List v0_0 = this.getArguments();
        if (v0_0 != null) {
            this.q = v0_0.getBoolean("cp_enable_anim");
        }
        java.util.List v0_13 = this.l;
        if ((v0_13 == null) || (v0_13.isEmpty())) {
            java.util.List v0_3 = new java.util.ArrayList();
            this.l = v0_3;
            v0_3.add(new y2.b("北京", "北京", "101010100"));
            this.l.add(new y2.b("上海", "上海", "101020100"));
            this.l.add(new y2.b("广州", "广东", "101280101"));
            this.l.add(new y2.b("深圳", "广东", "101280601"));
            this.l.add(new y2.b("天津", "天津", "101030100"));
            this.l.add(new y2.b("杭州", "浙江", "101210101"));
            this.l.add(new y2.b("南京", "江苏", "101190101"));
            this.l.add(new y2.b("成都", "四川", "101270101"));
            this.l.add(new y2.b("武汉", "湖北", "101200101"));
        }
        this.s = 132;
        java.util.List v0_16 = new com.yunke.helper.citypicker.db.DBManager(this.getActivity());
        this.n = v0_16;
        java.util.List v0_17 = v0_16.b();
        this.k = v0_17;
        v0_17.add(0, new y2.b("热门城市", "未知", "0"));
        this.m = this.k;
        return;
    }

    private void p()
    {
        this.b = ((androidx.recyclerview.widget.RecyclerView) this.a.findViewById(2131362852));
        android.widget.ImageView v0_1 = new androidx.recyclerview.widget.LinearLayoutManager(this.getActivity(), 1, 0);
        this.i = v0_1;
        this.b.setLayoutManager(v0_1);
        this.b.setHasFixedSize(1);
        this.b.addItemDecoration(new com.yunke.helper.citypicker.adapter.decoration.SectionItemDecoration(this.getActivity(), this.k), 0);
        this.b.addItemDecoration(new com.yunke.helper.citypicker.adapter.decoration.DividerItemDecoration(this.getActivity()), 1);
        android.widget.ImageView v0_7 = new com.yunke.helper.citypicker.adapter.CityListAdapter(this.getActivity(), this.k, this.l, this.s);
        this.j = v0_7;
        v0_7.b(1);
        this.j.g(this);
        this.j.h(this.i);
        this.b.setAdapter(this.j);
        this.b.addOnScrollListener(new com.yunke.helper.citypicker.CityPickerDialogFragment$a(this));
        this.c = this.a.findViewById(2131362854);
        this.d = ((android.widget.TextView) this.a.findViewById(2131362863));
        android.widget.ImageView v0_21 = ((com.yunke.helper.citypicker.view.SideIndexBar) this.a.findViewById(2131362866));
        this.e = v0_21;
        v0_21.setNavigationBarHeight(z2.a.b(this.getActivity()));
        this.e.c(this.d).b(this);
        android.widget.ImageView v0_26 = ((android.widget.EditText) this.a.findViewById(2131362864));
        this.f = v0_26;
        v0_26.addTextChangedListener(this);
        this.g = ((android.widget.TextView) this.a.findViewById(2131362851));
        this.h = ((android.widget.ImageView) this.a.findViewById(2131362853));
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
        return;
    }

    private void r()
    {
        int v0_1 = new android.util.DisplayMetrics();
        this.getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(v0_1);
        this.o = v0_1.heightPixels;
        this.p = v0_1.widthPixels;
        return;
    }

    public static com.yunke.helper.citypicker.CityPickerDialogFragment s(boolean p3)
    {
        com.yunke.helper.citypicker.CityPickerDialogFragment v0_1 = new com.yunke.helper.citypicker.CityPickerDialogFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putBoolean("cp_enable_anim", p3);
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        com.yunke.helper.citypicker.adapter.CityListAdapter v4_1 = p4.toString();
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            this.h.setVisibility(0);
            this.m = this.n.c(v4_1);
            ((com.yunke.helper.citypicker.adapter.decoration.SectionItemDecoration) this.b.getItemDecorationAt(0)).b(this.m);
            com.yunke.helper.citypicker.adapter.CityListAdapter v4_6 = this.m;
            if ((v4_6 != null) && (!v4_6.isEmpty())) {
                this.c.setVisibility(8);
                this.j.i(this.m);
            } else {
                this.c.setVisibility(0);
            }
        } else {
            this.h.setVisibility(8);
            this.c.setVisibility(8);
            this.m = this.k;
            ((com.yunke.helper.citypicker.adapter.decoration.SectionItemDecoration) this.b.getItemDecorationAt(0)).b(this.m);
            this.j.i(this.m);
        }
        this.b.scrollToPosition(0);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void f(int p2, y2.a p3)
    {
        this.dismiss();
        com.yunke.helper.citypicker.adapter.b v0 = this.t;
        if (v0 != null) {
            v0.a(p2, p3);
        }
        return;
    }

    public void h(String p1, int p2)
    {
        this.j.f(p1);
        return;
    }

    public void j()
    {
        com.yunke.helper.citypicker.adapter.b v0 = this.t;
        if (v0 != null) {
            v0.b();
        }
        return;
    }

    public void onClick(android.view.View p2)
    {
        android.widget.EditText v2_1 = p2.getId();
        if (v2_1 != 2131362851) {
            if (v2_1 == 2131362853) {
                this.f.setText("");
            }
        } else {
            this.dismiss();
            android.widget.EditText v2_2 = this.t;
            if (v2_2 != null) {
                v2_2.onCancel();
                return;
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setStyle(0, 2132082973);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        android.view.View v2_1 = p2.inflate(2131559050, p3, 0);
        this.a = v2_1;
        return v2_1;
    }

    public void onStart()
    {
        super.onStart();
        android.view.Window v0_0 = this.getDialog();
        v0_0.setOnKeyListener(new com.yunke.helper.citypicker.CityPickerDialogFragment$b(this));
        this.r();
        android.view.Window v0_1 = v0_0.getWindow();
        if (v0_1 != null) {
            v0_1.setSoftInputMode(2);
            v0_1.setGravity(80);
            v0_1.setLayout(this.p, (this.o - z2.a.c(this.getActivity())));
            if (this.q) {
                v0_1.setWindowAnimations(this.r);
            }
        }
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onViewCreated(android.view.View p1, android.os.Bundle p2)
    {
        super.onViewCreated(p1, p2);
        this.o();
        this.p();
        return;
    }

    public void q(y2.d p1, int p2)
    {
        return;
    }

    public void setOnPickListener(com.yunke.helper.citypicker.adapter.b p1)
    {
        this.t = p1;
        return;
    }

    public void t(int p1)
    {
        if (p1 <= 0) {
            p1 = this.r;
        }
        this.r = p1;
        return;
    }

    public void u(java.util.List p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            this.l = p2;
        }
        return;
    }

    public void v(y2.d p1)
    {
        return;
    }
}
