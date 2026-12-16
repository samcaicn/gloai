package android.service.controls.actions;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class CommandAction extends ControlAction {
    private static final int TYPE = 5;

    public CommandAction(String templateId, String challengeValue) {
        super(templateId, challengeValue);
    }

    public CommandAction(String templateId) {
        this(templateId, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommandAction(Bundle b) {
        super(b);
    }

    @Override // android.service.controls.actions.ControlAction
    public int getActionType() {
        return 5;
    }
}
