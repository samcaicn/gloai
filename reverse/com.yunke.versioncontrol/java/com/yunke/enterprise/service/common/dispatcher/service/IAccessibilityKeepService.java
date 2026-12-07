package com.yunke.enterprise.service.common.dispatcher.service;
public interface IAccessibilityKeepService implements com.yunke.enterprise.service.common.dispatcher.Dispatcher {

    public abstract void addKeepList(java.util.List p0);

    public java.util.List getKeepPackages()
    {
        return new java.util.ArrayList();
    }

    public abstract void removeKeepList(java.util.List p0);
}
