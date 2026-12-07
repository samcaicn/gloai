package com.yunke.aioutbound.view.setting;
public final class SettingWechatViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public SettingWechatViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static String b(String p1)
    {
        if ((p1 == 0) || ((kotlin.text.StringsKt.isBlank(p1)) || (kotlin.jvm.internal.Intrinsics.areEqual(p1, "null")))) {
            return 0;
        } else {
            return p1;
        }
    }

    public static int c(int p5, String p6)
    {
        if (p6 != null) {
            StringBuilder v0_1 = new StringBuilder();
            int v1 = p6.length();
            int v2 = 0;
            while (v2 < v1) {
                char v3 = p6.charAt(v2);
                if (Character.isDigit(v3)) {
                    v0_1.append(v3);
                }
                v2++;
            }
            Integer v6_1 = kotlin.text.StringsKt.toIntOrNull(v0_1.toString());
            if (v6_1 != null) {
                p5 = v6_1.intValue();
            }
        }
        return p5;
    }
}
