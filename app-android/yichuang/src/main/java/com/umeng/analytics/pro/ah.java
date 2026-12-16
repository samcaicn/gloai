package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: TimePeriodChain.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ah {
    private String a;
    private ArrayList<ai> b = new ArrayList<>();

    public ah(String str) {
        this.a = "";
        this.a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (this.a.contains(",")) {
                for (String str : this.a.split(",")) {
                    if (!TextUtils.isEmpty(str)) {
                        String trim = str.trim();
                        if (this.b != null) {
                            this.b.add(new ai(trim));
                        }
                    }
                }
                return;
            }
            String str2 = this.a;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String trim2 = str2.trim();
            if (this.b != null) {
                this.b.add(new ai(trim2));
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        try {
            ArrayList<ai> arrayList = this.b;
            if (arrayList == null) {
                return false;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ai aiVar = this.b.get(i2);
                if (aiVar != null && aiVar.a(i)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
