package com.yunke.home.ui.dialog;
public final class RecordBottomDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final j4.p w;
    public com.yunke.home.view.RecordView x;

    public RecordBottomDialog(android.content.Context p2, j4.p p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onRecordResult");
        super(p2);
        super.w = p3;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.RecordBottomDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.RecordBottomDialog.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.RecordBottomDialog p0, java.io.File p1, long p2)
    {
        com.yunke.home.ui.dialog.RecordBottomDialog.Q(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.RecordBottomDialog p0, java.io.File p1, long p2)
    {
        com.yunke.home.ui.dialog.RecordBottomDialog.R(p0, p1, p2);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.RecordBottomDialog p1, java.io.File p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.post(new com.yunke.home.ui.dialog.a1(p1, p2, p3));
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.RecordBottomDialog p1, java.io.File p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.w.invoke(p2, Long.valueOf(p3));
        p1.p();
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.RecordBottomDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if ((com.zlw.main.recorderlib.recorder.RecordHelper.t().u() != com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.IDLE) && (com.zlw.main.recorderlib.recorder.RecordHelper.t().u() != com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.STOP)) {
            com.zlw.main.recorderlib.recorder.RecordHelper.t().q();
        }
        p1.p();
        return;
    }

    public void D()
    {
        super.D();
        android.view.View v0_4 = ((com.yunke.home.view.RecordView) this.findViewById(com.yunke.home.R$id.contentLayout));
        this.x = v0_4;
        if (v0_4 != null) {
            com.zlw.main.recorderlib.recorder.RecordHelper.t().J(new com.yunke.home.ui.dialog.y0(this));
            v0_4.setCancelListener(new com.yunke.home.ui.dialog.RecordBottomDialog$a(this));
            v0_4.setConfirmListener(new com.yunke.home.ui.dialog.RecordBottomDialog$b(this));
            android.view.View v0_2 = this.findViewById(com.yunke.home.R$id.rootView);
            if (v0_2 != null) {
                v0_2.setOnClickListener(new com.yunke.home.ui.dialog.z0(this));
            }
        }
        return;
    }

    public void E()
    {
        int v0_0 = this.x;
        if (v0_0 != 0) {
            v0_0.d();
        }
        this.x = 0;
        com.zlw.main.recorderlib.recorder.RecordHelper.t().J(0);
        super.E();
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_record;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
