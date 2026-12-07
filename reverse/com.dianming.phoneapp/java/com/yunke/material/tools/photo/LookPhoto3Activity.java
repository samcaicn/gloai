package com.yunke.material.tools.photo;
public class LookPhoto3Activity extends com.yunke.view.YunkeBaseActivity {
    java.util.List a;
    android.widget.RelativeLayout b;
    private int c;
    private java.util.ArrayList d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private com.yunke.material.tools.photo.SmoothImageView j;
    private androidx.viewpager.widget.ViewPager k;
    private android.widget.TextView l;
    private java.util.ArrayList m;
    private java.util.ArrayList n;

    public LookPhoto3Activity()
    {
        this.a = new java.util.ArrayList();
        this.c = 0;
        return;
    }

    static bridge synthetic java.util.ArrayList J(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.d;
    }

    static bridge synthetic int K(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.i;
    }

    static bridge synthetic int L(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.f;
    }

    static bridge synthetic java.util.ArrayList M(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.m;
    }

    static bridge synthetic java.util.ArrayList N(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.n;
    }

    static bridge synthetic int O(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.e;
    }

    static bridge synthetic int P(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.h;
    }

    static bridge synthetic com.yunke.material.tools.photo.SmoothImageView Q(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.l;
    }

    static bridge synthetic int S(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.c;
    }

    static bridge synthetic androidx.viewpager.widget.ViewPager T(com.yunke.material.tools.photo.LookPhoto3Activity p0)
    {
        return p0.k;
    }

    private void W()
    {
        this.c = this.getIntent().getIntExtra("type", 0);
        this.d = this.getIntent().getStringArrayListExtra("images");
        this.e = this.getIntent().getIntExtra("position", 0);
        this.f = this.getIntent().getIntExtra("left", 0);
        this.g = this.getIntent().getIntExtra("top", 0);
        this.h = this.getIntent().getIntExtra("width", 0);
        this.i = this.getIntent().getIntExtra("height", 0);
        this.m = this.getIntent().getIntegerArrayListExtra("locationx");
        this.n = this.getIntent().getIntegerArrayListExtra("locationy");
        com.yunke.material.tools.photo.SmoothImageView v0_18 = this.l;
        com.yunke.material.tools.photo.LookPhoto3Activity$b v1_11 = new StringBuilder();
        v1_11.append((this.e + 1));
        v1_11.append(" / ");
        v1_11.append(this.d.size());
        v0_18.setText(v1_11.toString());
        this.l.setVisibility(8);
        if (this.c == 0) {
            this.j.h(this.h, this.i, this.f, this.g);
        }
        this.j.j();
        com.yunke.material.tools.photo.SmoothImageView v0_25 = this.j.getLayoutParams();
        v0_25.height = -1;
        v0_25.width = -1;
        com.yunke.common.h.a().i(this, com.yunke.material.tools.photo.a.a(((String) this.d.get(this.e))), this.j);
        this.j.setSmoothImageViewListener(new com.yunke.material.tools.photo.LookPhoto3Activity$b(this));
        return;
    }

    public void U()
    {
        this.k.setVisibility(4);
        this.W();
        int v1_4 = 0;
        while (v1_4 < this.d.size()) {
            android.view.View v2_1 = android.view.LayoutInflater.from(this).inflate(com.yunke.helper.material.R$layout.photo_view_group, 0, 0);
            java.util.List v3_3 = ((com.github.chrisbanes.photoview.PhotoView) v2_1.findViewById(com.yunke.helper.material.R$id.iv_photo));
            v3_3.setOnViewTapListener(new com.yunke.material.tools.photo.LookPhoto3Activity$a(this));
            com.yunke.common.h.a().i(this, com.yunke.material.tools.photo.a.a(((String) this.d.get(v1_4))), v3_3);
            this.a.add(v2_1);
            v1_4++;
        }
        this.k.setAdapter(new com.yunke.material.tools.photo.LookPhoto3Activity$e(this));
        this.k.setCurrentItem(this.e);
        return;
    }

    public void V()
    {
        this.j.setOnTransformListener(new com.yunke.material.tools.photo.LookPhoto3Activity$c(this));
        this.k.addOnPageChangeListener(new com.yunke.material.tools.photo.LookPhoto3Activity$d(this));
        return;
    }

    public void finish()
    {
        super.finish();
        if (this.c == 0) {
            this.overridePendingTransition(0, 0);
        }
        return;
    }

    public void initView()
    {
        this.b = ((android.widget.RelativeLayout) this.findViewById(com.yunke.helper.material.R$id.activity_look_photo));
        this.j = ((com.yunke.material.tools.photo.SmoothImageView) this.findViewById(com.yunke.helper.material.R$id.siv));
        this.k = ((androidx.viewpager.widget.ViewPager) this.findViewById(com.yunke.helper.material.R$id.vp));
        this.l = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_pager));
        return;
    }

    public void onBackPressed()
    {
        this.b.setBackgroundColor(this.getResources().getColor(com.yunke.helper.material.R$color.colorsh));
        this.k.setVisibility(8);
        this.j.setVisibility(0);
        this.j.k();
        return;
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.initView();
        this.U();
        this.V();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.helper.material.R$layout.activity_look_photo3;
    }

    protected void setSelfTheme()
    {
        super.setSelfTheme();
        this.setTheme(com.yunke.helper.material.R$style.Lookphoto3);
        return;
    }
}
