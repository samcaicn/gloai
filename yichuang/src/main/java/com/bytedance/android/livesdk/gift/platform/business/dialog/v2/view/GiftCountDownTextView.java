package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import androidx.appcompat.widget.AppCompatTextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.br;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.w;

/* compiled from: GiftCountDownTextView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u000e\u001a\u00020\rJ$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\fJ$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftCountDownTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "countDownDisposable", "Lio/reactivex/disposables/Disposable;", "stopAction", "Lkotlin/Function0;", "", "reset", "setEndTimeWithMillis", "", "endTime", "", "timeDiff", "onStopAction", "setEndTimeWithSeconds", "endTimeSeconds", "timeDiffSeconds", "startCountDown", "time", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftCountDownTextView extends AppCompatTextView {
    private Disposable a;
    private Function0<ab> b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftCountDownTextView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "", "apply", "(Ljava/lang/Long;)Ljava/lang/String;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ w.b a;

        a(w.b bVar) {
            this.a = bVar;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final String a(Long l) {
            kotlin.jvm.internal.l.d(l, "it");
            if (this.a.a <= 0) {
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_count_sonw_zero, "string", "ttlive_gift_count_sonw_zero"));
            }
            return br.a(this.a.a, ":");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftCountDownTextView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<String> {
        final /* synthetic */ w.b b;

        b(w.b bVar) {
            this.b = bVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            if (this.b.a <= 0) {
                GiftCountDownTextView.this.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
                Function0 function0 = GiftCountDownTextView.this.b;
                if (function0 != null) {
                }
                Disposable disposable = GiftCountDownTextView.this.a;
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            }
            w.b bVar = this.b;
            bVar.a--;
            GiftCountDownTextView.this.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    public final boolean a(long j, long j2, Function0<ab> function0) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function02, "onStopAction");
        this.b = function02;
        long currentTimeMillis = (j - System.currentTimeMillis()) - j2;
        if (currentTimeMillis < 86400000) {
            long j3 = 1000;
            if (currentTimeMillis < j3) {
                setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_count_sonw_zero, "string", "ttlive_gift_count_sonw_zero")), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                int i = (int) (currentTimeMillis / j3);
                setText((CharSequence) ZeusTransformUtils.preCheckCast(br.a(i, ":"), CharSequence.class, "com.byted.broadcast.lite"));
                a(i);
            }
        } else {
            setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_offline_hint, "string", "ttlive_gift_offline_hint"), new Object[]{at.c(j)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        return currentTimeMillis > 0;
    }

    private final void a(int i) {
        w.b bVar = new w.b();
        bVar.a = i;
        if (bVar.a > 0) {
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            this.a = com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(new a(bVar), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(bVar), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public final boolean b(long j, long j2, Function0<ab> function0) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function02, "onStopAction");
        long j3 = 1000;
        return a(j * j3, j2 * j3, function02);
    }

    public final void a() {
        this.b = (Function0) ZeusTransformUtils.preCheckCast((Object) null, Function0.class, "com.byted.broadcast.lite");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
