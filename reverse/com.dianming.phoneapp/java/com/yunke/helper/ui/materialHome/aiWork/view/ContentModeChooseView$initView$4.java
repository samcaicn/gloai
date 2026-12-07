package com.yunke.helper.ui.materialHome.aiWork.view;
public final class ContentModeChooseView$initView$4 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView a;

    ContentModeChooseView$initView$4(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        if (!com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.f(this.a)) {
            String v2_1;
            if (p2 == null) {
                v2_1 = "";
            } else {
                v2_1 = p2.toString();
                if (v2_1 == null) {
                }
            }
            if (!com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.e(this.a)) {
                com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.h(this.a, v2_1);
                return;
            } else {
                com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.g(this.a, v2_1);
                return;
            }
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
