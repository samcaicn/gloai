package com.android.ttcjpaysdk.base.mvp.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.eventbus.Observer;
import com.android.ttcjpaysdk.base.framework.BaseActivity;
import com.android.ttcjpaysdk.base.framework.CJPayActivityManager;
import com.android.ttcjpaysdk.base.mvp.mvp.BasePresenter;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpView;
import com.android.ttcjpaysdk.base.ui.SwipeToFinishView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MvpBaseActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0018\b\u0000\u0010\u0001*\u0012\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u0006\b\u0001\u0012\u00020\u00040\u00022\u00020\u00052\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0012H&J\b\u0010\u0018\u001a\u00020\u0012H&J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0014H\u0016J\b\u0010\"\u001a\u00020\u0014H&J\n\u0010#\u001a\u0004\u0018\u00010$H\u0004J\n\u0010%\u001a\u0004\u0018\u00010\u0003H$J\u0018\u0010&\u001a\u0004\u0018\u00010'2\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010)H\u0002J\u000f\u0010*\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0002\u0010+J\u0015\u0010,\u001a\u0004\u0018\u0001H-\"\u0004\b\u0001\u0010-H\u0002¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0014H\u0002J\u001d\u00101\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002030)\u0018\u000102H\u0016¢\u0006\u0002\u00104J\u0012\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u00020\u0012H\u0014J\u0010\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u000203H\u0016J\b\u0010;\u001a\u00020\u0012H\u0014J\b\u0010<\u001a\u00020\u0012H\u0016J\b\u0010=\u001a\u00020\u0012H\u0002J\b\u0010>\u001a\u00020\u0012H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/android/ttcjpaysdk/base/mvp/base/MvpBaseActivity;", "P", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpView;", "Lcom/android/ttcjpaysdk/base/framework/BaseActivity;", "()V", "disableAllClick", "", "mBasePresenter", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "mObserver", "Lcom/android/ttcjpaysdk/base/eventbus/Observer;", "mainContent", "Landroid/widget/FrameLayout;", "rootLinearLayout", "Landroid/widget/RelativeLayout;", "addFragment", "", "containerViewId", "", "fragment", "Landroidx/fragment/app/Fragment;", "adjustViews", "bindViews", "disablePageClickEvent", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "enableSwipeBack", "finish", "getContext", "Landroid/content/Context;", "getLayout", "getLayoutId", "getLayoutRootView", "Landroid/view/View;", "getModel", "getParameterizedType", "Ljava/lang/reflect/ParameterizedType;", "clazz", "Ljava/lang/Class;", "getPresenter", "()Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "initPresenter", "T", "()Ljava/lang/Object;", "initView", "layoutId", "observerableEvents", "", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "()[Ljava/lang/Class;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onEvent", NotificationCompat.CATEGORY_EVENT, "onResume", "onVisible", "registerEventBus", "unRegisterEventBus", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class MvpBaseActivity<P extends BasePresenter<? extends MvpModel, ? extends MvpView>> extends BaseActivity implements MvpView {
    private HashMap _$_findViewCache;
    private boolean disableAllClick;
    private P mBasePresenter;
    private Observer mObserver;
    private FrameLayout mainContent;
    private RelativeLayout rootLinearLayout;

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public abstract void adjustViews();

    public abstract void bindViews();

    public abstract int getLayoutId();

    public abstract MvpModel getModel();

    public Class<? extends BaseEvent>[] observerableEvents() {
        return null;
    }

    public void onEvent(BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
    }

    public void onVisible() {
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CJPayActivityManager.INSTANCE.addActivity((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
        registerEventBus();
        P p = (P) ZeusTransformUtils.preCheckCast(initPresenter(), BasePresenter.class, "com.byted.broadcast.lite");
        this.mBasePresenter = p;
        if (p != null) {
            p.attachView(getModel(), (MvpView) ZeusTransformUtils.preCheckCast(this, MvpView.class, "com.byted.broadcast.lite"));
        }
        initView(getLayoutId());
        bindViews();
        adjustViews();
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity
    public int getLayout() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_mvp_base_activity, "layout", "cj_pay_mvp_base_activity");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.mvp.MvpView
    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite");
    }

    public final P getPresenter() {
        return this.mBasePresenter;
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        unRegisterEventBus();
        P p = this.mBasePresenter;
        if (p != null) {
            if (p != null) {
                p.detachView();
            }
            this.mBasePresenter = (P) ZeusTransformUtils.preCheckCast((Object) null, BasePresenter.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayActivityManager.INSTANCE.currentActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == ((MvpBaseActivity) ZeusTransformUtils.preCheckCast(this, MvpBaseActivity.class, "com.byted.broadcast.lite"))) {
            onVisible();
        }
    }

    public void finish() {
        super.finish();
        CJPayActivityManager.INSTANCE.removeActivity((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
    }

    private final ParameterizedType getParameterizedType(Class<?> clazz) {
        Type genericSuperclass;
        if (clazz == null || (genericSuperclass = clazz.getGenericSuperclass()) == null) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(genericSuperclass, ParameterizedType.class) ? genericSuperclass : null, ParameterizedType.class, "com.byted.broadcast.lite");
        return parameterizedType != null ? parameterizedType : getParameterizedType(clazz.getSuperclass());
    }

    private final <T> T initPresenter() {
        try {
            ParameterizedType parameterizedType = getParameterizedType(getClass());
            if (parameterizedType == null) {
                return null;
            }
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (ZeusTransformUtils.instanceOf(type, Class.class)) {
                return (T) ((Class) ZeusTransformUtils.preCheckCast(type, Class.class, "com.byted.broadcast.lite")).newInstance();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final void registerEventBus() {
        this.mObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer(this) { // from class: com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity$registerEventBus$1
            final /* synthetic */ MvpBaseActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (MvpBaseActivity) ZeusTransformUtils.wrapperContextForParams(this, MvpBaseActivity.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.base.eventbus.Observer
            public void onEvent(BaseEvent event) {
                l.d(event, NotificationCompat.CATEGORY_EVENT);
                this.this$0.onEvent(event);
            }

            @Override // com.android.ttcjpaysdk.base.eventbus.Observer
            public Class<? extends BaseEvent>[] listEvents() {
                Class<? extends BaseEvent>[] observerableEvents = this.this$0.observerableEvents();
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

    private final void initView(int layoutId) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.root_linearLayout, "id", "root_linearLayout"));
        l.b(findViewById, "findViewById(R.id.root_linearLayout)");
        this.rootLinearLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.base_main_content, "id", "base_main_content"));
        l.b(findViewById2, "findViewById(R.id.base_main_content)");
        this.mainContent = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById2, FrameLayout.class, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), layoutId, (ViewGroup) null, "com.byted.broadcast.lite");
        FrameLayout frameLayout = this.mainContent;
        if (frameLayout == null) {
            l.c("mainContent");
        }
        if (frameLayout != null) {
            frameLayout.addView(inflate);
        }
    }

    public final View getLayoutRootView() {
        RelativeLayout relativeLayout = this.rootLinearLayout;
        if (relativeLayout == null) {
            l.c("rootLinearLayout");
        }
        return (View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite");
    }

    public final void addFragment(int containerViewId, Fragment fragment) {
        l.d(fragment, "fragment");
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(containerViewId, fragment);
        beginTransaction.commitAllowingStateLoss();
    }

    public void enableSwipeBack() {
        this.mSwipeToFinishView = new SwipeToFinishView((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
        this.mSwipeToFinishView.setBackgroundColor("#00000000");
        setCJPaySwipeToFinishView(this.mSwipeToFinishView);
    }

    public final BaseActivity disablePageClickEvent(boolean disableAllClick) {
        this.disableAllClick = disableAllClick;
        return (BaseActivity) ZeusTransformUtils.preCheckCast(this, BaseActivity.class, "com.byted.broadcast.lite");
    }

    public boolean dispatchTouchEvent(MotionEvent ev) {
        boolean z = this.disableAllClick;
        return !z ? super.dispatchTouchEvent(ev) : z;
    }
}
