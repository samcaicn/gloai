package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.jsbridge.methods.draft.DraftEvent;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SaveDraftService;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SaveDraftServiceImpl;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.uicomponent.loading.a;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: LiveCommerceSaveDraftMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004 !\"#B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0019\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0094\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0002J\u001a\u0010\u0019\u001a\u00020\u00122\b\b\u0001\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0002J\f\u0010\u001f\u001a\u00020\b*\u00020\bH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$Params;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "disposables", "Lio/reactivex/disposables/CompositeDisposable;", "processingDialog", "Lcom/bytedance/android/uicomponent/loading/UIProgressDialog;", "saveDraftService", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/SaveDraftService;", "weakContextRef", "Ljava/lang/ref/WeakReference;", "cancelTask", "", "invoke", "params", "callContext", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "saveDraft", "showProcessingDialog", "resId", "", "progress", "trackSaveDraftFailEvent", "trackSaveDraftSuccessEvent", "disposeOnClear", "Companion", "Params", "ShoppingExtras", "TrackExtras", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveCommerceSaveDraftMethod extends com.bytedance.ies.web.jsbridge2.e<Params, Object> {
    public static final a a = new a(null);
    private final WeakReference<Context> b;
    private final SaveDraftService c;
    private final CompositeDisposable d;
    private Disposable e;
    private com.bytedance.android.uicomponent.loading.a f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "progress", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Integer> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
        }

        public final void a(int i) {
            LiveCommerceSaveDraftMethod.this.a(ZeusTransformUtils.mapRes(R.string.ttlive_replay_save_draft_processing, "string", "ttlive_replay_save_draft_processing"), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ Params b;

        f(Params params) {
            this.b = params;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.uicomponent.loading.a aVar = LiveCommerceSaveDraftMethod.this.f;
            if (aVar != null) {
                aVar.dismiss();
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_replay_save_draft_fail, "string", "ttlive_replay_save_draft_fail"));
            LiveCommerceSaveDraftMethod.this.c(this.b);
        }
    }

    public LiveCommerceSaveDraftMethod(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        this.b = new WeakReference<>(context2);
        this.c = (SaveDraftService) ZeusTransformUtils.preCheckCast(new SaveDraftServiceImpl(null, null, null, 7, null), SaveDraftService.class, "com.byted.broadcast.lite");
        this.d = new CompositeDisposable();
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "callContext");
        String type = params.getType();
        int hashCode = type.hashCode();
        if (hashCode != -681210700) {
            if (hashCode != 3322092) {
                return;
            }
            type.equals("live");
        } else if (type.equals("highlight")) {
            a(params);
        }
    }

    public void onTerminate() {
        this.d.clear();
    }

    private final void a(Params params) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            kotlin.jvm.internal.l.b(context, "weakContextRef.get()\n            ?: return");
            Disposable subscribe = this.c.a(context, params).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new f(params), Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.preCheckCast(new g(params), Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(subscribe, "saveDraftService.saveDra…nt(params)\n            })");
            this.e = a(subscribe);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Action {
        final /* synthetic */ Params b;

        g(Params params) {
            this.b = params;
        }

        public final void run() {
            com.bytedance.android.uicomponent.loading.a aVar = LiveCommerceSaveDraftMethod.this.f;
            if (aVar != null) {
                aVar.dismiss();
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_replay_save_draft_success, "string", "ttlive_replay_save_draft_success"));
            LiveCommerceSaveDraftMethod.this.b(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Params params) {
        new DraftEvent.a().a(params.getTrackExtras().getAnchorId()).b(params.getRoomId()).d(params.getTrackExtras().getCommodityId()).e(String.valueOf(params.getTrackExtras().getCommodityType())).f(params.getTrackExtras().getIsEcom()).c(params.getVideoId()).g(params.getTrackExtras().getPageName()).h(params.getTrackExtras().getSourcePage()).a().a("livesdk_product_video_save_success").a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Params params) {
        new DraftEvent.a().a(params.getTrackExtras().getAnchorId()).b(params.getRoomId()).d(params.getTrackExtras().getCommodityId()).e(String.valueOf(params.getTrackExtras().getCommodityType())).f(params.getTrackExtras().getIsEcom()).c(params.getVideoId()).g(params.getTrackExtras().getPageName()).h(params.getTrackExtras().getSourcePage()).a().a("livesdk_product_video_save_fail").a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            kotlin.jvm.internal.l.b(context, "weakContextRef.get()\n            ?: return");
            String string = context.getString(i);
            if (this.f == null) {
                com.bytedance.android.uicomponent.loading.a a2 = com.bytedance.android.uicomponent.loading.a.a(context, string);
                a2.a((a.a) ZeusTransformUtils.preCheckCast(new h(), a.a.class, "com.byted.broadcast.lite"));
                a2.a(true);
                this.f = a2;
            }
            com.bytedance.android.uicomponent.loading.a aVar = this.f;
            if (aVar != null) {
                aVar.setProgress(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onClose", "com/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$showProcessingDialog$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements a.a {
        h() {
        }

        public final void a() {
            LiveCommerceSaveDraftMethod.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        Disposable disposable = this.e;
        if (disposable != null) {
            CompositeDisposable compositeDisposable = this.d;
            if (disposable == null) {
                kotlin.jvm.internal.l.a();
            }
            compositeDisposable.remove(disposable);
            this.e = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        }
    }

    private final Disposable a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        this.d.add(disposable2);
        return disposable2;
    }

    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0002\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0012HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u0095\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$Params;", "", "videoId", "", "videoUrl", IHostAction.BUNDLE_TITLE, "type", "roomId", "roomTime", "createTime", "", "startTime", "endTime", "shootWay", "fragmentId", "shoppingExtras", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;", "trackExtras", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;", "cover", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;Ljava/lang/String;)V", "getCover", "()Ljava/lang/String;", "getCreateTime", "()J", "getEndTime", "getFragmentId", "getRoomId", "getRoomTime", "getShootWay", "getShoppingExtras", "()Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;", "getStartTime", "getTitle", "getTrackExtras", "()Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;", "getType", "getVideoId", "getVideoUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: from toString */
        @SerializedName("video_id")
        private final String videoId;

        /* renamed from: b, reason: from toString */
        @SerializedName("video_url")
        private final String videoUrl;

        /* renamed from: c, reason: from toString */
        @SerializedName(IHostAction.BUNDLE_TITLE)
        private final String title;

        /* renamed from: d, reason: from toString */
        @SerializedName("type")
        private final String type;

        /* renamed from: e, reason: from toString */
        @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
        private final String roomId;

        /* renamed from: f, reason: from toString */
        @SerializedName("room_time")
        private final String roomTime;

        /* renamed from: g, reason: from toString */
        @SerializedName("create_time")
        private final long createTime;

        /* renamed from: h, reason: from toString */
        @SerializedName("start_time")
        private final long startTime;

        /* renamed from: i, reason: from toString */
        @SerializedName("end_time")
        private final long endTime;

        /* renamed from: j, reason: from toString */
        @SerializedName("shoot_way")
        private final String shootWay;

        /* renamed from: k, reason: from toString */
        @SerializedName("fragment_id")
        private final String fragmentId;

        /* renamed from: l, reason: from toString */
        @SerializedName("shopping_extras")
        private final ShoppingExtras shoppingExtras;

        /* renamed from: m, reason: from toString */
        @SerializedName("track_extras")
        private final TrackExtras trackExtras;

        /* renamed from: n, reason: from toString */
        @SerializedName("cover")
        private final String cover;

        public Params() {
            this(null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, 16383, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.videoId, params.videoId) && kotlin.jvm.internal.l.a(this.videoUrl, params.videoUrl) && kotlin.jvm.internal.l.a(this.title, params.title) && kotlin.jvm.internal.l.a(this.type, params.type) && kotlin.jvm.internal.l.a(this.roomId, params.roomId) && kotlin.jvm.internal.l.a(this.roomTime, params.roomTime) && this.createTime == params.createTime && this.startTime == params.startTime && this.endTime == params.endTime && kotlin.jvm.internal.l.a(this.shootWay, params.shootWay) && kotlin.jvm.internal.l.a(this.fragmentId, params.fragmentId) && kotlin.jvm.internal.l.a(this.shoppingExtras, params.shoppingExtras) && kotlin.jvm.internal.l.a(this.trackExtras, params.trackExtras) && kotlin.jvm.internal.l.a(this.cover, params.cover);
        }

        public int hashCode() {
            String str = this.videoId;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.videoUrl;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.type;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.roomId;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.roomTime;
            int hashCode6 = (((((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + hashCode.hashCode(this.createTime)) * 31) + hashCode.hashCode(this.startTime)) * 31) + hashCode.hashCode(this.endTime)) * 31;
            String str7 = this.shootWay;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.fragmentId;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            ShoppingExtras shoppingExtras = this.shoppingExtras;
            int hashCode9 = (hashCode8 + (shoppingExtras != null ? shoppingExtras.hashCode() : 0)) * 31;
            TrackExtras trackExtras = this.trackExtras;
            int hashCode10 = (hashCode9 + (trackExtras != null ? trackExtras.hashCode() : 0)) * 31;
            String str9 = this.cover;
            return hashCode10 + (str9 != null ? str9.hashCode() : 0);
        }

        public String toString() {
            return "Params(videoId=" + this.videoId + ", videoUrl=" + this.videoUrl + ", title=" + this.title + ", type=" + this.type + ", roomId=" + this.roomId + ", roomTime=" + this.roomTime + ", createTime=" + this.createTime + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", shootWay=" + this.shootWay + ", fragmentId=" + this.fragmentId + ", shoppingExtras=" + this.shoppingExtras + ", trackExtras=" + this.trackExtras + ", cover=" + this.cover + ")";
        }

        public Params(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, long j3, String str7, String str8, ShoppingExtras shoppingExtras, TrackExtras trackExtras, String str9) {
            kotlin.jvm.internal.l.d(str, "videoId");
            kotlin.jvm.internal.l.d(str2, "videoUrl");
            kotlin.jvm.internal.l.d(str3, IHostAction.BUNDLE_TITLE);
            kotlin.jvm.internal.l.d(str4, "type");
            kotlin.jvm.internal.l.d(str5, "roomId");
            kotlin.jvm.internal.l.d(str6, "roomTime");
            kotlin.jvm.internal.l.d(str7, "shootWay");
            kotlin.jvm.internal.l.d(str8, "fragmentId");
            kotlin.jvm.internal.l.d(shoppingExtras, "shoppingExtras");
            kotlin.jvm.internal.l.d(trackExtras, "trackExtras");
            kotlin.jvm.internal.l.d(str9, "cover");
            this.videoId = str;
            this.videoUrl = str2;
            this.title = str3;
            this.type = str4;
            this.roomId = str5;
            this.roomTime = str6;
            this.createTime = j;
            this.startTime = j2;
            this.endTime = j3;
            this.shootWay = str7;
            this.fragmentId = str8;
            this.shoppingExtras = shoppingExtras;
            this.trackExtras = trackExtras;
            this.cover = str9;
        }

        /* renamed from: a, reason: from getter */
        public final String getVideoId() {
            return this.videoId;
        }

        /* renamed from: b, reason: from getter */
        public final String getVideoUrl() {
            return this.videoUrl;
        }

        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        /* renamed from: d, reason: from getter */
        public final String getRoomId() {
            return this.roomId;
        }

        /* renamed from: e, reason: from getter */
        public final String getRoomTime() {
            return this.roomTime;
        }

        /* renamed from: f, reason: from getter */
        public final long getCreateTime() {
            return this.createTime;
        }

        /* renamed from: g, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        /* renamed from: h, reason: from getter */
        public final long getEndTime() {
            return this.endTime;
        }

        /* renamed from: i, reason: from getter */
        public final String getShootWay() {
            return this.shootWay;
        }

        /* renamed from: j, reason: from getter */
        public final String getFragmentId() {
            return this.fragmentId;
        }

        public /* synthetic */ Params(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, long j3, String str7, String str8, ShoppingExtras shoppingExtras, TrackExtras trackExtras, String str9, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? -1L : j, (i & 128) != 0 ? -1L : j2, (i & 256) == 0 ? j3 : -1L, (i & 512) != 0 ? "" : str7, (i & 1024) != 0 ? "" : str8, (i & 2048) != 0 ? new ShoppingExtras(0, null, null, 0, 15, null) : shoppingExtras, (i & 4096) != 0 ? new TrackExtras(null, null, 0, null, null, null, 63, null) : trackExtras, (i & 8192) != 0 ? "" : str9);
        }

        /* renamed from: k, reason: from getter */
        public final ShoppingExtras getShoppingExtras() {
            return this.shoppingExtras;
        }

        /* renamed from: l, reason: from getter */
        public final TrackExtras getTrackExtras() {
            return this.trackExtras;
        }
    }

    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$ShoppingExtras;", "", "type", "", "content", "", IHostAction.BUNDLE_TITLE, "source", "(ILjava/lang/String;Ljava/lang/String;I)V", "getContent", "()Ljava/lang/String;", "getSource", "()I", "getTitle", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$c, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class ShoppingExtras {

        /* renamed from: a, reason: from toString */
        @SerializedName("anchor_business_type")
        private final int type;

        /* renamed from: b, reason: from toString */
        @SerializedName("anchor_content")
        private final String content;

        /* renamed from: c, reason: from toString */
        @SerializedName("anchor_title")
        private final String title;

        /* renamed from: d, reason: from toString */
        @SerializedName("source")
        private final int source;

        public ShoppingExtras() {
            this(0, null, null, 0, 15, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, ShoppingExtras.class)) {
                return false;
            }
            ShoppingExtras shoppingExtras = (ShoppingExtras) ZeusTransformUtils.preCheckCast(other, ShoppingExtras.class, "com.byted.broadcast.lite");
            return this.type == shoppingExtras.type && kotlin.jvm.internal.l.a(this.content, shoppingExtras.content) && kotlin.jvm.internal.l.a(this.title, shoppingExtras.title) && this.source == shoppingExtras.source;
        }

        public int hashCode() {
            int i = this.type * 31;
            String str = this.content;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.title;
            return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.source;
        }

        public String toString() {
            return "ShoppingExtras(type=" + this.type + ", content=" + this.content + ", title=" + this.title + ", source=" + this.source + ")";
        }

        public ShoppingExtras(int i, String str, String str2, int i2) {
            kotlin.jvm.internal.l.d(str, "content");
            kotlin.jvm.internal.l.d(str2, IHostAction.BUNDLE_TITLE);
            this.type = i;
            this.content = str;
            this.title = str2;
            this.source = i2;
        }

        public final int getType() {
            return this.type;
        }

        /* renamed from: a, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ ShoppingExtras(int i, String str, String str2, int i2, int i3, kotlin.jvm.internal.g gVar) {
            this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? -1 : i2);
        }

        /* renamed from: c, reason: from getter */
        public final int getSource() {
            return this.source;
        }
    }

    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$TrackExtras;", "", "anchorId", "", "commodityId", "commodityType", "", "isEcom", "pageName", "sourcePage", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnchorId", "()Ljava/lang/String;", "getCommodityId", "getCommodityType", "()I", "getPageName", "getSourcePage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class TrackExtras {

        /* renamed from: a, reason: from toString */
        @SerializedName("anchor_id")
        private final String anchorId;

        /* renamed from: b, reason: from toString */
        @SerializedName("commodity_id")
        private final String commodityId;

        /* renamed from: c, reason: from toString */
        @SerializedName("commodity_type")
        private final int commodityType;

        /* renamed from: d, reason: from toString */
        @SerializedName("is_ecom")
        private final String isEcom;

        /* renamed from: e, reason: from toString */
        @SerializedName("page_name")
        private final String pageName;

        /* renamed from: f, reason: from toString */
        @SerializedName("source_page")
        private final String sourcePage;

        public TrackExtras() {
            this(null, null, 0, null, null, null, 63, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, TrackExtras.class)) {
                return false;
            }
            TrackExtras trackExtras = (TrackExtras) ZeusTransformUtils.preCheckCast(other, TrackExtras.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.anchorId, trackExtras.anchorId) && kotlin.jvm.internal.l.a(this.commodityId, trackExtras.commodityId) && this.commodityType == trackExtras.commodityType && kotlin.jvm.internal.l.a(this.isEcom, trackExtras.isEcom) && kotlin.jvm.internal.l.a(this.pageName, trackExtras.pageName) && kotlin.jvm.internal.l.a(this.sourcePage, trackExtras.sourcePage);
        }

        public int hashCode() {
            String str = this.anchorId;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.commodityId;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.commodityType) * 31;
            String str3 = this.isEcom;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.pageName;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.sourcePage;
            return hashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "TrackExtras(anchorId=" + this.anchorId + ", commodityId=" + this.commodityId + ", commodityType=" + this.commodityType + ", isEcom=" + this.isEcom + ", pageName=" + this.pageName + ", sourcePage=" + this.sourcePage + ")";
        }

        public TrackExtras(String str, String str2, int i, String str3, String str4, String str5) {
            kotlin.jvm.internal.l.d(str, "anchorId");
            kotlin.jvm.internal.l.d(str2, "commodityId");
            kotlin.jvm.internal.l.d(str3, "isEcom");
            kotlin.jvm.internal.l.d(str4, "pageName");
            kotlin.jvm.internal.l.d(str5, "sourcePage");
            this.anchorId = str;
            this.commodityId = str2;
            this.commodityType = i;
            this.isEcom = str3;
            this.pageName = str4;
            this.sourcePage = str5;
        }

        /* renamed from: a, reason: from getter */
        public final String getAnchorId() {
            return this.anchorId;
        }

        /* renamed from: b, reason: from getter */
        public final String getCommodityId() {
            return this.commodityId;
        }

        /* renamed from: c, reason: from getter */
        public final int getCommodityType() {
            return this.commodityType;
        }

        /* renamed from: d, reason: from getter */
        public final String getIsEcom() {
            return this.isEcom;
        }

        /* renamed from: e, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        public /* synthetic */ TrackExtras(String str, String str2, int i, String str3, String str4, String str5, int i2, kotlin.jvm.internal.g gVar) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5);
        }

        /* renamed from: f, reason: from getter */
        public final String getSourcePage() {
            return this.sourcePage;
        }
    }

    /* compiled from: LiveCommerceSaveDraftMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$Companion;", "", "()V", "TYPE_HIGHLIGHT", "", "TYPE_LIVE", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
