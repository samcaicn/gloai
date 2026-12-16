package com.luxin.yichuang.bean;

import android.content.Context;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SortChineseName implements Comparator<String> {
    public Collator cmp = Collator.getInstance(Locale.CHINA);
    private Context mContext;

    public SortChineseName(Context context) {
        this.mContext = context;
    }

    @Override // java.util.Comparator
    public int compare(String str, String str2) {
        if (this.cmp.compare(str, str2) > 0) {
            return 1;
        }
        return this.cmp.compare(str, str2) < 0 ? -1 : 0;
    }
}
