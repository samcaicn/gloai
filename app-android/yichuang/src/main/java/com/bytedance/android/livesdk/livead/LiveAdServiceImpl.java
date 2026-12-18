package com.bytedance.android.livesdk.livead;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdNetWorkCallback;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.livead.LiveAdConstants;
import com.bytedance.android.livehostapi.business.depend.livead.model.BaseResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardCommitRemoveResp;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardCountRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardCountResp;
import com.bytedance.android.livehostapi.business.depend.livead.model.CardRemoveRequest;
import com.bytedance.android.livesdk.commerce.LiveAdViewModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveAdServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/livead/LiveAdServiceImpl;", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdService;", "()V", "canShowLiveAdCardWindow", "", "canShowLiveAdLandingPageDialogFragment", "commitCardRemove", "Lio/reactivex/disposables/Disposable;", "cardSwitchRequest", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardRemoveRequest;", "callback", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdNetWorkCallback;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardCommitRemoveResp;", "getCardCount", "cardCountRequest", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardCountRequest;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardCountResp;", "getCurrentRoomInfo", "Lorg/json/JSONObject;", "activity", "Landroidx/fragment/app/FragmentActivity;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveAdServiceImpl implements ILiveAdService {
    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public boolean canShowLiveAdCardWindow() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public boolean canShowLiveAdLandingPageDialogFragment() {
        return true;
    }

    /* compiled from: LiveAdServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardCommitRemoveResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<CardCommitRemoveResp> {
        final /* synthetic */ ILiveAdNetWorkCallback a;

        a(ILiveAdNetWorkCallback iLiveAdNetWorkCallback) {
            this.a = (ILiveAdNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iLiveAdNetWorkCallback, ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((CardCommitRemoveResp) ZeusTransformUtils.preCheckCast(obj, CardCommitRemoveResp.class, "com.byted.broadcast.lite"));
        }

        public final void a(CardCommitRemoveResp cardCommitRemoveResp) {
            ILiveAdNetWorkCallback iLiveAdNetWorkCallback = this.a;
            l.b(cardCommitRemoveResp, "response");
            iLiveAdNetWorkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(cardCommitRemoveResp, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveAdServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveAdNetWorkCallback a;

        b(ILiveAdNetWorkCallback iLiveAdNetWorkCallback) {
            this.a = (ILiveAdNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iLiveAdNetWorkCallback, ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveAdServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/CardCountResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<CardCountResp> {
        final /* synthetic */ ILiveAdNetWorkCallback a;

        c(ILiveAdNetWorkCallback iLiveAdNetWorkCallback) {
            this.a = (ILiveAdNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iLiveAdNetWorkCallback, ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((CardCountResp) ZeusTransformUtils.preCheckCast(obj, CardCountResp.class, "com.byted.broadcast.lite"));
        }

        public final void a(CardCountResp cardCountResp) {
            ILiveAdNetWorkCallback iLiveAdNetWorkCallback = this.a;
            l.b(cardCountResp, "response");
            iLiveAdNetWorkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(cardCountResp, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveAdServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveAdNetWorkCallback a;

        d(ILiveAdNetWorkCallback iLiveAdNetWorkCallback) {
            this.a = (ILiveAdNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iLiveAdNetWorkCallback, ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public Disposable getCardCount(CardCountRequest cardCountRequest, ILiveAdNetWorkCallback<CardCountResp> callback) {
        String str;
        ILiveAdNetWorkCallback iLiveAdNetWorkCallback = (ILiveAdNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite");
        l.d(cardCountRequest, "cardCountRequest");
        l.d(iLiveAdNetWorkCallback, "callback");
        StringBuilder sb = new StringBuilder();
        IHostLiveAd hostLiveAd = TTLiveSDK.hostService().hostLiveAd();
        if (hostLiveAd == null || (str = hostLiveAd.getHostDomain()) == null) {
            str = "";
        }
        sb.append(str);
        sb.append(LiveAdConstants.cardCount);
        Disposable subscribe = ((ILiveAdApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveAdApi.class), ILiveAdApi.class, "com.byted.broadcast.lite")).getCardCount(sb.toString(), cardCountRequest.getSecUid(), cardCountRequest.getRoomId()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(iLiveAdNetWorkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(iLiveAdNetWorkCallback), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public Disposable commitCardRemove(CardRemoveRequest cardSwitchRequest, ILiveAdNetWorkCallback<CardCommitRemoveResp> callback) {
        String str;
        ILiveAdNetWorkCallback iLiveAdNetWorkCallback = (ILiveAdNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveAdNetWorkCallback.class, "com.byted.broadcast.lite");
        l.d(cardSwitchRequest, "cardSwitchRequest");
        l.d(iLiveAdNetWorkCallback, "callback");
        StringBuilder sb = new StringBuilder();
        IHostLiveAd hostLiveAd = TTLiveSDK.hostService().hostLiveAd();
        if (hostLiveAd == null || (str = hostLiveAd.getHostDomain()) == null) {
            str = "";
        }
        sb.append(str);
        sb.append(LiveAdConstants.cardRemove);
        Disposable subscribe = ((ILiveAdApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveAdApi.class), ILiveAdApi.class, "com.byted.broadcast.lite")).commitCardSwitch(sb.toString(), cardSwitchRequest.getSecUid(), cardSwitchRequest.getRoomId()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(iLiveAdNetWorkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(iLiveAdNetWorkCallback), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public JSONObject getCurrentRoomInfo(FragmentActivity activity) {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(activity, FragmentActivity.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity, "activity");
        ViewModel viewModel = ViewModelProviders.of(fragmentActivity).get(LiveAdViewModel.class);
        l.b(viewModel, "ViewModelProviders.of(ac…eAdViewModel::class.java)");
        return new JSONObject((String) ZeusTransformUtils.preCheckCast(((LiveAdViewModel) ZeusTransformUtils.preCheckCast(viewModel, LiveAdViewModel.class, "com.byted.broadcast.lite")).a().getValue(), String.class, "com.byted.broadcast.lite"));
    }
}
