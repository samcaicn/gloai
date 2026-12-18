package com.bytedance.android.livesdk.chatroom.backtrack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.backtrack.a;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.backtrace.AnchorBackRecordData;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: LiveAnchorBacktrackService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i implements IAnchorBacktrackService, com.ss.ugc.live.b.a.c_.g {
    private String a;
    private com.bytedance.ies.sdk.widgets.a b;
    private com.ss.ugc.live.b.a.c_.d c;
    private IAnchorBacktrackService.State d = IAnchorBacktrackService.State.IDLE;
    private AnchorBackRecordData e = null;
    private com.bytedance.android.livesdk.message.model.g f = null;
    private Disposable g = null;
    private Disposable h = null;
    private Disposable i = null;
    private int j = 0;
    private ValueAnimator k = null;
    private ValueAnimator l = null;

    static /* synthetic */ void a(i iVar, long j, long j2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, Animator.AnimatorListener animatorListener) {
        iVar.a(j, j2, (ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.wrapperContextForParams(animatorUpdateListener, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"), (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    public i(com.bytedance.ies.sdk.widgets.a aVar, String str) {
        this.a = str;
        this.b = aVar;
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.c = dVar;
        dVar.a(MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType(), this);
    }

    public void startBacktrack() {
        if (a(IAnchorBacktrackService.State.IDLE)) {
            a(IAnchorBacktrackService.State.IDLE, IAnchorBacktrackService.State.BACKTRACK_DOING);
            this.g = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).queryAnchorBacktrack(((Long) ZeusTransformUtils.preCheckCast(this.b.b("data_room_id", 0L), Long.class, "com.byted.broadcast.lite")).longValue(), com.bytedance.android.livesdk.utils.b.d()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Consumer<com.bytedance.android.live.network.response.d<AnchorBackRecordData>>() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.i.1
                public /* synthetic */ void accept(Object obj) throws Exception {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public void a(com.bytedance.android.live.network.response.d<AnchorBackRecordData> dVar) throws Exception {
                    if (dVar == null || dVar.data == null || TextUtils.isEmpty(((AnchorBackRecordData) ZeusTransformUtils.preCheckCast(dVar.data, AnchorBackRecordData.class, "com.byted.broadcast.lite")).executionId)) {
                        i.this.b("backtrack error", "invalid response");
                        i.this.a(IAnchorBacktrackService.State.BACKTRACK_DOING, IAnchorBacktrackService.State.IDLE);
                    } else {
                        i.this.e = (AnchorBackRecordData) ZeusTransformUtils.preCheckCast(dVar.data, AnchorBackRecordData.class, "com.byted.broadcast.lite");
                        i iVar = i.this;
                        i.a(iVar, iVar.e.waitSeconds, i.this.e.timeoutSeconds, new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.i.1.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                i.this.b(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
                            }
                        }, new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.i.1.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                super.onAnimationEnd(animator);
                                i.this.b("backtrack error", "timeout");
                                i.this.a(IAnchorBacktrackService.State.BACKTRACK_DOING, IAnchorBacktrackService.State.IDLE);
                            }
                        });
                    }
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$T-NdyFSmoFOLrQTO0DluQvW3ucg
                public final void accept(Object obj) {
                    i.this.a((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("exception: ");
        sb.append(th == null ? "null" : th.getMessage());
        b("backtrack error", sb.toString());
        a(IAnchorBacktrackService.State.BACKTRACK_DOING, IAnchorBacktrackService.State.IDLE);
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null || bVar2.getIntType() != MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType()) {
            return;
        }
        if (!a(IAnchorBacktrackService.State.BACKTRACK_DOING)) {
            b("handle message error", "check state error, current state: " + this.d);
            return;
        }
        com.bytedance.android.livesdk.message.model.g gVar = (com.bytedance.android.livesdk.message.model.g) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.g.class, "com.byted.broadcast.lite");
        if (!TextUtils.equals(this.e.executionId, gVar.c)) {
            b("handle message error", "check executionId error, current id: " + this.e.executionId + ", message id: " + gVar.c);
            return;
        }
        a();
        if (gVar.d && !TextUtils.isEmpty(gVar.a) && !CollectionUtils.isEmpty(gVar.b)) {
            this.f = gVar;
            a(IAnchorBacktrackService.State.BACKTRACK_DOING, IAnchorBacktrackService.State.BACKTRACK_DONE);
            return;
        }
        b("handle message error", "invalid message, executionId: " + gVar.c + ", success: " + gVar.d);
        a(IAnchorBacktrackService.State.BACKTRACK_DOING, IAnchorBacktrackService.State.IDLE);
    }

    public void startDownload(final String str) {
        if (a(IAnchorBacktrackService.State.BACKTRACK_DONE)) {
            a(IAnchorBacktrackService.State.BACKTRACK_DONE, IAnchorBacktrackService.State.DOWNLOAD);
            ArrayList arrayList = new ArrayList();
            String[] strArr = new String[this.f.b_.size()];
            final ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < this.f.b_.size(); i++) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(this.f.b_.get(i), String.class, "com.byted.broadcast.lite");
                String str3 = this.a + File.separator + i + "_" + Uri.parse(str2).getLastPathSegment();
                arrayList.add(new Pair<>(str2, str3));
                strArr[i] = str3;
                arrayList2.add(str3);
            }
            String str4 = this.a + File.separator + this.f.c + ".mp4";
            arrayList2.add(str4);
            this.h = Observable.concat(a(arrayList), a(strArr, str4), a(str4, str)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$OI6Azr3ZrlX7bN42lgTjdnm1QbU
                public final void accept(Object obj) {
                    i.this.b((Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$rUk9GVbcv6HtB6EFrLmdGgIFMIA
                public final void accept(Object obj) {
                    i.this.b(arrayList2, (Throwable) obj);
                }
            }, new Action() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$Mq-bL7GFEYF_EP_qbsIiZ_deFj0
                public final void run() {
                    i.this.a(arrayList2, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Integer num) throws Exception {
        a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list, Throwable th) throws Exception {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("exception: ");
        sb.append(th == null ? "null" : th.getMessage());
        b("download error", sb.toString());
        b(list2);
        if (a(IAnchorBacktrackService.State.DOWNLOAD)) {
            a(IAnchorBacktrackService.State.DOWNLOAD, IAnchorBacktrackService.State.BACKTRACK_DONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, String str) throws Exception {
        b((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        if (a(IAnchorBacktrackService.State.DOWNLOAD)) {
            a(IAnchorBacktrackService.State.DOWNLOAD, IAnchorBacktrackService.State.DONE, str);
            a(IAnchorBacktrackService.State.DONE, IAnchorBacktrackService.State.IDLE);
        }
    }

    public void startSaveDraft(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (a(IAnchorBacktrackService.State.BACKTRACK_DONE)) {
            a(IAnchorBacktrackService.State.BACKTRACK_DONE, IAnchorBacktrackService.State.SAVE_DRAFT);
            ArrayList arrayList = new ArrayList();
            String[] strArr = new String[this.f.b_.size()];
            final ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < this.f.b_.size(); i++) {
                String str = (String) ZeusTransformUtils.preCheckCast(this.f.b_.get(i), String.class, "com.byted.broadcast.lite");
                String str2 = this.a + File.separator + i + "_" + Uri.parse(str).getLastPathSegment();
                arrayList.add(new Pair<>(str, str2));
                strArr[i] = str2;
                arrayList2.add(str2);
            }
            String str3 = this.a + File.separator + this.f.c + ".mp4";
            String str4 = this.a + File.separator + this.f.c + "_" + System.currentTimeMillis() + ".mp4";
            arrayList2.add(str3);
            this.h = Observable.concat(a(arrayList), a(strArr, str3), a(str3, str4), a(context2, str4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$za0pOc8Fsmgq6NsqaDtaJn-pN-M
                public final void accept(Object obj) {
                    i.this.a((Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$tZWZng1kMI1b-BlAKIofgLE7b6o
                public final void accept(Object obj) {
                    i.this.a(arrayList2, (Throwable) obj);
                }
            }, new Action() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$JApFRSHAeB1rJXLtUhMx3VcOPjU
                public final void run() {
                    i.this.c(arrayList2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) throws Exception {
        a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, Throwable th) throws Exception {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("exception: ");
        sb.append(th == null ? "null" : th.getMessage());
        b("save draft error", sb.toString());
        b(list2);
        if (a(IAnchorBacktrackService.State.SAVE_DRAFT)) {
            a(IAnchorBacktrackService.State.SAVE_DRAFT, IAnchorBacktrackService.State.BACKTRACK_DONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(List list) throws Exception {
        b((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        if (a(IAnchorBacktrackService.State.SAVE_DRAFT)) {
            a(IAnchorBacktrackService.State.SAVE_DRAFT, IAnchorBacktrackService.State.DONE);
            a(IAnchorBacktrackService.State.DONE, IAnchorBacktrackService.State.IDLE);
        }
    }

    public void discardBacktrack() {
        if (a(IAnchorBacktrackService.State.BACKTRACK_DONE)) {
            a(IAnchorBacktrackService.State.BACKTRACK_DONE, IAnchorBacktrackService.State.IDLE);
        }
    }

    public IAnchorBacktrackService.State getState() {
        return this.d;
    }

    public int getProgress() {
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator == null) {
            return 0;
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }

    public int getOperationProgress() {
        return this.j;
    }

    public long getDuration() {
        com.bytedance.android.livesdk.message.model.g gVar = this.f;
        if (gVar == null) {
            return 0L;
        }
        return gVar.f - this.f.e_;
    }

    public String getM3u8Url() {
        com.bytedance.android.livesdk.message.model.g gVar = this.f;
        return gVar == null ? "" : gVar.a;
    }

    public void release() {
        a();
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            this.g.dispose();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.h.dispose();
        }
        Disposable disposable3 = this.i;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.i.dispose();
        }
        this.c.a(this);
        this.c = null;
        this.b = null;
    }

    private Observable<Integer> a(List<Pair<String, String>> list) {
        final List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$lVsouZJuOiq_yAxZLfbFQ7jyz2g
            public final void subscribe(ObservableEmitter observableEmitter) {
                i.this.a(list2, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, ObservableEmitter observableEmitter) throws Exception {
        new a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), new a.InterfaceC0053a(this, (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.livesdk.chatroom.backtrack.i.2
            final /* synthetic */ ObservableEmitter a;
            final /* synthetic */ i b;

            {
                ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(r4, ObservableEmitter.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = observableEmitter2;
            }

            @Override // com.bytedance.android.livesdk.chatroom.backtrack.a.InterfaceC0053a
            public void a(List<Pair<String, String>> list2) {
                this.a.onComplete();
            }

            @Override // com.bytedance.android.livesdk.chatroom.backtrack.a.InterfaceC0053a
            public void a(List<Pair<String, String>> list2, BaseException baseException) {
                ObservableEmitter observableEmitter2 = this.a;
                if (baseException == null) {
                    baseException = this.b.a("download failed.");
                }
                observableEmitter2.onError(baseException);
            }

            @Override // com.bytedance.android.livesdk.chatroom.backtrack.a.InterfaceC0053a
            public void a(int i) {
                this.a.onNext(Integer.valueOf((i * 90) / 100));
            }
        }).a();
    }

    private Observable<Integer> a(final String[] strArr, final String str) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$9zdB8jDq0xNuxwk2fxGtLA3jWuo
            public final void subscribe(ObservableEmitter observableEmitter) {
                i.this.a(strArr, str, observableEmitter);
            }
        }).subscribeOn(Schedulers.io());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String[] strArr, String str, ObservableEmitter observableEmitter) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        try {
            int concatVideo = ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).concatVideo(strArr, str);
            if (concatVideo == 0) {
                observableEmitter2.onNext(95);
                observableEmitter2.onComplete();
            } else {
                observableEmitter2.onError(a("concat failed with result " + concatVideo + "."));
            }
        } catch (Exception e) {
            observableEmitter2.onError(e);
        }
    }

    private Observable<Integer> a(final String str, final String str2) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$9kspe7edQIU8Mem9ve0VEsS-HYY
            public final void subscribe(ObservableEmitter observableEmitter) {
                i.this.a(str2, str, observableEmitter);
            }
        }).subscribeOn(Schedulers.io());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, ObservableEmitter observableEmitter) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        try {
            File file = new File(str);
            com.facebook.common.c.c.a(new File(str2), file);
            if (file.exists()) {
                observableEmitter2.onNext(100);
                observableEmitter2.onComplete();
            } else {
                observableEmitter2.onError(a("rename file failed."));
            }
        } catch (Exception e) {
            observableEmitter2.onError(e);
        }
    }

    private Observable<Integer> a(Context context, final String str) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$i$yqMCBdOO5pSWtsDXr6L1sar838E
            public final void subscribe(ObservableEmitter observableEmitter) {
                i.this.a(str, context2, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Context context, ObservableEmitter observableEmitter) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        IHostBusiness iHostBusiness = (IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.g.c cVar = new com.bytedance.android.live.base.model.g.c();
        cVar.a(str);
        cVar.b(360000);
        iHostBusiness.checkImportVideo(context2, cVar, new com.bytedance.android.live.base.model.g.a(this, observableEmitter2, str, iHostBusiness, context2) { // from class: com.bytedance.android.livesdk.chatroom.backtrack.i.3
            final /* synthetic */ ObservableEmitter a;
            final /* synthetic */ String b;
            final /* synthetic */ IHostBusiness c;
            final /* synthetic */ Context d;
            final /* synthetic */ i e;

            {
                ObservableEmitter observableEmitter3 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                IHostBusiness iHostBusiness2 = (IHostBusiness) ZeusTransformUtils.wrapperContextForParams(iHostBusiness, IHostBusiness.class, "com.byted.broadcast.lite");
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                this.e = this;
                this.a = observableEmitter3;
                this.b = str;
                this.c = iHostBusiness2;
                this.d = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
            }
        });
    }

    private void b(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (CollectionUtils.isEmpty(list2)) {
            return;
        }
        new com.bytedance.android.livesdk.chatroom.record.b().execute1(new String[][]{(String[]) list2.toArray(new String[0])});
    }

    private void a(long j, long j2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, Animator.AnimatorListener animatorListener) {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = (ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.wrapperContextForParams(animatorUpdateListener, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite");
        Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        a();
        ValueAnimator duration = ValueAnimator.ofInt(0, 100).setDuration(j * 1000);
        this.k = duration;
        duration.addUpdateListener(animatorUpdateListener2);
        this.k.start();
        ValueAnimator duration2 = ValueAnimator.ofInt(0, 100).setDuration(j2 * 1000);
        this.l = duration2;
        duration2.addListener(animatorListener2);
        this.l.start();
    }

    private void a() {
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.k.cancel();
            this.k = null;
        }
        ValueAnimator valueAnimator2 = this.l;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.l.cancel();
            this.l = null;
        }
    }

    private boolean a(IAnchorBacktrackService.State state) {
        return state == this.d;
    }

    private void a(int i) {
        this.j = i;
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (aVar != null) {
            aVar.a("data_backtrack_operation_progress_changed", new d(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (aVar != null) {
            aVar.a("data_backtrack_progress_changed", new e(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IAnchorBacktrackService.State state, IAnchorBacktrackService.State state2) {
        a(state, state2, (String) null);
    }

    private void a(IAnchorBacktrackService.State state, IAnchorBacktrackService.State state2, String str) {
        b("state_change", "pre state: " + state + ", cur state: " + state2);
        this.d = state2;
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (aVar != null) {
            aVar.a("data_backtrack_state_changed", new f(state, state2, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Exception a(String str) {
        return new RuntimeException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", str);
        hashMap.put("event_info", str2);
        AnchorBackRecordData anchorBackRecordData = this.e;
        hashMap.put("execution_id", anchorBackRecordData == null ? "" : anchorBackRecordData.executionId);
        j.b().a("ttlive_anchor_backtrack", hashMap);
    }
}
