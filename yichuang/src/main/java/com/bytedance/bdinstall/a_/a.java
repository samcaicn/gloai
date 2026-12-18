package com.bytedance.bdinstall.a_;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.a_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AppLifeCycleListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements Application.ActivityLifecycleCallbacks, b {
    private int a;
    private boolean b;
    private boolean c;
    private b.a d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.a < 0) {
            this.a = 0;
        }
        if (this.a == 0) {
            d();
        }
        this.a++;
        this.c = true;
        b.a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i = this.a - 1;
        this.a = i;
        if (i <= 0) {
            c();
        }
        if (this.a < 0) {
            this.a = 0;
        }
    }

    @Override // com.bytedance.bdinstall.a_.b
    public boolean a() {
        return this.b;
    }

    private void c() {
        this.b = false;
    }

    private void d() {
        this.b = true;
    }

    @Override // com.bytedance.bdinstall.a_.b
    public void a(b.a aVar) {
        this.d = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.bdinstall.a_.b
    public boolean b() {
        return this.c;
    }
}
