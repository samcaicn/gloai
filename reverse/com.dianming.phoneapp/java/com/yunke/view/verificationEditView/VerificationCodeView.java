package com.yunke.view.verificationEditView;
public class VerificationCodeView extends android.widget.LinearLayout implements android.text.TextWatcher, android.view.View$OnKeyListener, android.view.View$OnFocusChangeListener {
    private android.content.Context a;
    private com.yunke.view.verificationEditView.VerificationCodeView$b b;
    private int c;
    private com.yunke.view.verificationEditView.VerificationCodeView$c d;
    private int e;
    private int f;
    private float g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;

    public VerificationCodeView(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.a = p2;
        android.content.res.TypedArray v2_1 = p2.obtainStyledAttributes(p3, com.yunke.enterprise.R$styleable.vericationCodeView);
        super.c = v2_1.getInteger(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_number, 4);
        super.d = com.yunke.view.verificationEditView.VerificationCodeView$c.values()[v2_1.getInt(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_inputType, com.yunke.view.verificationEditView.VerificationCodeView$c.a.ordinal())];
        super.e = v2_1.getDimensionPixelSize(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_width, 120);
        super.f = v2_1.getColor(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_text_color, -16777216);
        super.g = ((float) v2_1.getDimensionPixelSize(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_text_size, 16));
        super.h = v2_1.getResourceId(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_bg, com.yunke.enterprise.R$drawable.et_login_code);
        super.m = v2_1.getResourceId(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_cursor, com.yunke.enterprise.R$drawable.edit_blue_cursor_shape);
        super.l = v2_1.getBoolean(com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_cursor_visible, 1);
        int v3_18 = com.yunke.enterprise.R$styleable.vericationCodeView_vcv_et_spacing;
        int v0_10 = v2_1.hasValue(v3_18);
        super.k = v0_10;
        if (v0_10 != 0) {
            super.i = v2_1.getDimensionPixelSize(v3_18, 0);
        }
        super.e();
        v2_1.recycle();
        return;
    }

    private void a()
    {
        int v0_1 = (this.c - 1);
        while (v0_1 >= 0) {
            android.widget.EditText v2_1 = ((android.widget.EditText) this.getChildAt(v0_1));
            if (v2_1.getText().length() < 1) {
                v0_1--;
            } else {
                v2_1.setText("");
                if (!this.l) {
                    v2_1.setCursorVisible(0);
                } else {
                    v2_1.setCursorVisible(1);
                }
                v2_1.requestFocus();
                return;
            }
        }
        return;
    }

    private void b()
    {
        boolean v0_0 = this.getChildCount();
        int v2 = 0;
        while (v2 < v0_0) {
            android.widget.EditText v3_1 = ((android.widget.EditText) this.getChildAt(v2));
            if (v3_1.getText().length() >= 1) {
                v3_1.setCursorVisible(0);
                if (v2 == (v0_0 - 1)) {
                    v3_1.requestFocus();
                }
                v2++;
            } else {
                if (!this.l) {
                    v3_1.setCursorVisible(0);
                } else {
                    v3_1.setCursorVisible(1);
                }
                v3_1.requestFocus();
                return;
            }
        }
        return;
    }

    private void d(android.widget.EditText p6, int p7)
    {
        p6.setLayoutParams(this.c(p7));
        p6.setTextAlignment(4);
        p6.setGravity(17);
        p6.setId(p7);
        p6.setCursorVisible(0);
        p6.setMaxEms(1);
        p6.setTextColor(this.f);
        p6.setTextSize(this.g);
        p6.setCursorVisible(this.l);
        p6.setMaxLines(1);
        int v3_0 = new android.text.InputFilter[1];
        v3_0[0] = new android.text.InputFilter$LengthFilter(1);
        p6.setFilters(v3_0);
        int v2_6 = com.yunke.view.verificationEditView.VerificationCodeView$a.a[this.d.ordinal()];
        if (v2_6 == 1) {
            p6.setInputType(2);
        } else {
            if (v2_6 == 2) {
                p6.setInputType(18);
                p6.setTransformationMethod(new com.yunke.view.verificationEditView.a());
            } else {
                if (v2_6 == 3) {
                    p6.setInputType(1);
                } else {
                    if (v2_6 == 4) {
                        p6.setInputType(2);
                    } else {
                        p6.setInputType(2);
                    }
                }
            }
        }
        p6.setPadding(0, 0, 0, 0);
        p6.setOnKeyListener(this);
        p6.setBackgroundResource(this.h);
        this.setEditTextCursorDrawable(p6);
        p6.addTextChangedListener(this);
        p6.setOnKeyListener(this);
        p6.setOnFocusChangeListener(this);
        return;
    }

    private void e()
    {
        int v0 = 0;
        while (v0 < this.c) {
            android.widget.EditText v1_2 = new android.widget.EditText(this.a);
            this.d(v1_2, v0);
            this.addView(v1_2);
            if (v0 == 0) {
                v1_2.setFocusable(1);
            }
            v0++;
        }
        return;
    }

