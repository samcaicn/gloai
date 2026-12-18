package com.bytedance.android.live.liveinteract.videotalk.presenter;

import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.a.b;
import com.bytedance.ies.sdk.widgets.a;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AudioManagerPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u00012B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007J\b\u0010'\u001a\u00020#H\u0016J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-H\u0016J\u000e\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\fJ\u0016\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u0010J\u000e\u00101\u001a\u00020#2\u0006\u0010/\u001a\u00020\fR\u0014\u0010\u000b\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter;", "Lcom/bytedance/ies/mvp/Presenter;", "Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter$IView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mIsAnchor", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;ZLcom/bytedance/ies/sdk/widgets/DataCenter;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "currentSilenceState", "", "getCurrentSilenceState", "()I", "lastKickoutUserId", "", "getLastKickoutUserId", "()J", "setLastKickoutUserId", "(J)V", "mInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/core/LinkUserInfoCenterV2;", "mIsKickingOut", "mIsSilencing", "mIsUnSilencing", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mSubscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "attachView", "", "iView", "canPerformAudioAction", "wannaOn", "detachView", "logThrowable", "t", "", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "silence", "toUserId", "silenceType", "unSilence", "IView", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudioManagerPresenter extends b<IView> implements g {
    private final String TAG;
    private long lastKickoutUserId;
    private final a mDataCenter;
    private final LinkUserInfoCenterV2 mInfoCenter;
    private final boolean mIsAnchor;
    private final boolean mIsKickingOut;
    private boolean mIsSilencing;
    private boolean mIsUnSilencing;
    private d mMessageManager;
    private final Room mRoom;
    private final CompositeDisposable mSubscriptions;

    /* compiled from: AudioManagerPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/presenter/AudioManagerPresenter$IView;", "Lcom/bytedance/ies/mvp/MVPView;", "onAudioStatusChange", "", "silenceStatus", "", "onLinkTurnOn", "onLiveRoomEnd", "onSilenceFailed", "toUserId", "", "e", "", "onSilenceSuccess", "onUnSilenceFailed", "onUnSilenceSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IView extends com.bytedance.ies.a.a {
        void onAudioStatusChange(int silenceStatus);

        void onLinkTurnOn();

        void onLiveRoomEnd();

        void onSilenceFailed(String toUserId, Throwable e);

        void onSilenceSuccess(String toUserId);

        void onUnSilenceFailed(String toUserId, Throwable e);

        void onUnSilenceSuccess(String toUserId);
    }

    public AudioManagerPresenter(Room room, boolean z, a aVar) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        l.d(room, "mRoom");
        this.mRoom = room;
        this.mIsAnchor = z;
        this.mDataCenter = aVar;
        this.mSubscriptions = new CompositeDisposable();
        if (z) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ZeusTransformUtils.preCheckCast(a != null ? a.getLinkUserInfoCenter() : null, LinkUserInfoCenterV2.class, "com.byted.broadcast.lite");
        } else {
            IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
            linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ZeusTransformUtils.preCheckCast(a2 != null ? a2.getLinkUserInfoCenter() : null, LinkUserInfoCenterV2.class, "com.byted.broadcast.lite");
        }
        this.mInfoCenter = linkUserInfoCenterV2;
        this.TAG = "AudioManagerPresenter";
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        attachView((IView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), IView.class, "com.byted.broadcast.lite"));
    }

    public final long getLastKickoutUserId() {
        return this.lastKickoutUserId;
    }

    public final void setLastKickoutUserId(long j) {
        this.lastKickoutUserId = j;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final int getCurrentSilenceState() {
        com.bytedance.android.live.liveinteract.plantform.model.d dVar;
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.mInfoCenter;
        if (linkUserInfoCenterV2 != null) {
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
            dVar = linkUserInfoCenterV2.c(b, com.bytedance.android.live.linkpk.d.h().d);
        } else {
            dVar = null;
        }
        if (dVar != null) {
            return dVar.d;
        }
        return -1;
    }

    public void attachView(IView iView) {
        super.attachView((com.bytedance.ies.a.a) ZeusTransformUtils.preCheckCast((IView) ZeusTransformUtils.wrapperContextForParams(iView, IView.class, "com.byted.broadcast.lite"), com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"));
        a aVar = this.mDataCenter;
        if (aVar != null) {
            this.mMessageManager = (d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), d.class, "com.byted.broadcast.lite");
        }
        d dVar = this.mMessageManager;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        d dVar2 = this.mMessageManager;
        if (dVar2 != null) {
            dVar2.a(MessageType.CONTROL.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        IView iView;
        IView iView2;
        IView iView3;
        IView iView4;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "message");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            int type = ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType();
            if (type == 1) {
                IView iView5 = (IView) ZeusTransformUtils.preCheckCast(getViewInterface(), IView.class, "com.byted.broadcast.lite");
                if (iView5 != null) {
                    iView5.onLinkTurnOn();
                    return;
                }
                return;
            }
            if (type == 16) {
                if (!l.a(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).v, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) || (iView2 = (IView) ZeusTransformUtils.preCheckCast(getViewInterface(), IView.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iView2.onAudioStatusChange(3);
                return;
            }
            if (type == 10) {
                if (l.a(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).v, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) && (!l.a(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).x, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) && (iView3 = (IView) ZeusTransformUtils.preCheckCast(getViewInterface(), IView.class, "com.byted.broadcast.lite")) != null) {
                    iView3.onAudioStatusChange(2);
                    return;
                }
                return;
            }
            if (type == 11 && l.a(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).v, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()) && (!l.a(((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).x, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) && (iView4 = (IView) ZeusTransformUtils.preCheckCast(getViewInterface(), IView.class, "com.byted.broadcast.lite")) != null) {
                iView4.onAudioStatusChange(0);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, aa.class) && ((aa) ZeusTransformUtils.preCheckCast(bVar2, aa.class, "com.byted.broadcast.lite")).a() == 3 && (iView = (IView) ZeusTransformUtils.preCheckCast(getViewInterface(), IView.class, "com.byted.broadcast.lite")) != null) {
            iView.onLiveRoomEnd();
        }
    }

    public final boolean canPerformAudioAction(boolean wannaOn) {
        com.bytedance.android.live.liveinteract.plantform.model.d dVar;
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.mInfoCenter;
        if (linkUserInfoCenterV2 != null) {
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
            dVar = linkUserInfoCenterV2.c(b, com.bytedance.android.live.linkpk.d.h().d);
        } else {
            dVar = null;
        }
        if (!this.mIsAnchor && wannaOn) {
            return (dVar == null || dVar.d == 2) ? false : true;
        }
        return true;
    }

    public final void silence(String toUserId) {
        l.d(toUserId, "toUserId");
        silence(toUserId, 0);
    }

    public final void silence(final String toUserId, int silenceType) {
        l.d(toUserId, "toUserId");
        if (this.mIsSilencing) {
            return;
        }
        this.mIsSilencing = true;
        this.mSubscriptions.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).silence(this.mRoom.getId(), toUserId, silenceType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter$silence$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<Void>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(com.bytedance.android.live.network.response.d<Void> dVar) {
                AudioManagerPresenter.IView iView;
                AudioManagerPresenter.this.mIsSilencing = false;
                if (AudioManagerPresenter.this.getViewInterface() == null || (iView = (AudioManagerPresenter.IView) ZeusTransformUtils.preCheckCast(AudioManagerPresenter.this.getViewInterface(), AudioManagerPresenter.IView.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iView.onSilenceSuccess(toUserId);
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter$silence$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                AudioManagerPresenter.IView iView;
                l.d(th, "throwable");
                AudioManagerPresenter.this.logThrowable(th);
                AudioManagerPresenter.this.mIsSilencing = false;
                if (AudioManagerPresenter.this.getViewInterface() == null || (iView = (AudioManagerPresenter.IView) ZeusTransformUtils.preCheckCast(AudioManagerPresenter.this.getViewInterface(), AudioManagerPresenter.IView.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iView.onSilenceFailed(toUserId, th);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void unSilence(final String toUserId) {
        l.d(toUserId, "toUserId");
        if (this.mIsUnSilencing) {
            return;
        }
        this.mIsUnSilencing = true;
        this.mSubscriptions.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).unSilence(this.mRoom.getId(), toUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter$unSilence$1
            public /* synthetic */ void accept(Object obj) {
                accept((com.bytedance.android.live.network.response.d<Void>) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(com.bytedance.android.live.network.response.d<Void> dVar) {
                AudioManagerPresenter.IView iView;
                AudioManagerPresenter.this.mIsUnSilencing = false;
                if (AudioManagerPresenter.this.getViewInterface() == null || (iView = (AudioManagerPresenter.IView) ZeusTransformUtils.preCheckCast(AudioManagerPresenter.this.getViewInterface(), AudioManagerPresenter.IView.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iView.onUnSilenceSuccess(toUserId);
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter$unSilence$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                AudioManagerPresenter.IView iView;
                l.d(th, "throwable");
                AudioManagerPresenter.this.logThrowable(th);
                AudioManagerPresenter.this.mIsUnSilencing = false;
                if (AudioManagerPresenter.this.getViewInterface() == null || (iView = (AudioManagerPresenter.IView) ZeusTransformUtils.preCheckCast(AudioManagerPresenter.this.getViewInterface(), AudioManagerPresenter.IView.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iView.onUnSilenceFailed(toUserId, th);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    public void detachView() {
        this.mSubscriptions.clear();
        d dVar = this.mMessageManager;
        if (dVar != null && dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        super.detachView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logThrowable(Throwable t) {
        com.bytedance.android.live.core.b_.a.a(6, this.TAG, t.getStackTrace());
    }
}
