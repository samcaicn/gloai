package com.yunke.helper.ui;
public class RegionalAddFriendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private static final int E = 1;
    private static final int F = 2;
    private static final int G = 3;
    private static boolean H = False;
    private Thread A;
    private android.widget.Button B;
    private android.widget.Button C;
    private android.os.Handler D;
    private com.yunke.view.TitlebarUI a;
    private android.widget.LinearLayout b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.LinearLayout e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.LinearLayout k;
    private android.widget.TextView l;
    private android.widget.LinearLayout m;
    private android.widget.TextView n;
    private android.widget.TextView o;
    private android.widget.TextView p;
    private android.widget.TextView q;
    private android.widget.TextView r;
    private android.widget.Button s;
    private android.widget.Button t;
    private java.util.ArrayList u;
    private java.util.ArrayList v;
    private com.bigkoo.pickerview.view.a w;
    private java.util.ArrayList x;
    private java.util.List y;
    private java.util.ArrayList z;

    static RegionalAddFriendActivity()
    {
        return;
    }

    public RegionalAddFriendActivity()
    {
        this.x = new java.util.ArrayList();
        this.y = new java.util.ArrayList();
        this.z = new java.util.ArrayList();
        this.D = new com.yunke.helper.ui.RegionalAddFriendActivity$3(this);
        return;
    }

    static bridge synthetic java.util.List J(com.yunke.helper.ui.RegionalAddFriendActivity p0)
    {
        return p0.y;
    }

    static bridge synthetic java.util.ArrayList K(com.yunke.helper.ui.RegionalAddFriendActivity p0)
    {
        return p0.z;
    }

    static bridge synthetic java.util.ArrayList L(com.yunke.helper.ui.RegionalAddFriendActivity p0)
    {
        return p0.x;
    }

    static bridge synthetic Thread M(com.yunke.helper.ui.RegionalAddFriendActivity p0)
    {
        return p0.A;
    }

    static bridge synthetic void N(com.yunke.helper.ui.RegionalAddFriendActivity p0, Thread p1)
    {
        p0.A = p1;
        return;
    }

    static bridge synthetic void O(com.yunke.helper.ui.RegionalAddFriendActivity p0)
    {
        p0.S();
        return;
    }

    static bridge synthetic void P(boolean p0)
    {
        com.yunke.helper.ui.RegionalAddFriendActivity.H = p0;
        return;
    }

    private String Q()
    {
        String v0_3 = this.v.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private String R()
    {
        String v0_3 = this.u.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void S()
    {
        android.os.Handler v0_4 = this.U(new com.yunke.helper.g().a(this, "province.json"));
        this.y = v0_4;
        int v2 = 0;
        while (v2 < v0_4.size()) {
            java.util.ArrayList v3_2 = new java.util.ArrayList();
            java.util.ArrayList v4_1 = new java.util.ArrayList();
            java.util.Objects.toString(v0_4.get(v2));
            int v5_1 = 0;
            while (v5_1 < ((com.yunke.helper.JsonBean) v0_4.get(v2)).getCityList().size()) {
                v3_2.add(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_4.get(v2)).getCityList().get(v5_1)).getName());
                java.util.ArrayList v6_11 = new java.util.ArrayList();
                if ((((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_4.get(v2)).getCityList().get(v5_1)).getArea() != null) && (((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_4.get(v2)).getCityList().get(v5_1)).getArea().size() != 0)) {
                    v6_11.addAll(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_4.get(v2)).getCityList().get(v5_1)).getArea());
                } else {
                    v6_11.add("");
                }
                v6_11.addAll(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_4.get(v2)).getCityList().get(v5_1)).getArea());
                v4_1.add(v6_11);
                v5_1++;
            }
            this.z.add(v3_2);
            v2++;
        }
        this.D.sendEmptyMessage(2);
        return;
    }

    private void T(android.widget.TextView p3)
    {
        this.x.clear();
        this.x.add("不限");
        this.x.add("男");
        this.x.add("女");
        com.bigkoo.pickerview.view.a v3_3 = new m.a(this, new com.yunke.helper.ui.RegionalAddFriendActivity$1(this, p3)).G("选择性别").a();
        this.w = v3_3;
        v3_3.G(this.x);
        this.w.x();
        return;
    }

    private void V(android.widget.TextView p11)
    {
        this.x.clear();
        String v3 = "高级打工";
        String v5 = "文艺青年";
        String v7 = "在家带娃";
        this.x.addAll(java.util.Arrays.asList(new String[] {"不限", "公司老总"})));
        com.bigkoo.pickerview.view.a v11_3 = new m.a(this, new com.yunke.helper.ui.RegionalAddFriendActivity$2(this, p11)).G("选择行业").a();
        this.w = v11_3;
        v11_3.G(this.x);
        this.w.x();
        return;
    }

    private void W()
    {
        com.bigkoo.pickerview.view.a v0_3 = new m.a(this, new com.yunke.helper.ui.RegionalAddFriendActivity$4(this)).G("城市选择").l(-16777216).A(-16777216).i(20).a();
        v0_3.H(this.y, this.z);
        v0_3.x();
        return;
    }

    public java.util.ArrayList U(String p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        try {
            int v1_2 = new org.json.JSONArray(p6);
            android.os.Handler v6_3 = new com.google.gson.Gson();
            int v2 = 0;
        } catch (Exception) {
            this.D.sendEmptyMessage(3);
            return v0_1;
        }
        while (v2 < v1_2.length()) {
            v0_1.add(((com.yunke.helper.JsonBean) v6_3.fromJson(v1_2.optJSONObject(v2).toString(), com.yunke.helper.JsonBean)));
            v2++;
        }
        return v0_1;
    }

    protected void initView()
    {
        android.widget.TextView v0_43 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_43;
        v0_43.a(this, "地域加粉");
        this.b = ((android.widget.LinearLayout) this.findViewById(2131364002));
        this.c = ((android.widget.TextView) this.findViewById(2131365726));
        this.d = ((android.widget.TextView) this.findViewById(2131365139));
        this.e = ((android.widget.LinearLayout) this.findViewById(2131364004));
        this.f = ((android.widget.TextView) this.findViewById(2131366021));
        this.g = ((android.widget.TextView) this.findViewById(2131365351));
        this.u = new java.util.ArrayList();
        android.widget.TextView v0_52 = ((android.widget.TextView) this.findViewById(2131366094));
        this.h = v0_52;
        v0_52.setSelected(1);
        this.i = ((android.widget.TextView) this.findViewById(2131366095));
        this.j = ((android.widget.TextView) this.findViewById(2131366096));
        this.u.add(this.h);
        this.u.add(this.i);
        this.u.add(this.j);
        this.k = ((android.widget.LinearLayout) this.findViewById(2131363964));
        this.l = ((android.widget.TextView) this.findViewById(2131365614));
        this.m = ((android.widget.LinearLayout) this.findViewById(2131363976));
        this.n = ((android.widget.TextView) this.findViewById(2131365411));
        this.v = new java.util.ArrayList();
        android.widget.TextView v0_80 = ((android.widget.TextView) this.findViewById(2131365226));
        this.o = v0_80;
        v0_80.setSelected(1);
        this.p = ((android.widget.TextView) this.findViewById(2131365227));
        this.q = ((android.widget.TextView) this.findViewById(2131365228));
        this.r = ((android.widget.TextView) this.findViewById(2131365229));
        this.v.add(this.o);
        this.v.add(this.p);
        this.v.add(this.q);
        this.v.add(this.r);
        this.B = ((android.widget.Button) this.findViewById(2131361982));
        this.C = ((android.widget.Button) this.findViewById(2131362008));
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361982:
                this.D.sendEmptyMessage(1);
                return;
            case 2131362008:
                if (!com.yunke.helper.ui.RegionalAddFriendActivity.H) {
                    android.widget.Toast.makeText(this, "Please waiting until the data is parsed", 0).show();
                    return;
                } else {
                    this.W();
                    return;
                }
            case 2131363964:
                this.T(this.l);
                return;
            case 2131363976:
                this.V(this.n);
                return;
            case 2131365226:
            case 2131365227:
            case 2131365228:
            case 2131365229:
                java.util.Iterator v0_2 = this.v.iterator();
                while (v0_2.hasNext()) {
                    int v4_1;
                    android.widget.TextView v3_4 = ((android.widget.TextView) v0_2.next());
                    if (v3_4 != p6) {
                        v4_1 = 0;
                    } else {
                        v4_1 = 1;
                    }
                    v3_4.setSelected(v4_1);
                }
                break;
            case 2131366094:
            case 2131366095:
            case 2131366096:
                java.util.Iterator v0_4 = this.u.iterator();
                while (v0_4.hasNext()) {
                    int v4_0;
                    android.widget.TextView v3_1 = ((android.widget.TextView) v0_4.next());
                    if (v3_1 != p6) {
                        v4_0 = 0;
                    } else {
                        v4_0 = 1;
                    }
                    v3_1.setSelected(v4_0);
                }
                break;
            default:
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        android.os.Handler v0 = this.D;
        if (v0 != null) {
            v0.removeCallbacksAndMessages(0);
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558647;
    }
}