    private void g()
    {
        int v0 = 0;
        while (v0 < this.c) {
            ((android.widget.EditText) this.getChildAt(v0)).setLayoutParams(this.c(v0));
            v0++;
        }
        return;
    }

    private String getResult()
    {
        String v0_1 = new StringBuilder();
        int v1 = 0;
        while (v1 < this.c) {
            v0_1.append(((android.widget.EditText) this.getChildAt(v1)).getText());
            v1++;
        }
        return v0_1.toString();
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        if (p2.length() != 0) {
            this.b();
        }
        com.yunke.view.verificationEditView.VerificationCodeView$b v2_8 = this.b;
        if (v2_8 != null) {
            v2_8.a(this, this.getResult());
            if (((android.widget.EditText) this.getChildAt((this.c - 1))).getText().length() > 0) {
                this.b.b(this, this.getResult());
            }
        }
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public android.widget.LinearLayout$LayoutParams c(int p5)
    {
        android.widget.LinearLayout$LayoutParams v0_1 = new android.widget.LinearLayout$LayoutParams(this.e, this.e);
        if (this.k) {
            int v5_4 = this.i;
            v0_1.leftMargin = (v5_4 / 2);
            v0_1.rightMargin = (v5_4 / 2);
        } else {
            int v2_0 = this.c;
            int v1_3 = ((this.n - (this.e * v2_0)) / (v2_0 + 1));
            this.j = v1_3;
            if (p5 != 0) {
                if (p5 != (v2_0 - 1)) {
                    v0_1.leftMargin = (v1_3 / 2);
                    v0_1.rightMargin = (v1_3 / 2);
                } else {
                    v0_1.leftMargin = (v1_3 / 2);
                    v0_1.rightMargin = v1_3;
                }
            } else {
                v0_1.leftMargin = v1_3;
                v0_1.rightMargin = (v1_3 / 2);
            }
        }
        v0_1.gravity = 17;
        return v0_1;
    }

    public void f()
    {
        int v0_1 = (this.c - 1);
        while (v0_1 >= 0) {
            android.widget.EditText v2_1 = ((android.widget.EditText) this.getChildAt(v0_1));
            v2_1.setText("");
            if (v0_1 == 0) {
                if (!this.l) {
                    v2_1.setCursorVisible(0);
                } else {
                    v2_1.setCursorVisible(1);
                }
                v2_1.requestFocus();
            }
            v0_1--;
        }
        return;
    }

    public com.yunke.view.verificationEditView.VerificationCodeView$b getOnCodeFinishListener()
    {
        return this.b;
    }

    public int getmCursorDrawable()
    {
        return this.m;
    }

    public com.yunke.view.verificationEditView.VerificationCodeView$c getmEtInputType()
    {
        return this.d;
    }

    public int getmEtNumber()
    {
        return this.c;
    }

    public int getmEtTextBg()
    {
        return this.h;
    }

    public int getmEtTextColor()
    {
        return this.f;
    }

    public float getmEtTextSize()
    {
        return this.g;
    }

    public int getmEtWidth()
    {
        return this.e;
    }

    public void onFocusChange(android.view.View p1, boolean p2)
    {
        if (p2) {
            this.b();
        }
        return;
    }

    public boolean onKey(android.view.View p1, int p2, android.view.KeyEvent p3)
    {
        if ((p2 == 67) && (p3.getAction() == 0)) {
            this.a();
        }
        return 0;
    }

    protected void onMeasure(int p1, int p2)
    {
        super.onMeasure(p1, p2);
        this.n = this.getMeasuredWidth();
        this.g();
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void setEditTextCursorDrawable(android.widget.EditText p3)
    {
        try {
            if (this.l) {
                reflect.Field v0_2 = android.widget.TextView.getDeclaredField("mCursorDrawableRes");
                v0_2.setAccessible(1);
                v0_2.set(p3, Integer.valueOf(this.m));
            }
        } catch (Exception) {
        }
        return;
    }

    public void setEnabled(boolean p4)
    {
        int v0 = this.getChildCount();
        int v1 = 0;
        while (v1 < v0) {
            this.getChildAt(v1).setEnabled(p4);
            v1++;
        }
        return;
    }

    public void setOnCodeFinishListener(com.yunke.view.verificationEditView.VerificationCodeView$b p1)
    {
        this.b = p1;
        return;
    }

    public void setmCursorDrawable(int p1)
    {
        this.m = p1;
        return;
    }

    public void setmEtInputType(com.yunke.view.verificationEditView.VerificationCodeView$c p1)
    {
        this.d = p1;
        return;
    }

    public void setmEtNumber(int p1)
    {
        this.c = p1;
        return;
    }

    public void setmEtTextBg(int p1)
    {
        this.h = p1;
        return;
    }

    public void setmEtTextColor(int p1)
    {
        this.f = p1;
        return;
    }

    public void setmEtTextSize(float p1)
    {
        this.g = p1;
        return;
    }

    public void setmEtWidth(int p1)
    {
        this.e = p1;
        return;
    }
}
