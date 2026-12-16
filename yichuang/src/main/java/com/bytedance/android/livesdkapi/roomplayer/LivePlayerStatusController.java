package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LivePlayerStatusController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u0014R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerStatusController;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerStatusController;", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "(Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;)V", "currentState", "Landroidx/lifecycle/MutableLiveData;", "", "currentView", "Landroid/view/View;", "firstFrameObserver", "Landroidx/lifecycle/Observer;", "", "getPlayerView", "()Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "releaseObserver", "seiObserver", "", "stateObserver", "changeLayoutParams", "", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "getCurrentStatusView", "observeLiveStatus", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "removeStatusView", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerStatusController implements ILivePlayerStatusController {
    public static final String TAG = "LivePlayerStatusController";
    private MutableLiveData<Integer> currentState;
    private View currentView;
    private final Observer<Boolean> firstFrameObserver;
    private final AbsLivePlayerView playerView;
    private final Observer<Boolean> releaseObserver;
    private final Observer<String> seiObserver;
    private final Observer<Integer> stateObserver;

    public LivePlayerStatusController(AbsLivePlayerView absLivePlayerView) {
        l.e(absLivePlayerView, "playerView");
        this.playerView = absLivePlayerView;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        ab abVar = ab.a;
        this.currentState = mutableLiveData;
        absLivePlayerView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> released;
                IRoomEventHub eventHub2;
                MutableLiveData<Boolean> firstFrame;
                IRoomEventHub eventHub3;
                MutableLiveData<String> seiUpdate;
                ILivePlayerClient client = LivePlayerStatusController.this.getPlayerView().getClient();
                if (client != null && (eventHub3 = client.getEventHub()) != null && (seiUpdate = eventHub3.getSeiUpdate()) != null) {
                    seiUpdate.removeObserver(LivePlayerStatusController.this.seiObserver);
                }
                ILivePlayerClient client2 = LivePlayerStatusController.this.getPlayerView().getClient();
                if (client2 != null && (eventHub2 = client2.getEventHub()) != null && (firstFrame = eventHub2.getFirstFrame()) != null) {
                    firstFrame.removeObserver(LivePlayerStatusController.this.firstFrameObserver);
                }
                ILivePlayerClient client3 = LivePlayerStatusController.this.getPlayerView().getClient();
                if (client3 != null && (eventHub = client3.getEventHub()) != null && (released = eventHub.getReleased()) != null) {
                    released.removeObserver(LivePlayerStatusController.this.releaseObserver);
                }
                LivePlayerStatusController.this.currentState.removeObserver(LivePlayerStatusController.this.stateObserver);
            }
        }, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.seiObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<String>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$seiObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void onChanged(final String str) {
                if (str == null) {
                    return;
                }
                Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new ObservableOnSubscribe<ab>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$seiObserver$1.1
                    public final void subscribe(ObservableEmitter<ab> observableEmitter) {
                        JSONObject optJSONObject;
                        IPlayerLogger logger;
                        IRoomEventHub eventHub;
                        MutableLiveData<Boolean> firstFrame;
                        l.e((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
                        JSONObject optJSONObject2 = new JSONObject(str).optJSONObject("heart_beat");
                        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("content")) == null) {
                            return;
                        }
                        JSONObject optJSONObject3 = optJSONObject.optJSONObject("anchor_stream_status");
                        int optInt = optJSONObject3 != null ? optJSONObject3.optInt("status", 0) : 0;
                        Integer num = (Integer) ZeusTransformUtils.preCheckCast(LivePlayerStatusController.this.currentState.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (num != null && optInt == num.intValue()) {
                            return;
                        }
                        ILivePlayerClient client = LivePlayerStatusController.this.getPlayerView().getClient();
                        if (l.a((client == null || (eventHub = client.getEventHub()) == null || (firstFrame = eventHub.getFirstFrame()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(firstFrame.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) {
                            ILivePlayerClient client2 = LivePlayerStatusController.this.getPlayerView().getClient();
                            if (client2 != null && (logger = client2.logger()) != null) {
                                ILivePlayerSpmLogger.DefaultImpls.logPlayerView$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "change state, current = " + ((Integer) ZeusTransformUtils.preCheckCast(LivePlayerStatusController.this.currentState.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + ", new = " + optInt, null, false, 6, null);
                            }
                            LivePlayerStatusController.this.currentState.postValue(Integer.valueOf(optInt));
                        }
                    }
                }, ObservableOnSubscribe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<ab>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$seiObserver$1.2
                    public final void accept(ab abVar2) {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        accept((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$seiObserver$1.3
                    public final void accept(Throwable th) {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.stateObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Integer>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$stateObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void onChanged(Integer num) {
                View view;
                View view2;
                IPlayerLogger logger;
                View view3;
                View view4;
                IPlayerLogger logger2;
                View view5;
                LivePlayerClientContext context;
                IPlayerLogger logger3;
                View view6;
                View view7;
                IPlayerLogger logger4;
                View view8;
                LivePlayerClientContext context2;
                if (num != null && num.intValue() == 1) {
                    view6 = LivePlayerStatusController.this.currentView;
                    if (view6 == null) {
                        LivePlayerStatusController livePlayerStatusController = LivePlayerStatusController.this;
                        ILivePlayerService playerService = LivePlayer.playerService();
                        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePlayerStatusController.this.getPlayerView().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.c(context3, "playerView.context");
                        ILivePlayerClient client = LivePlayerStatusController.this.getPlayerView().getClient();
                        livePlayerStatusController.currentView = playerService.getLiveStatusErrorView(context3, (client == null || (context2 = client.context()) == null) ? null : context2.getUseScene()).getView();
                        ViewGroup.LayoutParams layoutParams = LivePlayerStatusController.this.getPlayerView().getRenderView().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (marginLayoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(marginLayoutParams);
                            if (LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth() > LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight()) {
                                marginLayoutParams2.width = LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth();
                                marginLayoutParams2.height = LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight();
                            }
                            AbsLivePlayerView playerView = LivePlayerStatusController.this.getPlayerView();
                            view7 = LivePlayerStatusController.this.currentView;
                            playerView.addView(view7, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            ILivePlayerClient client2 = LivePlayerStatusController.this.getPlayerView().getClient();
                            if (client2 == null || (logger4 = client2.logger()) == null) {
                                return;
                            }
                            ILivePlayerSpmLogger iLivePlayerSpmLogger = (ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger4, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            StringBuilder sb = new StringBuilder();
                            sb.append("stream state update to : pause, view : ");
                            view8 = LivePlayerStatusController.this.currentView;
                            sb.append(view8);
                            ILivePlayerSpmLogger.DefaultImpls.logPlayerView$default(iLivePlayerSpmLogger, sb.toString(), null, false, 6, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 2) {
                    view3 = LivePlayerStatusController.this.currentView;
                    if (view3 == null) {
                        ILivePlayerClient client3 = LivePlayerStatusController.this.getPlayerView().getClient();
                        if (client3 != null && (logger3 = client3.logger()) != null) {
                            ILivePlayerSpmLogger.DefaultImpls.logPlayerView$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger3, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "stream state -> banned", null, false, 6, null);
                        }
                        LivePlayerStatusController livePlayerStatusController2 = LivePlayerStatusController.this;
                        ILivePlayerService playerService2 = LivePlayer.playerService();
                        Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePlayerStatusController.this.getPlayerView().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.c(context4, "playerView.context");
                        ILivePlayerClient client4 = LivePlayerStatusController.this.getPlayerView().getClient();
                        livePlayerStatusController2.currentView = playerService2.getLiveStatusErrorView(context4, (client4 == null || (context = client4.context()) == null) ? null : context.getUseScene()).getView();
                        ViewGroup.LayoutParams layoutParams2 = LivePlayerStatusController.this.getPlayerView().getRenderView().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? layoutParams2 : null, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (marginLayoutParams3 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(marginLayoutParams3);
                            if (LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth() > LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight()) {
                                marginLayoutParams4.width = LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth();
                                marginLayoutParams4.height = LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight();
                            }
                            AbsLivePlayerView playerView2 = LivePlayerStatusController.this.getPlayerView();
                            view4 = LivePlayerStatusController.this.currentView;
                            playerView2.addView(view4, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams4, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            ILivePlayerClient client5 = LivePlayerStatusController.this.getPlayerView().getClient();
                            if (client5 == null || (logger2 = client5.logger()) == null) {
                                return;
                            }
                            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger2, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("stream state update to : banned, view : ");
                            view5 = LivePlayerStatusController.this.currentView;
                            sb2.append(view5);
                            ILivePlayerSpmLogger.DefaultImpls.logPlayerView$default(iLivePlayerSpmLogger2, sb2.toString(), null, false, 6, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 0) {
                    view = LivePlayerStatusController.this.currentView;
                    if (view != null) {
                        AbsLivePlayerView playerView3 = LivePlayerStatusController.this.getPlayerView();
                        view2 = LivePlayerStatusController.this.currentView;
                        playerView3.removeView(view2);
                        LivePlayerStatusController.this.currentView = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        ILivePlayerClient client6 = LivePlayerStatusController.this.getPlayerView().getClient();
                        if (client6 == null || (logger = client6.logger()) == null) {
                            return;
                        }
                        ILivePlayerSpmLogger.DefaultImpls.logPlayerView$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "stream state update to : normal", null, false, 6, null);
                    }
                }
            }
        }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.firstFrameObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$firstFrameObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void onChanged(Boolean bool) {
                if (l.a(bool, true)) {
                    LivePlayerStatusController.this.currentState.observeForever(LivePlayerStatusController.this.stateObserver);
                }
            }
        }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.releaseObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController$releaseObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void onChanged(Boolean bool) {
                if (l.a(bool, true)) {
                    LivePlayerStatusController.this.removeStatusView();
                }
            }
        }, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final AbsLivePlayerView getPlayerView() {
        return this.playerView;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerStatusController
    public void observeLiveStatus(ILivePlayerClient client) {
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLivePlayerClient == null) {
            return;
        }
        iLivePlayerClient.getEventHub().getSeiUpdate().observeForever(this.seiObserver);
        iLivePlayerClient.getEventHub().getFirstFrame().observeForever(this.firstFrameObserver);
        iLivePlayerClient.getEventHub().getReleased().observeForever(this.releaseObserver);
    }

    public final void removeStatusView() {
        View view = this.currentView;
        if (view != null) {
            this.playerView.removeView(view);
            this.currentView = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.currentState.setValue(0);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerStatusController
    public void changeLayoutParams(ViewGroup.LayoutParams layoutParams) {
        l.e(layoutParams, "layoutParams");
        View view = this.currentView;
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        View view2 = this.currentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerStatusController
    /* renamed from: getCurrentStatusView, reason: from getter */
    public View getCurrentView() {
        return this.currentView;
    }
}
