package com.yunke.helper.citypicker;
 class CityPickerDialogFragment$b implements android.content.DialogInterface$OnKeyListener {
    final synthetic com.yunke.helper.citypicker.CityPickerDialogFragment a;

    CityPickerDialogFragment$b(com.yunke.helper.citypicker.CityPickerDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public boolean onKey(android.content.DialogInterface p1, int p2, android.view.KeyEvent p3)
    {
        if ((p2 == 4) && (com.yunke.helper.citypicker.CityPickerDialogFragment.n(this.a) != null)) {
            com.yunke.helper.citypicker.CityPickerDialogFragment.n(this.a).onCancel();
        }
        return 0;
    }
}
