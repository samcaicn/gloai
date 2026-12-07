package com.yunke.auxiliary.speech.niu;
 class NiuAuth$3 extends java.lang.Thread {
    final synthetic com.yunke.auxiliary.speech.token.AccessToken val$token;

    NiuAuth$3(com.yunke.auxiliary.speech.token.AccessToken p1)
    {
        this.val$token = p1;
        return;
    }

    public void run()
    {
        try {
            this.val$token.apply();
            return;
        } catch (java.io.IOException v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }
}
