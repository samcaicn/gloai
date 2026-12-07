package com.yunke.home.view;
public final class RecordView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final String a;
    public android.content.Context b;
    public com.yunke.home.databinding.ViewRecordBinding c;
    public Runnable d;
    public final long e;
    public final float f;
    public String g;
    public com.zlw.main.recorderlib.recorder.RecordConfig h;
    public android.os.Handler i;
    public long j;
    public int k;
    public boolean l;
    public boolean m;
    public final int n;
    public final int o;

    public RecordView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this(p2, 0);
        return;
    }

    public RecordView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this(p2, p3, 0);
        return;
    }

    public RecordView(android.content.Context p5, android.util.AttributeSet p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        super(p5, p6, p7);
        super.a = "RecordViewLog";
        super.e = 200;
        super.f = 1063675494;
        int v0_1 = System.currentTimeMillis();
        String v2_1 = com.zlw.main.recorderlib.recorder.RecordConfig$RecordFormat.WAV.getExtension();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append(v0_1);
        v3_1.append(v2_1);
        super.g = v3_1.toString();
        super.n = 1;
        super.o = 10;
        super.b = p5;
        super.c(p5, p6, p7);
        return;
    }

    public static final synthetic void a(com.yunke.home.view.RecordView p0)
    {
        p0.e();
        return;
    }

    public static final synthetic void b(com.yunke.home.view.RecordView p0)
    {
        p0.i();
        return;
    }

    private final void e()
    {
        int v0_3;
        int v0_1 = com.zlw.main.recorderlib.recorder.RecordHelper.t().u();
        if (v0_1 != 0) {
            v0_3 = com.yunke.home.view.RecordView$a.a[v0_1.ordinal()];
        } else {
            v0_3 = -1;
        }
        if (v0_3 == 1) {
            this.h();
            return;
        } else {
            if (v0_3 == 2) {
                this.f();
                return;
            } else {
                if (v0_3 == 3) {
                    this.g();
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        int v1_2;
        this.i = new android.os.Handler(android.os.Looper.getMainLooper());
        int v1_1 = com.yunke.home.databinding.ViewRecordBinding.bind(android.view.LayoutInflater.from(p1).inflate(com.yunke.home.R$layout.view_record, this));
        this.c = v1_1;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.ibStart;
        }
        b3.d.a.a(v1_2, new com.yunke.home.view.RecordView$init$1(this));
        return;
    }

    public final void d()
    {
        android.widget.ImageButton v0_1;
        android.widget.ImageButton v0_0 = this.c;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.tvErrorTips;
        }
        if (v0_1 != null) {
            v0_1.setVisibility(8);
        }
        android.widget.ImageButton v0_2 = this.c;
        if (v0_2 != null) {
            android.widget.ImageButton v0_3 = v0_2.ibStart;
            if (v0_3 != null) {
                v0_3.setImageResource(com.yunke.home.R$drawable.ic_record_start);
            }
        }
        this.j();
        return;
    }

    public final void f()
    {
        com.zlw.main.recorderlib.recorder.RecordHelper v1_1 = this.c;
        if (v1_1 != null) {
            com.zlw.main.recorderlib.recorder.RecordHelper v1_2 = v1_1.ibStart;
            if (v1_2 != null) {
                v1_2.setImageResource(com.yunke.home.R$drawable.ic_record_start);
            }
        }
        com.zlw.main.recorderlib.recorder.RecordHelper.t().H();
        return;
    }

    public final void g()
    {
        com.zlw.main.recorderlib.recorder.RecordHelper v1_1 = this.c;
        if (v1_1 != null) {
            com.zlw.main.recorderlib.recorder.RecordHelper v1_2 = v1_1.ibStart;
            if (v1_2 != null) {
                v1_2.setImageResource(com.yunke.home.R$drawable.ic_record_stop);
            }
        }
        com.zlw.main.recorderlib.recorder.RecordHelper.t().I();
        return;
    }

    public final void h()
    {
        com.yunke.home.view.RecordView$b v0_0 = this.c;
        if (v0_0 != null) {
            com.yunke.home.view.RecordView$b v0_4 = v0_0.ibStart;
            if (v0_4 != null) {
                v0_4.setImageResource(com.yunke.home.R$drawable.ic_record_stop);
            }
        }
        com.yunke.home.view.RecordView$b v0_2;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        com.yunke.home.view.RecordView$b v0_1 = this.c;
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.tvErrorTips;
        }
        if (v0_2 != null) {
            v0_2.setVisibility(8);
        }
        com.yunke.home.view.RecordView$b v0_5 = new com.zlw.main.recorderlib.recorder.RecordConfig(com.zlw.main.recorderlib.recorder.RecordConfig$RecordFormat.WAV, 16, 2, 16000);
        v0_5.setRecordDir(q3.a.c().d().getAbsolutePath());
        this.h = v0_5;
        com.zlw.main.recorderlib.recorder.RecordHelper.t().K(String.valueOf(this.g), this.h);
        com.yunke.home.view.RecordView$b v0_8 = new com.yunke.home.view.RecordView$b(this);
        this.d = v0_8;
        android.os.Handler v5_1 = this.i;
        if (v5_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
            v5_1.postDelayed(v0_8, 10);
        }
        return;
    }

    public final void i()
    {
        if (com.zlw.main.recorderlib.recorder.RecordHelper.t().u() != com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.RECORDING) {
            com.yunke.home.databinding.ViewRecordBinding v0_15 = this.c;
            if (v0_15 != null) {
                com.yunke.home.databinding.ViewRecordBinding v0_16 = v0_15.vbRecord;
                if (v0_16 != null) {
                    v0_16.o(0);
                }
            }
        } else {
            int v3_2;
            com.yunke.home.databinding.ViewRecordBinding v0_2 = (this.j + 1);
            this.j = v0_2;
            int v3_1 = this.c;
            android.widget.TextView v4 = 0;
            if (v3_1 == 0) {
                v3_2 = 0;
            } else {
                v3_2 = v3_1.tvTime;
            }
            if (v3_2 != 0) {
                v3_2.setText(this.k(v0_2));
            }
            com.yunke.home.databinding.ViewRecordBinding v0_5 = com.zlw.main.recorderlib.recorder.RecordHelper.t().l;
            int v1_0 = this.c;
            if (v1_0 != 0) {
                int v1_1 = v1_0.vbRecord;
                if (v1_1 != 0) {
                    v1_1.k((v0_5 * 2));
                }
            }
            if (v0_5 <= this.n) {
                com.yunke.home.databinding.ViewRecordBinding v0_8 = (this.k + 1);
                this.k = v0_8;
                if ((!this.l) && ((v0_8 > this.o) && (!this.m))) {
                    com.yunke.home.databinding.ViewRecordBinding v0_10 = this.c;
                    if (v0_10 != null) {
                        v4 = v0_10.tvErrorTips;
                    }
                    if (v4 != null) {
                        v4.setVisibility(0);
                    }
                    this.m = 1;
                }
            } else {
                this.l = 1;
                this.k = 0;
                if (this.m) {
                    com.yunke.home.databinding.ViewRecordBinding v0_12 = this.c;
                    if (v0_12 != null) {
                        v4 = v0_12.tvErrorTips;
                    }
                    if (v4 != null) {
                        v4.setVisibility(8);
                    }
                    this.m = 0;
                }
            }
        }
        com.yunke.home.databinding.ViewRecordBinding v0_14 = this.d;
        if (v0_14 != null) {
            android.os.Handler v5_1 = this.i;
            if (v5_1 != null) {
                v5_1.postDelayed(v0_14, 1000);
            }
        }
        return;
    }

    public final void j()
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            int v0_2 = v0_0.vbRecord;
            if (v0_2 != 0) {
                v0_2.p();
            }
        }
        int v0_3 = this.d;
        if (v0_3 != 0) {
            android.os.Handler v1 = this.i;
            if (v1 != null) {
                v1.removeCallbacks(v0_3);
            }
        }
        this.d = 0;
        this.i = 0;
        com.zlw.main.recorderlib.recorder.RecordHelper.t().L();
        return;
    }

    public final String k(long p8)
    {
        String v7_1;
        StringBuilder v2_0 = (p8 / ((long) 3600));
        String v0_3 = ((p8 % ((long) 3600)) / ((long) 60));
        String v8_2 = (p8 % ((long) 60));
        if (v2_0 >= 10) {
            v7_1 = String.valueOf(v2_0);
        } else {
            String v7_2 = new StringBuilder;
            v7_2();
            v7_2.append("0");
            v7_2.append(v2_0);
            v7_1 = v7_2.toString();
        }
        String v0_1;
        if (v0_3 >= 10) {
            v0_1 = String.valueOf(v0_3);
        } else {
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("0");
            v2_3.append(v0_3);
            v0_1 = v2_3.toString();
        }
        String v8_1;
        if (v8_2 >= 10) {
            v8_1 = String.valueOf(v8_2);
        } else {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("0");
            v1_2.append(v8_2);
            v8_1 = v1_2.toString();
        }
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append(v7_1);
        v9_1.append(":");
        v9_1.append(v0_1);
        v9_1.append(":");
        v9_1.append(v8_1);
        return v9_1.toString();
    }

    public final void setCancelListener(b3.c p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mListener");
        android.widget.ImageButton v1_1 = this.c;
        if (v1_1 != null) {
            android.widget.ImageButton v1_2 = v1_1.ibCancel;
            if (v1_2 != null) {
                v1_2.setOnTouchListener(p2);
            }
        }
        return;
    }

    public final void setConfirmListener(b3.c p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mListener");
        android.widget.ImageButton v1_1 = this.c;
        if (v1_1 != null) {
            android.widget.ImageButton v1_2 = v1_1.ibConfirm;
            if (v1_2 != null) {
                v1_2.setOnTouchListener(p2);
            }
        }
        return;
    }

    public final void setFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fileName");
        this.g = p2;
        return;
    }
}
