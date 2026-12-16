package cn.teddymobile.free.anteater.resources;

import android.os.IBinder;
import cn.teddymobile.free.anteater.resources.RuleResourcesServer;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RuleServerCallback implements IBinder.DeathRecipient {
    private final Map<String, RuleServerCallback> mCache;
    private RuleResourcesServer.QueryCallback mCallback = null;

    public RuleServerCallback(Map<String, RuleServerCallback> cache) {
        this.mCache = cache;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        setCallback(null);
    }

    public void setCallback(RuleResourcesServer.QueryCallback callback) {
        if (this.mCallback != null) {
            this.mCallback.unlinkBinderToDeath(this);
        }
        this.mCallback = callback;
        if (this.mCallback != null) {
            this.mCallback.linkBinderToDeath(this);
            return;
        }
        synchronized (this.mCache) {
            this.mCache.remove(this);
        }
    }

    public RuleResourcesServer.QueryCallback getCallback() {
        return this.mCallback;
    }
}
