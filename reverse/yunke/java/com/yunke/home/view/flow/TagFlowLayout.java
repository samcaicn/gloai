package com.yunke.home.view.flow;
public class TagFlowLayout extends com.yunke.home.view.flow.FlowLayout implements com.yunke.home.view.flow.a$a {
    public com.yunke.home.view.flow.a f;
    public int g;
    public java.util.Set h;

    public TagFlowLayout(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public TagFlowLayout(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public TagFlowLayout(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        super.g = -1;
        super.h = new java.util.HashSet();
        android.content.res.TypedArray v2_1 = p2.obtainStyledAttributes(p3, com.yunke.home.R$styleable.TagFlowLayout);
        super.g = v2_1.getInt(com.yunke.home.R$styleable.TagFlowLayout_max_select, -1);
        v2_1.recycle();
        return;
    }

    public static bridge synthetic com.yunke.home.view.flow.TagFlowLayout$c a(com.yunke.home.view.flow.TagFlowLayout p0)
    {
        p0.getClass();
        return 0;
    }

    public static bridge synthetic void b(com.yunke.home.view.flow.TagFlowLayout p0, com.yunke.home.view.flow.TagView p1, int p2)
    {
        p0.e(p1, p2);
        return;
    }

    public static int d(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public final void c()
    {
        this.removeAllViews();
        com.yunke.home.view.flow.a v0 = this.f;
        java.util.HashSet v1 = v0.c();
        int v3 = 0;
        while (v3 < v0.a()) {
            com.yunke.home.view.flow.TagFlowLayout$a v4_1 = v0.d(this, v3, v0.b(v3));
            com.yunke.home.view.flow.TagView v5_1 = new com.yunke.home.view.flow.TagView(this.getContext());
            v4_1.setDuplicateParentStateEnabled(1);
            if (v4_1.getLayoutParams() == null) {
                boolean v6_4 = new android.view.ViewGroup$MarginLayoutParams(-2, -2);
                v6_4.setMargins(com.yunke.home.view.flow.TagFlowLayout.d(this.getContext(), 1084227584), com.yunke.home.view.flow.TagFlowLayout.d(this.getContext(), 1084227584), com.yunke.home.view.flow.TagFlowLayout.d(this.getContext(), 1084227584), com.yunke.home.view.flow.TagFlowLayout.d(this.getContext(), 1084227584));
                v5_1.setLayoutParams(v6_4);
            } else {
                v5_1.setLayoutParams(v4_1.getLayoutParams());
            }
            v4_1.setLayoutParams(new android.view.ViewGroup$LayoutParams(-1, -1));
            v5_1.addView(v4_1);
            this.addView(v5_1);
            if (v1.contains(Integer.valueOf(v3))) {
                this.f(v3, v5_1);
            }
            if (this.f.g(v3, v0.b(v3))) {
                this.f(v3, v5_1);
            }
            v4_1.setClickable(0);
            v5_1.setOnClickListener(new com.yunke.home.view.flow.TagFlowLayout$a(this, v5_1, v3));
            v3++;
        }
        this.h.addAll(v1);
        return;
    }

    public final void e(com.yunke.home.view.flow.TagView p4, int p5)
    {
        if (p4.isChecked()) {
            this.g(p5, p4);
            this.h.remove(Integer.valueOf(p5));
        } else {
            if ((this.g != 1) || (this.h.size() != 1)) {
                if ((this.g <= 0) || (this.h.size() < this.g)) {
                    this.f(p5, p4);
                    this.h.add(Integer.valueOf(p5));
                } else {
                    return;
                }
            } else {
                int v0_9 = ((Integer) this.h.iterator().next());
                this.g(v0_9.intValue(), ((com.yunke.home.view.flow.TagView) this.getChildAt(v0_9.intValue())));
                this.f(p5, p4);
                this.h.remove(v0_9);
                this.h.add(Integer.valueOf(p5));
            }
        }
        return;
    }

    public final void f(int p2, com.yunke.home.view.flow.TagView p3)
    {
        p3.setChecked(1);
        this.f.f(p2, p3.getTagView());
        return;
    }

    public final void g(int p2, com.yunke.home.view.flow.TagView p3)
    {
        p3.setChecked(0);
        this.f.h(p2, p3.getTagView());
        return;
    }

    public com.yunke.home.view.flow.a getAdapter()
    {
        return this.f;
    }

    public java.util.Set getSelectedList()
    {
        return new java.util.HashSet(this.h);
    }

    public void onChanged()
    {
        this.h.clear();
        this.c();
        return;
    }

    public void onMeasure(int p6, int p7)
    {
        int v0 = this.getChildCount();
        int v1 = 0;
        while (v1 < v0) {
            com.yunke.home.view.flow.TagView v2_1 = ((com.yunke.home.view.flow.TagView) this.getChildAt(v1));
            if ((v2_1.getVisibility() != 8) && (v2_1.getTagView().getVisibility() == 8)) {
                v2_1.setVisibility(8);
            }
            v1++;
        }
        super.onMeasure(p6, p7);
        return;
    }

    public void onRestoreInstanceState(android.os.Parcelable p7)
    {
        if (!(p7 instanceof android.os.Bundle)) {
            super.onRestoreInstanceState(p7);
            return;
        } else {
            String v0_4 = ((android.os.Bundle) p7).getString("key_choose_pos");
            if (!android.text.TextUtils.isEmpty(v0_4)) {
                String v0_1 = v0_4.split("\\|");
                int v1_1 = v0_1.length;
                int v2 = 0;
                while (v2 < v1_1) {
                    int v3_1 = Integer.parseInt(v0_1[v2]);
                    this.h.add(Integer.valueOf(v3_1));
                    com.yunke.home.view.flow.TagView v4_2 = ((com.yunke.home.view.flow.TagView) this.getChildAt(v3_1));
                    if (v4_2 != null) {
                        this.f(v3_1, v4_2);
                    }
                    v2++;
                }
            }
            super.onRestoreInstanceState(((android.os.Bundle) p7).getParcelable("key_default"));
            return;
        }
    }

    public android.os.Parcelable onSaveInstanceState()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelable("key_default", super.onSaveInstanceState());
        String v2_0 = "";
        if (this.h.size() > 0) {
            int v4_2 = this.h.iterator();
            while (v4_2.hasNext()) {
                int v1_5 = ((Integer) v4_2.next()).intValue();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v2_0);
                v3_1.append(v1_5);
                v3_1.append("|");
                v2_0 = v3_1.toString();
            }
            v2_0 = v2_0.substring(0, (v2_0.length() - 1));
        }
        v0_1.putString("key_choose_pos", v2_0);
        return v0_1;
    }

    public void setAdapter(com.yunke.home.view.flow.a p1)
    {
        this.f = p1;
        p1.setOnDataChangedListener(this);
        this.h.clear();
        this.c();
        return;
    }

    public void setMaxSelectCount(int p3)
    {
        if (this.h.size() > p3) {
            java.util.Set v0_5 = new StringBuilder();
            v0_5.append("you has already select more than ");
            v0_5.append(p3);
            v0_5.append(" views , so it will be clear .");
            android.util.Log.w("TagFlowLayout", v0_5.toString());
            this.h.clear();
        }
        this.g = p3;
        return;
    }

    public void setOnSelectListener(com.yunke.home.view.flow.TagFlowLayout$b p1)
    {
        return;
    }

    public void setOnTagClickListener(com.yunke.home.view.flow.TagFlowLayout$c p1)
    {
        return;
    }
}
