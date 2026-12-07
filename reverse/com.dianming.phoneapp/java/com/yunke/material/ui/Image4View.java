package com.yunke.material.ui;
public class Image4View extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private java.util.ArrayList a;
    private java.util.ArrayList b;
    private android.content.Context c;
    private boolean d;

    public Image4View(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public Image4View(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public Image4View(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        super.d = 1;
        super.addView(android.view.LayoutInflater.from(p2).inflate(com.yunke.helper.material.R$layout.view_classcircle_4image, 0));
        super.c = p2;
        super.a = new java.util.ArrayList();
        super.b = new java.util.ArrayList();
        return;
    }

    private void a(android.content.Context p7, java.util.List p8, int p9)
    {
        if ((p8 != null) && (!p8.isEmpty())) {
            this.findViewById(com.yunke.helper.material.R$id.iv_pic0).setVisibility(8);
            this.findViewById(com.yunke.helper.material.R$id.iv_pic1).setVisibility(8);
            this.findViewById(com.yunke.helper.material.R$id.iv_pic2).setVisibility(8);
            this.findViewById(com.yunke.helper.material.R$id.iv_pic3).setVisibility(8);
            int v9_7 = com.yunke.helper.material.R$id.tv_img_count;
            this.findViewById(v9_7).setVisibility(8);
            this.a.clear();
            this.b.clear();
            this.b.addAll(p8);
            if (p8.size() <= 4) {
                this.findViewById(v9_7).setVisibility(8);
            } else {
                this.findViewById(v9_7).setVisibility(0);
                int v9_10 = ((android.widget.TextView) this.findViewById(v9_7));
                android.widget.ImageView v0_2 = new StringBuilder();
                v0_2.append(" +");
                v0_2.append((p8.size() - 4));
                v9_10.setText(v0_2.toString());
            }
            StringBuilder v8_6 = new StringBuilder();
            int v9_0 = 0;
            while (v9_0 < this.b.size()) {
                android.widget.ImageView v0_9;
                v8_6.delete(0, v8_6.length());
                v8_6.append("iv_pic");
                if (v9_0 >= 4) {
                    v0_9 = new android.widget.ImageView(p7);
                } else {
                    android.widget.ImageView v0_10 = this.getResources();
                    v8_6.append(v9_0);
                    v0_9 = ((android.widget.ImageView) this.findViewById(v0_10.getIdentifier(v8_6.toString(), "id", this.getContext().getPackageName())));
                    v0_9.setVisibility(0);
                }
                v0_9.setVisibility(0);
                com.yunke.common.h.a().i(this.getContext(), com.yunke.material.tools.photo.a.a(((String) this.b.get(v9_0))), v0_9);
                v0_9.setOnClickListener(this);
                this.a.add(v0_9);
                v9_0++;
            }
        }
        return;
    }

    public void b()
    {
        this.d = 0;
        return;
    }

    public void onClick(android.view.View p4)
    {
        android.app.Activity v0_0 = this.c;
        if ((v0_0 != null) && (this.d)) {
            com.yunke.material.tools.photo.a.f(((android.app.Activity) v0_0), ((android.widget.ImageView) p4), this.a, this.b);
        }
        return;
    }

    public void setImages(java.util.List p3)
    {
        this.a(this.getContext(), p3, -1);
        return;
    }
}
