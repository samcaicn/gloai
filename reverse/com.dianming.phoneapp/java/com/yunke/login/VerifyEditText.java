package com.yunke.login;
public class VerifyEditText extends android.widget.LinearLayout {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private android.content.Context f;
    private java.util.List g;
    private com.yunke.login.VerifyEditText$b h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private float n;
    private int o;

    public VerifyEditText(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public VerifyEditText(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public VerifyEditText(android.content.Context p7, android.util.AttributeSet p8, int p9)
    {
        super(p7, p8, p9);
        super.a = 6;
        super.b = 1;
        super.c = 15;
        super.d = 8;
        super.e = 20;
        super.i = 0;
        super.j = 6;
        super.n = 1101004800;
        int v4 = com.yunke.login.R$drawable.edit_cursor_shape;
        super.o = v4;
        super.f = p7;
        android.content.res.TypedArray v7_1 = p7.obtainStyledAttributes(p8, com.yunke.login.R$styleable.VerifyEditText);
        if (v7_1 != null) {
            super.j = v7_1.getInteger(com.yunke.login.R$styleable.VerifyEditText_inputCount, 6);
            super.k = ((int) v7_1.getDimension(com.yunke.login.R$styleable.VerifyEditText_underlineHeight, ((float) super.e(1))));
            super.l = ((int) v7_1.getDimension(com.yunke.login.R$styleable.VerifyEditText_inputSpace, ((float) super.e(15))));
            super.m = ((int) v7_1.getDimension(com.yunke.login.R$styleable.VerifyEditText_underlineSpace, ((float) super.e(8))));
            super.n = v7_1.getDimension(com.yunke.login.R$styleable.VerifyEditText_mTextSize, 1101004800);
            super.o = v7_1.getResourceId(com.yunke.login.R$styleable.VerifyEditText_cursorDrawable, v4);
            v7_1.recycle();
        }
        super.f();
        return;
    }

    public static synthetic boolean a(com.yunke.login.VerifyEditText p2, android.view.View p3, int p4, android.view.KeyEvent p5)
    {
        p2.getClass();
        if ((p4 == 67) && (p5.getAction() == 0)) {
            int v4_1 = 0;
            while (v4_1 < p2.g.size()) {
                if ((p2.g.get(v4_1) != p3) || (v4_1 == 0)) {
                    v4_1++;
                } else {
                    if (!android.text.TextUtils.isEmpty(((com.yunke.login.HelperEditText) p2.g.get(v4_1)).getText())) {
                        break;
                    }
                    int v4_2 = (v4_1 - 1);
                    ((com.yunke.login.HelperEditText) p2.g.get(v4_2)).setText("");
                    ((com.yunke.login.HelperEditText) p2.g.get(v4_2)).requestFocus();
                    return 0;
                }
            }
        }
        return 0;
    }

    public static synthetic void b(com.yunke.login.VerifyEditText p0, android.view.View p1, boolean p2)
    {
        p0.i();
        return;
    }

    static bridge synthetic java.util.List c(com.yunke.login.VerifyEditText p0)
    {
        return p0.g;
    }

    static bridge synthetic com.yunke.login.VerifyEditText$b d(com.yunke.login.VerifyEditText p0)
    {
        return p0.h;
    }

    private void f()
    {
        if (this.j > 0) {
            this.g = new java.util.ArrayList();
            this.setOrientation(0);
            this.setGravity(17);
            int v3_0 = 0;
            while (v3_0 < this.j) {
                com.yunke.login.HelperEditText v5_4;
                java.util.List v4_4 = new android.widget.LinearLayout$LayoutParams(0, -2, 1065353216);
                if (v3_0 != 0) {
                    v5_4 = this.l;
                } else {
                    v5_4 = 0;
                }
                v4_4.setMargins(v5_4, 0, 0, 0);
                com.yunke.login.HelperEditText v5_6 = new com.yunke.login.HelperEditText(this.f);
                v5_6.setTextColor(this.getResources().getColor(com.yunke.login.R$color.app_theme_black, 0));
                v5_6.setBackground(0);
                v5_6.setPadding(0, 0, 0, this.m);
                v5_6.setMaxLines(1);
                v5_6.setTextSize(this.n);
                Integer v7_1 = new android.text.InputFilter[1];
                v7_1[0] = new android.text.InputFilter$LengthFilter(1);
                v5_6.setFilters(v7_1);
                v5_6.setInputType(2);
                v5_6.setGravity(17);
                v5_6.setBackgroundResource(com.yunke.login.R$drawable.et_underline_unfocused);
                try {
                    reflect.Field v6_11 = android.widget.TextView.getDeclaredField("mCursorDrawableRes");
                    v6_11.setAccessible(1);
                    v6_11.set(v5_6, Integer.valueOf(this.o));
                } catch (Exception) {
                }
                this.addView(v5_6, v4_4);
                this.g.add(v5_6);
                v3_0++;
            }
            java.util.List v1_2 = new com.yunke.login.VerifyEditText$a(this);
            com.yunke.login.n1 v2_1 = new com.yunke.login.n1(this);
            int v3_2 = new com.yunke.login.o1(this);
            java.util.List v4_2 = this.g.iterator();
            while (v4_2.hasNext()) {
                com.yunke.login.HelperEditText v5_2 = ((com.yunke.login.HelperEditText) v4_2.next());
                v5_2.addTextChangedListener(v1_2);
                v5_2.setOnKeyListener(v3_2);
                v5_2.setOnFocusChangeListener(v2_1);
            }
            ((com.yunke.login.HelperEditText) this.g.get(0)).requestFocus();
            return;
        } else {
            return;
        }
    }

    public int e(int p2)
    {
        return ((int) ((((float) p2) * this.f.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public void g()
    {
        android.text.Editable v0_0 = this.g;
        if (v0_0 != null) {
            int v1 = 0;
            ((com.yunke.login.HelperEditText) v0_0.get(0)).requestFocus();
            while (v1 < this.g.size()) {
                ((com.yunke.login.HelperEditText) this.g.get(v1)).getText().clear();
                v1++;
            }
        }
        return;
    }

    public String getContent()
    {
        if (this.g != null) {
            String v0_4 = new StringBuilder();
            java.util.Iterator v1_1 = this.g.iterator();
            while (v1_1.hasNext()) {
                v0_4.append(((com.yunke.login.HelperEditText) v1_1.next()).getText().toString());
            }
            return v0_4.toString();
        } else {
            return "";
        }
    }

    public boolean h()
    {
        int v0_0 = this.g;
        if (v0_0 != 0) {
            int v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                if (((android.widget.EditText) v0_1.next()).getText().toString().isEmpty()) {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    public void i()
    {
        java.util.Iterator v0_1 = this.g.iterator();
        while (v0_1.hasNext()) {
            int v2_2;
            com.yunke.login.HelperEditText v1_2 = ((com.yunke.login.HelperEditText) v0_1.next());
            if (android.text.TextUtils.isEmpty(v1_2.getText())) {
                v2_2 = com.yunke.login.R$drawable.et_underline_unfocused;
            } else {
                v2_2 = com.yunke.login.R$drawable.et_underline_focused;
            }
            v1_2.setBackgroundResource(v2_2);
        }
        return;
    }

    public void setInputCompleteListener(com.yunke.login.VerifyEditText$b p1)
    {
        this.h = p1;
        return;
    }

    public void setList(String p4)
    {
        int v0 = 0;
        while (v0 < p4.length()) {
            ((com.yunke.login.HelperEditText) this.g.get(v0)).setText(String.valueOf(p4.charAt(v0)));
            ((com.yunke.login.HelperEditText) this.g.get(v0)).requestFocus();
            v0++;
        }
        return;
    }
}
