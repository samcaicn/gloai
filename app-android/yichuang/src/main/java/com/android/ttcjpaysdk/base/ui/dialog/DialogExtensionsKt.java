package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: DialogExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a>\u0010\u0003\u001a\u00020\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005*\u0004\u0018\u0001H\u00042!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\u0010\u000b\u001aH\u0010\u0003\u001a\u00020\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005*\u0004\u0018\u0001H\u00042!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\u0016\u0010\u000f\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¨\u0006\u0012"}, d2 = {"dismissSafely", "", "Landroid/app/Dialog;", "setDebouncingOnClickListener", "T", "Landroid/view/View;", "doClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "v", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "interval", "", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;J)V", "showSafely", "activity", "Landroid/app/Activity;", "base-ui_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DialogExtensionsKt {
    public static final <T extends View> void setDebouncingOnClickListener(T t, Function1<? super T, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "doClick");
        if (t != null) {
            setDebouncingOnClickListener(t, function12, 500L);
        }
    }

    public static final <T extends View> void setDebouncingOnClickListener(final T t, Function1<? super T, ab> function1, final long j) {
        final Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "doClick");
        if (t != null) {
            t.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(t, j, function12) { // from class: com.android.ttcjpaysdk.base.ui.dialog.DialogExtensionsKt$setDebouncingOnClickListener$1
                final /* synthetic */ Function1 $doClick;
                final /* synthetic */ long $interval;
                final /* synthetic */ View $this_setDebouncingOnClickListener;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.$doClick = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (ViewExtension.Companion.getEnabled()) {
                        ViewExtension.Companion.setEnabled(false);
                        this.$this_setDebouncingOnClickListener.postDelayed(ViewExtension.Companion.getENABLE_AGAIN(), this.$interval);
                        this.$doClick.invoke(this.$this_setDebouncingOnClickListener);
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    public static final void showSafely(Dialog dialog, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (!((activity2 == null || activity2.isFinishing()) ? false : true)) {
            dialog = null;
        }
        if (dialog != null) {
            dialog.show();
        }
    }

    public static final void dismissSafely(Dialog dialog) {
        if (dialog != null) {
            if (!dialog.isShowing()) {
                dialog = null;
            }
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }
}
