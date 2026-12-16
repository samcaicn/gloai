package com.android.ttcjpaysdk.base.mvp.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.eventbus.Observer;
import com.android.ttcjpaysdk.base.framework.BaseFragment;
import com.android.ttcjpaysdk.base.mvp.mvp.BasePresenter;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: MvpBaseFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0018\b\u0000\u0010\u0001*\u0012\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u0006\b\u0001\u0012\u00020\u00040\u00022\u00020\u00052\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H$J\u000f\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u0004\u0018\u0001H\u0011\"\u0004\b\u0001\u0010\u0011H\u0002¢\u0006\u0002\u0010\u0012J\u001d\u0010\u0013\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0019H\u0016J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0016H\u0016J\b\u0010'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006)"}, d2 = {"Lcom/android/ttcjpaysdk/base/mvp/base/MvpBaseFragment;", "P", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpView;", "Lcom/android/ttcjpaysdk/base/framework/BaseFragment;", "()V", "mObserver", "Lcom/android/ttcjpaysdk/base/eventbus/Observer;", "mPresenter", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "getContext", "Landroid/content/Context;", "getModel", "getPresenter", "()Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "initPresenter", "T", "()Ljava/lang/Object;", "observerableEvents", "", "Ljava/lang/Class;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "()[Ljava/lang/Class;", "onAttach", "", "activity", "Landroid/app/Activity;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onEvent", NotificationCompat.CATEGORY_EVENT, "registerEventBus", "unRegisterEventBus", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class MvpBaseFragment<P extends BasePresenter<? extends MvpModel, ? extends MvpView>> extends BaseFragment implements MvpView {
    private HashMap _$_findViewCache;
    private Observer mObserver;
    private P mPresenter;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public abstract MvpModel getModel();

    public Class<? extends BaseEvent>[] observerableEvents() {
        return null;
    }

    public void onEvent(BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // androidx.fragment.app.Fragment, com.android.ttcjpaysdk.base.mvp.mvp.MvpView
    public Context getContext() {
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            return (Context) ZeusTransformUtils.preCheckCast(fragmentActivity, Context.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type android.content.Context");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        registerEventBus();
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        super.onAttach(activity2);
        P p = (P) ZeusTransformUtils.preCheckCast(initPresenter(), BasePresenter.class, "com.byted.broadcast.lite");
        this.mPresenter = p;
        if (p != null) {
            if (p == null) {
                l.a();
            }
            p.attachView(getModel(), (MvpView) ZeusTransformUtils.preCheckCast(this, MvpView.class, "com.byted.broadcast.lite"));
        }
    }

    public final P getPresenter() {
        return this.mPresenter;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        P p = this.mPresenter;
        if (p != null) {
            if (p == null) {
                l.a();
            }
            p.detachView();
            this.mPresenter = (P) ZeusTransformUtils.preCheckCast((Object) null, BasePresenter.class, "com.byted.broadcast.lite");
        }
        unRegisterEventBus();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final <T> T initPresenter() {
        Type genericSuperclass;
        try {
            genericSuperclass = getClass().getGenericSuperclass();
        } catch (Exception unused) {
        }
        if (genericSuperclass == null || !ZeusTransformUtils.instanceOf(genericSuperclass, ParameterizedType.class)) {
            return null;
        }
        Type type = ((ParameterizedType) ZeusTransformUtils.preCheckCast(genericSuperclass, ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments()[0];
        if (type == null) {
            throw new u("null cannot be cast to non-null type java.lang.Class<T>");
        }
        Class cls = (Class) ZeusTransformUtils.preCheckCast(type, Class.class, "com.byted.broadcast.lite");
        if (cls != null) {
            return (T) cls.newInstance();
        }
        return null;
    }

    private final void registerEventBus() {
        this.mObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer() { // from class: com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment$registerEventBus$1
            @Override // com.android.ttcjpaysdk.base.eventbus.Observer
            public void onEvent(BaseEvent event) {
                l.d(event, NotificationCompat.CATEGORY_EVENT);
                MvpBaseFragment.this.onEvent(event);
            }

            @Override // com.android.ttcjpaysdk.base.eventbus.Observer
            public Class<? extends BaseEvent>[] listEvents() {
                Class<? extends BaseEvent>[] observerableEvents = MvpBaseFragment.this.observerableEvents();
                if (observerableEvents == null) {
                    l.a();
                }
                return observerableEvents;
            }
        }, Observer.class, "com.byted.broadcast.lite");
        Class<? extends BaseEvent>[] observerableEvents = observerableEvents();
        if (observerableEvents != null) {
            if (!(observerableEvents.length == 0)) {
                EventManager eventManager = EventManager.INSTANCE;
                Observer observer = this.mObserver;
                if (observer == null) {
                    l.c("mObserver");
                }
                eventManager.register(observer);
            }
        }
    }

    private final void unRegisterEventBus() {
        Class<? extends BaseEvent>[] observerableEvents = observerableEvents();
        if (observerableEvents != null) {
            if (!(observerableEvents.length == 0)) {
                EventManager eventManager = EventManager.INSTANCE;
                Observer observer = this.mObserver;
                if (observer == null) {
                    l.c("mObserver");
                }
                eventManager.unregister(observer);
            }
        }
    }
}
