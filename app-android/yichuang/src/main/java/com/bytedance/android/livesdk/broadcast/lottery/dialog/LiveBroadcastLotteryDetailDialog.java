package com.bytedance.android.livesdk.broadcast.lottery.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryDataSource;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.broadcast.lottery.model.CandidateUser;
import com.bytedance.android.livesdk.broadcast.lottery.model.GetLotteryUserResult;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryLuckyUser;
import com.bytedance.android.livesdk.chatroom.utils.x;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.i;
import com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: LiveBroadcastLotteryDetailDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0005\u001e\u001f !\"B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog;", "Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/BaseBroadcastLotteryDialog;", "Lcom/bytedance/android/livesdk/broadcast/lottery/LotteryService$OnLotteryStatusChangedListener;", "context", "Landroid/content/Context;", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;)V", "headerViewHolder", "Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$LotteryHeaderViewHolder;", "recyclerView", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "spanSizeLookup", "Lcom/bytedance/android/livesdk/widget/recyclerview/GridLayoutManager$SpanSizeLookup;", "dismiss", "", "fetchLotteryInfo", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onLotteryStatusChanged", "onOrientationChanged", "isPortrait", "", "onTimerTick", "timeRemainInSecond", "", "setLotteryInfo", "lotteryInfoResult", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "Companion", "LotteryFooterViewHolder", "LotteryHeaderViewHolder", "LotteryLuckyUserViewHolder", "LotteryUserAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastLotteryDetailDialog extends BaseBroadcastLotteryDialog implements LotteryService.a {
    public static final a b = new a(null);
    private static WeakReference<LiveBroadcastLotteryDetailDialog> g;
    private LotteryInfo c;
    private LiveOuterRecyclerView d;
    private c e;
    private i.c f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"fetchFailed", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends m implements Function0<ab> {
        f() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$f$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                LiveBroadcastLotteryDetailDialog.this.j();
            }
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveBroadcastLotteryDetailDialog.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lotteryInfoResult", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends m implements Function1<GetLotteryUserResult, ab> {
        final /* synthetic */ f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(f fVar) {
            super(1);
            this.b = fVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GetLotteryUserResult) ZeusTransformUtils.preCheckCast(obj, GetLotteryUserResult.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GetLotteryUserResult getLotteryUserResult) {
            LiveBroadcastLotteryDetailDialog.this.a(false);
            LotteryInfo a = getLotteryUserResult != null ? getLotteryUserResult.getA() : null;
            if (a != null) {
                LiveBroadcastLotteryDetailDialog.this.c = a;
                LiveBroadcastLotteryDetailDialog.this.a(getLotteryUserResult, a);
            } else {
                com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryDetailDialog", "fetchLotteryUserInfo failed lotteryUserInfo is null");
                this.b.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends m implements Function2<Integer, String, ab> {
        final /* synthetic */ f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(f fVar) {
            super(2);
            this.b = fVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LiveBroadcastLotteryDetailDialog.this.a(false);
            this.b.a();
            com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryDetailDialog", "fetchLotteryUserInfo failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends m implements Function0<ab> {
        i() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LotteryService lotteryService = LotteryService.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastLotteryDetailDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            lotteryService.b(context);
            LiveBroadcastLotteryDetailDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends m implements Function0<ab> {
        j() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveBroadcastLotteryDetailDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends m implements Function0<ab> {
        k() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LotteryService lotteryService = LotteryService.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastLotteryDetailDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            lotteryService.b(context);
            LiveBroadcastLotteryDetailDialog.this.dismiss();
        }
    }

    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$Companion;", "", "()V", "TAG", "", "dialogRef", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog;", "getDialogRef", "()Ljava/lang/ref/WeakReference;", "setDialogRef", "(Ljava/lang/ref/WeakReference;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final WeakReference<LiveBroadcastLotteryDetailDialog> a() {
            return LiveBroadcastLotteryDetailDialog.g;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBroadcastLotteryDetailDialog(android.content.Context r3, com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "lotteryInfo"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryDetailDialog.<init>(android.content.Context, com.bytedance.android.livesdk.broadcast.d.b.i):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle((CharSequence) ZeusTransformUtils.preCheckCast("钻石福袋", CharSequence.class, "com.byted.broadcast.lite"));
        if (!LotteryService.a(this.c)) {
            g = new WeakReference<>(this);
            LotteryService.a.a((LotteryService.a) ZeusTransformUtils.preCheckCast(this, LotteryService.a.class, "com.byted.broadcast.lite"));
        }
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (this.c.getStatus() > 3) {
            a(new GetLotteryUserResult(this.c), this.c);
            return;
        }
        f fVar = new f();
        if (getD()) {
            return;
        }
        a(true);
        LotteryDataSource.a.a(this.c.getLotteryId(), this.c.getStatus() == 2 ? 11 : 10, (Function1) ZeusTransformUtils.preCheckCast(new g(fVar), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new h(fVar), Function2.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(GetLotteryUserResult getLotteryUserResult, LotteryInfo lotteryInfo) {
        String str;
        e eVar;
        c cVar;
        int status = lotteryInfo.getStatus();
        if (status == 2) {
            a("再发一个", (Function0<ab>) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
            str = "本场0人参与，0人获得福袋";
        } else if (status == 4) {
            a("知道了", (Function0<ab>) ZeusTransformUtils.preCheckCast(new j(), Function0.class, "com.byted.broadcast.lite"));
            str = "福袋审核中，预计 2-10 分钟";
        } else if (status == 5) {
            a("重新发放", (Function0<ab>) ZeusTransformUtils.preCheckCast(new k(), Function0.class, "com.byted.broadcast.lite"));
            str = "福袋审核未通过";
        } else {
            e();
            str = "还没有人参与，快邀请大家吧";
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(s.b((Collection) ZeusTransformUtils.preCheckCast(lotteryInfo.h(), Collection.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(getLotteryUserResult.b(), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (hashSet.add(((CandidateUser) ZeusTransformUtils.preCheckCast(obj, CandidateUser.class, "com.byted.broadcast.lite")).getC())) {
                arrayList.add(obj);
            }
        }
        List<? extends CandidateUser> list = (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        if (list.isEmpty()) {
            if (this.d != null || (cVar = this.e) == null) {
                this.d = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast((Object) null, LiveOuterRecyclerView.class, "com.byted.broadcast.lite");
                this.e = new c(a(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_lottery_detail_empty_dialog, "layout", "ttlive_layout_lottery_detail_empty_dialog"))).a(lotteryInfo);
            } else {
                if (cVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                cVar.a(lotteryInfo);
            }
            if (lotteryInfo.getStatus() == 5) {
                c cVar2 = this.e;
                if (cVar2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                ((ImageView) ZeusTransformUtils.preCheckCast(cVar2.getG().findViewById(ZeusTransformUtils.mapRes(R.id.empty_icon, "id", "empty_icon")), ImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ic_dialog_lottery_loading_failed, "drawable", "ic_dialog_lottery_loading_failed"));
            }
            c cVar3 = this.e;
            if (cVar3 == null) {
                kotlin.jvm.internal.l.a();
            }
            View findViewById = cVar3.getG().findViewById(ZeusTransformUtils.mapRes(R.id.empty_text, "id", "empty_text"));
            kotlin.jvm.internal.l.b(findViewById, "headerViewHolder!!.rootV…extView>(R.id.empty_text)");
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        LiveOuterRecyclerView liveOuterRecyclerView = this.d;
        if (liveOuterRecyclerView == null) {
            this.e = (c) ZeusTransformUtils.preCheckCast((Object) null, c.class, "com.byted.broadcast.lite");
            eVar = new e();
            l lVar = new l(eVar);
            lVar.a(true);
            View a2 = a((LiveBroadcastLotteryDetailDialog) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite"));
            LiveOuterRecyclerView liveOuterRecyclerView2 = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(a2, LiveOuterRecyclerView.class, "com.byted.broadcast.lite");
            liveOuterRecyclerView2.setPadding(0, 0, 0, ay.b(12));
            liveOuterRecyclerView2.setClipToPadding(false);
            liveOuterRecyclerView2.setVerticalScrollBarEnabled(false);
            liveOuterRecyclerView2.setHorizontalScrollBarEnabled(false);
            com.bytedance.android.livesdk.widget.recyclerview.i iVar = new com.bytedance.android.livesdk.widget.recyclerview.i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveOuterRecyclerView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
            iVar.a((i.c) ZeusTransformUtils.preCheckCast(lVar, i.c.class, "com.byted.broadcast.lite"));
            liveOuterRecyclerView2.setLayoutManager((LiveOuterRecyclerView.g) ZeusTransformUtils.preCheckCast(iVar, LiveOuterRecyclerView.g.class, "com.byted.broadcast.lite"));
            liveOuterRecyclerView2.setItemAnimator((LiveOuterRecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, LiveOuterRecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
            liveOuterRecyclerView2.setAdapter((LiveOuterRecyclerView.a) ZeusTransformUtils.preCheckCast(eVar, LiveOuterRecyclerView.a.class, "com.byted.broadcast.lite"));
            this.d = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(a2, LiveOuterRecyclerView.class, "com.byted.broadcast.lite");
            this.f = (i.c) ZeusTransformUtils.preCheckCast(lVar, i.c.class, "com.byted.broadcast.lite");
        } else {
            if (liveOuterRecyclerView == null) {
                kotlin.jvm.internal.l.a();
            }
            LiveOuterRecyclerView.a adapter = liveOuterRecyclerView.getAdapter();
            if (adapter == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryDetailDialog.LotteryUserAdapter");
            }
            eVar = (e) ZeusTransformUtils.preCheckCast(adapter, e.class, "com.byted.broadcast.lite");
        }
        eVar.a(lotteryInfo, list);
    }

    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$setLotteryInfo$spanSizeLookup$1", "Lcom/bytedance/android/livesdk/widget/recyclerview/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends i.c {
        final /* synthetic */ e b;

        l(e eVar) {
            this.b = eVar;
        }

        public int a(int i) {
            return (i == 0 || LiveBroadcastLotteryDetailDialog.this.getG() == 1 || i >= this.b.b() - 1) ? 2 : 1;
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog
    public void b(boolean z) {
        super.b(z);
        i.c cVar = this.f;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.LotteryService.a
    public void a(LotteryInfo lotteryInfo) {
        if (lotteryInfo == null || lotteryInfo.getStatus() == this.c.getStatus()) {
            return;
        }
        this.c = lotteryInfo;
        j();
        if (LotteryService.a(lotteryInfo)) {
            LotteryService.a.c((LotteryInfo) null);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.LotteryService.a
    public void a(long j2) {
        if (this.e == null) {
            LiveOuterRecyclerView liveOuterRecyclerView = this.d;
            LiveOuterRecyclerView.v d2 = liveOuterRecyclerView != null ? liveOuterRecyclerView.d(0) : null;
            if (!ZeusTransformUtils.instanceOf(d2, v.c.class)) {
                d2 = null;
            }
            v.c cVar = (v.c) ZeusTransformUtils.preCheckCast(d2, v.c.class, "com.byted.broadcast.lite");
            v.b A = cVar != null ? cVar.A() : null;
            this.e = (c) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(A, c.class) ? A : null, c.class, "com.byted.broadcast.lite");
        }
        c cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.a(j2);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        g = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, "com.byted.broadcast.lite");
        LotteryService.a.b((LotteryService.a) ZeusTransformUtils.preCheckCast(this, LotteryService.a.class, "com.byted.broadcast.lite"));
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u001c\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$LotteryUserAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "()V", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "userList", "", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/CandidateUser;", "getItemCount", "", "getItemViewType", "position", "onBindViewTypeHolder", "", "holder", "onCreateViewTypeHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setUsers", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends v<v.b> {
        private LotteryInfo a;
        private List<? extends CandidateUser> b = s.a();

        public final void a(LotteryInfo lotteryInfo, List<? extends CandidateUser> list) {
            List<? extends CandidateUser> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(lotteryInfo, "lotteryInfo");
            kotlin.jvm.internal.l.d(list2, "userList");
            this.a = lotteryInfo;
            this.b = list2;
            d();
        }

        public v.b a(ViewGroup viewGroup, int i) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            if (i == 0) {
                return (v.b) ZeusTransformUtils.preCheckCast(new c(viewGroup), v.b.class, "com.byted.broadcast.lite");
            }
            if (i == 2) {
                return (v.b) ZeusTransformUtils.preCheckCast(new b(viewGroup), v.b.class, "com.byted.broadcast.lite");
            }
            return (v.b) ZeusTransformUtils.preCheckCast(new d(viewGroup), v.b.class, "com.byted.broadcast.lite");
        }

        public int a(int i) {
            if (i == 0) {
                return 0;
            }
            return i > this.b.size() ? 2 : 1;
        }

        public int b() {
            return this.b.size() + 2;
        }

        public void a(v.b bVar, int i) {
            kotlin.jvm.internal.l.d(bVar, "holder");
            if (i == 0) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(bVar, c.class, "com.byted.broadcast.lite");
                LotteryInfo lotteryInfo = this.a;
                if (lotteryInfo == null) {
                    kotlin.jvm.internal.l.c("lotteryInfo");
                }
                cVar.a(lotteryInfo);
                return;
            }
            if (i > this.b.size()) {
                return;
            }
            ((d) ZeusTransformUtils.preCheckCast(bVar, d.class, "com.byted.broadcast.lite")).a((CandidateUser) ZeusTransformUtils.preCheckCast(this.b.get(i - 1), CandidateUser.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$LotteryHeaderViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "rootView", "Landroid/view/View;", "(Landroid/view/View;)V", "joinCountTv", "Landroid/widget/TextView;", "luckyCountTv", "prizeCountTv", "getRootView", "()Landroid/view/View;", "timeMinutesTv", "timeSecondsTv", "bind", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "setTimeRemain", "", "timeRemainInSecond", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends v.b {
        private final TextView a;
        private final TextView c;
        private final TextView d;
        private final TextView e;
        private final TextView f;
        private final View g;

        /* renamed from: a, reason: from getter */
        public View getG() {
            return this.g;
        }

        public c(View view) {
            kotlin.jvm.internal.l.d(view, "rootView");
            this.g = view;
            View findViewById = getG().findViewById(ZeusTransformUtils.mapRes(R.id.time_remind_minutes, "id", "time_remind_minutes"));
            kotlin.jvm.internal.l.b(findViewById, "rootView.findViewById(R.id.time_remind_minutes)");
            this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = getG().findViewById(ZeusTransformUtils.mapRes(R.id.time_remind_seconds, "id", "time_remind_seconds"));
            kotlin.jvm.internal.l.b(findViewById2, "rootView.findViewById(R.id.time_remind_seconds)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = getG().findViewById(ZeusTransformUtils.mapRes(R.id.prize_count, "id", "prize_count"));
            kotlin.jvm.internal.l.b(findViewById3, "rootView.findViewById(R.id.prize_count)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = getG().findViewById(ZeusTransformUtils.mapRes(R.id.lucky_count, "id", "lucky_count"));
            kotlin.jvm.internal.l.b(findViewById4, "rootView.findViewById(R.id.lucky_count)");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
            View findViewById5 = getG().findViewById(ZeusTransformUtils.mapRes(R.id.join_count, "id", "join_count"));
            kotlin.jvm.internal.l.b(findViewById5, "rootView.findViewById(R.id.join_count)");
            this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(android.view.ViewGroup r6) {
            /*
                r5 = this;
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.l.d(r6, r0)
                android.content.Context r0 = r6.getContext()
                java.lang.String r1 = "com.byted.broadcast.lite"
                android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
                java.lang.Class<android.content.Context> r2 = android.content.Context.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
                android.content.Context r0 = (android.content.Context) r0
                android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
                int r2 = com.byted.broadcast.lite.R.layout.ttlive_layout_lottery_detail_dialog_header
                java.lang.String r3 = "layout"
                java.lang.String r4 = "ttlive_layout_lottery_detail_dialog_header"
                int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
                r3 = 0
                android.view.View r6 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r2, r6, r3, r1)
                java.lang.String r0 = "LayoutInflater.from(pare…og_header, parent, false)"
                kotlin.jvm.internal.l.b(r6, r0)
                r5.<init>(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryDetailDialog.c.<init>(android.view.ViewGroup):void");
        }

        public final c a(LotteryInfo lotteryInfo) {
            kotlin.jvm.internal.l.d(lotteryInfo, "lotteryInfo");
            c cVar = (c) ZeusTransformUtils.preCheckCast(this, c.class, "com.byted.broadcast.lite");
            long prizeCount = lotteryInfo.getPrizeCount();
            cVar.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(prizeCount), CharSequence.class, "com.byted.broadcast.lite"));
            cVar.f.setText((CharSequence) ZeusTransformUtils.preCheckCast(lotteryInfo.getCandidateNum() + "人已参与", CharSequence.class, "com.byted.broadcast.lite"));
            long j = 0;
            if (LotteryService.a(lotteryInfo)) {
                cVar.e.setText((CharSequence) ZeusTransformUtils.preCheckCast(lotteryInfo.getRealLuckyCount() + "人已获得", CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                long coerceAtLeast = RangesKt.coerceAtLeast(lotteryInfo.getLuckyCount(), 1L);
                cVar.e.setText((CharSequence) ZeusTransformUtils.preCheckCast(coerceAtLeast + "人可得（平均每人" + (prizeCount / coerceAtLeast) + (char) 65289, CharSequence.class, "com.byted.broadcast.lite"));
                if (lotteryInfo.getStatus() == 1) {
                    j = com.bytedance.android.livesdk.broadcast.lottery.model.j.a(lotteryInfo);
                }
            }
            cVar.a(j);
            return (c) ZeusTransformUtils.preCheckCast(this, c.class, "com.byted.broadcast.lite");
        }

        public final void a(long j) {
            n<String, String> b = LotteryService.b(j);
            this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(b.a(), CharSequence.class, "com.byted.broadcast.lite"));
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(b.b(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$LotteryFooterViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends v.b {
        private final View a;

        public b(ViewGroup viewGroup) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            textView.setMaxLines(1);
            textView.setSingleLine();
            textView.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_white_50, "color", "ttlive_white_50")));
            textView.setTextSize(1, 12.0f);
            textView.setGravity(17);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("到底啦", CharSequence.class, "com.byted.broadcast.lite"));
            textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView.h(-1, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            this.a = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public View getA() {
            return this.a;
        }
    }

    /* compiled from: LiveBroadcastLotteryDetailDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryDetailDialog$LotteryLuckyUserViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "avatarView", "Landroid/widget/ImageView;", "awardView", "Landroid/widget/TextView;", "nameView", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "bind", "", "user", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/CandidateUser;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class d extends v.b {
        private final View a;
        private final ImageView c;
        private final TextView d;
        private final TextView e;

        public d(ViewGroup viewGroup) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_lottery_detail_dialog_item, "layout", "ttlive_layout_lottery_detail_dialog_item"), viewGroup, false, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(pare…alog_item, parent, false)");
            this.a = inflate;
            View findViewById = getA().findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar"));
            kotlin.jvm.internal.l.b(findViewById, "rootView.findViewById(R.id.avatar)");
            this.c = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = getA().findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name"));
            kotlin.jvm.internal.l.b(findViewById2, "rootView.findViewById(R.id.name)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = getA().findViewById(ZeusTransformUtils.mapRes(R.id.award, "id", "award"));
            kotlin.jvm.internal.l.b(findViewById3, "rootView.findViewById(R.id.award)");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public View getA() {
            return this.a;
        }

        public final void a(CandidateUser candidateUser) {
            Class<CharSequence> cls;
            String str;
            kotlin.jvm.internal.l.d(candidateUser, "user");
            this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(candidateUser.getA(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView = this.e;
            if (ZeusTransformUtils.instanceOf(candidateUser, LotteryLuckyUser.class)) {
                cls = CharSequence.class;
                str = "已获得";
            } else {
                cls = CharSequence.class;
                str = "已参与";
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, cls, "com.byted.broadcast.lite"));
            x.a(this.c, ImageModel.genBy(candidateUser.getB()), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
    }
}
