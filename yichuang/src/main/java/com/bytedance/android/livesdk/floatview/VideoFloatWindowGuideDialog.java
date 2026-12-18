package com.bytedance.android.livesdk.floatview;

import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: VideoFloatWindowGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowGuideDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "actionViewCancel", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionViewOk", "desc", "rootView", "Landroid/view/View;", IHostAction.BUNDLE_TITLE, "onStart", "", "onStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowGuideDialog extends Dialog {
    private View a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoFloatWindowGuideDialog(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_live_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_live_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r5.<init>(r6, r0)
            android.content.Context r0 = r5.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r2 = com.byted.broadcast.lite.R.layout.ttlive_dialog_video_float_window_guide
            java.lang.String r3 = "layout"
            java.lang.String r4 = "ttlive_dialog_video_float_window_guide"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            r3 = 0
            android.view.View r0 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r2, r3, r1)
            java.lang.String r2 = "LayoutInflater.from(getC…float_window_guide, null)"
            kotlin.jvm.internal.l.b(r0, r2)
            r5.a = r0
            int r2 = com.byted.broadcast.lite.R.id.ttlive_dialog_guide_float_window_title
            java.lang.String r3 = "id"
            java.lang.String r4 = "ttlive_dialog_guide_float_window_title"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.view.View r0 = r0.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.b = r0
            android.view.View r0 = r5.a
            int r2 = com.byted.broadcast.lite.R.id.ttlive_dialog_guide_float_window_desc
            java.lang.String r4 = "ttlive_dialog_guide_float_window_desc"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.view.View r0 = r0.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.c = r0
            android.view.View r0 = r5.a
            int r2 = com.byted.broadcast.lite.R.id.ttlive_dialog_guide_float_window_action_ok
            java.lang.String r4 = "ttlive_dialog_guide_float_window_action_ok"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.view.View r0 = r0.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.d = r0
            android.view.View r0 = r5.a
            int r2 = com.byted.broadcast.lite.R.id.ttlive_dialog_guide_float_window_action_cancel
            java.lang.String r4 = "ttlive_dialog_guide_float_window_action_cancel"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            android.view.View r0 = r0.findViewById(r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.e = r0
            android.view.View r0 = r5.a
            r5.setContentView(r0)
            android.widget.TextView r0 = r5.e
            com.bytedance.android.livesdk.floatview.h$1 r2 = new com.bytedance.android.livesdk.floatview.h$1
            r2.<init>()
            java.lang.Class<android.view.View$OnClickListener> r3 = android.view.View.OnClickListener.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            android.view.View$OnClickListener r2 = (android.view.View.OnClickListener) r2
            r0.setOnClickListener(r2)
            android.widget.TextView r0 = r5.d
            com.bytedance.android.livesdk.floatview.h$2 r2 = new com.bytedance.android.livesdk.floatview.h$2
            r2.<init>(r5, r6)
            java.lang.Class<android.view.View$OnClickListener> r6 = android.view.View.OnClickListener.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r6, r1)
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r0.setOnClickListener(r6)
            r6 = 0
            r5.setCancelable(r6)
            r5.setCanceledOnTouchOutside(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.VideoFloatWindowGuideDialog.<init>(android.content.Context):void");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        com.bytedance.android.livesdk.c_.a().b();
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        com.bytedance.android.livesdk.c_.a().c();
    }
}
