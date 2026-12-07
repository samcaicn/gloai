package com.yunke.helper.ui;
public final class BreakUpAddLabelItemView$init11$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.BreakUpAddLabelItemView a;

    BreakUpAddLabelItemView$init11$1(com.yunke.helper.ui.BreakUpAddLabelItemView p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.helper.ui.BreakUpAddLabelItemView.d(this.a).setStartText(String.valueOf(p1));
        return;
    }
}
