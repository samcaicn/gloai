package com.yunke.helper.ui;
public class IntentGridLayout extends android.widget.GridLayout {
    private java.util.ArrayList a;

    public IntentGridLayout(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public IntentGridLayout(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public IntentGridLayout(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a();
        return;
    }

    private void a()
    {
        this.setColumnCount(4);
        this.a = new java.util.ArrayList();
        return;
    }

    public boolean b()
    {
        int v0 = 0;
        try {
            boolean v1_2 = com.yunke.login.l0.D().getCompanyCode();
        } catch (Exception) {
            return v0;
        }
        if (!android.text.TextUtils.isEmpty(v1_2)) {
            if ((!"1dq9ut".equals(v1_2)) && ((!"y8zoc3".equals(v1_2)) && (!"9znzp0".equals(v1_2)))) {
                return 0;
            } else {
                v0 = 1;
                return v0;
            }
        } else {
            return 0;
        }
    }

    public boolean c(android.util.SparseIntArray p10, com.yunke.helper.ui.ActivityIntentEntity[] p11, android.app.Activity p12)
    {
        this.a.clear();
        this.removeAllViews();
        int v0_1 = ((com.yunke.helper.ui.DpUtil.c(p12) - (com.yunke.helper.ui.DpUtil.a(p12, 20) * 2)) / 4);
        java.util.ArrayList v1_0 = p11.length;
        int v2 = 0;
        int v3 = 0;
        while (v3 < v1_0) {
            java.util.ArrayList v6_5 = p11[v3];
            if ((v6_5.e() != 139) && ((v6_5.e() != 140) && ((v6_5.e() != 151) && ((v6_5.e() != 152) && ((v6_5.e() != 153) && ((v6_5.e() != 154) && (v6_5.e() != 167))))))) {
                if ((v6_5.e() != 170) || (!this.b())) {
                    if (v6_5.e() != 149) {
                        if (v6_5.e() != 150) {
                            if (v6_5.e() != 70) {
                                if ((p10.size() == 0) || ((p10.get(v6_5.e()) == 1) || (v6_5.e() < 0))) {
                                    int v4_21 = new com.yunke.helper.ui.IntentGridItem(v6_5, p12);
                                    this.a.add(v4_21);
                                    this.addView(v4_21, v0_1, -1);
                                }
                            } else {
                                if (com.yunke.helper.j.c().i()) {
                                    com.yunke.util.LogUtils.a.c("2套用户，不展示个人素材");
                                } else {
                                    int v4_3 = new com.yunke.helper.ui.IntentGridItem(v6_5, p12);
                                    this.a.add(v4_3);
                                    this.addView(v4_3, v0_1, -1);
                                }
                            }
                        } else {
                            int v4_5 = new com.yunke.helper.ui.IntentGridItem(v6_5, p12);
                            this.a.add(v4_5);
                            this.addView(v4_5, v0_1, -1);
                        }
                    } else {
                        if (com.yunke.login.l0.A().x()) {
                            com.yunke.util.LogUtils.a.c("当前企业用户，不展示");
                        } else {
                            int v4_10 = new com.yunke.helper.ui.IntentGridItem(v6_5, p12);
                            this.a.add(v4_10);
                            this.addView(v4_10, v0_1, -1);
                        }
                    }
                } else {
                    int v4_12 = new com.yunke.helper.ui.IntentGridItem(v6_5, p12);
                    this.a.add(v4_12);
                    this.addView(v4_12, v0_1, -1);
                }
            } else {
                int v4_14 = com.yunke.common.utils.b0.h("key_secret_signal", "");
                if ((!android.text.TextUtils.isEmpty(v4_14)) && ("Tkq_s987%im-Woqpsk&T&9jp".equals(v4_14))) {
                    int v4_18 = new com.yunke.helper.ui.IntentGridItem(v6_5, p12);
                    this.a.add(v4_18);
                    this.addView(v4_18, v0_1, -1);
                }
            }
            v3++;
        }
        int v10_1 = this.getChildCount();
        if (v10_1 == 0) {
            return 0;
        }
        while (v2 < ((4 - (v10_1 % 4)) % 4)) {
            com.yunke.helper.ui.IntentGridItem v11_5 = new com.yunke.helper.ui.IntentGridItem(new com.yunke.helper.ui.ActivityIntentEntity(), p12);
            this.a.add(v11_5);
            this.addView(v11_5, v0_1, -1);
            v2++;
        }
        return 1;
    }
}
