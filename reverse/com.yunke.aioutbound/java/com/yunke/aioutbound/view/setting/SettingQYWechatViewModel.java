package com.yunke.aioutbound.view.setting;
public final class SettingQYWechatViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public SettingQYWechatViewModel()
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

    public static int c(String p5, int p6)
    {
        if (p5 != 0) {
            StringBuilder v0_1 = new StringBuilder();
            int v1 = p5.length();
            int v2 = 0;
            while (v2 < v1) {
                char v3 = p5.charAt(v2);
                if (Character.isDigit(v3)) {
                    v0_1.append(v3);
                }
                v2++;
            }
            int v5_1 = kotlin.text.StringsKt.toIntOrNull(v0_1.toString());
            if (v5_1 != 0) {
                return v5_1.intValue();
            }
        }
        return p6;
    }
}
