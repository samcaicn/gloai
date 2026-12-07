package com.yunke.enterprise.service.common.manager;
public interface PackageChangedMonitor$PackageChangedCallback {

    public abstract void onPackageInstallStateChanged(boolean p0);

    public abstract void onPackageReplaced();

    public abstract void onUserPresent(boolean p0);
}
