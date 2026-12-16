package com.android.ttcjpaysdk.base.ktextension;

import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DebouncingClickExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\u0010\u001a\u00020\u0011\"\b\b\u0000\u0010\u0007*\u00020\b*\u0002H\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0017\"\b\b\u0000\u0010\u0007*\u00020\b*\u0002H\u0007H\u0002¢\u0006\u0002\u0010\u0018\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"2\u0010\u0006\u001a\u00020\u0001\"\b\b\u0000\u0010\u0007*\u00020\b*\u0002H\u00072\u0006\u0010\u0005\u001a\u00020\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\"2\u0010\r\u001a\u00020\u0001\"\b\b\u0000\u0010\u0007*\u00020\b*\u0002H\u00072\u0006\u0010\u0005\u001a\u00020\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0019"}, d2 = {"DEFAULT_TRIGGER_DELAY", "", "KEY_LAST_TRIGGER_TIME", "", "KEY_TRIGGER_DELAY", "value", "triggerDelay", "T", "Landroid/view/View;", "getTriggerDelay", "(Landroid/view/View;)J", "setTriggerDelay", "(Landroid/view/View;J)V", "triggerLastTime", "getTriggerLastTime", "setTriggerLastTime", "click", "", "time", "block", "Lkotlin/Function1;", "(Landroid/view/View;JLkotlin/jvm/functions/Function1;)V", "clickEnable", "", "(Landroid/view/View;)Z", "base-context_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DebouncingClickExtKt {
    private static final long DEFAULT_TRIGGER_DELAY = 400;
    private static final int KEY_LAST_TRIGGER_TIME = 1123460103;
    private static final int KEY_TRIGGER_DELAY = 1123461123;

    private static final <T extends View> long getTriggerLastTime(T t) {
        if (t.getTag(KEY_LAST_TRIGGER_TIME) == null) {
            return 0L;
        }
        Object tag = t.getTag(KEY_LAST_TRIGGER_TIME);
        if (tag != null) {
            return ((Long) ZeusTransformUtils.preCheckCast(tag, Long.class, "com.byted.broadcast.lite")).longValue();
        }
        throw new u("null cannot be cast to non-null type kotlin.Long");
    }

    private static final <T extends View> void setTriggerLastTime(T t, long j) {
        t.setTag(KEY_LAST_TRIGGER_TIME, Long.valueOf(j));
    }

    private static final <T extends View> long getTriggerDelay(T t) {
        if (t.getTag(KEY_TRIGGER_DELAY) == null) {
            return -1L;
        }
        Object tag = t.getTag(KEY_TRIGGER_DELAY);
        if (tag != null) {
            return ((Long) ZeusTransformUtils.preCheckCast(tag, Long.class, "com.byted.broadcast.lite")).longValue();
        }
        throw new u("null cannot be cast to non-null type kotlin.Long");
    }

    private static final <T extends View> void setTriggerDelay(T t, long j) {
        t.setTag(KEY_TRIGGER_DELAY, Long.valueOf(j));
    }

    public static /* synthetic */ void click$default(View view, long j, Function1 function1, int i, Object obj) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            j = DEFAULT_TRIGGER_DELAY;
        }
        click(view, j, function12);
    }

    public static final <T extends View> void click(final T t, long j, Function1<? super T, ab> function1) {
        final Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(t, "receiver$0");
        l.d(function12, "block");
        setTriggerDelay(t, j);
        t.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(t, function12) { // from class: com.android.ttcjpaysdk.base.ktextension.DebouncingClickExtKt$click$1
            final /* synthetic */ Function1 $block;
            final /* synthetic */ View $this_click;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$block = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean clickEnable;
                clickEnable = DebouncingClickExtKt.clickEnable(this.$this_click);
                if (clickEnable) {
                    Function1 function13 = this.$block;
                    if (view == null) {
                        throw new u("null cannot be cast to non-null type T");
                    }
                    function13.invoke(view);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends View> boolean clickEnable(T t) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - getTriggerLastTime(t) >= getTriggerDelay(t);
        setTriggerLastTime(t, currentTimeMillis);
        return z;
    }
}
