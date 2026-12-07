package com.yunke.home.view;
public final class RecordButton extends androidx.appcompat.widget.AppCompatButton {
    public com.yunke.home.ui.dialog.SoundRecordingDialog a;
    public float b;
    public int c;
    public int d;
    public com.yunke.home.view.RecordButton$a e;

    public RecordButton(android.content.Context p7)
    {
        this(p7, 0, 0, 6, 0);
        return;
    }

    public RecordButton(android.content.Context p7, android.util.AttributeSet p8)
    {
        this(p7, p8, 0, 4, 0);
        return;
    }

    public RecordButton(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
        super(p1, p2, p3);
        super.d = 600;
        q3.a v0_1 = q3.a.c();
        android.app.Application v1_2 = p1.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.app.Application");
        v0_1.e(((android.app.Application) v1_2), 0);
        return;
    }

    public synthetic RecordButton(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void a(com.yunke.home.view.RecordButton p0, java.io.File p1, long p2)
    {
        com.yunke.home.view.RecordButton.b(p0, p1, p2);
        return;
    }

    public static final void b(com.yunke.home.view.RecordButton p4, java.io.File p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        String v1_2 = p5.getPath();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("result=");
        v2_3.append(v1_2);
        v2_3.append(" second=");
        v2_3.append(p6);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v2_3.toString(), v2_1);
        com.yunke.home.view.RecordButton$a v4_1 = p4.e;
        if (v4_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
            v4_1.a(p5, p6);
        }
        return;
    }

    public final void c(int p1, com.yunke.home.view.RecordButton$a p2)
    {
        this.e = p2;
        this.d = p1;
        return;
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        com.zlw.main.recorderlib.recorder.RecordHelper.t().J(0);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "event");
        com.yunke.home.view.q v0_4 = p4.getAction();
        this.c = ((int) (p4.getY() - this.b));
        if (v0_4 == null) {
            this.b = p4.getY();
            this.setText("松开发送");
            com.yunke.home.view.q v0_1 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getContext(...)");
            this.a = new com.yunke.home.ui.dialog.SoundRecordingDialog(v0_1, this.d);
            new y1.a$a(this.getContext()).d(this.a).J();
            com.zlw.main.recorderlib.recorder.RecordHelper.t().J(new com.yunke.home.view.q(this));
        } else {
            if ((v0_4 == 1) || (v0_4 == 3)) {
                this.setText("长按开始按住录音");
                int v4_11 = this.a;
                if (v4_11 != 0) {
                    if (v4_11 != 0) {
                        v4_11.p();
                    }
                    this.a = 0;
                }
            }
        }
        return 1;
    }
}
