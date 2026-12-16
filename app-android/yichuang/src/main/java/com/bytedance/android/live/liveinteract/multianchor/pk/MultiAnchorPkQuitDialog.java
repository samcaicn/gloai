package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorPkQuitDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkQuitDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getLayoutId", "", "logClick", "", "logShow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorPkQuitDialog extends com.bytedance.android.livesdk.widget.c {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiAnchorPkQuitDialog(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkQuitDialog.<init>(android.content.Context):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.close_pk, "id", "close_pk")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: MultiAnchorPkQuitDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiAnchorPkQuitDialog.this.a();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorPkQuitDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            f.a aVar = new f.a(context);
            aVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_multi_pk_quit_confirm_title, "string", "ttlive_multi_pk_quit_confirm_title")));
            aVar.b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_multi_pk_confirm_quit, "string", "ttlive_multi_pk_confirm_quit")));
            aVar.a((DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterfaceOnClickListenerC0000a(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            aVar.c(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_multi_pk_confirm_cancel, "string", "ttlive_multi_pk_confirm_cancel")));
            aVar.b((DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            aVar.f();
        }

        /* compiled from: MultiAnchorPkQuitDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick", "com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkQuitDialog$onCreate$1$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class DialogInterfaceOnClickListenerC0000a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0000a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                MultiAnchorPkQuitDialog.this.b();
                dialogInterface2.dismiss();
                com.bytedance.c.a.g a = com.bytedance.c.a.j.a(MultiAnchorPkDataContext.b.a());
                if (!ZeusTransformUtils.instanceOf(a, MultiAnchorPkDataContext.class)) {
                    a = null;
                }
                MultiAnchorPkDataContext multiAnchorPkDataContext = (MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast((MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast(a, MultiAnchorPkDataContext.class, "com.byted.broadcast.lite"), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), MultiAnchorPkDataContext.class, "com.byted.broadcast.lite");
                if (multiAnchorPkDataContext != null) {
                    multiAnchorPkDataContext.i();
                }
                IMultiAnchorService a2 = IMultiAnchorService.f.a();
                if (a2 != null) {
                    a2.a(null, true, "close_link");
                }
                MultiAnchorPkQuitDialog.this.dismiss();
            }
        }

        /* compiled from: MultiAnchorPkQuitDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick", "com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkQuitDialog$onCreate$1$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.c$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b implements DialogInterface.OnClickListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                MultiAnchorPkQuitDialog.this.dismiss();
                dialogInterface2.dismiss();
            }
        }
    }

    /* compiled from: MultiAnchorPkQuitDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiAnchorPkQuitDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        HashMap hashMap = new HashMap();
        com.bytedance.c.a.g a2 = com.bytedance.c.a.j.a(MultiAnchorPkDataContext.b.a());
        if (!ZeusTransformUtils.instanceOf(a2, MultiAnchorPkDataContext.class)) {
            a2 = null;
        }
        MultiAnchorPkDataContext multiAnchorPkDataContext = (MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast((MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast(a2, MultiAnchorPkDataContext.class, "com.byted.broadcast.lite"), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), MultiAnchorPkDataContext.class, "com.byted.broadcast.lite");
        if (multiAnchorPkDataContext != null) {
            hashMap.putAll(multiAnchorPkDataContext.k());
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_connection_pre_quit_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        HashMap hashMap = new HashMap();
        com.bytedance.c.a.g a2 = com.bytedance.c.a.j.a(MultiAnchorPkDataContext.b.a());
        if (!ZeusTransformUtils.instanceOf(a2, MultiAnchorPkDataContext.class)) {
            a2 = null;
        }
        MultiAnchorPkDataContext multiAnchorPkDataContext = (MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast((MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast(a2, MultiAnchorPkDataContext.class, "com.byted.broadcast.lite"), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), MultiAnchorPkDataContext.class, "com.byted.broadcast.lite");
        if (multiAnchorPkDataContext != null) {
            hashMap.putAll(multiAnchorPkDataContext.k());
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_connection_quit_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_multi_anchor_quit_pk, "layout", "ttlive_dialog_multi_anchor_quit_pk");
    }
}
