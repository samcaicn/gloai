package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoCityActivity$bindListener$7 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity a;

    TiktokTokerVideoCityActivity$bindListener$7(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        String v4_1;
        com.yunke.repository.model.TiktokTaskConfigModel v0_3 = this.a.O0();
        String v1_1 = new StringBuilder();
        v1_1.append("etIndustry text=");
        v1_1.append(p4);
        com.yunke.util.j.a(v0_3, v1_1.toString());
        com.yunke.repository.model.TiktokTaskConfigModel v0_2 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.h0(this.a);
        if (p4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = kotlin.text.StringsKt.trim(p4);
        }
        v0_2.setIndustry(String.valueOf(v4_1));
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
