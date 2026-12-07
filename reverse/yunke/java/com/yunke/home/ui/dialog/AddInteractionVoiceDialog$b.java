package com.yunke.home.ui.dialog;
public final class AddInteractionVoiceDialog$b implements p1.l {
    public final synthetic com.yunke.home.ui.dialog.AddInteractionVoiceDialog a;

    public AddInteractionVoiceDialog$b(com.yunke.home.ui.dialog.AddInteractionVoiceDialog p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.yunke.home.ui.dialog.AddInteractionVoiceDialog$a v1_2 = com.yunke.home.ui.dialog.AddInteractionVoiceDialog.P(this.a);
            if (v1_2 != null) {
                com.luck.picture.lib.entity.LocalMedia v2_1 = p2.get(0);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                v1_2.a(((com.luck.picture.lib.entity.LocalMedia) v2_1), 0);
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
