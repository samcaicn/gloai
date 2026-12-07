package com.yunke.enterprise.service.common;
public abstract class Singleton {
    private volatile Object mInstance;

    public Singleton()
    {
        return;
    }

    protected abstract Object create();

    public final Object get()
    {
        if (this.mInstance == null) {
            try {
                if (this.mInstance == null) {
                    this.mInstance = this.create();
                }
            } catch (Object v0_3) {
                throw v0_3;
            }
        }
        return this.mInstance;
    }
}
