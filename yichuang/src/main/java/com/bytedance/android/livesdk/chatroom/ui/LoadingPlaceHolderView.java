package com.bytedance.android.livesdk.chatroom.ui;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LoadingPlaceHolderView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LoadingPlaceHolderView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mPlaceContainer", "Landroid/view/ViewGroup;", "mPlaceHolderImg", "Landroid/widget/ImageView;", "mPlaceHolderLabel", "Landroid/widget/TextView;", "mPlaceHolderTitle", "configDynamicView", "view", "Landroid/view/View;", "listener", "Landroid/view/View$OnClickListener;", "configPlaceHolderImg", "resId", "", "configPlaceHolderLabel", "label", "", "configPlaceHolderTitle", IHostAction.BUNDLE_TITLE, "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.LoadingPlaceHolderView, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LoadingPlaceHolderView extends FrameLayout {
    private ViewGroup a;
    private ImageView b;
    private TextView c;
    private TextView d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LoadingPlaceHolderView(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5)
            android.content.Context r5 = r4.getContext()
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r0 = com.byted.broadcast.lite.R.layout.ttlive_dialog_loading_place_holder
            java.lang.String r2 = "layout"
            java.lang.String r3 = "ttlive_dialog_loading_place_holder"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            java.lang.Class<android.view.ViewGroup> r2 = android.view.ViewGroup.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 1
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r5, r0, r2, r3, r1)
            int r5 = com.byted.broadcast.lite.R.id.place_container
            java.lang.String r0 = "id"
            java.lang.String r2 = "place_container"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.view.ViewGroup> r2 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r4.a = r5
            int r5 = com.byted.broadcast.lite.R.id.place_holder_img
            java.lang.String r2 = "place_holder_img"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.ImageView> r2 = android.widget.ImageView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r4.b = r5
            int r5 = com.byted.broadcast.lite.R.id.place_holder_title
            java.lang.String r2 = "place_holder_title"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r1)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r4.c = r5
            int r5 = com.byted.broadcast.lite.R.id.place_holder_label
            java.lang.String r2 = "place_holder_label"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.Class<android.widget.TextView> r0 = android.widget.TextView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r4.d = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LoadingPlaceHolderView.<init>(android.content.Context):void");
    }

    public final LoadingPlaceHolderView a(int i) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        return this;
    }

    public final LoadingPlaceHolderView a(String str) {
        kotlin.jvm.internal.l.d(str, IHostAction.BUNDLE_TITLE);
        TextView textView = this.c;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        return this;
    }

    public final LoadingPlaceHolderView b(String str) {
        kotlin.jvm.internal.l.d(str, "label");
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        return this;
    }
}
