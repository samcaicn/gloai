package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LandscapeTopMoreAdapter;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: LandscapeTopMoreDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LandscapeTopMoreDialog;", "Landroid/app/Dialog;", "Lcom/bytedance/android/livesdk/utils/IDataCenterInject;", "context", "Landroid/content/Context;", "supportButtons", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Ljava/util/List;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "adapter", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LandscapeTopMoreAdapter;", "backgroundForNewStyle", "", "calculateListMargin", "", "layoutParams", "Landroid/view/ViewGroup$MarginLayoutParams;", "changeButtonListMargin", "dismiss", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setDataCenter", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeTopMoreDialog extends Dialog implements com.bytedance.android.livesdk.utils.ab {
    private LandscapeTopMoreAdapter a;
    private final int b;
    private final List<ToolbarButton> c;
    private com.bytedance.ies.sdk.widgets.a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeTopMoreDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.q$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function1<ToolbarButton, kotlin.ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ToolbarButton) ZeusTransformUtils.preCheckCast(obj, ToolbarButton.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(ToolbarButton toolbarButton) {
            kotlin.jvm.internal.l.d(toolbarButton, "it");
            LandscapeTopMoreDialog.this.dismiss();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LandscapeTopMoreDialog(android.content.Context r4, java.util.List<? extends com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r5, com.bytedance.ies.sdk.widgets.a r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.util.List r5 = (java.util.List) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "supportButtons"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r6, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_CommonRightDialog
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_CommonRightDialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            r3.c = r5
            r3.d = r6
            int r4 = r5.size()
            r5 = 1
            java.lang.String r6 = "drawable"
            if (r4 == r5) goto L50
            r5 = 2
            if (r4 == r5) goto L47
            int r4 = com.byted.broadcast.lite.R.drawable.ttlive_bg_more_many_icon_dialog_gradient
            java.lang.String r5 = "ttlive_bg_more_many_icon_dialog_gradient"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r6, r5)
            goto L58
        L47:
            int r4 = com.byted.broadcast.lite.R.drawable.ttlive_bg_more_two_icon_dialog_gradient
            java.lang.String r5 = "ttlive_bg_more_two_icon_dialog_gradient"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r6, r5)
            goto L58
        L50:
            int r4 = com.byted.broadcast.lite.R.drawable.ttlive_bg_more_single_icon_dialog_gradient
            java.lang.String r5 = "ttlive_bg_more_single_icon_dialog_gradient"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r6, r5)
        L58:
            r3.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LandscapeTopMoreDialog.<init>(android.content.Context, java.util.List, com.bytedance.ies.sdk.widgets.a):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_landscape_more, "layout", "ttlive_dialog_landscape_more"), (ViewGroup) null, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "rootView");
        inflate.setBackground(com.bytedance.android.live.core.utils.an.c(this.b));
        inflate.setPadding(ay.b(0), inflate.getPaddingTop(), ay.b(0), inflate.getPaddingBottom());
        setContentView(inflate);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-2, -1);
            window.setGravity(8388613);
        }
        a();
    }

    private final void a() {
        int b2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        this.a = new LandscapeTopMoreAdapter(context, this.c, this.d, (Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"));
        if (com.bytedance.android.livesdk.utils.b.a.a(false)) {
            b();
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.more_empty_view, "id", "more_empty_view"));
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (this.c.size() == 1) {
                b2 = ay.b(60);
            } else {
                b2 = ay.b(80);
            }
            layoutParams.width = b2;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.widget.e(3, 30, false, (Drawable) null, 12, (kotlin.jvm.internal.g) null), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "button_list");
        LandscapeTopMoreAdapter landscapeTopMoreAdapter = this.a;
        if (landscapeTopMoreAdapter == null) {
            kotlin.jvm.internal.l.c("adapter");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(landscapeTopMoreAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.c.size() <= 3 ? this.c.size() : 3);
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView2, "button_list");
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(gridLayoutManager, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeTopMoreDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/ui/LandscapeTopMoreDialog$initView$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.q$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LandscapeTopMoreDialog.this.dismiss();
        }
    }

    private final void b() {
        if (((RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "button_list");
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            a((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite"));
            RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(recyclerView2, "button_list");
            recyclerView2.setLayoutParams(layoutParams);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        a(marginLayoutParams);
        RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.button_list, "id", "button_list")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView3, "button_list");
        recyclerView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    private final void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        int size = this.c.size();
        if (size == 1 || size == 2) {
            marginLayoutParams.rightMargin = ay.b(45);
        } else {
            marginLayoutParams.rightMargin = ay.b(30);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        this.d = aVar;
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
