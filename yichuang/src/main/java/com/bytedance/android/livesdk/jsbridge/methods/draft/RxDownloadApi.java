package com.bytedance.android.livesdk.jsbridge.methods.draft;

import android.content.Context;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Cancellable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RxDownloadApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J1\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0002\b\u000eH\u0002J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/RxDownloadApi;", "", "()V", "cancelTaskIfNeed", "", "taskId", "", "createDownTask", IHostAction.BUNDLE_URL, "", "localPath", "init", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DownloadListener;", "Lkotlin/ExtensionFunctionType;", "download", "Lio/reactivex/Observable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RxDownloadApi {

    /* compiled from: RxDownloadApi.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/ObservableEmitter;", "", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements ObservableOnSubscribe<T> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        b(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RxDownloadApi.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DownloadListener;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends m implements Function1<DownloadListener, ab> {
            final /* synthetic */ ObservableEmitter a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ObservableEmitter observableEmitter) {
                super(1);
                this.a = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: RxDownloadApi.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "progress", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i$b$a$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function1<Integer, ab> {
                AnonymousClass1() {
                    super(1);
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
                    return ab.a;
                }

                public final void a(int i) {
                    a.this.a.onNext(Integer.valueOf(i));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: RxDownloadApi.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i$b$a$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function0<ab> {
                AnonymousClass2() {
                    super(0);
                }

                public /* synthetic */ Object invoke() {
                    a();
                    return ab.a;
                }

                public final void a() {
                    a.this.a.onComplete();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: RxDownloadApi.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "e", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i$b$a$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function1<Throwable, ab> {
                AnonymousClass3() {
                    super(1);
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(Throwable th) {
                    ObservableEmitter observableEmitter = a.this.a;
                    if (th == null) {
                        th = new Throwable();
                    }
                    observableEmitter.onError(th);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((DownloadListener) ZeusTransformUtils.preCheckCast(obj, DownloadListener.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(DownloadListener downloadListener) {
                DownloadListener downloadListener2 = (DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, "com.byted.broadcast.lite");
                l.d(downloadListener2, "$receiver");
                downloadListener2.a((Function1<? super Integer, ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
                downloadListener2.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function0.class, "com.byted.broadcast.lite"));
                downloadListener2.b((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, "com.byted.broadcast.lite"));
            }
        }

        public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "emitter");
            try {
                final int a2 = RxDownloadApi.a(RxDownloadApi.this, this.b, this.c, (Function1) ZeusTransformUtils.preCheckCast(new a(observableEmitter2), Function1.class, "com.byted.broadcast.lite"));
                observableEmitter2.setCancellable((Cancellable) ZeusTransformUtils.preCheckCast(new Cancellable() { // from class: com.bytedance.android.livesdk.jsbridge.methods.a.i.b.1
                    public final void cancel() {
                        RxDownloadApi.this.a(a2);
                    }
                }, Cancellable.class, "com.byted.broadcast.lite"));
            } catch (Exception e) {
                observableEmitter2.onError((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public static final /* synthetic */ int a(RxDownloadApi rxDownloadApi, String str, String str2, Function1 function1) {
        return rxDownloadApi.a(str, str2, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    public final Observable<Integer> a(String str, String str2) {
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "localPath");
        Observable<Integer> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new b(str, str2), ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        l.b(create, "Observable.create { emit…)\n            }\n        }");
        return create;
    }

    private final int a(String str, String str2, Function1<? super DownloadListener, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        RealDownloadListener realDownloadListener = new RealDownloadListener(null, null, null, 7, null);
        function12.invoke(realDownloadListener);
        return Downloader.with((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).url(str).name(e.a(str2)).savePath(e.b(str2)).mainThreadListener((IDownloadListener) ZeusTransformUtils.preCheckCast(new a(realDownloadListener), IDownloadListener.class, "com.byted.broadcast.lite")).download();
    }

    /* compiled from: RxDownloadApi.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/jsbridge/methods/draft/RxDownloadApi$createDownTask$1", "Lcom/ss/android/socialbase/downloader/depend/AbsDownloadListener;", "onFailed", "", "entity", "Lcom/ss/android/socialbase/downloader/model/DownloadInfo;", "e", "Lcom/ss/android/socialbase/downloader/exception/BaseException;", "onProgress", "onSuccessed", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends AbsDownloadListener {
        final /* synthetic */ RealDownloadListener a;

        a(RealDownloadListener realDownloadListener) {
            this.a = realDownloadListener;
        }

        public void onProgress(DownloadInfo entity) {
            super.onProgress(entity);
            if (entity != null) {
                this.a.a().invoke(Integer.valueOf(entity.getDownloadProcess()));
            }
        }

        public void onFailed(DownloadInfo entity, BaseException e) {
            super.onFailed(entity, e);
            this.a.c().invoke(e);
        }

        public void onSuccessed(DownloadInfo entity) {
            super.onSuccessed(entity);
            this.a.b().invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        if (Downloader.getInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getStatus(i) == -3) {
            return;
        }
        Downloader.getInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).cancel(i);
    }
}
