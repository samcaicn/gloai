package com.oplus.content;

import android.os.IBinder;
import android.os.ServiceManager;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusBaseFeatureConfigManager implements IOplusFeatureConfigManager {
    protected String mName;
    protected IBinder mRemote;

    public OplusBaseFeatureConfigManager(String name) {
        this(ServiceManager.getService(name), name);
    }

    private OplusBaseFeatureConfigManager(IBinder remote, String name) {
        this.mRemote = remote;
        this.mName = name;
        if (this.mRemote == null) {
            Log.e(OplusBaseFeatureConfigManager.class.getSimpleName(), "remote not published yet!!!", new Throwable());
        }
    }
}
