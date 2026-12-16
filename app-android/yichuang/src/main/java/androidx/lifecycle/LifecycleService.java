package androidx.lifecycle;

import android.content.Intent;
import android.os.IBinder;
import com.volcengine.zeus.service.PluginService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LifecycleService extends PluginService implements LifecycleOwner {
    private final ServiceLifecycleDispatcher mDispatcher = new ServiceLifecycleDispatcher(this);

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        this.mDispatcher.onServicePreSuperOnCreate();
        super/*android.app.Service*/.onCreate();
    }

    public IBinder onBind(Intent intent) {
        this.mDispatcher.onServicePreSuperOnBind();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStart(Intent intent, int i) {
        this.mDispatcher.onServicePreSuperOnStart();
        super/*android.app.Service*/.onStart(intent, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int onStartCommand(Intent intent, int i, int i2) {
        return super/*android.app.Service*/.onStartCommand(intent, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        this.mDispatcher.onServicePreSuperOnDestroy();
        super/*android.app.Service*/.onDestroy();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.mDispatcher.getLifecycle();
    }
}
