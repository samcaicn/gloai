package com.yunke.enterprise.service.common;
public abstract class Singleton {
    private volatile Object mInstance;

    public Singleton()
    {
        return;
    }

    public abstract Object create();

    public final Object get()
    {
        if (this.mInstance == null) {
            if (this.mInstance == null) {
                this.mInstance = this.create();
            }
        }
        return this.mInstance;
    }
}
