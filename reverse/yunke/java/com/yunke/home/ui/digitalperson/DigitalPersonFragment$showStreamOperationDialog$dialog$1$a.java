package com.yunke.home.ui.digitalperson;
public abstract synthetic class DigitalPersonFragment$showStreamOperationDialog$dialog$1$a {
    public static final synthetic int[] a;

    static DigitalPersonFragment$showStreamOperationDialog$dialog$1$a()
    {
        int[] v0_2 = new int[com.yunke.home.model.response.DigitalPersonAction.values().length];
        com.yunke.home.model.response.DigitalPersonAction.START_MERGE.ordinal()[int v1_6] = 1;
        com.yunke.home.model.response.DigitalPersonAction.START_PUSH.ordinal()[int v1_0] = 2;
        com.yunke.home.model.response.DigitalPersonAction.STOP_LIVE.ordinal()[int v1_2] = 3;
        try {
            com.yunke.home.model.response.DigitalPersonAction.CANCEL_MERGE.ordinal()[int v1_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.digitalperson.DigitalPersonFragment$showStreamOperationDialog$dialog$1$a.a = v0_2;
        return;
    }
}
