package com.yunke.helper.ui.materialHome.newTask.view;
public final class ShareCircleChooseView$initView$3 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView a;

    ShareCircleChooseView$initView$3(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        if (!com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView.d(this.a)) {
            String v2_1;
            com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView v0_2 = this.a;
            if (p2 == null) {
                v2_1 = "";
            } else {
                v2_1 = p2.toString();
                if (v2_1 == null) {
                }
            }
            com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView.e(v0_2, v2_1);
            return;
        } else {
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
