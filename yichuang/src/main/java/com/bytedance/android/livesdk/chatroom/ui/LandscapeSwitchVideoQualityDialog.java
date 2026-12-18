package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: LandscapeSwitchVideoQualityDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LandscapeSwitchVideoQualityDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "adapter", "Lcom/bytedance/android/livesdk/chatroom/ui/LandscapeVideoQualityAdapter;", "isPortrait", "", "changeListMargin", "", "dismiss", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeSwitchVideoQualityDialog extends Dialog {
    private LandscapeVideoQualityAdapter a;
    private final boolean b;
    private final Room c;
    private final com.bytedance.ies.sdk.widgets.a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeSwitchVideoQualityDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "selectQuality", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.p$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function1<String, kotlin.ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "selectQuality");
            AudienceVideoResolutionManager.a(str);
            LandscapeSwitchVideoQualityDialog.this.dismiss();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LandscapeSwitchVideoQualityDialog(android.content.Context r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6, com.bytedance.ies.sdk.widgets.a r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "room"
            kotlin.jvm.internal.l.d(r6, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_CommonRightDialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_CommonRightDialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.c = r6
            r4.d = r7
            r5 = 1
            if (r7 == 0) goto L40
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            java.lang.String r0 = "data_is_portrait"
            java.lang.Object r6 = r7.b(r0, r6)
            java.lang.Class<java.lang.Boolean> r7 = java.lang.Boolean.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r6 == 0) goto L40
            boolean r5 = r6.booleanValue()
        L40:
            r4.b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LandscapeSwitchVideoQualityDialog.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.ies.sdk.widgets.a):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_switch_video_quality_new, "layout", "ttlive_dialog_switch_video_quality_new"), (ViewGroup) null, "com.byted.broadcast.lite");
        setContentView(inflate);
        if (com.bytedance.android.livesdk.utils.b.a.a(this.b)) {
            kotlin.jvm.internal.l.b(inflate, "rootView");
            inflate.setBackground(com.bytedance.android.live.core.utils.an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_video_quality_gradient_new, "drawable", "ttlive_bg_video_quality_gradient_new")));
        }
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(window.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 170.0f), -1);
            window.setGravity(8388613);
        }
        a();
    }

    private final void a() {
        int b2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        Room room = this.c;
        LiveCoreSDKData.Quality b3 = AudienceVideoResolutionManager.b();
        this.a = new LandscapeVideoQualityAdapter(context, room, b3 != null ? b3.name : null, (Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"));
        if (com.bytedance.android.livesdk.utils.b.a.a(this.b)) {
            b();
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.quality_empty_view, "id", "quality_empty_view"));
            findViewById.setVisibility(0);
            findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "rv_quality");
        LandscapeVideoQualityAdapter landscapeVideoQualityAdapter = this.a;
        if (landscapeVideoQualityAdapter == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(landscapeVideoQualityAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView2, "rv_quality");
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        LandscapeVideoQualityAdapter landscapeVideoQualityAdapter2 = this.a;
        if (landscapeVideoQualityAdapter2 == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        if (landscapeVideoQualityAdapter2.getItemCount() <= 6) {
            int screenHeight = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int b4 = ay.b(54.0f);
            LandscapeVideoQualityAdapter landscapeVideoQualityAdapter3 = this.a;
            if (landscapeVideoQualityAdapter3 == null) {
                kotlin.jvm.internal.l.c("adapter");
            }
            b2 = (screenHeight - (b4 * landscapeVideoQualityAdapter3.getItemCount())) / 2;
        } else {
            b2 = ay.b(20.0f);
        }
        UIUtils.updateLayoutMargin((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite"), -3, b2, -3, b2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeSwitchVideoQualityDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/ui/LandscapeSwitchVideoQualityDialog$initView$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LandscapeSwitchVideoQualityDialog.this.dismiss();
        }
    }

    private final void b() {
        if (((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "rv_quality");
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).leftMargin = ay.b(20);
            RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(recyclerView2, "rv_quality");
            recyclerView2.setLayoutParams(layoutParams);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.leftMargin = ay.b(20);
        RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.rv_quality, "id", "rv_quality")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView3, "rv_quality");
        recyclerView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        com.bytedance.android.livesdk.c_.a().b();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.c_.a().c();
    }
}
