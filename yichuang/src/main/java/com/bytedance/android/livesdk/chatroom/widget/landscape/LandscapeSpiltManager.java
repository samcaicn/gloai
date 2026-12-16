package com.bytedance.android.livesdk.chatroom.widget.landscape;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeSpiltManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u001bR\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapeSpiltManager;", "", "interactionRootView", "Landroid/view/View;", "(Landroid/view/View;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "spiltCommentViewContainer", "Landroid/widget/FrameLayout;", "spiltInterceptView", "spiltMessageContainer", "spiltPublishScreenLayout", "spiltWrapInteractionLayout", "spiltWrapLinearLayout", "Landroid/widget/LinearLayout;", "getSpiltLayout", "provideCommentViewContainer", "Landroid/view/ViewGroup;", "provideGiftTrayContainerId", "", "provideInterceptView", "provideTextMessageContainer", "provideTextMessageContainerId", "provideVideoRecordContainerId", "wrapSpiltLayout", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.widget.landscape.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeSpiltManager {
    private final View a;
    private final View b;
    private final LinearLayout c;
    private final FrameLayout d;
    private final FrameLayout e;
    private final View f;
    private final View g;

    public LandscapeSpiltManager(View view) {
        l.d(view, "interactionRootView");
        this.g = view;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_landscape_spilt_wrapper_layout, "layout", "ttlive_landscape_spilt_wrapper_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(cont…ilt_wrapper_layout, null)");
        this.a = inflate;
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_landscape_spilt_public_screen, "layout", "ttlive_landscape_spilt_public_screen"), (ViewGroup) null, "com.byted.broadcast.lite");
        l.b(inflate2, "LayoutInflater.from(cont…pilt_public_screen, null)");
        this.b = inflate2;
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_wrapper_linear_layout, "id", "spilt_wrapper_linear_layout"));
        l.b(findViewById, "spiltWrapInteractionLayo…lt_wrapper_linear_layout)");
        this.c = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_message_view_container, "id", "spilt_message_view_container"));
        l.b(findViewById2, "spiltPublishScreenLayout…t_message_view_container)");
        this.d = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById2, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_comment_view_container, "id", "spilt_comment_view_container"));
        l.b(findViewById3, "spiltPublishScreenLayout…t_comment_view_container)");
        this.e = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById3, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById4 = inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_intercept_view, "id", "spilt_intercept_view"));
        l.b(findViewById4, "spiltPublishScreenLayout….id.spilt_intercept_view)");
        this.f = findViewById4;
    }

    private final Context getContext() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.g.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "interactionRootView.context");
        return context;
    }

    public final void a() {
        this.c.addView(this.g, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams(0, -1, 1.0f), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.c.addView(this.b, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LinearLayout.LayoutParams(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_landscape_spilt_public_screen_area_width, "dimen", "ttlive_landscape_spilt_public_screen_area_width")), -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    public final int b() {
        return ZeusTransformUtils.mapRes(R.id.spilt_message_view_container, "id", "spilt_message_view_container");
    }

    public final ViewGroup c() {
        return (ViewGroup) ZeusTransformUtils.preCheckCast(this.e, ViewGroup.class, "com.byted.broadcast.lite");
    }

    public final int d() {
        return ZeusTransformUtils.mapRes(R.id.spilt_gift_tray_container, "id", "spilt_gift_tray_container");
    }

    /* renamed from: e, reason: from getter */
    public final View getA() {
        return this.a;
    }

    /* renamed from: f, reason: from getter */
    public final View getF() {
        return this.f;
    }
}
