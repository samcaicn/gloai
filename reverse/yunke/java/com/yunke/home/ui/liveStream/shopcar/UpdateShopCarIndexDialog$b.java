package com.yunke.home.ui.liveStream.shopcar;
public final class UpdateShopCarIndexDialog$b implements android.text.TextWatcher {
    public boolean a;
    public final synthetic android.widget.EditText b;

    public UpdateShopCarIndexDialog$b(android.widget.EditText p1)
    {
        this.b = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p5)
    {
        if ((!this.a) && (p5 != 0)) {
            if (p5.length() != 0) {
                if (Character.isDigit(p5.charAt(0))) {
                    if ((p5.length() > 0) && (p5.charAt((p5.length() - 1)) == 44)) {
                        int v5_2 = p5.subSequence(0, (p5.length() - 1)).toString();
                        android.widget.EditText v1_8 = new StringBuilder();
                        v1_8.append(v5_2);
                        v1_8.append("，");
                        int v5_4 = v1_8.toString();
                        this.a = 1;
                        this.b.setText(v5_4);
                        this.b.setSelection(v5_4.length());
                        this.a = 0;
                    }
                } else {
                    this.a = 1;
                    this.b.setText("");
                    this.a = 0;
                    return;
                }
            } else {
                return;
            }
        }
        return;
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
