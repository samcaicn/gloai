package com.bytedance.android.livesdkapi.room.handler.viewinterface.sti;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.l;

/* compiled from: IExternalIconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0007H\u0004J)\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00018\u00002\u0006\u00103\u001a\u00028\u00002\b\u00104\u001a\u0004\u0018\u000105H&¢\u0006\u0002\u00106J\b\u0010\t\u001a\u00020\u0007H\u0004J!\u00107\u001a\u0004\u0018\u00010 2\u0006\u0010%\u001a\u00028\u00002\b\u00102\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u00108J\u0017\u00109\u001a\u0004\u0018\u0001052\u0006\u0010%\u001a\u00028\u0000H&¢\u0006\u0002\u0010:J\u0014\u0010\u001a\u001a\u0004\u0018\u00010 2\b\b\u0001\u0010\u001f\u001a\u00020\u001cH\u0004J\u0097\u0002\u0010;\u001a\u00020\u00072\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b2+\u0010$\u001a'\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00070\u001bj\b\u0012\u0004\u0012\u00028\u0000`&2%\u0010\u001a\u001a!\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001bj\u0002`!2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`-2\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00062\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062O\u0010'\u001aK\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000b\u0012#\u0012!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b()\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00070(j\b\u0012\u0004\u0012\u00028\u0000`+J\u0015\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010<J\b\u0010=\u001a\u00020\u0007H&J\b\u0010>\u001a\u00020\u0007H\u0016J\b\u0010?\u001a\u00020\u0007H\u0016J\u0018\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0016JR\u0010'\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u000b2\n\b\u0002\u0010F\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010G\u001a\u00020\u000b2%\u0010H\u001a!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b()\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010\u001bH\u0004¢\u0006\u0002\u0010IR\u0018\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00108DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R-\u0010\u001a\u001a!\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001bj\u0002`!X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0019R3\u0010$\u001a'\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00070\u001bj\b\u0012\u0004\u0012\u00028\u0000`&X\u0082.¢\u0006\u0002\n\u0000RW\u0010'\u001aK\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000b\u0012#\u0012!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b()\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00070(j\b\u0012\u0004\u0012\u00028\u0000`+X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`-X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010.\u001a\u00020\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u0006J"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconModel;", "STATE", "", "Lio/reactivex/disposables/Disposable;", "()V", "activateIcon", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/ActivateIcon;", "clearCountDown", "countDownMs", "", "getCountDownMs", "()Ljava/lang/Long;", "countDownMsGetter", "countDownObservable", "Lio/reactivex/Observable;", "getCountDownObservable", "()Lio/reactivex/Observable;", "countDownObservableGetter", "countDownSec", "getCountDownSec", "countDownSecGetter", "currentState", "getCurrentState", "()Ljava/lang/Object;", "inflateEntryView", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "resId", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalEntryView;", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/InflateEntryView;", "initialState", "getInitialState", "moveToState", "state", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/MoveToState;", "startCountDown", "Lkotlin/Function4;", "sec", "", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/StartCountDown;", "stateGetter", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/StateGetter;", "typeId", "getTypeId", "()I", "applyState", "prevState", "curState", "icon", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconTemplate;", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconTemplate;)V", "getEntryViewForState", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalEntryView;", "getViewForState", "(Ljava/lang/Object;)Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalIconTemplate;", "injectCallStub", "(Ljava/lang/Object;)V", "onClick", "onCreate", "onDestroy", "onEntryEvent", "entryView", "Landroid/view/View;", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/sti/IExternalEntryEvent;", "milliseconds", "nextState", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "transformer", "(JLjava/lang/Object;JLkotlin/jvm/functions/Function1;)V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class IExternalIconModel<STATE> implements Disposable {
    private Function0<ab> activateIcon;
    private Function0<ab> clearCountDown;
    private Function0<Long> countDownMsGetter;
    private Function0<? extends Observable<Long>> countDownObservableGetter;
    private Function0<Long> countDownSecGetter;
    private Function1<? super Integer, IExternalEntryView> inflateEntryView;
    private Function1<? super STATE, ab> moveToState;
    private Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, ab> startCountDown;
    private Function0<? extends STATE> stateGetter;

    public abstract void applyState(STATE prevState, STATE curState, IExternalIconTemplate icon);

    public abstract IExternalEntryView getEntryViewForState(STATE state, STATE prevState);

    public abstract STATE getInitialState();

    public abstract int getTypeId();

    public abstract IExternalIconTemplate getViewForState(STATE state);

    public abstract void onClick();

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onEntryEvent(View entryView, IExternalEntryEvent event) {
        l.d(entryView, "entryView");
        l.d(event, Api.KEY_V1);
    }

    public final STATE getCurrentState() {
        Function0<? extends STATE> function0 = this.stateGetter;
        if (function0 == null) {
            l.c("stateGetter");
        }
        return (STATE) function0.invoke();
    }

    public final Long getCountDownSec() {
        Function0<Long> function0 = this.countDownSecGetter;
        if (function0 == null) {
            l.c("countDownSecGetter");
        }
        return (Long) ZeusTransformUtils.preCheckCast(function0.invoke(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Long getCountDownMs() {
        Function0<Long> function0 = this.countDownMsGetter;
        if (function0 == null) {
            l.c("countDownMsGetter");
        }
        return (Long) ZeusTransformUtils.preCheckCast(function0.invoke(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Observable<Long> getCountDownObservable() {
        Function0<? extends Observable<Long>> function0 = this.countDownObservableGetter;
        if (function0 == null) {
            l.c("countDownObservableGetter");
        }
        return (Observable) ZeusTransformUtils.preCheckCast(function0.invoke(), Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void moveToState(STATE state) {
        l.d(state, "state");
        Function1<? super STATE, ab> function1 = this.moveToState;
        if (function1 == null) {
            l.c("moveToState");
        }
        function1.invoke(state);
    }

    public final void activateIcon() {
        Function0<ab> function0 = this.activateIcon;
        if (function0 == null) {
            l.c("activateIcon");
        }
        function0.invoke();
    }

    public final IExternalEntryView inflateEntryView(int resId) {
        Function1<? super Integer, IExternalEntryView> function1 = this.inflateEntryView;
        if (function1 == null) {
            l.c("inflateEntryView");
        }
        return (IExternalEntryView) ZeusTransformUtils.preCheckCast(function1.invoke(Integer.valueOf(resId)), IExternalEntryView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void clearCountDown() {
        Function0<ab> function0 = this.clearCountDown;
        if (function0 == null) {
            l.c("clearCountDown");
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void startCountDown$default(IExternalIconModel iExternalIconModel, long j, Object obj, long j2, Function1 function1, int i, Object obj2) {
        Function1<? super Long, String> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCountDown");
        }
        STATE state = obj;
        if ((i & 2) != 0) {
            state = null;
        }
        STATE state2 = state;
        if ((i & 4) != 0) {
            j2 = 500;
        }
        iExternalIconModel.startCountDown(j, state2, j2, function12);
    }

    public final void startCountDown(long milliseconds, STATE nextState, long interval, Function1<? super Long, String> transformer) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(transformer, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, ab> function4 = this.startCountDown;
        if (function4 == null) {
            l.c("startCountDown");
        }
        function4.invoke(Long.valueOf(milliseconds), nextState, Long.valueOf(interval), function1);
    }

    public final void injectCallStub(Function0<ab> activateIcon, Function1<? super STATE, ab> moveToState, Function1<? super Integer, IExternalEntryView> inflateEntryView, Function0<? extends STATE> stateGetter, Function0<Long> countDownSecGetter, Function0<Long> countDownMsGetter, Function0<? extends Observable<Long>> countDownObservableGetter, Function0<ab> clearCountDown, Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, ab> startCountDown) {
        Function0<ab> function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(activateIcon, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1<? super STATE, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(moveToState, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1<? super Integer, IExternalEntryView> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(inflateEntryView, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<? extends STATE> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(stateGetter, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<Long> function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(countDownSecGetter, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<Long> function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(countDownMsGetter, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<? extends Observable<Long>> function05 = (Function0) ZeusTransformUtils.wrapperContextForParams(countDownObservableGetter, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<ab> function06 = (Function0) ZeusTransformUtils.wrapperContextForParams(clearCountDown, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, ab> function4 = (Function4) ZeusTransformUtils.wrapperContextForParams(startCountDown, Function4.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function0, "activateIcon");
        l.d(function1, "moveToState");
        l.d(function12, "inflateEntryView");
        l.d(function02, "stateGetter");
        l.d(function03, "countDownSecGetter");
        l.d(function04, "countDownMsGetter");
        l.d(function05, "countDownObservableGetter");
        l.d(function06, "clearCountDown");
        l.d(function4, "startCountDown");
        this.activateIcon = function0;
        this.moveToState = function1;
        this.inflateEntryView = function12;
        this.stateGetter = function02;
        this.countDownSecGetter = function03;
        this.countDownMsGetter = function04;
        this.countDownObservableGetter = function05;
        this.clearCountDown = function06;
        this.startCountDown = function4;
    }
}
