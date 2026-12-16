package com.android.ttcjpaysdk.base.ui.dialog;

import android.widget.TextView;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CJPayKeepDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayKeepDialog$init$3 extends m implements Function1<TextView, ab> {
    final /* synthetic */ CJPayKeepDialog this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayKeepDialog$init$3(CJPayKeepDialog cJPayKeepDialog) {
        super(1);
        this.this$0 = cJPayKeepDialog;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(TextView textView) {
        l.d(textView, "it");
        CJPayKeepDialog.KeepDialogActionListener actionListener = this.this$0.getActionListener();
        if (actionListener != null) {
            actionListener.onAnotherVerify();
        }
    }
}
