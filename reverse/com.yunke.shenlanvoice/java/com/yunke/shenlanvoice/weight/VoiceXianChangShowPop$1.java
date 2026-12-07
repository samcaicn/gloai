package com.yunke.shenlanvoice.weight;
 class VoiceXianChangShowPop$1 implements android.app.Application$ActivityLifecycleCallbacks {
    final synthetic com.yunke.shenlanvoice.weight.VoiceXianChangShowPop this$0;

    VoiceXianChangShowPop$1(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onActivityCreated(android.app.Activity p1, android.os.Bundle p2)
    {
        return;
    }

    public void onActivityDestroyed(android.app.Activity p2)
    {
        if (p2 == this.this$0.getContext()) {
            com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$000(this.this$0);
            p2.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
        return;
    }

    public void onActivityPaused(android.app.Activity p1)
    {
        return;
    }

    public void onActivityResumed(android.app.Activity p1)
    {
        return;
    }

    public void onActivitySaveInstanceState(android.app.Activity p1, android.os.Bundle p2)
    {
        return;
    }

    public void onActivityStarted(android.app.Activity p1)
    {
        return;
    }

    public void onActivityStopped(android.app.Activity p1)
    {
        return;
    }
}
