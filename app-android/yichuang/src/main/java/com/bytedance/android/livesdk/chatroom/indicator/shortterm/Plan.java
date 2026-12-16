package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: AbsShortTermIndicatorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u000b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "", "()V", "Lazy", "Notify", "Parallel", "Pause", "Place", "PreserveWidth", "Scale", "Scroll", "Shift", "Tik", "Tok", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Pause;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Tik;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Tok;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Lazy;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Parallel;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$PreserveWidth;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Notify;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Place;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Shift;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Scale;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Scroll;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class Plan {
    private Plan() {
    }

    public /* synthetic */ Plan(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Pause;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "milliseconds", "", "(J)V", "getMilliseconds", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Pause extends Plan {

        /* renamed from: a, reason: from toString */
        private final long milliseconds;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Pause.class)) {
                return this.milliseconds == ((Pause) ZeusTransformUtils.preCheckCast(other, Pause.class, "com.byted.broadcast.lite")).milliseconds;
            }
            return false;
        }

        public int hashCode() {
            return hashCode.hashCode(this.milliseconds);
        }

        public String toString() {
            return "Pause(milliseconds=" + this.milliseconds + ")";
        }

        public Pause(long j) {
            super(null);
            this.milliseconds = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getMilliseconds() {
            return this.milliseconds;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Tik;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends Plan {
        public static final j a = new j();

        private j() {
            super(null);
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Tok;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "minGapMs", "", "(J)V", "getMinGapMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$k, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Tok extends Plan {

        /* renamed from: a, reason: from toString */
        private final long minGapMs;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Tok.class)) {
                return this.minGapMs == ((Tok) ZeusTransformUtils.preCheckCast(other, Tok.class, "com.byted.broadcast.lite")).minGapMs;
            }
            return false;
        }

        public int hashCode() {
            return hashCode.hashCode(this.minGapMs);
        }

        public String toString() {
            return "Tok(minGapMs=" + this.minGapMs + ")";
        }

        public Tok(long j) {
            super(null);
            this.minGapMs = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getMinGapMs() {
            return this.minGapMs;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Lazy;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "get", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "getGet", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Lazy extends Plan {

        /* renamed from: a, reason: from toString */
        private final Function0<Plan> get;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Lazy.class)) {
                return l.a(this.get, ((Lazy) ZeusTransformUtils.preCheckCast(other, Lazy.class, "com.byted.broadcast.lite")).get);
            }
            return false;
        }

        public int hashCode() {
            Function0<Plan> function0 = this.get;
            if (function0 != null) {
                return function0.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Lazy(get=" + this.get + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lazy(Function0<? extends Plan> function0) {
            super(null);
            Function0<Plan> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            l.d(function02, "get");
            this.get = function02;
        }

        public final Function0<Plan> a() {
            return this.get;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Parallel;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "plans", "", "(Ljava/lang/Iterable;)V", "getPlans", "()Ljava/lang/Iterable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$c, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Parallel extends Plan {

        /* renamed from: a, reason: from toString */
        private final Iterable<Plan> plans;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Parallel.class)) {
                return l.a(this.plans, ((Parallel) ZeusTransformUtils.preCheckCast(other, Parallel.class, "com.byted.broadcast.lite")).plans);
            }
            return false;
        }

        public int hashCode() {
            Iterable<Plan> iterable = this.plans;
            if (iterable != null) {
                return iterable.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Parallel(plans=" + this.plans + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Parallel(Iterable<? extends Plan> iterable) {
            super(null);
            Iterable<Plan> iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
            l.d(iterable2, "plans");
            this.plans = iterable2;
        }

        public final Iterable<Plan> a() {
            return this.plans;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$PreserveWidth;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "rightmostView", "Landroid/view/View;", "width", "", "(Landroid/view/View;I)V", "getRightmostView", "()Landroid/view/View;", "getWidth", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$f, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class PreserveWidth extends Plan {

        /* renamed from: a, reason: from toString */
        private final View rightmostView;

        /* renamed from: b, reason: from toString */
        private final int width;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, PreserveWidth.class)) {
                return false;
            }
            PreserveWidth preserveWidth = (PreserveWidth) ZeusTransformUtils.preCheckCast(other, PreserveWidth.class, "com.byted.broadcast.lite");
            return l.a(this.rightmostView, preserveWidth.rightmostView) && this.width == preserveWidth.width;
        }

        public int hashCode() {
            View view = this.rightmostView;
            return ((view != null ? view.hashCode() : 0) * 31) + this.width;
        }

        public String toString() {
            return "PreserveWidth(rightmostView=" + this.rightmostView + ", width=" + this.width + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreserveWidth(View view, int i) {
            super(null);
            l.d(view, "rightmostView");
            this.rightmostView = view;
            this.width = i;
        }

        /* renamed from: a, reason: from getter */
        public final View getRightmostView() {
            return this.rightmostView;
        }

        /* renamed from: b, reason: from getter */
        public final int getWidth() {
            return this.width;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Notify;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "event", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "(Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;)V", "getEvent", "()Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Notify extends Plan {

        /* renamed from: a, reason: from toString */
        private final ShortTermIndicatorEvent event;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Notify.class)) {
                return l.a(this.event, ((Notify) ZeusTransformUtils.preCheckCast(other, Notify.class, "com.byted.broadcast.lite")).event);
            }
            return false;
        }

        public int hashCode() {
            ShortTermIndicatorEvent shortTermIndicatorEvent = this.event;
            if (shortTermIndicatorEvent != null) {
                return shortTermIndicatorEvent.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Notify(event=" + this.event + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Notify(ShortTermIndicatorEvent shortTermIndicatorEvent) {
            super(null);
            l.d(shortTermIndicatorEvent, "event");
            this.event = shortTermIndicatorEvent;
        }

        /* renamed from: a, reason: from getter */
        public final ShortTermIndicatorEvent getEvent() {
            return this.event;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Place;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "icons", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "(Ljava/util/List;)V", "getIcons", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$e, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Place extends Plan {

        /* renamed from: a, reason: from toString */
        private final List<ShortTermIcon> icons;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Place.class)) {
                return l.a(this.icons, ((Place) ZeusTransformUtils.preCheckCast(other, Place.class, "com.byted.broadcast.lite")).icons);
            }
            return false;
        }

        public int hashCode() {
            List<ShortTermIcon> list = this.icons;
            if (list != null) {
                return list.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Place(icons=" + this.icons + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Place(List<ShortTermIcon> list) {
            super(null);
            List<ShortTermIcon> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "icons");
            this.icons = list2;
        }

        public final List<ShortTermIcon> a() {
            return this.icons;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Shift;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "icons", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "offset", "", "(Ljava/util/List;I)V", "getIcons", "()Ljava/util/List;", "getOffset", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$i, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Shift extends Plan {

        /* renamed from: a, reason: from toString */
        private final List<ShortTermIcon> icons;

        /* renamed from: b, reason: from toString */
        private final int offset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Shift.class)) {
                return false;
            }
            Shift shift = (Shift) ZeusTransformUtils.preCheckCast(other, Shift.class, "com.byted.broadcast.lite");
            return l.a(this.icons, shift.icons) && this.offset == shift.offset;
        }

        public int hashCode() {
            List<ShortTermIcon> list = this.icons;
            return ((list != null ? list.hashCode() : 0) * 31) + this.offset;
        }

        public String toString() {
            return "Shift(icons=" + this.icons + ", offset=" + this.offset + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Shift(List<ShortTermIcon> list, int i) {
            super(null);
            List<ShortTermIcon> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "icons");
            this.icons = list2;
            this.offset = i;
        }

        public final List<ShortTermIcon> a() {
            return this.icons;
        }

        /* renamed from: b, reason: from getter */
        public final int getOffset() {
            return this.offset;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Scale;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "icon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "rect", "Landroid/graphics/Rect;", "(Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;Landroid/graphics/Rect;)V", "getIcon", "()Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "getRect", "()Landroid/graphics/Rect;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$g, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Scale extends Plan {

        /* renamed from: a, reason: from toString */
        private final ShortTermIcon icon;

        /* renamed from: b, reason: from toString */
        private final Rect rect;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Scale.class)) {
                return false;
            }
            Scale scale = (Scale) ZeusTransformUtils.preCheckCast(other, Scale.class, "com.byted.broadcast.lite");
            return l.a(this.icon, scale.icon) && l.a(this.rect, scale.rect);
        }

        public int hashCode() {
            ShortTermIcon shortTermIcon = this.icon;
            int hashCode = (shortTermIcon != null ? shortTermIcon.hashCode() : 0) * 31;
            Rect rect = this.rect;
            return hashCode + (rect != null ? rect.hashCode() : 0);
        }

        public String toString() {
            return "Scale(icon=" + this.icon + ", rect=" + this.rect + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Scale(ShortTermIcon shortTermIcon, Rect rect) {
            super(null);
            l.d(shortTermIcon, "icon");
            l.d(rect, "rect");
            this.icon = shortTermIcon;
            this.rect = rect;
        }

        /* renamed from: a, reason: from getter */
        public final ShortTermIcon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final Rect getRect() {
            return this.rect;
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan$Scroll;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "dx", "", "(I)V", "getDx", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.c$h, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Scroll extends Plan {

        /* renamed from: a, reason: from toString */
        private final int dx;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, Scroll.class)) {
                return this.dx == ((Scroll) ZeusTransformUtils.preCheckCast(other, Scroll.class, "com.byted.broadcast.lite")).dx;
            }
            return false;
        }

        public int hashCode() {
            return this.dx;
        }

        public String toString() {
            return "Scroll(dx=" + this.dx + ")";
        }

        public Scroll(int i) {
            super(null);
            this.dx = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getDx() {
            return this.dx;
        }
    }
}
