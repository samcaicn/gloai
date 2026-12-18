package com.bytedance.android.live.liveinteract.videotalk.emoji;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.SendTalkRoomEmojiResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.a.b;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fJ\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter;", "Lcom/bytedance/ies/mvp/Presenter;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter$IView;", "mIsAnchor", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(ZLcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mIsEmojiSending", "mIsSilencing", "mIsUnSilencing", "mLastSendEmojiTimestamp", "", "getDynamicEmojiList", "", "roomId", "realSilence", "realUnSilence", "sendDynamicEmoji", "emojiId", "silence", "toUserId", "", "unSilence", "IView", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiPresenter extends b<IView> {
    private final a dataCenter;
    private final boolean mIsAnchor;
    private boolean mIsEmojiSending;
    private boolean mIsSilencing;
    private boolean mIsUnSilencing;
    private long mLastSendEmojiTimestamp;

    /* compiled from: DynamicEmojiPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiPresenter$IView;", "Lcom/bytedance/ies/mvp/MVPView;", "onGetDynamicEmojiListFailure", "", "throwable", "", "onGetDynamicEmojiListSuccess", "response", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomEmojiListResponse;", "onSendDynamicEmojiFailure", "onSendDynamicEmojiSuccess", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/SendTalkRoomEmojiResponse;", "onSilenceFailed", "toUserId", "", "onSilenceSuccess", "onUnSilenceFailed", "onUnSilenceSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IView extends com.bytedance.ies.a.a {
        void onGetDynamicEmojiListFailure(Throwable throwable);

        void onGetDynamicEmojiListSuccess(TalkRoomEmojiListResponse response);

        void onSendDynamicEmojiFailure(Throwable throwable);

        void onSendDynamicEmojiSuccess(SendTalkRoomEmojiResponse response);

        void onSilenceFailed(String toUserId, Throwable throwable);

        void onSilenceSuccess(String toUserId);

        void onUnSilenceFailed(String toUserId, Throwable throwable);

        void onUnSilenceSuccess(String toUserId);
    }

    public DynamicEmojiPresenter(boolean z, a aVar) {
        l.d(aVar, "dataCenter");
        this.mIsAnchor = z;
        this.dataCenter = aVar;
    }

    public final void getDynamicEmojiList(long roomId) {
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getTalkRoomEmojiList(roomId).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<d<TalkRoomEmojiListResponse>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$getDynamicEmojiList$1
            public /* synthetic */ void accept(Object obj) {
                accept((d<TalkRoomEmojiListResponse>) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(d<TalkRoomEmojiListResponse> dVar) {
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    TalkRoomEmojiListResponse talkRoomEmojiListResponse = dVar.data;
                    l.b(talkRoomEmojiListResponse, "it.data");
                    iView.onGetDynamicEmojiListSuccess((TalkRoomEmojiListResponse) ZeusTransformUtils.preCheckCast(talkRoomEmojiListResponse, TalkRoomEmojiListResponse.class, "com.byted.broadcast.lite"));
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$getDynamicEmojiList$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    l.b(th, "it");
                    iView.onGetDynamicEmojiListFailure(th);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void sendDynamicEmoji(long roomId, long emojiId) {
        if (this.mIsEmojiSending || System.currentTimeMillis() - this.mLastSendEmojiTimestamp < 1000) {
            return;
        }
        this.mIsEmojiSending = true;
        this.mLastSendEmojiTimestamp = System.currentTimeMillis();
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendTalkRoomEmoji(roomId, emojiId).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<d<SendTalkRoomEmojiResponse>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$sendDynamicEmoji$1
            public /* synthetic */ void accept(Object obj) {
                accept((d<SendTalkRoomEmojiResponse>) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(d<SendTalkRoomEmojiResponse> dVar) {
                DynamicEmojiPresenter.this.mIsEmojiSending = false;
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    SendTalkRoomEmojiResponse sendTalkRoomEmojiResponse = dVar.data;
                    l.b(sendTalkRoomEmojiResponse, "it.data");
                    iView.onSendDynamicEmojiSuccess((SendTalkRoomEmojiResponse) ZeusTransformUtils.preCheckCast(sendTalkRoomEmojiResponse, SendTalkRoomEmojiResponse.class, "com.byted.broadcast.lite"));
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$sendDynamicEmoji$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                DynamicEmojiPresenter.this.mIsEmojiSending = false;
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    l.b(th, "it");
                    iView.onSendDynamicEmojiFailure(th);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void silence(long roomId, final String toUserId) {
        l.d(toUserId, "toUserId");
        if (this.mIsSilencing) {
            return;
        }
        this.mIsSilencing = true;
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).silence(roomId, toUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<d<Void>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$silence$1
            public /* synthetic */ void accept(Object obj) {
                accept((d<Void>) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(d<Void> dVar) {
                DynamicEmojiPresenter.this.mIsSilencing = false;
                DynamicEmojiPresenter.this.realSilence();
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    iView.onSilenceSuccess(toUserId);
                }
                DynamicEmojiPresenter.this.getViewInterface();
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$silence$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                DynamicEmojiPresenter.this.mIsSilencing = false;
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    String str = toUserId;
                    l.b(th, "it");
                    iView.onSilenceFailed(str, th);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void realSilence() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_silence_self, "string", "ttlive_live_interact_guest_silence_self"));
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        if (com.bytedance.android.live.liveinteract.api.l.b(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 32)) {
            if (this.mIsAnchor) {
                IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
                if (a2 != null) {
                    a2.switchAudioByClient(true);
                }
            } else {
                IVideoTalkGuestService a3 = IVideoTalkGuestService.b.a();
                if (a3 != null) {
                    a3.switchAudioByClient(true);
                }
            }
        }
        this.dataCenter.a("data_self_is_silenced", true);
    }

    public final void unSilence(long roomId, final String toUserId) {
        l.d(toUserId, "toUserId");
        if (this.mIsUnSilencing) {
            return;
        }
        this.mIsUnSilencing = true;
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).unSilence(roomId, toUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<d<Void>>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$unSilence$1
            public /* synthetic */ void accept(Object obj) {
                accept((d<Void>) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(d<Void> dVar) {
                DynamicEmojiPresenter.this.mIsUnSilencing = false;
                DynamicEmojiPresenter.this.realUnSilence();
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    iView.onUnSilenceSuccess(toUserId);
                }
                DynamicEmojiPresenter.this.getViewInterface();
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiPresenter$unSilence$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                DynamicEmojiPresenter.this.mIsUnSilencing = false;
                DynamicEmojiPresenter.IView iView = (DynamicEmojiPresenter.IView) ZeusTransformUtils.preCheckCast(DynamicEmojiPresenter.this.getViewInterface(), DynamicEmojiPresenter.IView.class, "com.byted.broadcast.lite");
                if (iView != null) {
                    String str = toUserId;
                    l.b(th, "it");
                    iView.onUnSilenceFailed(str, th);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void realUnSilence() {
        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_unsilence_audience_tips, "string", "ttlive_video_talk_unsilence_audience_tips")));
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        if (com.bytedance.android.live.liveinteract.api.l.b(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 32)) {
            if (this.mIsAnchor) {
                IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
                if (a2 != null) {
                    a2.switchAudioByClient(false);
                }
            } else {
                IVideoTalkGuestService a3 = IVideoTalkGuestService.b.a();
                if (a3 != null) {
                    a3.switchAudioByClient(false);
                }
            }
        }
        this.dataCenter.a("data_self_is_silenced", false);
    }
}
