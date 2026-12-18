package com.bytedance.android.livesdk.livead;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiniAppNetworkCallback;
import com.bytedance.android.livehostapi.business.depend.livead.model.BaseResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.DeleteStampRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveAdAuthResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.MiniAppUpdateResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.SaveStampRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampInfoResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSearchRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSearchResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSelectionRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSelectionResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.UpdateStampRequest;
import com.bytedance.android.livehostapi.business.depend.livead.model.UploadImageResponse;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeTransformer;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LiveMiniAppService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J/\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\u0016\u0010\u0019\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000fH\u0016J\u001e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u001c2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000fH\u0016J\u001e\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020!0\u000fH\u0016J\u001e\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020#2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020$0\u000fH\u0016J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0004H\u0016J\b\u0010'\u001a\u00020\u0004H\u0016J\u0010\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\rH\u0016J\u001e\u0010,\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020-2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0016J \u0010.\u001a\u0004\u0018\u00010\n2\u0006\u0010/\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002000\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/livead/LiveMiniAppService;", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveMiniAppService;", "()V", "miniAppShow", "", "changeLiveStreamStatus", "", "status", "", "checkSensitiveTitle", "Lio/reactivex/disposables/Disposable;", "businessType", IHostAction.BUNDLE_TITLE, "", "callback", "Lcom/bytedance/android/livehostapi/business/depend/livead/IMiniAppNetworkCallback;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSensitiveResponse;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/bytedance/android/livehostapi/business/depend/livead/IMiniAppNetworkCallback;)Lio/reactivex/disposables/Disposable;", "deleteStamp", "data", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/DeleteStampRequest;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/BaseResponse;", "getCurrentRoomInfo", "", "getMiniAppActivityState", "hasChangeCoverAuth", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/LiveAdAuthResponse;", "saveStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/SaveStampRequest;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampInfoResponse;", "searchStamp", "request", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSearchRequest;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSearchResponse;", "selectStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSelectionRequest;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSelectionResponse;", "setMiniAppActivityStatue", "showing", "supportMiniApp", "updateCommerceCount", "count", "updateMicroAppRecord", "schema", "updateStamp", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/UpdateStampRequest;", "uploadImage", "filePath", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/UploadImageResponse;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveMiniAppService implements ILiveMiniAppService {
    private boolean miniAppShow;

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public boolean supportMiniApp() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void updateCommerceCount(int count) {
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSensitiveResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Predicate<com.bytedance.android.live.network.response.d<StampSensitiveResponse>> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<StampSensitiveResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSensitiveResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<StampSensitiveResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        b(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<StampSensitiveResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            StampSensitiveResponse stampSensitiveResponse = dVar.data;
            kotlin.jvm.internal.l.b(stampSensitiveResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(stampSensitiveResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        c(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/BaseResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Predicate<com.bytedance.android.live.network.response.d<BaseResponse>> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<BaseResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/BaseResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<BaseResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        e(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<BaseResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            BaseResponse baseResponse = dVar.data;
            kotlin.jvm.internal.l.b(baseResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(baseResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        f(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/LiveAdAuthResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.live.network.response.d<LiveAdAuthResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        g(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LiveAdAuthResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            LiveAdAuthResponse liveAdAuthResponse = dVar.data;
            kotlin.jvm.internal.l.b(liveAdAuthResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(liveAdAuthResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        h(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampInfoResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i<T> implements Predicate<com.bytedance.android.live.network.response.d<StampInfoResponse>> {
        public static final i a = new i();

        i() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<StampInfoResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampInfoResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<com.bytedance.android.live.network.response.d<StampInfoResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        j(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<StampInfoResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            StampInfoResponse stampInfoResponse = dVar.data;
            kotlin.jvm.internal.l.b(stampInfoResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(stampInfoResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        k(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSearchResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Predicate<com.bytedance.android.live.network.response.d<StampSearchResponse>> {
        public static final l a = new l();

        l() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<StampSearchResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSearchResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Consumer<com.bytedance.android.live.network.response.d<StampSearchResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        m(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<StampSearchResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            StampSearchResponse stampSearchResponse = dVar.data;
            kotlin.jvm.internal.l.b(stampSearchResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(stampSearchResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        n(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSelectionResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o<T> implements Predicate<com.bytedance.android.live.network.response.d<StampSelectionResponse>> {
        public static final o a = new o();

        o() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<StampSelectionResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/StampSelectionResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p<T> implements Consumer<com.bytedance.android.live.network.response.d<StampSelectionResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        p(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<StampSelectionResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            StampSelectionResponse stampSelectionResponse = dVar.data;
            kotlin.jvm.internal.l.b(stampSelectionResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(stampSelectionResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        q(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/MiniAppUpdateResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r<T> implements Predicate<com.bytedance.android.live.network.response.d<MiniAppUpdateResponse>> {
        public static final r a = new r();

        r() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<MiniAppUpdateResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/MiniAppUpdateResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s<T> implements Consumer<com.bytedance.android.live.network.response.d<MiniAppUpdateResponse>> {
        public static final s a = new s();

        s() {
        }

        public final void a(com.bytedance.android.live.network.response.d<MiniAppUpdateResponse> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t<T> implements Consumer<Throwable> {
        public static final t a = new t();

        t() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/BaseResponse;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class u<T> implements Predicate<com.bytedance.android.live.network.response.d<BaseResponse>> {
        public static final u a = new u();

        u() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<BaseResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livehostapi/business/depend/livead/model/BaseResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class v<T> implements Consumer<com.bytedance.android.live.network.response.d<BaseResponse>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        v(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<BaseResponse> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            BaseResponse baseResponse = dVar.data;
            kotlin.jvm.internal.l.b(baseResponse, "response.data");
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(baseResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class w<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        w(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class x<T> implements Predicate<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.f>> {
        public static final x a = new x();

        x() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.f> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class y<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.f>> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        y(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.f> dVar) {
            IMiniAppNetworkCallback iMiniAppNetworkCallback = this.a;
            UploadImageResponse uploadImageResponse = new UploadImageResponse();
            uploadImageResponse.setImageModel((com.bytedance.android.live.base.model.user.f) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.f.class, "com.byted.broadcast.lite"));
            iMiniAppNetworkCallback.onSuccess((BaseResponse) ZeusTransformUtils.preCheckCast(uploadImageResponse, BaseResponse.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMiniAppService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class z<T> implements Consumer<Throwable> {
        final /* synthetic */ IMiniAppNetworkCallback a;

        z(IMiniAppNetworkCallback iMiniAppNetworkCallback) {
            this.a = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(iMiniAppNetworkCallback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable saveStamp(SaveStampRequest data, IMiniAppNetworkCallback<StampInfoResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(data, "data");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        String json = GsonHelper.get().toJson(data.getStampInfo());
        ILiveMiniAppApi iLiveMiniAppApi = (ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite");
        String valueOf = String.valueOf(data.getRoomId());
        kotlin.jvm.internal.l.b(json, "stampStr");
        Disposable subscribe = iLiveMiniAppApi.saveStamp(valueOf, json).filter((Predicate) ZeusTransformUtils.preCheckCast(i.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new k(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable selectStamp(StampSelectionRequest data, IMiniAppNetworkCallback<StampSelectionResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(data, "data");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        Disposable subscribe = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).selectStamp(data.getType(), data.getTabId(), data.getPage(), data.getPageSize()).filter((Predicate) ZeusTransformUtils.preCheckCast(o.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new p(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new q(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable hasChangeCoverAuth(IMiniAppNetworkCallback<LiveAdAuthResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        Disposable subscribe = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).checkMiniappAuthList().compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable updateStamp(UpdateStampRequest data, IMiniAppNetworkCallback<BaseResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(data, "data");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        Disposable subscribe = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).updateStamp(String.valueOf(data.getRoomId()), data.getType(), data.getStampId(), data.getStatus()).filter((Predicate) ZeusTransformUtils.preCheckCast(u.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new v(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new w(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable deleteStamp(DeleteStampRequest data, IMiniAppNetworkCallback<BaseResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(data, "data");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        String json = GsonHelper.get().toJson(data.getStamps());
        ILiveMiniAppApi iLiveMiniAppApi = (ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite");
        String valueOf = String.valueOf(data.getRoomId());
        kotlin.jvm.internal.l.b(json, "stampStr");
        Disposable subscribe = iLiveMiniAppApi.deleteStamp(valueOf, json).filter((Predicate) ZeusTransformUtils.preCheckCast(d.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable searchStamp(StampSearchRequest request, IMiniAppNetworkCallback<StampSearchResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(request, "request");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        Disposable subscribe = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).searchStamp(request.getType(), request.getKeyword()).filter((Predicate) ZeusTransformUtils.preCheckCast(l.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new n(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable checkSensitiveTitle(Integer businessType, String title, IMiniAppNetworkCallback<StampSensitiveResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        Disposable subscribe = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).checkStamp(businessType, title).filter((Predicate) ZeusTransformUtils.preCheckCast(a.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…wable)\n                })");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void changeLiveStreamStatus(int status) {
        if (status == 0) {
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(32));
        } else if (status == 1) {
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(42));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable uploadImage(String filePath, IMiniAppNetworkCallback<UploadImageResponse> callback) {
        IMiniAppNetworkCallback iMiniAppNetworkCallback = (IMiniAppNetworkCallback) ZeusTransformUtils.wrapperContextForParams(callback, IMiniAppNetworkCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(filePath, "filePath");
        kotlin.jvm.internal.l.d(iMiniAppNetworkCallback, "callback");
        File file = new File(filePath);
        if (!file.exists()) {
            iMiniAppNetworkCallback.onError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("avatar file don't exists in path " + filePath), Throwable.class, "com.byted.broadcast.lite"));
            return null;
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("file", (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedFile("multipart/form-data", file), TypedOutput.class, "com.byted.broadcast.lite"));
        return ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).uploadAvatar((TypedOutput) ZeusTransformUtils.preCheckCast(multipartTypedOutput, TypedOutput.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(x.a, Predicate.class, "com.byted.broadcast.lite")).compose((MaybeTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), MaybeTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new y(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new z(iMiniAppNetworkCallback), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable updateMicroAppRecord(String schema) {
        kotlin.jvm.internal.l.d(schema, "schema");
        Disposable subscribe = ((ILiveMiniAppApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(ILiveMiniAppApi.class), ILiveMiniAppApi.class, "com.byted.broadcast.lite")).updateMicroRecord(schema).filter((Predicate) ZeusTransformUtils.preCheckCast(r.a, Predicate.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(s.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(t.a, Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…          }\n            )");
        return subscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Map<String, String> getCurrentRoomInfo() {
        String str;
        com.bytedance.android.livesdk.user.f user;
        String b2;
        com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
        Room currentRoom = mVar != null ? mVar.getCurrentRoom() : null;
        HashMap hashMap = new HashMap();
        str = "";
        if (currentRoom == null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService != null && (user = iUserService.user()) != null && (b2 = user.b()) != null) {
                str = b2;
            }
            map.put("anchor_id", str);
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = currentRoom.getOwnerUserId();
            map2.put("anchor_id", ownerUserId != null ? ownerUserId : "");
        }
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void setMiniAppActivityStatue(boolean showing) {
        this.miniAppShow = showing;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    /* renamed from: getMiniAppActivityState, reason: from getter */
    public boolean getMiniAppShow() {
        return this.miniAppShow;
    }
}
