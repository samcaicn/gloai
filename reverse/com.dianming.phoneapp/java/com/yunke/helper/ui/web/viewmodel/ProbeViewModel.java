package com.yunke.helper.ui.web.viewmodel;
public final class ProbeViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private int b;
    private String c;

    static ProbeViewModel()
    {
        return;
    }

    public ProbeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.c = "";
        return;
    }

    private final void b()
    {
        String v1_2;
        androidx.lifecycle.MutableLiveData v0 = this.a;
        String v1_0 = this.b;
        if (v1_0 == 1) {
            String v1_10 = com.yunke.common.net.d.c();
            String v2_12 = this.c;
            String v7_6 = new StringBuilder();
            v7_6.append(v1_10);
            v7_6.append("website/article-library/");
            v7_6.append(v2_12);
            v7_6.append("?token=");
            v7_6.append(com.yunke.login.m1.a().token);
            v7_6.append("&userId=");
            v7_6.append(com.yunke.login.m1.a().userId);
            v7_6.append("&finish=true");
            v1_2 = v7_6.toString();
        } else {
            String v7_2 = "";
            if (v1_0 == 2) {
                String v1_8 = com.yunke.common.net.d.c();
                if (!android.text.TextUtils.isEmpty(com.yunke.login.m1.a().companyCode)) {
                    StringBuilder v8_11 = new StringBuilder();
                    v8_11.append("&companyCode=");
                    v8_11.append(com.yunke.login.m1.a().companyCode);
                    v7_2 = v8_11.toString();
                }
                StringBuilder v6_8 = new StringBuilder();
                v6_8.append(v1_8);
                v6_8.append("website/article-library?token=");
                v6_8.append(com.yunke.login.m1.a().token);
                v6_8.append("&userId=");
                v6_8.append(com.yunke.login.m1.a().userId);
                v6_8.append(v7_2);
                v6_8.append("&finish=true&active=2");
                v1_2 = v6_8.toString();
            } else {
                if (v1_0 == 3) {
                    String v1_11 = com.yunke.common.net.d.c();
                    if (!android.text.TextUtils.isEmpty(com.yunke.login.m1.a().companyCode)) {
                        StringBuilder v8_16 = new StringBuilder();
                        v8_16.append("&companyCode=");
                        v8_16.append(com.yunke.login.m1.a().companyCode);
                        v7_2 = v8_16.toString();
                    }
                    StringBuilder v6_10 = new StringBuilder();
                    v6_10.append(v1_11);
                    v6_10.append("website/article-library?token=");
                    v6_10.append(com.yunke.login.m1.a().token);
                    v6_10.append("&userId=");
                    v6_10.append(com.yunke.login.m1.a().userId);
                    v6_10.append(v7_2);
                    v6_10.append("&finish=true&active=1");
                    v1_2 = v6_10.toString();
                } else {
                    if (v1_0 == 4) {
                        String v1_3 = com.yunke.common.net.d.c();
                        if (!android.text.TextUtils.isEmpty(com.yunke.login.m1.a().companyCode)) {
                            StringBuilder v8_4 = new StringBuilder();
                            v8_4.append("&companyCode=");
                            v8_4.append(com.yunke.login.m1.a().companyCode);
                            v7_2 = v8_4.toString();
                        }
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append(v1_3);
                        v6_2.append("website/article-library/add?token=");
                        v6_2.append(com.yunke.login.m1.a().token);
                        v6_2.append("&userId=");
                        v6_2.append(com.yunke.login.m1.a().userId);
                        v6_2.append(v7_2);
                        v6_2.append("&finish=true");
                        v1_2 = v6_2.toString();
                    } else {
                        String v1_5 = com.yunke.common.net.d.c();
                        if (!android.text.TextUtils.isEmpty(com.yunke.login.m1.a().companyCode)) {
                            StringBuilder v9_4 = new StringBuilder();
                            v9_4.append("&companyCode=");
                            v9_4.append(com.yunke.login.m1.a().companyCode);
                            v7_2 = v9_4.toString();
                        }
                        StringBuilder v6_5 = new StringBuilder();
                        v6_5.append(v1_5);
                        v6_5.append("website/article-library?token=");
                        v6_5.append(com.yunke.login.m1.a().token);
                        v6_5.append("&userId=");
                        v6_5.append(com.yunke.login.m1.a().userId);
                        v6_5.append(v7_2);
                        v6_5.append("&finish=true");
                        v1_2 = v6_5.toString();
                    }
                }
            }
        }
        v0.setValue(v1_2);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.a;
    }

    public void extras(android.os.Bundle p3)
    {
        super.extras(p3);
        if (p3 != null) {
            String v0_1 = p3.getInt("type");
            this.b = v0_1;
            if (v0_1 == 1) {
                this.c = String.valueOf(p3.getString("id"));
            }
        }
        this.b();
        return;
    }
}
