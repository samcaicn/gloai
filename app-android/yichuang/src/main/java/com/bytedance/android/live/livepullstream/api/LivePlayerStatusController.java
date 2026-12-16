package com.bytedance.android.live.livepullstream.api;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.e;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u0014J\b\u0010\u001c\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/livepullstream/api/LivePlayerStatusController;", "Lcom/bytedance/android/live/livepullstream/api/ILivePlayerStatusController;", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "(Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;)V", "currentState", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "currentView", "Landroid/view/View;", "firstFrameObserver", "Landroidx/lifecycle/Observer;", "", "getPlayerView", "()Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "releaseObserver", "seiObserver", "", "stateObserver", "changeLayoutParams", "", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "getCurrentStatusView", "observeLiveStatus", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "removeStatusView", "stopObserveLiveStatus", "Companion", "livepullstream-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayerStatusController implements ILivePlayerStatusController {
    public static final String TAG = "LivePlayerStatusController";
    private e<Integer> currentState;
    private View currentView;
    private final Observer<Boolean> firstFrameObserver;
    private final AbsLivePlayerView playerView;
    private final Observer<Boolean> releaseObserver;
    private final Observer<String> seiObserver;
    private final Observer<Integer> stateObserver;

    public LivePlayerStatusController(AbsLivePlayerView absLivePlayerView) {
        l.d(absLivePlayerView, "playerView");
        this.playerView = absLivePlayerView;
        e<Integer> eVar = new e<>();
        eVar.setValue(0);
        this.currentState = eVar;
        absLivePlayerView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                LivePlayerStatusController livePlayerStatusController = LivePlayerStatusController.this;
                livePlayerStatusController.observeLiveStatus(livePlayerStatusController.getPlayerView().getClient());
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                LivePlayerStatusController.this.stopObserveLiveStatus();
            }
        }, View.OnAttachStateChangeListener.class, "com.byted.broadcast.lite"));
        this.seiObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<String>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$seiObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(final String str) {
                if (str == null) {
                    return;
                }
                Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new ObservableOnSubscribe<T>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$seiObserver$1.1
                    public final void subscribe(ObservableEmitter<ab> observableEmitter) {
                        JSONObject optJSONObject;
                        e eVar2;
                        e eVar3;
                        e eVar4;
                        IRoomEventHub eventHub;
                        MutableLiveData firstFrame;
                        l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite"), "it");
                        JSONObject optJSONObject2 = new JSONObject(str).optJSONObject("heart_beat");
                        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("content")) == null) {
                            return;
                        }
                        JSONObject optJSONObject3 = optJSONObject.optJSONObject("anchor_stream_status");
                        int optInt = optJSONObject3 != null ? optJSONObject3.optInt("status", 0) : 0;
                        eVar2 = LivePlayerStatusController.this.currentState;
                        Integer num = (Integer) ZeusTransformUtils.preCheckCast(eVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
                        if (num != null && optInt == num.intValue()) {
                            return;
                        }
                        ILivePlayerClient client = LivePlayerStatusController.this.getPlayerView().getClient();
                        if (l.a((client == null || (eventHub = client.getEventHub()) == null || (firstFrame = eventHub.getFirstFrame()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(firstFrame.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("change state, current = ");
                            eVar3 = LivePlayerStatusController.this.currentState;
                            sb.append((Integer) ZeusTransformUtils.preCheckCast(eVar3.getValue(), Integer.class, "com.byted.broadcast.lite"));
                            sb.append(", new = ");
                            sb.append(optInt);
                            Logger.d(LivePlayerStatusController.TAG, sb.toString());
                            eVar4 = LivePlayerStatusController.this.currentState;
                            eVar4.postValue(Integer.valueOf(optInt));
                        }
                    }
                }, ObservableOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<ab>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$seiObserver$1.2
                    public final void accept(ab abVar) {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        accept((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, "com.byted.broadcast.lite"));
                    }
                }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$seiObserver$1.3
                    public final void accept(Throwable th) {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                    }
                }, Consumer.class, "com.byted.broadcast.lite"));
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.stateObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Integer>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$stateObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(Integer num) {
                View view;
                View view2;
                View view3;
                View view4;
                View view5;
                View view6;
                View view7;
                View view8;
                if (num != null && num.intValue() == 1) {
                    view6 = LivePlayerStatusController.this.currentView;
                    if (view6 == null) {
                        LivePlayerStatusController.this.currentView = ((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLiveStatusErrorView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePlayerStatusController.this.getPlayerView().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), false).getView();
                        StringBuilder sb = new StringBuilder();
                        sb.append("state = pause, currentView = ");
                        view7 = LivePlayerStatusController.this.currentView;
                        sb.append(view7);
                        Logger.d(LivePlayerStatusController.TAG, sb.toString());
                        ViewGroup.LayoutParams layoutParams = LivePlayerStatusController.this.getPlayerView().getRenderView().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        if (marginLayoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(marginLayoutParams);
                            if (LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth() > LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight()) {
                                marginLayoutParams2.width = LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth();
                                marginLayoutParams2.height = LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight();
                            }
                            AbsLivePlayerView playerView = LivePlayerStatusController.this.getPlayerView();
                            view8 = LivePlayerStatusController.this.currentView;
                            playerView.addView(view8, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 2) {
                    view3 = LivePlayerStatusController.this.currentView;
                    if (view3 == null) {
                        LivePlayerStatusController.this.currentView = ((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLiveStatusErrorView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePlayerStatusController.this.getPlayerView().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), false).getView();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("state = banned , currentView = ");
                        view4 = LivePlayerStatusController.this.currentView;
                        sb2.append(view4);
                        Logger.d(LivePlayerStatusController.TAG, sb2.toString());
                        ViewGroup.LayoutParams layoutParams2 = LivePlayerStatusController.this.getPlayerView().getRenderView().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? layoutParams2 : null, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        if (marginLayoutParams3 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(marginLayoutParams3);
                            if (LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth() > LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight()) {
                                marginLayoutParams4.width = LivePlayerStatusController.this.getPlayerView().getRenderView().getWidth();
                                marginLayoutParams4.height = LivePlayerStatusController.this.getPlayerView().getRenderView().getHeight();
                            }
                            AbsLivePlayerView playerView2 = LivePlayerStatusController.this.getPlayerView();
                            view5 = LivePlayerStatusController.this.currentView;
                            playerView2.addView(view5, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 0) {
                    Logger.d(LivePlayerStatusController.TAG, "state = normal");
                    view = LivePlayerStatusController.this.currentView;
                    if (view != null) {
                        AbsLivePlayerView playerView3 = LivePlayerStatusController.this.getPlayerView();
                        view2 = LivePlayerStatusController.this.currentView;
                        playerView3.removeView(view2);
                        LivePlayerStatusController.this.currentView = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
                    }
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.firstFrameObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$firstFrameObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(Boolean bool) {
                e eVar2;
                Observer observer;
                if (l.a(bool, true)) {
                    eVar2 = LivePlayerStatusController.this.currentState;
                    observer = LivePlayerStatusController.this.stateObserver;
                    eVar2.observeForever(observer);
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.releaseObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusController$releaseObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(Boolean bool) {
                if (l.a(bool, true)) {
                    LivePlayerStatusController.this.removeStatusView();
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
    }

    public final AbsLivePlayerView getPlayerView() {
        return this.playerView;
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerStatusController
    public void observeLiveStatus(ILivePlayerClient client) {
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, "com.byted.broadcast.lite");
        if (iLivePlayerClient == null) {
            return;
        }
        iLivePlayerClient.getEventHub().getSeiUpdate().observeForever(this.seiObserver);
        iLivePlayerClient.getEventHub().getFirstFrame().observeForever(this.firstFrameObserver);
        iLivePlayerClient.getEventHub().getReleased().observeForever(this.releaseObserver);
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerStatusController
    public void stopObserveLiveStatus() {
        IRoomEventHub eventHub;
        MutableLiveData released;
        IRoomEventHub eventHub2;
        MutableLiveData firstFrame;
        IRoomEventHub eventHub3;
        MutableLiveData seiUpdate;
        ILivePlayerClient client = this.playerView.getClient();
        if (client != null && (eventHub3 = client.getEventHub()) != null && (seiUpdate = eventHub3.getSeiUpdate()) != null) {
            seiUpdate.removeObserver(this.seiObserver);
        }
        ILivePlayerClient client2 = this.playerView.getClient();
        if (client2 != null && (eventHub2 = client2.getEventHub()) != null && (firstFrame = eventHub2.getFirstFrame()) != null) {
            firstFrame.removeObserver(this.firstFrameObserver);
        }
        ILivePlayerClient client3 = this.playerView.getClient();
        if (client3 != null && (eventHub = client3.getEventHub()) != null && (released = eventHub.getReleased()) != null) {
            released.removeObserver(this.releaseObserver);
        }
        this.currentState.removeObserver(this.stateObserver);
    }

    public final void removeStatusView() {
        View view = this.currentView;
        if (view != null) {
            this.playerView.removeView(view);
            this.currentView = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        }
        this.currentState.setValue(0);
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerStatusController
    public void changeLayoutParams(ViewGroup.LayoutParams layoutParams) {
        l.d(layoutParams, "layoutParams");
        View view = this.currentView;
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
        View view2 = this.currentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerStatusController
    /* renamed from: getCurrentStatusView, reason: from getter */
    public View getCurrentView() {
        return this.currentView;
    }
}
