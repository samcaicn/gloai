package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentFailureClickEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveAudioResendDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/LiveAudioResendDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "failureEvent", "Lcom/bytedance/android/livesdk/chatroom/event/AudioCommentFailureClickEvent;", "commentPresenter", "Lcom/bytedance/android/livesdk/interactivity/comment/CommentPresenter;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/chatroom/event/AudioCommentFailureClickEvent;Lcom/bytedance/android/livesdk/interactivity/comment/CommentPresenter;)V", "cancelView", "Landroid/widget/TextView;", "getCancelView", "()Landroid/widget/TextView;", "cancelView$delegate", "Lkotlin/Lazy;", "resendView", "getResendView", "resendView$delegate", "onClick", "", v.a, "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAudioResendDialog extends AppCompatDialog implements View.OnClickListener {
    private final g a;
    private final g b;
    private final AudioCommentFailureClickEvent c;
    private com.bytedance.android.livesdk.interactivity.comment.a d;

    private final TextView a() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.a.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView b() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveAudioResendDialog(android.content.Context r5, com.bytedance.android.livesdk.chatroom.event.AudioCommentFailureClickEvent r6, com.bytedance.android.livesdk.interactivity.comment.a r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "failureEvent"
            kotlin.jvm.internal.l.d(r6, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_common_bottom_dialog_normal
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_common_bottom_dialog_normal"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            r4.c = r6
            r4.d = r7
            com.bytedance.android.livesdk.interactivity.comment.audio.f$b r5 = new com.bytedance.android.livesdk.interactivity.comment.audio.f$b
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.a = r5
            com.bytedance.android.livesdk.interactivity.comment.audio.f$a r5 = new com.bytedance.android.livesdk.interactivity.comment.audio.f$a
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r6 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = kotlin.h.a(r5)
            r4.b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.audio.LiveAudioResendDialog.<init>(android.content.Context, com.bytedance.android.livesdk.chatroom.event.a, com.bytedance.android.livesdk.interactivity.comment.a):void");
    }

    /* compiled from: LiveAudioResendDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<TextView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(LiveAudioResendDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_resend, "id", "tv_resend")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveAudioResendDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.audio.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<TextView> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(LiveAudioResendDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_audio_comment_resend, "layout", "ttlive_dialog_audio_comment_resend"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        TextView a2 = a();
        if (a2 != null) {
            a2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView b2 = b();
        if (b2 != null) {
            b2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        com.bytedance.android.livesdk.interactivity.comment.a aVar;
        l.d(v, v.a);
        if (v.getId() == ZeusTransformUtils.mapRes(R.id.tv_resend, "id", "tv_resend") && (aVar = this.d) != null) {
            aVar.a(this.c.getA(), this.c.getB(), true);
        }
        this.d = (com.bytedance.android.livesdk.interactivity.comment.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.interactivity.comment.a.class, "com.byted.broadcast.lite");
        dismiss();
    }
}
