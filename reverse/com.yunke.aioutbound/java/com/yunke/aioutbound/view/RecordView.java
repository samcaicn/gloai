package com.yunke.aioutbound.view;
public final class RecordView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final synthetic int m;
    public final String a;
    public final com.yunke.aioutbound.databinding.ViewRecordBinding b;
    public a0 c;
    public String d;
    public yr3 e;
    public android.os.Handler f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;
    public final int k;
    public final int l;

    public RecordView(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public RecordView(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public RecordView(android.content.Context p3, android.util.AttributeSet p4, int p5)
    {
        p3.getClass();
        super(p3, p4, p5);
        super.a = "RecordViewLog";
        t01 v4_10 = System.currentTimeMillis();
        String v0_1 = xr3.b.a();
        StringBuilder v1_0 = new StringBuilder();
        v1_0.append(v4_10);
        v1_0.append(v0_1);
        super.d = v1_0.toString();
        super.k = 1;
        super.l = 10;
        super.f = new android.os.Handler(android.os.Looper.getMainLooper());
        android.widget.ImageButton v3_3 = com.yunke.aioutbound.databinding.ViewRecordBinding.bind(android.view.LayoutInflater.from(p3).inflate(ap3.view_record, super));
        super.b = v3_3;
        if (v3_3 != null) {
            android.widget.ImageButton v3_4 = v3_3.ibStart;
            if (v3_4 != null) {
                v3_4.setOnClickListener(new t01(super, 15));
            }
        }
        return;
    }

    public final void c()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            android.os.Handler v1_1 = v0_0.tvErrorTips;
            if (v1_1 != null) {
                v1_1.setVisibility(8);
            }
        }
        if (v0_0 != 0) {
            android.os.Handler v1_2 = v0_0.ibStart;
            if (v1_2 != null) {
                v1_2.setImageResource(ep3.ic_record_start);
            }
        }
        if (v0_0 != 0) {
            int v0_1 = v0_0.vbRecord;
            if (v0_1 != 0) {
                v0_1.b();
            }
        }
        int v0_2 = this.c;
        if (v0_2 != 0) {
            android.os.Handler v1_0 = this.f;
            if (v1_0 != null) {
                v1_0.removeCallbacks(v0_2);
            }
        }
        this.c = 0;
        this.f = 0;
        fs3.a().j();
        return;
    }

    public final void setCancelListener(com.yunke.lib_common.listener.OnClickAnimatorListener p1)
    {
        p1.getClass();
        android.widget.ImageButton v0_1 = this.b;
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibCancel;
            if (v0_2 != null) {
                v0_2.setOnTouchListener(p1);
            }
        }
        return;
    }

    public final void setConfirmListener(com.yunke.lib_common.listener.OnClickAnimatorListener p1)
    {
        p1.getClass();
        android.widget.ImageButton v0_1 = this.b;
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibConfirm;
            if (v0_2 != null) {
                v0_2.setOnTouchListener(p1);
            }
        }
        return;
    }

    public final void setFileName(String p1)
    {
        p1.getClass();
        this.d = p1;
        return;
    }
}
