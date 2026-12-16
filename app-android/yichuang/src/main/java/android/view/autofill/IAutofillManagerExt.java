package android.view.autofill;

import android.content.Context;
import android.view.autofill.AutofillManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IAutofillManagerExt {
    default boolean hookSaveOnFinish(IAutoFillManager services, boolean saveOnFinish) {
        return saveOnFinish;
    }

    default int hookActivityFinishingCommitReason(int commitReason, boolean saveOnFinish) {
        return commitReason;
    }

    default boolean hookShouldStartSession(Context context, AutofillManager.AutofillClient client, int flag) {
        return true;
    }

    default boolean hookShouldIncludeAllChildrenViewInAssistStructure(IAutoFillManager services) {
        return false;
    }
}
