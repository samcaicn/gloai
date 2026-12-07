package com.yunke.aioutbound.view.main;
public final class CustomTabBar extends android.widget.FrameLayout {
    public static final synthetic int e;
    public bs0 a;
    public int b;
    public final android.view.View[] c;
    public final com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding d;

    public CustomTabBar(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public CustomTabBar(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public CustomTabBar(android.content.Context p7, android.util.AttributeSet p8, int p9)
    {
        p7.getClass();
        super(p7, p8, p9);
        super.b = -1;
        com.yunke.lib_common.listener.ViewClick v8_4 = new android.view.View[5];
        super.c = v8_4;
        android.widget.LinearLayout v7_1 = com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding.inflate(android.view.LayoutInflater.from(p7), super, 1);
        v7_1.getClass();
        super.d = v7_1;
        as0 v0_0 = v7_1.tabDial;
        v8_4[0] = v0_0;
        v8_4[1] = v7_1.tabCustomer;
        v8_4[2] = 0;
        v8_4[3] = v7_1.tabScript;
        v8_4[4] = v7_1.tabMine;
        com.yunke.lib_common.listener.ViewClick v8_2 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v8_2.setOnTouchListener(v0_0, new as0(super, 0));
        v8_2.setOnTouchListener(v7_1.tabCustomer, new as0(super, 1));
        v8_2.setOnTouchListener(v7_1.tabAi, new as0(super, 2));
        v8_2.setOnTouchListener(v7_1.tabScript, new as0(super, 3));
        v8_2.setOnTouchListener(v7_1.tabMine, new as0(super, 4));
        return;
    }

    public synthetic CustomTabBar(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    private final void setAITabColor(int p2)
    {
        int v2_1;
        if (p2 != 2) {
            v2_1 = com.yunke.lib_common.R$color.color_tab_n;
        } else {
            v2_1 = com.yunke.lib_common.R$color.app_theme_color;
        }
        this.d.tvAi.setTextColor(this.getContext().getColor(v2_1));
        return;
    }

    public final void a(int p2)
    {
        com.yunke.aioutbound.view.main.MainActivity v0_0 = this.a;
        if (v0_0 != null) {
            com.yunke.aioutbound.view.main.MainActivity.access$selectTab(((com.yunke.aioutbound.view.main.MainActivity) ((fs2) v0_0).b), p2);
        }
        this.setAITabColor(p2);
        return;
    }

    public final void b(int p5)
    {
        if ((p5 >= 0) && (p5 < 5)) {
            android.view.View v0_1 = this.b;
            if (v0_1 != p5) {
                android.view.View[] v1 = this.c;
                if ((v0_1 >= null) && (v0_1 != 2)) {
                    android.view.View v0_2 = v1[v0_1];
                    if (v0_2 != null) {
                        v0_2.setSelected(0);
                    }
                }
                this.b = p5;
                if (p5 == 2) {
                    this.setAITabColor(p5);
                } else {
                    android.view.View v4_1 = v1[p5];
                    if (v4_1 != null) {
                        v4_1.setSelected(1);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void setOnTabSelectedListener(bs0 p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }
}
