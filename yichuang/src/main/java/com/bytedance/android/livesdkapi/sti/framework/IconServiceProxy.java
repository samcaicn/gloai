package com.bytedance.android.livesdkapi.sti.framework;

import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: IconServiceProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J)\u0010%\u001a\u0002H&\"\f\b\u0001\u0010&*\u00020\u0017*\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H&0)H\u0016¢\u0006\u0002\u0010*J \u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0016J\u0010\u00102\u001a\u0002032\u0006\u0010-\u001a\u00020.H\u0016J\u0015\u00104\u001a\u00020#2\u0006\u00105\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00106J\b\u00107\u001a\u00020#H\u0016J3\u00108\u001a\u0002H9\"\u0004\b\u0001\u001092\u001d\u0010:\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u0002H90;¢\u0006\u0002\b<H\u0082\b¢\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020#2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003JP\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00018\u00002\b\u0010C\u001a\u0004\u0018\u00010\n2%\u0010D\u001a!\u0012\u0013\u0012\u00110\n¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(G\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010;H\u0016¢\u0006\u0002\u0010IJ\f\u0010J\u001a\u00020K*\u00020LH\u0016J\f\u0010M\u001a\u00020K*\u00020LH\u0016J\f\u0010N\u001a\u00020K*\u00020LH\u0016J\f\u0010O\u001a\u00020K*\u00020LH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR.\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006P"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/IconServiceProxy;", "STATE", "", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconService;", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "countDownMs", "", "getCountDownMs", "()Ljava/lang/Long;", "countDownObservable", "Lio/reactivex/Observable;", "getCountDownObservable", "()Lio/reactivex/Observable;", "countDownSec", "getCountDownSec", "currentState", "getCurrentState", "()Ljava/lang/Object;", "currentView", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "getCurrentView", "()Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "dataContext", "Landroidx/lifecycle/ViewModel;", "getDataContext", "()Landroid/arch/lifecycle/ViewModel;", "<set-?>", "serviceImpl", "getServiceImpl", "()Lcom/bytedance/android/livesdkapi/sti/framework/IIconService;", "activateIcon", "", "clearCountDown", "createIconTemplate", "T", "Lcom/bytedance/android/livesdkapi/sti/framework/Instantiable;", "templateClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "imageViewOf", "Landroid/widget/ImageView;", "resId", "", "widthDp", "", "heightDp", "inflateEntryView", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "moveToState", "state", "(Ljava/lang/Object;)V", "performClick", "proxy", "R", "thisScope", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "setServiceImpl", "impl", "startCountDown", "milliseconds", "nextState", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "transformer", "Lkotlin/ParameterName;", "name", "sec", "", "(JLjava/lang/Object;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "bindModel", "", "Lio/reactivex/disposables/Disposable;", "bindState", "unbindModel", "unbindState", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class IconServiceProxy<STATE> implements IIconService<STATE> {
    private IIconService<STATE> serviceImpl;

    public final IIconService<STATE> getServiceImpl() {
        return this.serviceImpl;
    }

    public final void setServiceImpl(IIconService<STATE> impl) {
        IIconService<STATE> iIconService = (IIconService) ZeusTransformUtils.wrapperContextForParams(impl, IIconService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iIconService, "impl");
        this.serviceImpl = iIconService;
    }

    private final <R> R proxy(Function1<? super IIconService<STATE>, ? extends R> thisScope) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(thisScope, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return (R) function1.invoke(serviceImpl);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Context getContext() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(serviceImpl.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public ViewModel getDataContext() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.getDataContext();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public STATE getCurrentState() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.getCurrentState();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public IconTemplate getCurrentView() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.getCurrentView();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void moveToState(STATE state) {
        l.d(state, "state");
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            serviceImpl.moveToState(state);
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void activateIcon() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            serviceImpl.activateIcon();
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void performClick() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            serviceImpl.performClick();
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public ImageView imageViewOf(int resId, float widthDp, float heightDp) {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.imageViewOf(resId, widthDp, heightDp);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public IIconModel.EntryView inflateEntryView(int resId) {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.inflateEntryView(resId);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public <T extends IconTemplate & Instantiable> T createIconTemplate(Class<T> templateClass) {
        l.d(templateClass, "templateClass");
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return (T) serviceImpl.createIconTemplate(templateClass);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Observable<Long> getCountDownObservable() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.getCountDownObservable();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Long getCountDownMs() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.getCountDownMs();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Long getCountDownSec() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.getCountDownSec();
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void startCountDown(long milliseconds, STATE nextState, Long interval, Function1<? super Long, String> transformer) {
        Function1<? super Long, String> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(transformer, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            serviceImpl.startCountDown(milliseconds, nextState, interval, function1);
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void clearCountDown() {
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            serviceImpl.clearCountDown();
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean bindModel(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$bindModel");
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.bindModel(disposable2);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean bindState(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$bindState");
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.bindState(disposable2);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean unbindModel(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$unbindModel");
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.unbindModel(disposable2);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean unbindState(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$unbindState");
        IIconService<STATE> serviceImpl = getServiceImpl();
        if (serviceImpl != null) {
            return serviceImpl.unbindState(disposable2);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Implementation of IIconService is not set".toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
