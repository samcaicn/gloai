package com.yunke.helper.ui.home;
public final class MainActivity$setupRestartDialogReceiver$1 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$setupRestartDialogReceiver$1(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        com.lxj.xpopup.core.BasePopupView v2_0;
        if (p3 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p3.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "com.yunke.helper.ACTION_SHOW_RESTART_DIALOG")) {
            com.lxj.xpopup.core.BasePopupView v2_1 = new com.yunke.helper.dialog.RestartAppDialog(this.a, 3);
            com.jeremyliao.liveeventbus.LiveEventBus.get("ACTION_RESTART_DIALOG_SHOWN").post(Boolean.TRUE);
            v2_1.setRestartListener(new com.yunke.helper.ui.home.MainActivity$setupRestartDialogReceiver$1$onReceive$1(this.a));
            new com.lxj.xpopup.XPopup$Builder(this.a).V(1).r(v2_1).P();
        }
        return;
    }
}
