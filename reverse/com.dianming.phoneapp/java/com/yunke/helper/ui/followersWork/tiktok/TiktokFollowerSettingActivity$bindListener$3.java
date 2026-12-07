package com.yunke.helper.ui.followersWork.tiktok;
public final class TiktokFollowerSettingActivity$bindListener$3 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity a;

    TiktokFollowerSettingActivity$bindListener$3(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        String v0_1 = this.a.d0();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("etIndustry text=");
        v1_1.append(p4);
        com.yunke.util.j.a(v0_1, v1_1.toString());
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
