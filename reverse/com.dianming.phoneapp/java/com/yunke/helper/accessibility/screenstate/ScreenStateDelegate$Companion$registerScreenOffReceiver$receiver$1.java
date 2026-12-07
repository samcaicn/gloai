package com.yunke.helper.accessibility.screenstate;
public final class ScreenStateDelegate$Companion$registerScreenOffReceiver$receiver$1 extends android.content.BroadcastReceiver {

    ScreenStateDelegate$Companion$registerScreenOffReceiver$receiver$1()
    {
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        com.yunke.util.j.d("AssistReply [Screen] [SCREEN_OFF]");
        com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.d().tryEmit(com.yunke.helper.accessibility.screenstate.ScreenStateEvent$ScreenOff.b);
        return;
    }
}
