package com.bytedance.android.livesdk.viewmodel;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: CommonGuideViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0014J\u001c\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "durationDisposable", "Lio/reactivex/disposables/Disposable;", "stateMachine", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideStateMachine;", "getStateMachine", "()Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideStateMachine;", "onCleared", "", "onStateChanged", "from", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "to", "CommonGuideActionDismiss", "CommonGuideActionHandleSchema", "CommonGuideActionShow", "CommonGuideStateHandleSchema", "CommonGuideStateIdle", "CommonGuideStateMachine", "CommonGuideStateShow", "ICommonGuideAction", "ICommonGuideState", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.as.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonGuideViewModel extends ViewModel {
    private final f a;
    private Disposable b;
    private final CompositeDisposable c;

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideActionDismiss;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideAction;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements h {
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideStateIdle;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements i {
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideAction;", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface h {
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface i {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Long> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CommonGuideViewModel.this.getA().a((h) ZeusTransformUtils.preCheckCast(new a(), h.class, "com.byted.broadcast.lite"));
        }
    }

    public CommonGuideViewModel() {
        f fVar = new f();
        this.a = fVar;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        compositeDisposable.add(k.a(fVar.b()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends i, ? extends i>>() { // from class: com.bytedance.android.livesdk.as.a.1
            public /* synthetic */ void accept(Object obj) {
                a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final void a(n<? extends i, ? extends i> nVar) {
                CommonGuideViewModel.a(CommonGuideViewModel.this, (i) ZeusTransformUtils.preCheckCast(nVar.c(), i.class, "com.byted.broadcast.lite"), (i) ZeusTransformUtils.preCheckCast(nVar.d(), i.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    public static final /* synthetic */ void a(CommonGuideViewModel commonGuideViewModel, i iVar, i iVar2) {
        commonGuideViewModel.a((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), (i) ZeusTransformUtils.wrapperContextForParams(iVar2, i.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final f getA() {
        return this.a;
    }

    private final void a(i iVar, i iVar2) {
        Disposable disposable;
        i iVar3 = (i) ZeusTransformUtils.wrapperContextForParams(iVar2, i.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iVar3, CommonGuideStateShow.class)) {
            w message = ((CommonGuideStateShow) ZeusTransformUtils.preCheckCast(iVar3, CommonGuideStateShow.class, "com.byted.broadcast.lite")).getMessage();
            this.b = Observable.timer(message != null ? message.h : 10000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"));
        } else {
            if (!ZeusTransformUtils.instanceOf(iVar3, e.class) || (disposable = this.b) == null || disposable.isDisposed()) {
                return;
            }
            disposable.dispose();
        }
    }

    public void onCleared() {
        super.onCleared();
        if (!this.c.isDisposed()) {
            this.c.dispose();
        }
        Disposable disposable = this.b;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        disposable.dispose();
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideStateHandleSchema;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "schema", "", "(Ljava/lang/String;)V", "getSchema", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class CommonGuideStateHandleSchema implements i {

        /* renamed from: a, reason: from toString */
        private final String schema;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, CommonGuideStateHandleSchema.class)) {
                return l.a(this.schema, ((CommonGuideStateHandleSchema) ZeusTransformUtils.preCheckCast(other, CommonGuideStateHandleSchema.class, "com.byted.broadcast.lite")).schema);
            }
            return false;
        }

        public int hashCode() {
            String str = this.schema;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "CommonGuideStateHandleSchema(schema=" + this.schema + ")";
        }

        public CommonGuideStateHandleSchema(String str) {
            this.schema = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSchema() {
            return this.schema;
        }
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideStateShow;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "message", "Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;", "(Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;)V", "getMessage", "()Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$g, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class CommonGuideStateShow implements i {

        /* renamed from: a, reason: from toString */
        private final w message;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, CommonGuideStateShow.class)) {
                return l.a(this.message, ((CommonGuideStateShow) ZeusTransformUtils.preCheckCast(other, CommonGuideStateShow.class, "com.byted.broadcast.lite")).message);
            }
            return false;
        }

        public int hashCode() {
            w wVar = this.message;
            if (wVar != null) {
                return wVar.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "CommonGuideStateShow(message=" + this.message + ")";
        }

        public CommonGuideStateShow(w wVar) {
            this.message = wVar;
        }

        /* renamed from: a, reason: from getter */
        public final w getMessage() {
            return this.message;
        }
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideActionShow;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideAction;", "message", "Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;", "(Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;)V", "getMessage", "()Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements h {
        private final w a;

        public c(w wVar) {
            this.a = wVar;
        }

        /* renamed from: a, reason: from getter */
        public final w getA() {
            return this.a;
        }
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideActionHandleSchema;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideAction;", "schema", "", "(Ljava/lang/String;)V", "getSchema", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class CommonGuideActionHandleSchema implements h {

        /* renamed from: a, reason: from toString */
        private final String schema;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, CommonGuideActionHandleSchema.class)) {
                return l.a(this.schema, ((CommonGuideActionHandleSchema) ZeusTransformUtils.preCheckCast(other, CommonGuideActionHandleSchema.class, "com.byted.broadcast.lite")).schema);
            }
            return false;
        }

        public int hashCode() {
            String str = this.schema;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "CommonGuideActionHandleSchema(schema=" + this.schema + ")";
        }

        public CommonGuideActionHandleSchema(String str) {
            this.schema = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSchema() {
            return this.schema;
        }
    }

    /* compiled from: CommonGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$CommonGuideStateMachine;", "", "()V", "value", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "state", "setState", "(Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;)V", "stateObserver", "Lio/reactivex/subjects/BehaviorSubject;", "kotlin.jvm.PlatformType", "Lio/reactivex/Observable;", "transform", "", "action", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideAction;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.as.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f {
        private i a;
        private final BehaviorSubject<i> b;

        public f() {
            i iVar = (i) ZeusTransformUtils.preCheckCast(new e(), i.class, "com.byted.broadcast.lite");
            this.a = iVar;
            BehaviorSubject<i> createDefault = BehaviorSubject.createDefault(iVar);
            l.b(createDefault, "BehaviorSubject.createDefault(state)");
            this.b = createDefault;
        }

        private final void a(i iVar) {
            i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
            this.a = iVar2;
            this.b.onNext(iVar2);
        }

        /* renamed from: a, reason: from getter */
        public final i getA() {
            return this.a;
        }

        public final Observable<i> b() {
            return (Observable) ZeusTransformUtils.preCheckCast(this.b, Observable.class, "com.byted.broadcast.lite");
        }

        public final void a(h hVar) {
            h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
            l.d(hVar2, "action");
            if (ZeusTransformUtils.instanceOf(hVar2, c.class)) {
                a((i) ZeusTransformUtils.preCheckCast(new CommonGuideStateShow(((c) ZeusTransformUtils.preCheckCast(hVar2, c.class, "com.byted.broadcast.lite")).getA()), i.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(hVar2, CommonGuideActionHandleSchema.class)) {
                a((i) ZeusTransformUtils.preCheckCast(new CommonGuideStateHandleSchema(((CommonGuideActionHandleSchema) ZeusTransformUtils.preCheckCast(hVar2, CommonGuideActionHandleSchema.class, "com.byted.broadcast.lite")).getSchema()), i.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(hVar2, a.class)) {
                a((i) ZeusTransformUtils.preCheckCast(new e(), i.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
