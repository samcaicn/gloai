package com.yunke.material.ui;
public class Image9View extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private final android.view.View a;
    private java.util.ArrayList b;
    private java.util.ArrayList c;
    private android.view.View d;
    private android.view.View e;
    private android.content.Context f;
    private boolean g;

    public Image9View(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public Image9View(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public Image9View(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.g = 1;
        super.f = p1;
        java.util.ArrayList v1_6 = android.view.LayoutInflater.from(p1).inflate(com.yunke.helper.material.R$layout.view_classcircle_9image, 0);
        super.d = v1_6.findViewById(com.yunke.helper.material.R$id.view_center1);
        super.e = v1_6.findViewById(com.yunke.helper.material.R$id.view_center2);
        super.a = v1_6.findViewById(com.yunke.helper.material.R$id.view_center_top);
        super.addView(v1_6);
        super.b = new java.util.ArrayList();
        super.c = new java.util.ArrayList();
        return;
    }

    private void a(android.content.Context p8, java.util.List p9, int p10)
    {
        if ((p9 != 0) && (!p9.isEmpty())) {
            this.b.clear();
            this.c.clear();
            this.c.addAll(p9);
            StringBuilder v8_1 = new StringBuilder();
            this.a.setVisibility(0);
            if (this.c.size() != 0) {
                if (this.c.size() <= 6) {
                    if ((this.c.size() <= 3) || (this.c.size() > 6)) {
                        this.d.setVisibility(8);
                        this.e.setVisibility(8);
                    } else {
                        this.d.setVisibility(0);
                        this.e.setVisibility(8);
                    }
                } else {
                    this.d.setVisibility(0);
                    this.e.setVisibility(0);
                }
            } else {
                this.a.setVisibility(8);
                this.d.setVisibility(8);
                this.e.setVisibility(8);
            }
            int v9_1 = 1;
            while (v9_1 <= 9) {
                v8_1.delete(0, v8_1.length());
                v8_1.append("iv_pic");
                android.widget.ImageView v2_4 = this.getResources();
                v8_1.append(v9_1);
                android.widget.ImageView v2_7 = ((android.widget.ImageView) this.findViewById(v2_4.getIdentifier(v8_1.toString(), "id", this.getContext().getPackageName())));
                if (p10 > 0) {
                    java.util.ArrayList v3_3 = (p10 / 3);
                    android.content.Context v4_2 = v2_7.getLayoutParams();
                    v4_2.height = v3_3;
                    v4_2.width = v3_3;
                    v2_7.setLayoutParams(v4_2);
                }
                if (v9_1 <= this.c.size()) {
                    v2_7.setVisibility(0);
                    com.yunke.common.h.a().i(this.getContext(), com.yunke.material.tools.photo.a.a(((String) this.c.get((v9_1 - 1)))), v2_7);
                    v2_7.setOnClickListener(this);
                    this.b.add(v2_7);
                } else {
                    v2_7.setVisibility(8);
                }
                v9_1++;
            }
        }
        return;
    }

    public void b(java.util.List p2, int p3)
    {
        this.a(this.getContext(), p2, p3);
        return;
    }

    public void onClick(android.view.View p4)
    {
        android.app.Activity v0_0 = this.f;
        if ((v0_0 != null) && (this.g)) {
            com.yunke.material.tools.photo.a.e(((android.app.Activity) v0_0), ((android.widget.ImageView) p4), this.b, this.c);
        }
        return;
    }

    public void setActivityContext(android.app.Activity p1)
    {
        this.f = p1;
        return;
    }

    public void setClickState(boolean p1)
    {
        this.g = p1;
        return;
    }

    public void setImages(java.util.List p3)
    {
        this.a(this.getContext(), p3, -1);
        return;
    }
}
