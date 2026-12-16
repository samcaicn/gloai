package com.bytedance.android.live.livepullstream.api;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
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

/* compiled from: LivePlayerStatusControllerForClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u001a\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/livepullstream/api/LivePlayerStatusControllerForClient;", "Lcom/bytedance/android/live/livepullstream/api/ILivePlayerStatusController;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "currentState", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "currentView", "Landroid/view/View;", "firstFrameObserver", "Landroidx/lifecycle/Observer;", "", "isForceMuteWhenBanned", "isStarted", "getPlayerClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "releaseObserver", "seiObserver", "", "stateObserver", "changeLayoutParams", "", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "getCurrentStatusView", "observeLiveStatus", "client", "removeStatusView", "stopObserveLiveStatus", "Companion", "livepullstream-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayerStatusControllerForClient implements ILivePlayerStatusController {
    public static final String TAG = "LivePlayerStatus";
    private e<Integer> currentState;
    private View currentView;
    private final Observer<Boolean> firstFrameObserver;
    private boolean isForceMuteWhenBanned;
    private boolean isStarted;
    private final ILivePlayerClient playerClient;
    private final Observer<Boolean> releaseObserver;
    private final Observer<String> seiObserver;
    private final Observer<Integer> stateObserver;

    public LivePlayerStatusControllerForClient(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite");
        l.d(iLivePlayerClient2, "playerClient");
        this.playerClient = iLivePlayerClient2;
        e<Integer> eVar = new e<>();
        eVar.setValue(0);
        this.currentState = eVar;
        this.seiObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<String>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$seiObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(final String str) {
                if (str == null) {
                    return;
                }
                Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new ObservableOnSubscribe<T>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$seiObserver$1.1
                    public final void subscribe(ObservableEmitter<ab> observableEmitter) {
                        JSONObject optJSONObject;
                        e eVar2;
                        e eVar3;
                        e eVar4;
                        e eVar5;
                        l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite"), "it");
                        JSONObject optJSONObject2 = new JSONObject(str).optJSONObject("heart_beat");
                        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("content")) == null) {
                            return;
                        }
                        JSONObject optJSONObject3 = optJSONObject.optJSONObject("anchor_stream_status");
                        int optInt = optJSONObject3 != null ? optJSONObject3.optInt("status", 0) : 0;
                        StringBuilder sb = new StringBuilder();
                        sb.append("currentState = ");
                        eVar2 = LivePlayerStatusControllerForClient.this.currentState;
                        sb.append((Integer) ZeusTransformUtils.preCheckCast(eVar2.getValue(), Integer.class, "com.byted.broadcast.lite"));
                        sb.append(", type = ");
                        sb.append(optInt);
                        sb.append(" , firstFrame =  ");
                        sb.append(LivePlayerStatusControllerForClient.this.getPlayerClient());
                        sb.append(".eventHub.firstFrame.value == true");
                        Logger.d(LivePlayerStatusControllerForClient.TAG, sb.toString());
                        eVar3 = LivePlayerStatusControllerForClient.this.currentState;
                        Integer num = (Integer) ZeusTransformUtils.preCheckCast(eVar3.getValue(), Integer.class, "com.byted.broadcast.lite");
                        if ((num != null && optInt == num.intValue()) || !l.a((Boolean) ZeusTransformUtils.preCheckCast(LivePlayerStatusControllerForClient.this.getPlayerClient().getEventHub().getFirstFrame().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("change state, current = ");
                        eVar4 = LivePlayerStatusControllerForClient.this.currentState;
                        sb2.append((Integer) ZeusTransformUtils.preCheckCast(eVar4.getValue(), Integer.class, "com.byted.broadcast.lite"));
                        sb2.append(", new = ");
                        sb2.append(optInt);
                        Logger.d(LivePlayerStatusControllerForClient.TAG, sb2.toString());
                        eVar5 = LivePlayerStatusControllerForClient.this.currentState;
                        eVar5.postValue(Integer.valueOf(optInt));
                    }
                }, ObservableOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<ab>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$seiObserver$1.2
                    public final void accept(ab abVar) {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        accept((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, "com.byted.broadcast.lite"));
                    }
                }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$seiObserver$1.3
                    public final void accept(Throwable th) {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                    }
                }, Consumer.class, "com.byted.broadcast.lite"));
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.stateObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Integer>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$stateObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(Integer num) {
                View view;
                boolean z;
                View view2;
                View view3;
                IRenderView renderView;
                View view4;
                View view5;
                IRenderView renderView2;
                View view6;
                if (num != null && num.intValue() == 1) {
                    view5 = LivePlayerStatusControllerForClient.this.currentView;
                    if (view5 != null || (renderView2 = LivePlayerStatusControllerForClient.this.getPlayerClient().getRenderView()) == null) {
                        return;
                    }
                    LivePlayerStatusControllerForClient.this.currentView = ((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLiveStatusErrorView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(renderView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), true).getView();
                    ViewParent parent = renderView2.getParent();
                    if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                        parent = null;
                    }
                    ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                    if (viewGroup != null) {
                        ViewGroup.LayoutParams layoutParams = renderView2.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? layoutParams : null, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        if (marginLayoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(marginLayoutParams);
                            if (renderView2.getWidth() > renderView2.getHeight()) {
                                marginLayoutParams2.width = renderView2.getWidth();
                                marginLayoutParams2.height = renderView2.getHeight();
                            }
                            view6 = LivePlayerStatusControllerForClient.this.currentView;
                            viewGroup.addView(view6, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 2) {
                    view3 = LivePlayerStatusControllerForClient.this.currentView;
                    if (view3 != null || (renderView = LivePlayerStatusControllerForClient.this.getPlayerClient().getRenderView()) == null) {
                        return;
                    }
                    LivePlayerStatusControllerForClient.this.currentView = ((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getLiveStatusErrorView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(renderView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), true).getView();
                    ViewParent parent2 = renderView.getParent();
                    if (!ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
                        parent2 = null;
                    }
                    ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite");
                    if (viewGroup2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = renderView.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? layoutParams2 : null, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                        if (marginLayoutParams3 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(marginLayoutParams3);
                            if (renderView.getWidth() > renderView.getHeight()) {
                                marginLayoutParams4.width = renderView.getWidth();
                                marginLayoutParams4.height = renderView.getHeight();
                            }
                            view4 = LivePlayerStatusControllerForClient.this.currentView;
                            viewGroup2.addView(view4, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                            if (LivePlayerStatusControllerForClient.this.getPlayerClient().isMute()) {
                                return;
                            }
                            LivePlayerStatusControllerForClient.this.isForceMuteWhenBanned = true;
                            LivePlayerStatusControllerForClient.this.getPlayerClient().mute();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 0) {
                    Logger.d(LivePlayerStatusControllerForClient.TAG, "state = normal");
                    view = LivePlayerStatusControllerForClient.this.currentView;
                    if (view != null) {
                        IRenderView renderView3 = LivePlayerStatusControllerForClient.this.getPlayerClient().getRenderView();
                        ViewParent parent3 = renderView3 != null ? renderView3.getParent() : null;
                        if (!ZeusTransformUtils.instanceOf(parent3, ViewGroup.class)) {
                            parent3 = null;
                        }
                        ViewGroup viewGroup3 = (ViewGroup) ZeusTransformUtils.preCheckCast(parent3, ViewGroup.class, "com.byted.broadcast.lite");
                        if (viewGroup3 != null) {
                            view2 = LivePlayerStatusControllerForClient.this.currentView;
                            viewGroup3.removeView(view2);
                        }
                        LivePlayerStatusControllerForClient.this.currentView = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
                        z = LivePlayerStatusControllerForClient.this.isForceMuteWhenBanned;
                        if (z) {
                            LivePlayerStatusControllerForClient.this.getPlayerClient().unmute();
                            LivePlayerStatusControllerForClient.this.isForceMuteWhenBanned = false;
                        }
                    }
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.firstFrameObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$firstFrameObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(Boolean bool) {
                e eVar2;
                Observer observer;
                if (l.a(bool, true)) {
                    eVar2 = LivePlayerStatusControllerForClient.this.currentState;
                    observer = LivePlayerStatusControllerForClient.this.stateObserver;
                    eVar2.observeForever(observer);
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
        this.releaseObserver = (Observer) ZeusTransformUtils.preCheckCast(new Observer<Boolean>() { // from class: com.bytedance.android.live.livepullstream.api.LivePlayerStatusControllerForClient$releaseObserver$1
            public /* synthetic */ void onChanged(Object obj) {
                onChanged((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void onChanged(Boolean bool) {
                if (l.a(bool, true)) {
                    LivePlayerStatusControllerForClient.this.removeStatusView();
                }
            }
        }, Observer.class, "com.byted.broadcast.lite");
    }

    public final ILivePlayerClient getPlayerClient() {
        return this.playerClient;
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerStatusController
    public void stopObserveLiveStatus() {
        this.playerClient.getEventHub().getSeiUpdate().removeObserver(this.seiObserver);
        this.playerClient.getEventHub().getFirstFrame().removeObserver(this.firstFrameObserver);
        this.playerClient.getEventHub().getReleased().removeObserver(this.releaseObserver);
        this.currentState.removeObserver(this.stateObserver);
        this.isStarted = false;
        this.isForceMuteWhenBanned = false;
        removeStatusView();
    }

    @Override // com.bytedance.android.live.livepullstream.api.ILivePlayerStatusController
    public void observeLiveStatus(ILivePlayerClient client) {
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, "com.byted.broadcast.lite");
        if (iLivePlayerClient == null || this.isStarted) {
            return;
        }
        iLivePlayerClient.getEventHub().getSeiUpdate().observeForever(this.seiObserver);
        iLivePlayerClient.getEventHub().getFirstFrame().observeForever(this.firstFrameObserver);
        iLivePlayerClient.getEventHub().getReleased().observeForever(this.releaseObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeStatusView() {
        if (this.currentView != null) {
            IRenderView renderView = this.playerClient.getRenderView();
            ViewParent parent = renderView != null ? renderView.getParent() : null;
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView(this.currentView);
            }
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
