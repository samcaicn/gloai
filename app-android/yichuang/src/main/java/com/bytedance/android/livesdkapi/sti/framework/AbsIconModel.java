package com.bytedance.android.livesdkapi.sti.framework;

import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: AbsIconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB%\b\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\u0010\u000bJ\t\u0010/\u001a\u000200H\u0096\u0001J\t\u00101\u001a\u000200H\u0096\u0001J*\u00102\u001a\u0002H3\"\f\b\u0001\u00103*\u00020\u001e*\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u0002H306H\u0096\u0001¢\u0006\u0002\u00107J#\u00108\u001a\u0002092\b\b\u0001\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<H\u0097\u0001J\u0013\u0010>\u001a\u00020?2\b\b\u0001\u0010:\u001a\u00020\u0007H\u0096\u0001J\u0016\u0010@\u001a\u0002002\u0006\u0010A\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010BJ\b\u0010C\u001a\u000200H&J\u0014\u0010C\u001a\u0002002\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004J\t\u0010E\u001a\u000200H\u0096\u0001J\u0006\u0010F\u001a\u000200JW\u0010G\u001a\u0002002\u0006\u0010H\u001a\u00020\u00112\n\b\u0002\u0010I\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00112'\b\u0002\u0010K\u001a!\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(O\u0012\u0006\u0012\u0004\u0018\u00010P\u0018\u00010LH\u0096\u0001¢\u0006\u0002\u0010QJ\r\u0010R\u001a\u00020S*\u00020TH\u0096\u0001J\r\u0010U\u001a\u00020S*\u00020TH\u0096\u0001J\r\u0010V\u001a\u00020S*\u00020TH\u0096\u0001J\r\u0010W\u001a\u00020S*\u00020TH\u0096\u0001R\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0012\u0010\u001a\u001a\u00028\u0000X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u00020\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0016\u0010\u0005\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010+\u001a\u0004\b*\u0010\u001cR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'¨\u0006X"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/AbsIconModel;", "STATE", "", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconService;", "initialState", "typeId", "", "(Ljava/lang/Object;I)V", "proxy", "Lcom/bytedance/android/livesdkapi/sti/framework/IconServiceProxy;", "(Ljava/lang/Object;ILcom/bytedance/android/livesdkapi/sti/framework/IconServiceProxy;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "countDownMs", "", "getCountDownMs", "()Ljava/lang/Long;", "countDownObservable", "Lio/reactivex/Observable;", "getCountDownObservable", "()Lio/reactivex/Observable;", "countDownSec", "getCountDownSec", "currentState", "getCurrentState", "()Ljava/lang/Object;", "currentView", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "getCurrentView", "()Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "dataContext", "Landroidx/lifecycle/ViewModel;", "getDataContext", "()Landroid/arch/lifecycle/ViewModel;", "iconHeight", "getIconHeight", "()I", "iconWidth", "getIconWidth", "getInitialState", "Ljava/lang/Object;", "getProxy", "()Lcom/bytedance/android/livesdkapi/sti/framework/IconServiceProxy;", "getTypeId", "activateIcon", "", "clearCountDown", "createIconTemplate", "T", "Lcom/bytedance/android/livesdkapi/sti/framework/Instantiable;", "templateClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "imageViewOf", "Landroid/widget/ImageView;", "resId", "widthDp", "", "heightDp", "inflateEntryView", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "moveToState", "state", "(Ljava/lang/Object;)V", "onCreate", "service", "performClick", "requestDispose", "startCountDown", "milliseconds", "nextState", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "transformer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sec", "", "(JLjava/lang/Object;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "bindModel", "", "Lio/reactivex/disposables/Disposable;", "bindState", "unbindModel", "unbindState", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsIconModel<STATE> implements IIconModel<STATE>, IIconService<STATE> {
    private final STATE initialState;
    private final IconServiceProxy<STATE> proxy;
    private final int typeId;

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void activateIcon() {
        this.proxy.activateIcon();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean bindModel(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$bindModel");
        return this.proxy.bindModel(disposable2);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean bindState(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$bindState");
        return this.proxy.bindState(disposable2);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void clearCountDown() {
        this.proxy.clearCountDown();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public <T extends IconTemplate & Instantiable> T createIconTemplate(Class<T> templateClass) {
        l.d(templateClass, "templateClass");
        return (T) this.proxy.createIconTemplate(templateClass);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.proxy.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Long getCountDownMs() {
        return this.proxy.getCountDownMs();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Observable<Long> getCountDownObservable() {
        return this.proxy.getCountDownObservable();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public Long getCountDownSec() {
        return this.proxy.getCountDownSec();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public STATE getCurrentState() {
        return this.proxy.getCurrentState();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public IconTemplate getCurrentView() {
        return this.proxy.getCurrentView();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public ViewModel getDataContext() {
        return this.proxy.getDataContext();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    @Deprecated(message = "计划删除，请勿新增使用")
    public ImageView imageViewOf(int resId, float widthDp, float heightDp) {
        return this.proxy.imageViewOf(resId, widthDp, heightDp);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public IIconModel.EntryView inflateEntryView(int resId) {
        return this.proxy.inflateEntryView(resId);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void moveToState(STATE state) {
        l.d(state, "state");
        this.proxy.moveToState(state);
    }

    public abstract void onCreate();

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void performClick() {
        this.proxy.performClick();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public void startCountDown(long milliseconds, STATE nextState, Long interval, Function1<? super Long, String> transformer) {
        this.proxy.startCountDown(milliseconds, nextState, interval, (Function1) ZeusTransformUtils.wrapperContextForParams(transformer, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean unbindModel(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$unbindModel");
        return this.proxy.unbindModel(disposable2);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconService
    public boolean unbindState(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(disposable2, "$this$unbindState");
        return this.proxy.unbindState(disposable2);
    }

    private AbsIconModel(STATE state, int i, IconServiceProxy<STATE> iconServiceProxy) {
        this.initialState = state;
        this.typeId = i;
        this.proxy = iconServiceProxy;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onAppear() {
        IIconModel.DefaultImpls.onAppear(this);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onDestroy() {
        IIconModel.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onEntryEvent(IIconModel.EntryView entryView, IIconModel.EntryEvent entryEvent) {
        l.d(entryView, "entryView");
        l.d(entryEvent, Api.KEY_V1);
        IIconModel.DefaultImpls.onEntryEvent(this, entryView, entryEvent);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IShortTouchLifeCycle
    public void onPause() {
        IIconModel.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IShortTouchLifeCycle
    public void onResume() {
        IIconModel.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public STATE getInitialState() {
        return this.initialState;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getTypeId() {
        return this.typeId;
    }

    public final IconServiceProxy<STATE> getProxy() {
        return this.proxy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsIconModel(STATE state, int i) {
        this(state, i, new IconServiceProxy());
        l.d(state, "initialState");
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getIconWidth() {
        return (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 36);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getIconHeight() {
        return (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 36);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onCreate(IIconService<STATE> service) {
        IIconService<STATE> iIconService = (IIconService) ZeusTransformUtils.wrapperContextForParams(service, IIconService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iIconService, "service");
        this.proxy.setServiceImpl(iIconService);
        onCreate();
    }

    public final void requestDispose() {
        IIconService<STATE> serviceImpl = this.proxy.getServiceImpl();
        if (!ZeusTransformUtils.instanceOf(serviceImpl, Disposable.class)) {
            serviceImpl = null;
        }
        Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(serviceImpl, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
