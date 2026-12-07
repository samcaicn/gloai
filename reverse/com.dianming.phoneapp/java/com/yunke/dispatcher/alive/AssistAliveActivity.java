package com.yunke.dispatcher.alive;
public class AssistAliveActivity extends android.app.Activity {
    private static final String TAG = "AssistAliveActivity";

    public AssistAliveActivity()
    {
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.dispatcher.api.AssistLog.info("AssistAliveActivity", "onCreate");
        this.finish();
        return;
    }
}
