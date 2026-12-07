package com.yunke.home.ui.videobank.add.cloud;
public final class CloudVideoByGroupFragment$c implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment a;

    public CloudVideoByGroupFragment$c(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        int v1_4;
        if (p1 == 0) {
            v1_4 = 0;
        } else {
            int v1_3 = p1.toString();
            if (v1_3 == 0) {
            } else {
                v1_4 = kotlin.text.StringsKt__StringsKt.T0(v1_3).toString();
            }
        }
        if ((v1_4 != 0) && (v1_4.length() != 0)) {
            int v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.a.getVb()).ivClear.setVisibility(v1_2);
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
