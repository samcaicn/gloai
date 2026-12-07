package com.yunke.helper.ui;
public class WindowRepeatFriendNotify extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private androidx.constraintlayout.widget.ConstraintLayout e;
    private androidx.constraintlayout.widget.ConstraintLayout f;
    private android.content.Context g;

    public WindowRepeatFriendNotify(android.content.Context p1)
    {
        super(p1);
        super.b(p1);
        return;
    }

    private void a()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_repeat_wechat_notify");
        return;
    }

    private void b(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560549, this);
        this.g = p3;
        this.a = ((android.widget.TextView) this.findViewById(2131365517));
        this.b = ((android.widget.TextView) this.findViewById(2131365199));
        this.c = ((android.widget.TextView) this.findViewById(2131365114));
        this.d = ((android.widget.TextView) this.findViewById(2131365312));
        this.e = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362582));
        this.f = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362831));
        this.b.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.c.setOnClickListener(this);
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    public void onClick(android.view.View p2)
    {
        int v2_1 = p2.getId();
        if (v2_1 == 2131365114) {
            this.a();
            return;
        } else {
            if (v2_1 == 2131365199) {
                this.a();
                return;
            } else {
                if (v2_1 == 2131365312) {
                    this.a();
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
