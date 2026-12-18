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
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryDataSource;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfoResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.i;
import com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog;", "Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/BaseBroadcastLotteryDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "spanSizeLookup", "Lcom/bytedance/android/livesdk/widget/recyclerview/GridLayoutManager$SpanSizeLookup;", "fetchLotteryHistory", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOrientationChanged", "isPortrait", "", "setLotteryInfo", "lotteryInfoResult", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "Companion", "LotteryHistoryAdapter", "LotteryHistoryFooterViewHolder", "LotteryHistoryItemViewHolder", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastLotteryHistoryDialog extends BaseBroadcastLotteryDialog {
    public static final a b = new a(null);
    private i.c c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends m implements Function2<Integer, String, ab> {
        f() {
            super(2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$f$1, reason: invalid class name */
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
                LiveBroadcastLotteryHistoryDialog.this.i();
            }
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LiveBroadcastLotteryHistoryDialog.this.a(false);
            LiveBroadcastLotteryHistoryDialog.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryHistoryDialog", "fetchLotteryHistory failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lotteryInfoResult", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends m implements Function1<LotteryInfoResult, ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LotteryInfoResult) ZeusTransformUtils.preCheckCast(obj, LotteryInfoResult.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LotteryInfoResult lotteryInfoResult) {
            LiveBroadcastLotteryHistoryDialog.this.a(false);
            LiveBroadcastLotteryHistoryDialog.this.e();
            LiveBroadcastLotteryHistoryDialog.this.a(lotteryInfoResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends m implements Function0<ab> {
        h() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveBroadcastLotteryHistoryDialog.this.dismiss();
        }
    }

    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBroadcastLotteryHistoryDialog(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_float_window_lottery_dialog
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_float_window_lottery_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryHistoryDialog.<init>(android.content.Context):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle((CharSequence) ZeusTransformUtils.preCheckCast("福袋发放记录", CharSequence.class, "com.byted.broadcast.lite"));
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon")), ImageView.class, "com.byted.broadcast.lite");
        imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ic_dialog_back_icon, "drawable", "ic_dialog_back_icon"));
        imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        i();
    }

    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$onCreate$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveBroadcastLotteryHistoryDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        if (getD()) {
            return;
        }
        a(true);
        LotteryDataSource.a.a(0, (Function1<? super LotteryInfoResult, ab>) ZeusTransformUtils.preCheckCast(new e(), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new f(), Function2.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LotteryInfoResult lotteryInfoResult) {
        List<LotteryInfo> a2 = lotteryInfoResult != null ? lotteryInfoResult.a() : null;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            a("暂无发放记录");
            a("发放福袋", (Function0<ab>) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"));
            return;
        }
        b bVar = new b();
        i iVar = new i(bVar);
        iVar.a(true);
        LiveOuterRecyclerView liveOuterRecyclerView = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(a((LiveBroadcastLotteryHistoryDialog) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite")), LiveOuterRecyclerView.class, "com.byted.broadcast.lite");
        liveOuterRecyclerView.setPadding(0, ay.b(4), 0, ay.b(12));
        liveOuterRecyclerView.setClipToPadding(false);
        liveOuterRecyclerView.setVerticalScrollBarEnabled(false);
        liveOuterRecyclerView.setHorizontalScrollBarEnabled(false);
        com.bytedance.android.livesdk.widget.recyclerview.i iVar2 = new com.bytedance.android.livesdk.widget.recyclerview.i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveOuterRecyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        iVar2.a((i.c) ZeusTransformUtils.preCheckCast(iVar, i.c.class, "com.byted.broadcast.lite"));
        liveOuterRecyclerView.setLayoutManager((LiveOuterRecyclerView.g) ZeusTransformUtils.preCheckCast(iVar2, LiveOuterRecyclerView.g.class, "com.byted.broadcast.lite"));
        liveOuterRecyclerView.setItemAnimator((LiveOuterRecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, LiveOuterRecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        liveOuterRecyclerView.setAdapter((LiveOuterRecyclerView.a) ZeusTransformUtils.preCheckCast(bVar, LiveOuterRecyclerView.a.class, "com.byted.broadcast.lite"));
        this.c = (i.c) ZeusTransformUtils.preCheckCast(iVar, i.c.class, "com.byted.broadcast.lite");
        bVar.a(a2);
    }

    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$setLotteryInfo$spanSizeLookup$1", "Lcom/bytedance/android/livesdk/widget/recyclerview/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends i.c {
        final /* synthetic */ b b;

        i(b bVar) {
            this.b = bVar;
        }

        public int a(int i) {
            return (LiveBroadcastLotteryHistoryDialog.this.getG() != 1 && i < this.b.b() - 1) ? 1 : 2;
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog
    public void b(boolean z) {
        super.b(z);
        i.c cVar = this.c;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u0018\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0014\u0010\u001f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$LotteryHistoryAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "()V", "hasMore", "", "loadingStatus", "", "lotteries", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "Lkotlin/collections/ArrayList;", "offset", "addLotteryInfo", "", "lotteryInfoResult", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "getItemCount", "getItemViewType", "position", "loadMoreLotteryInfo", "notifyLoadMoreStatusChanged", "onAttachedToRecyclerView", "recyclerView", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "onBindViewTypeHolder", "holder", "onCreateViewTypeHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setLotteryInfo", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends v<v.b> {
        private int a;
        private final ArrayList<LotteryInfo> b = new ArrayList<>();
        private boolean c = true;
        private int d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lotteryInfoResult", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfoResult;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends m implements Function1<LotteryInfoResult, ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((LotteryInfoResult) ZeusTransformUtils.preCheckCast(obj, LotteryInfoResult.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(LotteryInfoResult lotteryInfoResult) {
                b.this.d = 0;
                b.this.a(lotteryInfoResult);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0047b extends m implements Function2<Integer, String, ab> {
            C0047b() {
                super(2);
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                b.this.d = -1;
                b.this.e();
                com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryHistoryDialog", "loadMoreLotteryHistory failed errorCode: " + i + ", errMsg: " + str);
            }
        }

        public final void a(List<LotteryInfo> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "lotteries");
            this.a = list2.size();
            this.b.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            d();
        }

        /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$LotteryHistoryAdapter$onAttachedToRecyclerView$1", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "newState", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends LiveOuterRecyclerView.l {
            c() {
            }

            public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i) {
                l.d(liveOuterRecyclerView, "recyclerView");
                if (i == 1 && b.this.c && b.this.d == -1 && !liveOuterRecyclerView.canScrollVertically(1)) {
                    b.this.a();
                    b.this.e();
                }
            }
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView) {
            l.d(liveOuterRecyclerView, "recyclerView");
            liveOuterRecyclerView.a((LiveOuterRecyclerView.l) ZeusTransformUtils.preCheckCast(new c(), LiveOuterRecyclerView.l.class, "com.byted.broadcast.lite"));
        }

        public final void a(LotteryInfoResult lotteryInfoResult) {
            List<LotteryInfo> a2 = lotteryInfoResult != null ? lotteryInfoResult.a() : null;
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                this.c = false;
                e();
            } else {
                this.b.addAll((Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite"));
                b(this.a, a2.size());
                this.a = this.b.size();
                e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a() {
            this.d = 1;
            LotteryDataSource.a.a(this.a, (Function1<? super LotteryInfoResult, ab>) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new C0047b(), Function2.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e() {
            c(this.a);
        }

        public v.b a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            if (i == 0) {
                return (v.b) ZeusTransformUtils.preCheckCast(new c(viewGroup), v.b.class, "com.byted.broadcast.lite");
            }
            return (v.b) ZeusTransformUtils.preCheckCast(new d(viewGroup), v.b.class, "com.byted.broadcast.lite");
        }

        public int a(int i) {
            return i >= this.b.size() ? 0 : 1;
        }

        public int b() {
            return this.b.size() + 1;
        }

        public void a(v.b bVar, int i) {
            CharSequence charSequence;
            l.d(bVar, "holder");
            if (i >= this.b.size()) {
                TextView a2 = ((c) ZeusTransformUtils.preCheckCast(bVar, c.class, "com.byted.broadcast.lite")).getA();
                if (this.c) {
                    int i2 = this.d;
                    if (i2 == -1) {
                        charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("加载失败，上划重试", CharSequence.class, "com.byted.broadcast.lite");
                    } else {
                        if (i2 == 0) {
                            a();
                        }
                        charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("加载中...", CharSequence.class, "com.byted.broadcast.lite");
                    }
                    a2.setText(charSequence);
                    return;
                }
                a2.setText((CharSequence) ZeusTransformUtils.preCheckCast("到底啦", CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            ((d) ZeusTransformUtils.preCheckCast(bVar, d.class, "com.byted.broadcast.lite")).a((LotteryInfo) ZeusTransformUtils.preCheckCast(this.b.get(i), LotteryInfo.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$LotteryHistoryFooterViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "rootView", "Landroid/widget/TextView;", "getRootView", "()Landroid/widget/TextView;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class c extends v.b {
        private final TextView a;

        public /* synthetic */ View a() {
            return (View) ZeusTransformUtils.preCheckCast(getA(), View.class, "com.byted.broadcast.lite");
        }

        public c(ViewGroup viewGroup) {
            l.d(viewGroup, "parent");
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            textView.setMaxLines(1);
            textView.setSingleLine();
            textView.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_white_50, "color", "ttlive_white_50")));
            textView.setTextSize(1, 12.0f);
            textView.setGravity(17);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("加载中...", CharSequence.class, "com.byted.broadcast.lite"));
            textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView.h(-1, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            this.a = textView;
        }

        /* renamed from: b, reason: from getter */
        public TextView getA() {
            return this.a;
        }
    }

    /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$LotteryHistoryItemViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "dateTv", "Landroid/widget/TextView;", "luckyTv", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "titleTv", "bind", "", "data", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class d extends v.b {
        public static final a a = new a(null);
        private static final SimpleDateFormat g = new SimpleDateFormat("yyyy/MM/dd HH:mm");
        private final View c;
        private final TextView d;
        private final TextView e;
        private final TextView f;

        public d(ViewGroup viewGroup) {
            l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_lottery_history_dialog_item, "layout", "ttlive_layout_lottery_history_dialog_item"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…alog_item, parent, false)");
            this.c = inflate;
            View findViewById = getC().findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE));
            l.b(findViewById, "rootView.findViewById(R.id.title)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = getC().findViewById(ZeusTransformUtils.mapRes(R.id.lucky_num, "id", "lucky_num"));
            l.b(findViewById2, "rootView.findViewById(R.id.lucky_num)");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = getC().findViewById(ZeusTransformUtils.mapRes(R.id.date, "id", "date"));
            l.b(findViewById3, "rootView.findViewById(R.id.date)");
            this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public View getC() {
            return this.c;
        }

        public final void a(LotteryInfo lotteryInfo) {
            ViewGroup.LayoutParams layoutParams = getC().getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            marginLayoutParams.bottomMargin = ay.b(8);
            marginLayoutParams.leftMargin = ay.b(16);
            marginLayoutParams.rightMargin = ay.b(16);
            if (lotteryInfo == null) {
                l.a();
            }
            this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast("钻石福袋：" + lotteryInfo.getPrizeCount() + "钻石", CharSequence.class, "com.byted.broadcast.lite"));
            this.e.setText((CharSequence) ZeusTransformUtils.preCheckCast(lotteryInfo.getRealLuckyCount() + "人中奖", CharSequence.class, "com.byted.broadcast.lite"));
            this.f.setText((CharSequence) ZeusTransformUtils.preCheckCast(g.format(new Date(lotteryInfo.getRealDrawTime() * ((long) 1000))), CharSequence.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: LiveBroadcastLotteryHistoryDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryHistoryDialog$LotteryHistoryItemViewHolder$Companion;", "", "()V", "DATE_FORMAT", "Ljava/text/SimpleDateFormat;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.e$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }
    }
}
