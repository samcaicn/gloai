package com.yunke.module_auxiliary.speech.niu;
 class NiuAuth$2 extends java.lang.Thread {
    final synthetic com.yunke.module_auxiliary.speech.token.AccessToken val$token;

    public NiuAuth$2(com.yunke.module_auxiliary.speech.token.AccessToken p1)
    {
        this.val$token = p1;
        return;
    }

    public void run()
    {
        try {
            this.val$token.apply();
        } catch (java.io.IOException v0_1) {
            v0_1.printStackTrace();
        }
        return;
    }
}
