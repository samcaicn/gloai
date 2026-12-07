package com.yunke.helper.ui;
public class ColorFontTextView extends androidx.appcompat.widget.AppCompatTextView {
    private final java.util.ArrayList a;
    private final java.util.ArrayList b;
    private final java.util.ArrayList c;
    private final java.util.ArrayList d;
    private final java.util.ArrayList e;
    private String f;
    private final android.content.Context g;
    private String h;
    private String i;

    public ColorFontTextView(android.content.Context p2)
    {
        super(p2);
        super.a = new java.util.ArrayList();
        super.b = new java.util.ArrayList();
        super.c = new java.util.ArrayList();
        super.d = new java.util.ArrayList();
        super.e = new java.util.ArrayList();
        super.g = p2;
        return;
    }

    public ColorFontTextView(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.a = new java.util.ArrayList();
        super.b = new java.util.ArrayList();
        super.c = new java.util.ArrayList();
        super.d = new java.util.ArrayList();
        super.e = new java.util.ArrayList();
        super.g = p2;
        super.a(p3);
        return;
    }

    public ColorFontTextView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a = new java.util.ArrayList();
        super.b = new java.util.ArrayList();
        super.c = new java.util.ArrayList();
        super.d = new java.util.ArrayList();
        super.e = new java.util.ArrayList();
        super.g = p1;
        super.a(p2);
        return;
    }

    private void a(android.util.AttributeSet p9)
    {
        CharSequence v9_2 = this.getContext().obtainStyledAttributes(p9, com.yunke.helper.ui.R$styleable.ColorFountTextView);
        String v3 = v9_2.getString(0);
        String v4 = v9_2.getString(3);
        String v5 = v9_2.getString(4);
        String v6 = v9_2.getString(1);
        String v7 = v9_2.getString(2);
        v9_2.recycle();
        this.b(this.getText().toString(), v3, v4, v5, v6, v7);
        this.d();
        return;
    }

    private void b(String p3, String p4, String p5, String p6, String p7, String p8)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p5)) {
                java.util.Collections.addAll(this.a, p5.split("\\|"));
            }
        } catch (Exception) {
            return;
        }
        if (!android.text.TextUtils.isEmpty(p4)) {
            java.util.Collections.addAll(this.b, p4.split("\\|"));
        }
        if (!android.text.TextUtils.isEmpty(p6)) {
            java.util.Collections.addAll(this.c, p6.split("\\|"));
        }
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Collections.addAll(this.d, p7.split("\\|"));
        }
        if (!android.text.TextUtils.isEmpty(p8)) {
            java.util.Collections.addAll(this.e, p8.split("\\|"));
        }
        this.f = p3;
        return;
    }

    private void d()
    {
        try {
            if (!android.text.TextUtils.isEmpty(this.f)) {
                String v0_3 = new android.text.SpannableString(this.f);
                int v1_21 = this.c;
                if ((v1_21 != 0) && (v1_21.size() != 0)) {
                    int v1_3;
                    if (this.c.size() > this.a.size()) {
                        v1_3 = this.a;
                    } else {
                        v1_3 = this.c;
                    }
                    int v1_4 = v1_3.size();
                    int v5_5 = 0;
                    while (v5_5 < v1_4) {
                        android.text.style.StyleSpan v6_52 = ((String) this.a.get(v5_5));
                        int v7_5 = this.f.indexOf(v6_52);
                        int v8_9 = (this.f.indexOf(v6_52) + v6_52.length());
                        if (!((String) this.c.get(v5_5)).contains("null")) {
                            v0_3.setSpan(new android.text.style.AbsoluteSizeSpan(com.yunke.helper.ui.ColorFontTextView.g(this.g, Integer.valueOf(((String) this.c.get(v5_5))).intValue())), v7_5, v8_9, 33);
                        }
                        v5_5++;
                    }
                }
                int v1_5 = this.b;
                if ((v1_5 != 0) && (v1_5.size() != 0)) {
                    int v1_9;
                    if (this.b.size() > this.a.size()) {
                        v1_9 = this.a;
                    } else {
                        v1_9 = this.b;
                    }
                    int v1_10 = v1_9.size();
                    int v5_4 = 0;
                    while (v5_4 < v1_10) {
                        android.text.style.StyleSpan v6_42 = ((String) this.a.get(v5_4));
                        int v7_3 = this.f.indexOf(v6_42);
                        int v8_6 = (this.f.indexOf(v6_42) + v6_42.length());
                        if (!((String) this.b.get(v5_4)).contains("null")) {
                            v0_3.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor(((String) this.b.get(v5_4)))), v7_3, v8_6, 33);
                        }
                        v5_4++;
                    }
                }
                int v1_11 = this.d;
                if ((v1_11 != 0) && (v1_11.size() != 0)) {
                    int v1_16;
                    if (this.d.size() > this.a.size()) {
                        v1_16 = this.a;
                    } else {
                        v1_16 = this.d;
                    }
                    int v1_17 = v1_16.size();
                    int v5_2 = 0;
                    while (v5_2 < v1_17) {
                        android.text.style.StyleSpan v6_20 = ((String) this.a.get(v5_2));
                        int v7_1 = this.f.indexOf(v6_20);
                        int v8_3 = (this.f.indexOf(v6_20) + v6_20.length());
                        if (!((String) this.d.get(v5_2)).contains("null")) {
                            if (!((String) this.d.get(v5_2)).contains("undeline")) {
                                if (!((String) this.d.get(v5_2)).contains("deleteline")) {
                                    v0_3.setSpan(new android.text.style.UnderlineSpan(), v7_1, v8_3, 33);
                                } else {
                                    v0_3.setSpan(new android.text.style.StrikethroughSpan(), v7_1, v8_3, 33);
                                }
                            } else {
                                v0_3.setSpan(new android.text.style.UnderlineSpan(), v7_1, v8_3, 33);
                            }
                        }
                        v5_2++;
                    }
                }
                int v1_18 = this.e;
                if ((v1_18 != 0) && (v1_18.size() != 0)) {
                    int v1_23;
                    if (this.e.size() > this.a.size()) {
                        v1_23 = this.a;
                    } else {
                        v1_23 = this.e;
                    }
                    int v1_24 = v1_23.size();
                    int v5_0 = 0;
                    while (v5_0 < v1_24) {
                        android.text.style.StyleSpan v6_62 = ((String) this.a.get(v5_0));
                        int v7_7 = this.f.indexOf(v6_62);
                        int v8_0 = (this.f.indexOf(v6_62) + v6_62.length());
                        if (!((String) this.e.get(v5_0)).contains("null")) {
                            android.text.style.StyleSpan v6_13;
                            if (!"normal".equals(this.e.get(v5_0))) {
                                if (!"bold".equals(this.e.get(v5_0))) {
                                    if (!"italic".equals(this.e.get(v5_0))) {
                                        if (!"bold_italic".equals(this.e.get(v5_0))) {
                                            v6_13 = new android.text.style.StyleSpan(0);
                                        } else {
                                            v6_13 = new android.text.style.StyleSpan(3);
                                        }
                                    } else {
                                        v6_13 = new android.text.style.StyleSpan(2);
                                    }
                                } else {
                                    v6_13 = new android.text.style.StyleSpan(1);
                                }
                            } else {
                                v6_13 = new android.text.style.StyleSpan(0);
                            }
                            v0_3.setSpan(v6_13, v7_7, v8_0, 33);
                        }
                        v5_0++;
                    }
                }
                this.setText(v0_3);
                this.h = this.getText().toString();
            }
        } catch (Exception) {
        }
        return;
    }

    public static int g(android.content.Context p0, int p1)
    {
        return ((int) ((((float) p1) * p0.getResources().getDisplayMetrics().scaledDensity) + 1056964608));
    }

    public boolean c(String p4)
    {
        return java.util.regex.Pattern.compile("[0-9]*").matcher(p4.replace("|", "")).matches();
    }

    public com.yunke.helper.ui.ColorFontTextView e(String p3)
    {
        if ((!android.text.TextUtils.isEmpty(this.h)) && (!android.text.TextUtils.isEmpty(this.i))) {
            this.f(this.h, this.i, p3);
        }
        return this;
    }

    public com.yunke.helper.ui.ColorFontTextView f(String p8, String p9, String p10)
    {
        if ((android.text.TextUtils.isEmpty(p10)) || (android.text.TextUtils.isEmpty(p9))) {
            this.setText(p8);
            return this;
        } else {
            this.i = p9;
            p10.split("\\|");
            if (!p10.contains("#")) {
                if ((!p10.contains("undeline")) && (!p10.contains("deleteline"))) {
                    if ((!p10.contains("normal")) && ((!p10.contains("bold")) && ((!p10.contains("italic")) && (!p10.contains("bold_italic"))))) {
                        if (!this.c(p10)) {
                            this.b(p8, 0, p9, 0, 0, 0);
                        } else {
                            this.b(p8, 0, p9, p10, 0, 0);
                        }
                    } else {
                        this.b(p8, 0, p9, 0, 0, p10);
                    }
                } else {
                    this.b(p8, 0, p9, 0, p10, 0);
                }
            } else {
                this.b(p8, p10, p9, 0, 0, 0);
            }
            this.d();
            return this;
        }
    }
}
