package com.bytedance.android.livesdk.jsbridge.methods.draft;

import android.content.Context;
import com.bytedance.android.live.base.model.g.c;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RxSaveDraftApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RxSaveDraftApi;", "", "()V", "iHostBusiness", "Lcom/bytedance/android/livehostapi/business/IHostBusiness;", "kotlin.jvm.PlatformType", "save", "Lio/reactivex/Observable;", "", "context", "Landroid/content/Context;", "draft", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Draft;", IWalletService.WITHDRAW_CERTIFICATION, "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RxSaveDraftApi {
    private final IHostBusiness a = (IHostBusiness) ZeusTransformUtils.preCheckCast(e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite");

    public final Observable<Integer> a(Context context, Draft draft) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Draft draft2 = (Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(draft2, "draft");
        Observable<Integer> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new b(this, draft2, context2), ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        l.b(create, "Observable.create { emit…)\n            }\n        }");
        return create;
    }

    /* compiled from: RxSaveDraftApi.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/ObservableEmitter;", "", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements ObservableOnSubscribe<T> {
        final /* synthetic */ RxSaveDraftApi a;
        final /* synthetic */ Draft b;
        final /* synthetic */ Context c;

        b(RxSaveDraftApi rxSaveDraftApi, Draft draft, Context context) {
            Draft draft2 = (Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite");
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = rxSaveDraftApi;
            this.b = draft2;
            this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "emitter");
            try {
                c cVar = new c();
                String a = this.b.getA();
                if (a == null) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                cVar.a(a);
                cVar.b(360000);
                this.a.a.checkImportVideo(this.c, cVar, (com.bytedance.android.live.base.model.g.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.base.model.g.a(observableEmitter2) { // from class: com.bytedance.android.livesdk.jsbridge.methods.a.j.b.1
                    final /* synthetic */ ObservableEmitter a;

                    {
                        this.a = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                    }
                }, com.bytedance.android.live.base.model.g.a.class, "com.byted.broadcast.lite"));
            } catch (Exception e) {
                observableEmitter2.onError((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final Observable<Integer> b(Context context, Draft draft) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Draft draft2 = (Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(draft2, "draft");
        Observable<Integer> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new a(this, draft2, context2), ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        l.b(create, "Observable.create { emit…)\n            }\n        }");
        return create;
    }

    /* compiled from: RxSaveDraftApi.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/ObservableEmitter;", "", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements ObservableOnSubscribe<T> {
        final /* synthetic */ RxSaveDraftApi a;
        final /* synthetic */ Draft b;
        final /* synthetic */ Context c;

        a(RxSaveDraftApi rxSaveDraftApi, Draft draft, Context context) {
            Draft draft2 = (Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite");
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = rxSaveDraftApi;
            this.b = draft2;
            this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "emitter");
            try {
                this.a.a.publishVideo(this.c, DraftAdapter.a.a(this.b).a(), (com.bytedance.android.live.base.model.g.b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.base.model.g.b(observableEmitter2) { // from class: com.bytedance.android.livesdk.jsbridge.methods.a.j.a.1
                    final /* synthetic */ ObservableEmitter a;

                    {
                        this.a = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                    }
                }, com.bytedance.android.live.base.model.g.b.class, "com.byted.broadcast.lite"));
            } catch (Exception e) {
                observableEmitter2.onError((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
