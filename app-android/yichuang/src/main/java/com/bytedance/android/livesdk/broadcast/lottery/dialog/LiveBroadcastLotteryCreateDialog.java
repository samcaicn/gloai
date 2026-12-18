package com.bytedance.android.livesdk.broadcast.lottery.dialog;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryDataSource;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.broadcast.lottery.model.CustomizableOption;
import com.bytedance.android.livesdk.broadcast.lottery.model.JoinType;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryConfig;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryDefaultConfig;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.broadcast.lottery.model.MemberType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;

/* compiled from: LiveBroadcastLotteryCreateDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002JT\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"2#\u0010#\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00190$H\u0002¢\u0006\u0002\u0010(JT\u0010\u001c\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"2#\u0010#\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00190$H\u0002¢\u0006\u0002\u0010+J0\u0010,\u001a\u00020\u00192\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170.2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010\u001fH\u0002J.\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00152\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00170.2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010.H\u0002J\b\u00104\u001a\u00020\u001fH\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001fH\u0002J\u0012\u00108\u001a\u00020\u00192\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\u0010\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\bH\u0014J\u0017\u0010=\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010>J\u0010\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\rH\u0002J\u0010\u0010A\u001a\u00020\u00192\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010D\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u000fH\u0002J\u0017\u0010E\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010>J\u0017\u0010F\u001a\u00020\u00192\b\u0010G\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010>JJ\u0010H\u001a\u00020\u00192\b\u0010I\u001a\u0004\u0018\u00010\u00052\u0006\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u00052!\u0010L\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00190$H\u0002¢\u0006\u0002\u0010MJ\u0010\u0010N\u001a\u00020\u00192\u0006\u0010B\u001a\u00020CH\u0002J\u0018\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0013H\u0002J\b\u0010S\u001a\u00020\u0019H\u0002JI\u0010T\u001a\u00020Q*\u00020\u00152\u0006\u0010U\u001a\u0002062\u0006\u0010V\u001a\u00020\b2\b\b\u0002\u0010W\u001a\u00020\b2!\u0010X\u001a\u001d\u0012\u0013\u0012\u00110Q¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(Y\u0012\u0004\u0012\u00020\u00190$H\u0002J\f\u0010Z\u001a\u00020\u0019*\u00020QH\u0002J\f\u0010[\u001a\u00020\u0019*\u00020QH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog;", "Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/BaseBroadcastLotteryDialog;", "context", "Landroid/content/Context;", "roomId", "", "(Landroid/content/Context;J)V", "canCreateLottery", "", "diamondCount", "fansLevel", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType$Fans;", "joinType", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/JoinType;", "memberType", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/MemberType;", "peopleCount", "time", "addTopRightButton", "Landroid/view/View;", "dialogBtnGroup", "Landroid/view/ViewGroup;", "resId", "", "addTopRightButtons", "", "createLottery", "fetchLotteryConfig", "fillButtonGroup", "parent", "format", "", "defaultOptionOrNull", "optionConfig", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/CustomizableOption;", "setCount", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "count", "(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/Long;Lcom/bytedance/android/livesdk/broadcast/lottery/model/CustomizableOption;Lkotlin/jvm/functions/Function1;)V", "viewId", "defaultOption", "(ILjava/lang/String;Ljava/lang/Long;Lcom/bytedance/android/livesdk/broadcast/lottery/model/CustomizableOption;Lkotlin/jvm/functions/Function1;)V", "fillJoinTypeGroup", "lotteryConditionTypes", "", "defaultConditionTypes", "defaultCommand", "fillMemberTypeGroup", "fansLevelGroup", "userConditionTypes", "getLotteryConditions", "getTextWithWriteIcon", "", "text", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOrientationChanged", "isPortrait", "setDiamondCount", "(Ljava/lang/Long;)V", "setJoinType", "type", "setLotteryConfig", "lotteryConfig", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryConfig;", "setMemberType", "setPeopleCount", "setTime", "minute", "showNumberInputDialog", "currentCount", "lowerLimit", "upperLimit", "onConfirm", "(Ljava/lang/Long;JJLkotlin/jvm/functions/Function1;)V", "showTitleTipView", "showTokenInputDialog", "tokenInput", "Landroid/widget/TextView;", "tokenClear", "updateDiamondTotal", "addButton", "btnText", "selected", "repeatable", "onClickListener", "button", "select", "unselect", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastLotteryCreateDialog extends BaseBroadcastLotteryDialog {
    public static final a b = new a(null);
    private boolean c;
    private MemberType.b d;
    private long e;
    private long f;
    private MemberType g;
    private JoinType h;
    private long i;
    private final long j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"fetchFailed", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends kotlin.jvm.internal.m implements Function0<ab> {
        g() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$g$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                LiveBroadcastLotteryCreateDialog.this.i();
            }
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveBroadcastLotteryCreateDialog.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lotteryConfig", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryConfig;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function1<LotteryConfig, ab> {
        final /* synthetic */ g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(g gVar) {
            super(1);
            this.b = gVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$h$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                LiveBroadcastLotteryCreateDialog.this.m();
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LotteryConfig) ZeusTransformUtils.preCheckCast(obj, LotteryConfig.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LotteryConfig lotteryConfig) {
            LiveBroadcastLotteryCreateDialog.this.a(false);
            if (lotteryConfig == null) {
                this.b.a();
                com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryCreateDialog", "fetchLotteryConfig failed lotteryConfig is null");
            } else {
                LiveBroadcastLotteryCreateDialog.this.a("发起福袋", (Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
                LiveBroadcastLotteryCreateDialog.this.a(lotteryConfig);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "button", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ LiveBroadcastLotteryCreateDialog a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CustomizableOption c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog, Function1 function1, CustomizableOption customizableOption, String str) {
            super(1);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = liveBroadcastLotteryCreateDialog;
            this.b = function12;
            this.c = customizableOption;
            this.d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "count", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$k$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<Long, ab> {
            final /* synthetic */ Long b;
            final /* synthetic */ TextView c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Long l, TextView textView) {
                super(1);
                this.b = l;
                this.c = textView;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
                return ab.a;
            }

            public final void a(long j) {
                Long l = this.b;
                if (l != null && l.longValue() == j) {
                    return;
                }
                TextView textView = this.c;
                LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog = k.this.a;
                z zVar = z.a;
                String format = String.format(k.this.d, Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
                textView.setText(liveBroadcastLotteryCreateDialog.b(format));
                this.c.setTag(Long.valueOf(j));
                k.this.b.invoke(Long.valueOf(j));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "button");
            Long l = (Long) ZeusTransformUtils.preCheckCast(textView.getTag(), Long.class, "com.byted.broadcast.lite");
            this.b.invoke(l);
            LiveBroadcastLotteryCreateDialog.a(this.a, l, this.c.getLowerLimit(), this.c.getUpperLimit(), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(l, textView), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function1<LotteryInfo, ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LotteryInfo) ZeusTransformUtils.preCheckCast(obj, LotteryInfo.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LotteryInfo lotteryInfo) {
            LiveBroadcastLotteryCreateDialog.this.a(false);
            if (lotteryInfo == null) {
                au.b("福袋发起失败");
                com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryCreateDialog", "createLottery failed lotteryInfo is null");
            } else {
                if (lotteryInfo.getStatus() == 5) {
                    au.b("福袋审核未通过");
                    return;
                }
                LotteryService.a.b(lotteryInfo);
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastLotteryCreateDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                new LiveBroadcastLotteryDetailDialog(context, lotteryInfo).show();
                LiveBroadcastLotteryCreateDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        f() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LiveBroadcastLotteryCreateDialog.this.a(false);
            String str2 = i > 0 ? str : "福袋发起失败";
            au.b(str2);
            FloatWindowEvents.a.a(str2);
            com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryCreateDialog", "createLottery failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        final /* synthetic */ g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(g gVar) {
            super(2);
            this.b = gVar;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LiveBroadcastLotteryCreateDialog.this.a(false);
            this.b.a();
            com.bytedance.android.live.core.b_.a.e("LiveBroadcastLotteryCreateDialog", "fetchLotteryConfig failed errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$fillButtonGroup$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ long a;
        final /* synthetic */ LiveBroadcastLotteryCreateDialog b;
        final /* synthetic */ long c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ w.a e;
        final /* synthetic */ String f;
        final /* synthetic */ ViewGroup g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(long j, LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog, long j2, Function1 function1, w.a aVar, String str, ViewGroup viewGroup) {
            super(1);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = j;
            this.b = liveBroadcastLotteryCreateDialog;
            this.c = j2;
            this.d = function12;
            this.e = aVar;
            this.f = str;
            this.g = viewGroup;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            this.d.invoke(Long.valueOf(this.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$fillJoinTypeGroup$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ w.d c;
        final /* synthetic */ ViewGroup d;
        final /* synthetic */ TextView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(ViewGroup viewGroup, w.d dVar, ViewGroup viewGroup2, TextView textView) {
            super(1);
            this.b = viewGroup;
            this.c = dVar;
            this.d = viewGroup2;
            this.e = textView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            ViewGroup viewGroup = this.d;
            kotlin.jvm.internal.l.b(viewGroup, "tokenInputParent");
            ay.c((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
            TextView textView2 = this.e;
            kotlin.jvm.internal.l.b(textView2, "tokenInput");
            String obj = textView2.getText().toString();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                LiveBroadcastLotteryCreateDialog.this.a((JoinType) ZeusTransformUtils.preCheckCast(JoinType.a.a(), JoinType.class, "com.byted.broadcast.lite"));
            } else {
                LiveBroadcastLotteryCreateDialog.this.a((JoinType) ZeusTransformUtils.preCheckCast(new JoinType.c(obj), JoinType.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$fillJoinTypeGroup$2$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ w.d c;
        final /* synthetic */ ViewGroup d;
        final /* synthetic */ TextView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ViewGroup viewGroup, w.d dVar, ViewGroup viewGroup2, TextView textView) {
            super(1);
            this.b = viewGroup;
            this.c = dVar;
            this.d = viewGroup2;
            this.e = textView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            ViewGroup viewGroup = this.d;
            kotlin.jvm.internal.l.b(viewGroup, "tokenInputParent");
            ay.a((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
            LiveBroadcastLotteryCreateDialog.this.a((JoinType) ZeusTransformUtils.preCheckCast(JoinType.b.b, JoinType.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$fillMemberTypeGroup$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ w.a b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ w.d d;
        final /* synthetic */ ViewGroup e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(w.a aVar, ViewGroup viewGroup, w.d dVar, ViewGroup viewGroup2) {
            super(1);
            this.b = aVar;
            this.c = viewGroup;
            this.d = dVar;
            this.e = viewGroup2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            ay.c((View) ZeusTransformUtils.preCheckCast(this.e, View.class, "com.byted.broadcast.lite"));
            LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog = LiveBroadcastLotteryCreateDialog.this;
            liveBroadcastLotteryCreateDialog.a((MemberType) ZeusTransformUtils.preCheckCast(liveBroadcastLotteryCreateDialog.d, MemberType.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$fillMemberTypeGroup$3$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ w.a b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ w.d d;
        final /* synthetic */ ViewGroup e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(w.a aVar, ViewGroup viewGroup, w.d dVar, ViewGroup viewGroup2) {
            super(1);
            this.b = aVar;
            this.c = viewGroup;
            this.d = dVar;
            this.e = viewGroup2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            ay.a((View) ZeusTransformUtils.preCheckCast(this.e, View.class, "com.byted.broadcast.lite"));
            LiveBroadcastLotteryCreateDialog.this.a((MemberType) ZeusTransformUtils.preCheckCast(MemberType.c.a, MemberType.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ ViewGroup b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(ViewGroup viewGroup) {
            super(1);
            this.b = viewGroup;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            ay.a((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"));
            LiveBroadcastLotteryCreateDialog.this.a((MemberType) ZeusTransformUtils.preCheckCast(MemberType.a.a, MemberType.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "count", "", "invoke", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s extends kotlin.jvm.internal.m implements Function1<Long, ab> {
        s() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Long l) {
            LiveBroadcastLotteryCreateDialog.this.a(l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "count", "", "invoke", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t extends kotlin.jvm.internal.m implements Function1<Long, ab> {
        t() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Long l) {
            LiveBroadcastLotteryCreateDialog.this.b(l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "count", "", "invoke", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class u extends kotlin.jvm.internal.m implements Function1<Long, ab> {
        final /* synthetic */ ViewGroup b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(ViewGroup viewGroup) {
            super(1);
            this.b = viewGroup;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Long l) {
            LiveBroadcastLotteryCreateDialog.this.d = new MemberType.b(l != null ? (int) l.longValue() : -1);
            ViewGroup viewGroup = this.b;
            kotlin.jvm.internal.l.b(viewGroup, "fansLevelGroup");
            if (viewGroup.getVisibility() == 0) {
                LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog = LiveBroadcastLotteryCreateDialog.this;
                liveBroadcastLotteryCreateDialog.a((MemberType) ZeusTransformUtils.preCheckCast(liveBroadcastLotteryCreateDialog.d, MemberType.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "count", "", "invoke", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class v extends kotlin.jvm.internal.m implements Function1<Long, ab> {
        v() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Long l) {
            LiveBroadcastLotteryCreateDialog.this.c(l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "input", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class w extends kotlin.jvm.internal.m implements Function1<String, Boolean> {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ Function1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(long j, long j2, Function1 function1) {
            super(1);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = j;
            this.b = j2;
            this.c = function12;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String str) {
            Long d = str != null ? kotlin.e.n.d(str) : null;
            if (d == null) {
                au.b("请输入正确的数字");
                return false;
            }
            if (d.longValue() < this.a) {
                au.b("最少可输入 " + this.a);
                return false;
            }
            if (d.longValue() > this.b) {
                au.b("最多可输入 " + this.b);
                return false;
            }
            this.c.invoke(d);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class x extends kotlin.jvm.internal.m implements Function0<ab> {
        public static final x a = new x();

        x() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "input", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class y extends kotlin.jvm.internal.m implements Function1<String, Boolean> {
        final /* synthetic */ TextView b;
        final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(TextView textView, View view) {
            super(1);
            this.b = textView;
            this.c = view;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String str) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                au.b("请输入口令");
                return false;
            }
            if (str.length() > 15) {
                au.b("口令最多15字");
                return false;
            }
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            ay.c(this.c);
            LiveBroadcastLotteryCreateDialog.this.a((JoinType) ZeusTransformUtils.preCheckCast(new JoinType.c(str), JoinType.class, "com.byted.broadcast.lite"));
            return true;
        }
    }

    public static final /* synthetic */ void a(LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog, Long l2, long j2, long j3, Function1 function1) {
        liveBroadcastLotteryCreateDialog.a(l2, j2, j3, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$a */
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
    public LiveBroadcastLotteryCreateDialog(android.content.Context r3, long r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.j = r4
            r3 = 1
            r2.c = r3
            com.bytedance.android.livesdk.broadcast.d.b.m$b r3 = new com.bytedance.android.livesdk.broadcast.d.b.m$b
            r4 = 0
            r3.<init>(r4)
            r2.d = r3
            com.bytedance.android.livesdk.broadcast.d.b.m$a r3 = com.bytedance.android.livesdk.broadcast.lottery.model.MemberType.a.a
            java.lang.Class<com.bytedance.android.livesdk.broadcast.d.b.m> r4 = com.bytedance.android.livesdk.broadcast.lottery.model.MemberType.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdk.broadcast.d.b.m r3 = (com.bytedance.android.livesdk.broadcast.lottery.model.MemberType) r3
            r2.g = r3
            com.bytedance.android.livesdk.broadcast.d.b.e$a r3 = com.bytedance.android.livesdk.broadcast.lottery.model.JoinType.a
            com.bytedance.android.livesdk.broadcast.d.b.e$c r3 = r3.a()
            java.lang.Class<com.bytedance.android.livesdk.broadcast.d.b.e> r4 = com.bytedance.android.livesdk.broadcast.lottery.model.JoinType.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdk.broadcast.d.b.e r3 = (com.bytedance.android.livesdk.broadcast.lottery.model.JoinType) r3
            r2.h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.lottery.dialog.LiveBroadcastLotteryCreateDialog.<init>(android.content.Context, long):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle((CharSequence) ZeusTransformUtils.preCheckCast("钻石福袋", CharSequence.class, "com.byted.broadcast.lite"));
        j();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        g gVar = new g();
        if (getD()) {
            return;
        }
        a(true);
        LotteryDataSource.a.a(this.j, (Function1<? super LotteryConfig, ab>) ZeusTransformUtils.preCheckCast(new h(gVar), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new i(gVar), Function2.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LotteryConfig lotteryConfig) {
        a(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_lottery_create_dialog, "layout", "ttlive_layout_lottery_create_dialog"));
        g();
        b(lotteryConfig);
        LotteryDefaultConfig a2 = lotteryConfig.getA();
        int mapRes = ZeusTransformUtils.mapRes(R.id.diamond_count_group, "id", "diamond_count_group");
        Long valueOf = a2 != null ? Long.valueOf(a2.getE()) : null;
        CustomizableOption i2 = lotteryConfig.getI();
        if (i2 == null) {
            kotlin.jvm.internal.l.a();
        }
        a(mapRes, "%d", valueOf, i2, (Function1<? super Long, ab>) ZeusTransformUtils.preCheckCast(new s(), Function1.class, "com.byted.broadcast.lite"));
        int mapRes2 = ZeusTransformUtils.mapRes(R.id.people_count_group, "id", "people_count_group");
        Long valueOf2 = a2 != null ? Long.valueOf(a2.getD()) : null;
        CustomizableOption g2 = lotteryConfig.getG();
        if (g2 == null) {
            kotlin.jvm.internal.l.a();
        }
        a(mapRes2, "%d人", valueOf2, g2, (Function1<? super Long, ab>) ZeusTransformUtils.preCheckCast(new t(), Function1.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fans_level_group, "id", "fans_level_group")), ViewGroup.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(viewGroup, "fansLevelGroup");
        a(viewGroup, lotteryConfig.c(), a2 != null ? a2.b() : null);
        Long valueOf3 = a2 != null ? Long.valueOf(a2.getF()) : null;
        CustomizableOption j2 = lotteryConfig.getJ();
        if (j2 == null) {
            kotlin.jvm.internal.l.a();
        }
        a(viewGroup, "≥%d级", valueOf3, j2, (Function1<? super Long, ab>) ZeusTransformUtils.preCheckCast(new u(viewGroup), Function1.class, "com.byted.broadcast.lite"));
        a(lotteryConfig.d(), a2 != null ? a2.b() : null, a2 != null ? a2.getA() : null);
        int mapRes3 = ZeusTransformUtils.mapRes(R.id.time_group, "id", "time_group");
        Long valueOf4 = a2 != null ? Long.valueOf(a2.getC() / 60) : null;
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(lotteryConfig.h(), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(kotlin.collections.s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).longValue() / 60));
        }
        a(mapRes3, "%d分钟", valueOf4, new CustomizableOption((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), 0L, 0L, false, 14, null), (Function1<? super Long, ab>) ZeusTransformUtils.preCheckCast(new v(), Function1.class, "com.byted.broadcast.lite"));
    }

    private final void a(ViewGroup viewGroup, List<Integer> list, List<Integer> list2) {
        w.a aVar;
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.member_type_group, "id", "member_type_group")), ViewGroup.class, "com.byted.broadcast.lite");
        w.d dVar = new w.d();
        dVar.a = (MemberType) ZeusTransformUtils.preCheckCast(MemberType.a.a, MemberType.class, "com.byted.broadcast.lite");
        if (list4 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).intValue();
                if (intValue == 7 || intValue == 8) {
                    dVar.a = (MemberType) ZeusTransformUtils.preCheckCast(new MemberType.b(0), MemberType.class, "com.byted.broadcast.lite");
                } else if (intValue == 11) {
                    dVar.a = (MemberType) ZeusTransformUtils.preCheckCast(MemberType.c.a, MemberType.class, "com.byted.broadcast.lite");
                }
            }
        }
        if (ZeusTransformUtils.instanceOf((MemberType) ZeusTransformUtils.preCheckCast(dVar.a, MemberType.class, "com.byted.broadcast.lite"), MemberType.b.class)) {
            ay.c((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
        } else {
            ay.a((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
            a((MemberType) ZeusTransformUtils.preCheckCast(dVar.a, MemberType.class, "com.byted.broadcast.lite"));
        }
        kotlin.jvm.internal.l.b(viewGroup2, "parent");
        a(this, viewGroup2, (CharSequence) ZeusTransformUtils.preCheckCast("所有人", CharSequence.class, "com.byted.broadcast.lite"), ((MemberType) ZeusTransformUtils.preCheckCast(dVar.a, MemberType.class, "com.byted.broadcast.lite")) == MemberType.a.a, false, (Function1) ZeusTransformUtils.preCheckCast(new r(viewGroup), Function1.class, "com.byted.broadcast.lite"), 4, null);
        w.a aVar2 = new w.a();
        aVar2.a = false;
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(it2.next(), Number.class, "com.byted.broadcast.lite")).intValue();
            if (intValue2 == 7 || intValue2 == 8) {
                aVar = aVar2;
                if (!aVar.a) {
                    aVar.a = true;
                    a(this, viewGroup2, (CharSequence) ZeusTransformUtils.preCheckCast("粉丝团", CharSequence.class, "com.byted.broadcast.lite"), ZeusTransformUtils.instanceOf((MemberType) ZeusTransformUtils.preCheckCast(dVar.a, MemberType.class, "com.byted.broadcast.lite"), MemberType.b.class), false, (Function1) ZeusTransformUtils.preCheckCast(new p(aVar, viewGroup2, dVar, viewGroup), Function1.class, "com.byted.broadcast.lite"), 4, null);
                }
            } else if (intValue2 == 11) {
                aVar = aVar2;
                a(this, viewGroup2, (CharSequence) ZeusTransformUtils.preCheckCast("会员", CharSequence.class, "com.byted.broadcast.lite"), ((MemberType) ZeusTransformUtils.preCheckCast(dVar.a, MemberType.class, "com.byted.broadcast.lite")) == MemberType.c.a, false, (Function1) ZeusTransformUtils.preCheckCast(new q(aVar2, viewGroup2, dVar, viewGroup), Function1.class, "com.byted.broadcast.lite"), 4, null);
            } else {
                aVar = aVar2;
            }
            aVar2 = aVar;
        }
    }

    private final void a(List<Integer> list, List<Integer> list2, String str) {
        JoinType.c cVar;
        w.d dVar;
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.join_type_group, "id", "join_type_group")), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.token_input_parent, "id", "token_input_parent")), ViewGroup.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.token_input, "id", "token_input")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.token_clear, "id", "token_clear"));
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            cVar = JoinType.a.a();
        } else {
            kotlin.jvm.internal.l.b(textView, "tokenInput");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(findViewById, "tokenClear");
            ay.c(findViewById);
            cVar = new JoinType.c(str);
        }
        w.d dVar2 = new w.d();
        dVar2.a = (JoinType) ZeusTransformUtils.preCheckCast(JoinType.a.a(), JoinType.class, "com.byted.broadcast.lite");
        int i2 = 3;
        if (list4 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).intValue();
                if (intValue == 3) {
                    dVar2.a = (JoinType) ZeusTransformUtils.preCheckCast(cVar, JoinType.class, "com.byted.broadcast.lite");
                } else if (intValue == 9) {
                    dVar2.a = (JoinType) ZeusTransformUtils.preCheckCast(JoinType.b.b, JoinType.class, "com.byted.broadcast.lite");
                }
            }
        }
        if (((JoinType) ZeusTransformUtils.preCheckCast(dVar2.a, JoinType.class, "com.byted.broadcast.lite")) == JoinType.b.b) {
            kotlin.jvm.internal.l.b(viewGroup2, "tokenInputParent");
            ay.a((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite"));
        } else {
            kotlin.jvm.internal.l.b(viewGroup2, "tokenInputParent");
            ay.c((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite"));
        }
        a((JoinType) ZeusTransformUtils.preCheckCast(dVar2.a, JoinType.class, "com.byted.broadcast.lite"));
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(it2.next(), Number.class, "com.byted.broadcast.lite")).intValue();
            if (intValue2 == i2) {
                kotlin.jvm.internal.l.b(viewGroup, "parent");
                dVar = dVar2;
                a(this, viewGroup, (CharSequence) ZeusTransformUtils.preCheckCast("评论口令", CharSequence.class, "com.byted.broadcast.lite"), ZeusTransformUtils.instanceOf((JoinType) ZeusTransformUtils.preCheckCast(dVar2.a, JoinType.class, "com.byted.broadcast.lite"), JoinType.c.class), false, (Function1) ZeusTransformUtils.preCheckCast(new l(viewGroup, dVar2, viewGroup2, textView), Function1.class, "com.byted.broadcast.lite"), 4, null);
            } else {
                dVar = dVar2;
                if (intValue2 == 9) {
                    kotlin.jvm.internal.l.b(viewGroup, "parent");
                    a(this, viewGroup, (CharSequence) ZeusTransformUtils.preCheckCast("分享直播间", CharSequence.class, "com.byted.broadcast.lite"), ((JoinType) ZeusTransformUtils.preCheckCast(dVar.a, JoinType.class, "com.byted.broadcast.lite")) == JoinType.b.b, false, (Function1) ZeusTransformUtils.preCheckCast(new m(viewGroup, dVar, viewGroup2, textView), Function1.class, "com.byted.broadcast.lite"), 4, null);
                }
            }
            dVar2 = dVar;
            i2 = 3;
        }
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new n(textView, findViewById), View.OnClickListener.class, "com.byted.broadcast.lite"));
        findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new o(textView, findViewById), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n implements View.OnClickListener {
        final /* synthetic */ TextView b;
        final /* synthetic */ View c;

        n(TextView textView, View view) {
            this.b = textView;
            this.c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog = LiveBroadcastLotteryCreateDialog.this;
            TextView textView = this.b;
            kotlin.jvm.internal.l.b(textView, "tokenInput");
            View view2 = this.c;
            kotlin.jvm.internal.l.b(view2, "tokenClear");
            liveBroadcastLotteryCreateDialog.a(textView, view2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o implements View.OnClickListener {
        final /* synthetic */ TextView b;
        final /* synthetic */ View c;

        o(TextView textView, View view) {
            this.b = textView;
            this.c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TextView textView = this.b;
            kotlin.jvm.internal.l.b(textView, "tokenInput");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
            View view2 = this.c;
            kotlin.jvm.internal.l.b(view2, "tokenClear");
            ay.a(view2);
            LiveBroadcastLotteryCreateDialog.this.a((JoinType) ZeusTransformUtils.preCheckCast(JoinType.a.a(), JoinType.class, "com.byted.broadcast.lite"));
        }
    }

    private final View a(ViewGroup viewGroup, int i2) {
        ImageView imageView = new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        imageView.setImageResource(i2);
        View view = (View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a().getLayoutParams());
        layoutParams.rightMargin = ay.b(8);
        viewGroup.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        return (View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite");
    }

    private final void j() {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.dialog_btn_group, "id", "dialog_btn_group")), ViewGroup.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(viewGroup, "dialogBtnGroup");
        a(viewGroup, ZeusTransformUtils.mapRes(R.drawable.ic_dialog_help, "drawable", "ic_dialog_help")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        a(viewGroup, ZeusTransformUtils.mapRes(R.drawable.ic_dialog_history, "drawable", "ic_dialog_history")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastLotteryCreateDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            new LiveBroadcastLotteryRulesDialog(context).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastLotteryCreateDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            new LiveBroadcastLotteryHistoryDialog(context).show();
        }
    }

    private final void b(LotteryConfig lotteryConfig) {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.title_group, "id", "title_group")), ViewGroup.class, "com.byted.broadcast.lite");
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setSingleLine();
        textView.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_5, "color", "ttlive_std_text_white_5")));
        textView.setTextSize(1, 11.0f);
        int e2 = lotteryConfig.getE();
        int f2 = lotteryConfig.getF();
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("今日可发次数 " + e2 + '/' + f2, CharSequence.class, "com.byted.broadcast.lite"));
        if (e2 >= f2) {
            this.c = false;
            a("今日次数已用完", (Function0<ab>) ZeusTransformUtils.preCheckCast(x.a, Function0.class, "com.byted.broadcast.lite"));
            c().setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_std_text_white_5, "color", "ttlive_std_text_white_5")));
        }
        View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = ay.b(4);
        viewGroup.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TextView textView) {
        textView.setTypeface(BaseBroadcastLotteryDialog.a.a());
        textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_lottery_dialog_btn_on, "drawable", "ttlive_bg_lottery_dialog_btn_on"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(TextView textView) {
        textView.setTypeface(Typeface.DEFAULT);
        textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_lottery_dialog_btn_off, "drawable", "ttlive_bg_lottery_dialog_btn_off"));
    }

    static /* synthetic */ TextView a(LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog, ViewGroup viewGroup, CharSequence charSequence, boolean z, boolean z2, Function1 function1, int i2, Object obj) {
        return liveBroadcastLotteryCreateDialog.a(viewGroup, (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), z, (i2 & 4) != 0 ? false : z2, (Function1<? super TextView, ab>) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    private final TextView a(ViewGroup viewGroup, CharSequence charSequence, boolean z, boolean z2, Function1<? super TextView, ab> function1) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setSingleLine();
        textView.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        textView.setTextSize(1, 13.0f);
        textView.setText(charSequence2);
        if (z) {
            a(textView);
        } else {
            b(textView);
        }
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(textView, this, viewGroup, charSequence2, z, function12, z2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (viewGroup.getChildCount() > 0) {
            layoutParams.leftMargin = ay.b(8);
        }
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastLotteryCreateDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/broadcast/lottery/dialog/LiveBroadcastLotteryCreateDialog$addButton$buttonTv$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.d.a_.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ TextView a;
        final /* synthetic */ LiveBroadcastLotteryCreateDialog b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ CharSequence d;
        final /* synthetic */ boolean e;
        final /* synthetic */ Function1 f;
        final /* synthetic */ boolean g;

        b(TextView textView, LiveBroadcastLotteryCreateDialog liveBroadcastLotteryCreateDialog, ViewGroup viewGroup, CharSequence charSequence, boolean z, Function1 function1, boolean z2) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = textView;
            this.b = liveBroadcastLotteryCreateDialog;
            this.c = viewGroup;
            this.d = charSequence2;
            this.e = z;
            this.f = function12;
            this.g = z2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!(this.a.getTypeface() == BaseBroadcastLotteryDialog.a.a())) {
                int childCount = this.c.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt == null) {
                        throw new kotlin.u("null cannot be cast to non-null type android.widget.TextView");
                    }
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(childAt, TextView.class, "com.byted.broadcast.lite");
                    if (textView == this.a) {
                        this.b.a(textView);
                    } else {
                        this.b.b(textView);
                    }
                }
                this.f.invoke(this.a);
                return;
            }
            if (this.g) {
                this.f.invoke(this.a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence b(String str) {
        SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(str + "  ", CharSequence.class, "com.byted.broadcast.lite"));
        Drawable drawable = ContextCompat.getDrawable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ic_edit_pen, "drawable", "ic_edit_pen"));
        if (drawable == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(drawable, "ContextCompat.getDrawabl…R.drawable.ic_edit_pen)!!");
        drawable.setBounds(0, 0, ay.b(12), ay.b(12));
        spannableString.setSpan(new com.bytedance.android.livesdk.widget.b(drawable), str.length(), str.length() + 2, 33);
        return (CharSequence) ZeusTransformUtils.preCheckCast(spannableString, CharSequence.class, "com.byted.broadcast.lite");
    }

    private final void a(int i2, String str, Long l2, CustomizableOption customizableOption, Function1<? super Long, ab> function1) {
        Function1<? super Long, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        View findViewById = findViewById(i2);
        kotlin.jvm.internal.l.b(findViewById, "findViewById<ViewGroup>(viewId)");
        a((ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, "com.byted.broadcast.lite"), str, l2, customizableOption, function12);
    }

    private final void a(ViewGroup viewGroup, String str, Long l2, CustomizableOption customizableOption, Function1<? super Long, ab> function1) {
        String format;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        List<Long> a2 = customizableOption.a();
        long longValue = l2 != null ? l2.longValue() : ((Number) ZeusTransformUtils.preCheckCast(kotlin.collections.s.g(a2), Number.class, "com.byted.broadcast.lite")).longValue();
        w.a aVar = new w.a();
        char c2 = 0;
        aVar.a = false;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            long longValue2 = ((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).longValue();
            boolean z = longValue2 == longValue;
            if (z) {
                function12.invoke(Long.valueOf(longValue2));
                aVar.a = true;
            }
            if (longValue2 == 0) {
                format = "全部";
            } else {
                z zVar = z.a;
                Object[] objArr = new Object[1];
                objArr[c2] = Long.valueOf(longValue2);
                format = String.format(str, Arrays.copyOf(objArr, 1));
                kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
            }
            a(this, viewGroup, (CharSequence) ZeusTransformUtils.preCheckCast(format, CharSequence.class, "com.byted.broadcast.lite"), z, false, (Function1) ZeusTransformUtils.preCheckCast(new j(longValue2, this, longValue, function12, aVar, str, viewGroup), Function1.class, "com.byted.broadcast.lite"), 4, null);
            a2 = a2;
            aVar = aVar;
            longValue = longValue;
            c2 = 0;
        }
        List<Long> list = a2;
        long j2 = longValue;
        w.a aVar2 = aVar;
        if (customizableOption.getSupportCustomInput()) {
            Function1<? super TextView, ab> function13 = (Function1) ZeusTransformUtils.preCheckCast(new k(this, function12, customizableOption, str), Function1.class, "com.byted.broadcast.lite");
            if (aVar2.a) {
                a(viewGroup, b("自定义"), false, true, function13);
                return;
            }
            z zVar2 = z.a;
            String format2 = String.format(str, Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
            kotlin.jvm.internal.l.c(format2, "java.lang.String.format(format, *args)");
            a(viewGroup, b(format2), true, true, function13).setTag(Long.valueOf(j2));
            function12.invoke(Long.valueOf(j2));
            return;
        }
        if (aVar2.a) {
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.widget.TextView");
        }
        a((TextView) ZeusTransformUtils.preCheckCast(childAt, TextView.class, "com.byted.broadcast.lite"));
        function12.invoke(kotlin.collections.s.g(list));
    }

    private final void a(Long l2, long j2, long j3, Function1<? super Long, ab> function1) {
        String str;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        String str2 = "请输入数字（" + j2 + '-' + j3 + " 以内）";
        if (l2 == null || (str = String.valueOf(l2.longValue())) == null) {
            str = "";
        }
        new BroadcastInputDialog(context, 2, str2, str, String.valueOf(j3).length(), (Function1) ZeusTransformUtils.preCheckCast(new w(j2, j3, function12), Function1.class, "com.byted.broadcast.lite")).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TextView textView, View view) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        new BroadcastInputDialog(context, 1, "输入口令（0-15字）", textView.getText().toString(), 15, (Function1) ZeusTransformUtils.preCheckCast(new y(textView, view), Function1.class, "com.byted.broadcast.lite")).show();
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog
    public void b(boolean z) {
        super.b(z);
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.join_group, "id", "join_group")), ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.left_group, "id", "left_group")), ViewGroup.class, "com.byted.broadcast.lite");
            ViewParent parent = viewGroup.getParent();
            if (parent == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (z) {
                kotlin.jvm.internal.l.b(viewGroup2, "leftGroup");
                viewGroup2.getLayoutParams().width = -1;
                layoutParams2.width = -1;
                layoutParams2.weight = 0.0f;
                layoutParams2.topMargin = ay.b(20);
                viewGroup.setPadding(0, 0, 0, 0);
                viewGroup2.addView((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"), 4, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                return;
            }
            kotlin.jvm.internal.l.b(viewGroup2, "leftGroup");
            viewGroup2.getLayoutParams().width = 0;
            layoutParams2.width = 0;
            layoutParams2.weight = 1.0f;
            layoutParams2.topMargin = ay.b(0);
            viewGroup.setPadding(viewGroup2.getPaddingLeft(), viewGroup2.getPaddingTop(), viewGroup2.getPaddingRight(), viewGroup2.getPaddingBottom());
            ViewParent parent2 = viewGroup2.getParent();
            if (parent2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Long l2) {
        long j2 = this.e;
        if (l2 != null && j2 == l2.longValue()) {
            return;
        }
        this.e = l2 != null ? l2.longValue() : 0L;
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Long l2) {
        long j2 = this.f;
        if (l2 != null && j2 == l2.longValue()) {
            return;
        }
        this.f = l2 != null ? l2.longValue() : 0L;
        k();
    }

    private final void k() {
        if (this.c) {
            long j2 = this.e * this.f;
            if (j2 <= 0) {
                c().setText((CharSequence) ZeusTransformUtils.preCheckCast("发起福袋", CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            c().setText((CharSequence) ZeusTransformUtils.preCheckCast("发起福袋（" + j2 + "钻石）", CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MemberType memberType) {
        if (kotlin.jvm.internal.l.a(this.g, memberType)) {
            return;
        }
        this.g = memberType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JoinType joinType) {
        if (kotlin.jvm.internal.l.a(this.h, joinType)) {
            return;
        }
        this.h = joinType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Long l2) {
        long j2 = this.i;
        if (l2 != null && j2 == l2.longValue()) {
            return;
        }
        this.i = l2 == null ? 0L : l2.longValue() * 60;
    }

    private final String l() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append("{\"type\":6}");
        if (this.h == JoinType.b.b) {
            sb.append(",{\"type\":9}");
        } else {
            sb.append(",{\"type\":3}");
        }
        MemberType memberType = this.g;
        if (memberType == MemberType.c.a) {
            sb.append(",{\"type\":11}");
        } else if (ZeusTransformUtils.instanceOf(memberType, MemberType.b.class)) {
            if (((MemberType.b) ZeusTransformUtils.preCheckCast(memberType, MemberType.b.class, "com.byted.broadcast.lite")).getLevel() > 0) {
                sb.append(",{\"type\":7}");
            }
            sb.append(",{\"type\":8}");
        }
        sb.append("]");
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.b(sb2, "lotteryConditions.toString()");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        String str;
        if (!this.c || getD()) {
            return;
        }
        if (this.e <= 0) {
            au.b("请输入自定义人均钻石数");
            return;
        }
        if (this.f <= 0) {
            au.b("请输入自定义中奖人数");
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.g, MemberType.b.class)) {
            MemberType memberType = this.g;
            if (memberType == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.lottery.model.MemberType.Fans");
            }
            if (((MemberType.b) ZeusTransformUtils.preCheckCast(memberType, MemberType.b.class, "com.byted.broadcast.lite")).getLevel() < 0) {
                au.b("请输入自定义粉丝团等级");
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(this.h, JoinType.c.class)) {
            JoinType joinType = this.h;
            if (joinType == null) {
                throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.lottery.model.JoinType.Token");
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(((JoinType.c) ZeusTransformUtils.preCheckCast(joinType, JoinType.c.class, "com.byted.broadcast.lite")).getToken(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                au.b("请输入自定义参与口令");
                return;
            }
        }
        if (this.i <= 0) {
            au.b("请输入自定义开奖倒计时");
            return;
        }
        a(true);
        FloatWindowEvents.a.a(this.e, this.f, this.g, this.h, this.i);
        LotteryDataSource lotteryDataSource = LotteryDataSource.a;
        long j2 = this.j;
        long j3 = this.e;
        long j4 = this.f;
        long j5 = j3 * j4;
        long j6 = this.i;
        JoinType joinType2 = this.h;
        if (!ZeusTransformUtils.instanceOf(joinType2, JoinType.c.class)) {
            joinType2 = null;
        }
        JoinType.c cVar = (JoinType.c) ZeusTransformUtils.preCheckCast(joinType2, JoinType.c.class, "com.byted.broadcast.lite");
        if (cVar == null || (str = cVar.getToken()) == null) {
            str = "";
        }
        String str2 = str;
        String l2 = l();
        MemberType memberType2 = this.g;
        MemberType.b bVar = (MemberType.b) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(memberType2, MemberType.b.class) ? memberType2 : null, MemberType.b.class, "com.byted.broadcast.lite");
        lotteryDataSource.a(j2, j5, j4, j6, str2, l2, bVar != null ? bVar.getLevel() : 0, (Function1) ZeusTransformUtils.preCheckCast(new e(), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new f(), Function2.class, "com.byted.broadcast.lite"));
    }
}
