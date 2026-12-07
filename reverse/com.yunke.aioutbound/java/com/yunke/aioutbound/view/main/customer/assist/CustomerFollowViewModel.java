package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerFollowViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final java.util.ArrayList f;
    public final java.util.ArrayList g;
    public final java.util.ArrayList h;
    public boolean i;

    public CustomerFollowViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        this.h = new java.util.ArrayList();
        return;
    }

    public static String b(android.content.Context p8, android.net.Uri p9)
    {
        String v1_0 = 0;
        try {
            android.net.Uri v3 = p9;
            try {
                int v0_1;
                String v9_1 = p8.getContentResolver().query(p9, new String[] {"_display_name"}), 0, 0, 0);
            } catch (int v0_0) {
                String v9_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0));
                if (!kotlin.Result.isFailure-impl(v9_4)) {
                    v1_0 = v9_4;
                }
                String v1_1 = ((String) v1_0);
                if (v1_1 == null) {
                    v1_1 = v3.getLastPathSegment();
                }
                if (v1_1 == null) {
                    v1_1 = "";
                }
                String v9_9 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("[\\\\:*?\"<>|]").replace(kotlin.text.StringsKt.e0(v1_1, 47), "_")).toString();
                if (v9_9.length() <= 0) {
                    String v8_4;
                    String v8_3 = android.webkit.MimeTypeMap.getSingleton().getExtensionFromMimeType(p8.getContentResolver().getType(v3));
                    if ((v8_3 != null) && (v8_3.length() != 0)) {
                        v8_4 = "follow_file.".concat(v8_3);
                    } else {
                        v8_4 = "follow_file";
                    }
                    return v8_4;
                } else {
                    return v9_9;
                }
            }
            if (v9_1 == null) {
                v0_1 = 0;
            } else {
                try {
                    if (!v9_1.moveToFirst()) {
                        v0_1 = 0;
                    } else {
                        v0_1 = v9_1.getString(0);
                    }
                } catch (int v0_3) {
                    Throwable v2_0 = v0_3;
                    try {
                        throw v2_0;
                    } catch (int v0_4) {
                        kotlin.io.CloseableKt.closeFinally(v9_1, v2_0);
                        throw v0_4;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v9_1, 0);
            }
            v9_4 = kotlin.Result.constructor-impl(v0_1);
        } catch (int v0_0) {
            v3 = p9;
        }
    }
}
