package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptTabBarView extends android.widget.LinearLayout {
    public static final synthetic int f;
    public final java.util.ArrayList a;
    public int b;
    public os2 c;
    public final kotlin.Lazy d;
    public final kotlin.Lazy e;

    public AiScriptTabBarView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptTabBarView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptTabBarView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        super.a = new java.util.ArrayList();
        super.d = kotlin.LazyKt.lazy(new i2(p1, 1));
        super.e = kotlin.LazyKt.lazy(new i2(p1, 2));
        super.setOrientation(0);
        return;
    }

    public synthetic AiScriptTabBarView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    private final int getNormalColor()
    {
        return ((Number) this.e.getValue()).intValue();
    }

    private final int getSelectedColor()
    {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void a()
    {
        java.util.ArrayList v0 = this.a;
        int v1 = v0.size();
        int v3_2 = 0;
        int v4 = 0;
        while (v4 < v1) {
            android.widget.TextView v5_2 = v0.get(v4);
            v4++;
            int v6 = (v3_2 + 1);
            if (v3_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v3_0;
            android.widget.TextView v5_0 = ((x9) v5_2);
            if (v3_2 != this.b) {
                v3_0 = 0;
            } else {
                v3_0 = 1;
            }
            android.text.TextPaint v8_0;
            android.widget.TextView v7_1 = v5_0.a;
            if (v3_0 == 0) {
                v8_0 = this.getNormalColor();
            } else {
                v8_0 = this.getSelectedColor();
            }
            int v3_1;
            v7_1.setTextColor(v8_0);
            v7_1.getPaint().setFakeBoldText(v3_0);
            v7_1.invalidate();
            if (v3_0 == 0) {
                v3_1 = 4;
            } else {
                v3_1 = 0;
            }
            v5_0.b.setVisibility(v3_1);
            v3_2 = v6;
        }
        return;
    }

    public final int b(float p1)
    {
        return ((int) ((p1 * this.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public final void setSelected(int p2)
    {
        if (p2 != this.b) {
            this.b = p2;
            this.a();
            return;
        } else {
            return;
        }
    }
}
