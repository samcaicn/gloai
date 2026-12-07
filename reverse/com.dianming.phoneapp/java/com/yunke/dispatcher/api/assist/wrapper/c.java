package com.yunke.dispatcher.api.assist.wrapper;
public final synthetic class c implements com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener {
    public final synthetic com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync a;

    public synthetic c(com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync p1)
    {
        this.a = p1;
        return;
    }

    public final void onGetData(Object p2)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$TaskSync.a(this.a, p2);
        return;
    }
}
