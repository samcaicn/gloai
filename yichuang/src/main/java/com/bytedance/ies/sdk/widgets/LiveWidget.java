package com.bytedance.ies.sdk.widgets;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.logsdk.collect.observer.LifecycleLogObserver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class LiveWidget extends Widget implements ITrackData {
    private static final String TAG = "LiveWidget";
    private CompositeDisposable compositeDisposable;
    private com.bytedance.android.live.core.rxutils.a lifecycleTransformer;
    private LifecycleLogObserver mLifecycleLogObserver = com.bytedance.android.live.f.a_.a();
    private Animator showAnimator;
    private com.bytedance.android.live.core.rxutils.f transformer;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public boolean isIgnored() {
        return false;
    }

    public Animator startShowAnimation() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void releaseSubWidgetManager() {
        if (this.subWidgetManager != null && this.widgetCallback.a().getHost() != null) {
            this.widgetCallback.a().getChildFragmentManager().beginTransaction().remove(this.subWidgetManager).commitNowAllowingStateLoss();
        }
        this.subWidgetManager = null;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        this.compositeDisposable = compositeDisposable2;
        this.lifecycleTransformer = new com.bytedance.android.live.core.rxutils.a(compositeDisposable2);
        try {
            super.onCreate();
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.b(TAG, e);
        }
        this.showAnimator = startShowAnimation();
        LifecycleLogObserver lifecycleLogObserver = this.mLifecycleLogObserver;
        if (lifecycleLogObserver != null) {
            lifecycleLogObserver.a(this);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        try {
            super.onDestroy();
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.b(TAG, e);
        }
        this.compositeDisposable.dispose();
        this.subWidgetManager = null;
        Animator animator = this.showAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                this.showAnimator.cancel();
            }
            this.showAnimator.removeAllListeners();
            this.showAnimator = null;
        }
        LifecycleLogObserver lifecycleLogObserver = this.mLifecycleLogObserver;
        if (lifecycleLogObserver != null) {
            lifecycleLogObserver.b(this);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        try {
            super.onResume();
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.b(TAG, e);
        }
        LifecycleLogObserver lifecycleLogObserver = this.mLifecycleLogObserver;
        if (lifecycleLogObserver != null) {
            lifecycleLogObserver.c(this);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        try {
            super.onPause();
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.b(TAG, e);
        }
        LifecycleLogObserver lifecycleLogObserver = this.mLifecycleLogObserver;
        if (lifecycleLogObserver != null) {
            lifecycleLogObserver.d(this);
        }
    }

    @Deprecated
    public final <T> com.bytedance.android.live.core.rxutils.a<T> getAutoUnbindTransformer() {
        return this.lifecycleTransformer;
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> autoDispose() {
        return com.bytedance.android.live.core.rxutils.autodispose.d.a(this);
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> autoDisposeWithTransformer() {
        if (this.transformer == null) {
            this.transformer = new com.bytedance.android.live.core.rxutils.f();
        }
        return com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a(this, Lifecycle.Event.ON_DESTROY), this.transformer);
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> activityAutoDispose() {
        return com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this.context, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> activityAutoDisposeWithTransformer() {
        if (this.transformer == null) {
            this.transformer = new com.bytedance.android.live.core.rxutils.f();
        }
        return com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this.context, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Lifecycle.Event.ON_DESTROY), this.transformer);
    }

    public Context getContext() {
        return this.context;
    }

    public a getDataCenter() {
        return this.dataCenter;
    }

    public final <T extends View> T findViewById(int i) {
        return (T) this.contentView.findViewById(i);
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public Map<String, Object> getPropertyParams() {
        HashMap hashMap = new HashMap();
        hashMap.put("uni_key", Integer.valueOf(hashCode()));
        return hashMap;
    }
}
