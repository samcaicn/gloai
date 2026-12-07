package com.yunke.home.ui.dialog;
public final class RecordBottomDialog$b extends b3.c {
    public final synthetic com.yunke.home.ui.dialog.RecordBottomDialog e;

    public RecordBottomDialog$b(com.yunke.home.ui.dialog.RecordBottomDialog p1)
    {
        this.e = p1;
        return;
    }

    public void f(android.view.View p2)
    {
        if ((com.zlw.main.recorderlib.recorder.RecordHelper.t().u() != com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.RECORDING) && (com.zlw.main.recorderlib.recorder.RecordHelper.t().u() != com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.PAUSE)) {
            this.e.p();
            return;
        } else {
            com.zlw.main.recorderlib.recorder.RecordHelper.t().L();
            return;
        }
    }
}
