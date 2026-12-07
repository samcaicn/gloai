package com.yunke.aioutbound.view.prompt;
public final class PromptWizardViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public boolean e;
    public boolean f;

    public PromptWizardViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static int b(String p4)
    {
        boolean v0_0 = 0;
        int v1 = 0;
        while (v0_0 < p4.length()) {
            int v2_3 = p4.charAt(v0_0);
            if ((v2_3 <= 19968) || (v2_3 >= 40959)) {
                if (!Character.isLetterOrDigit(v2_3)) {
                    if (!kotlin.text.CharsKt.isWhitespace(v2_3)) {
                        v1++;
                    }
                } else {
                    int v2_1 = v0_0;
                    while ((v2_1 < p4.length()) && (Character.isLetterOrDigit(p4.charAt(v2_1)))) {
                        v2_1++;
                    }
                    v1 += Math.max(1, (((v2_1 - v0_0) + 3) / 4));
                    v0_0 = v2_1;
                }
            }
            v0_0++;
        }
        return v1;
    }

    public static Long c(long p2, String p4, String p5)
    {
        if (p2 <= 0) {
            if (p4 == null) {
                p4 = "";
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxLong(com.yunke.module_db.manage.PromptManage.INSTANCE.insert(new com.yunke.module_db.bean.PromptDbBean(p4, p5, System.currentTimeMillis())));
        } else {
            com.yunke.module_db.manage.PromptManage.INSTANCE.update(p2, p5);
            return kotlin.coroutines.jvm.internal.Boxing.boxLong(p2);
        }
    }
}
