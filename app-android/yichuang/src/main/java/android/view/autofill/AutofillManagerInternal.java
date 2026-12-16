package android.view.autofill;

import android.content.AutofillOptions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class AutofillManagerInternal {
    public abstract AutofillOptions getAutofillOptions(String str, long j, int i);

    public abstract boolean isAugmentedAutofillServiceForUser(int i, int i2);

    public abstract void onBackKeyPressed();
}
