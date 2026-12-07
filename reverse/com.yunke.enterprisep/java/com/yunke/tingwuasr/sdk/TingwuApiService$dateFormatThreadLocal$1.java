package com.yunke.tingwuasr.sdk;
public final class TingwuApiService$dateFormatThreadLocal$1 extends java.lang.ThreadLocal {

    public TingwuApiService$dateFormatThreadLocal$1()
    {
        return;
    }

    public bridge synthetic Object initialValue()
    {
        return this.initialValue();
    }

    public java.text.SimpleDateFormat initialValue()
    {
        java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'", java.util.Locale.US);
        v0_1.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return v0_1;
    }
}
