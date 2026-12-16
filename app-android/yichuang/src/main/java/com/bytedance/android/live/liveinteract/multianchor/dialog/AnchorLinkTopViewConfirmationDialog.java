package com.bytedance.android.live.liveinteract.multianchor.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.a.i;
import com.bytedance.android.live.liveinteract.plantform.d.t;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.w;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorLinkTopViewConfirmationDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0014\u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020201H\u0002J\b\u00103\u001a\u00020\u0004H\u0016J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u000205H\u0002J\b\u00107\u001a\u000205H\u0016J\b\u00108\u001a\u000205H\u0016J\u0012\u00109\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010;H\u0014J\b\u0010<\u001a\u000205H\u0016J\u0012\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\b\u0010@\u001a\u000205H\u0016J\u0010\u0010A\u001a\u0002052\u0006\u0010B\u001a\u000202H\u0002J\b\u0010C\u001a\u000205H\u0002R\u0019\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006D"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkTopViewConfirmationDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "type", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "user", "Lcom/bytedance/android/live/base/model/user/User;", "(ILcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;Lcom/bytedance/android/live/base/model/user/User;)V", "animationBgIn", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "getAnimationBgIn", "()Landroid/view/animation/Animation;", "animationBgOut", "getAnimationBgOut", "animationIn", "getAnimationIn", "animationOut", "getAnimationOut", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setMCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mUser", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", NotificationCompat.CATEGORY_SERVICE, "Lcom/bytedance/android/live/liveinteract/plantform/base/IMultiAnchorService;", "getService", "()Lcom/bytedance/android/live/liveinteract/plantform/base/IMultiAnchorService;", "getType", "()I", "setType", "(I)V", "generateStatEventMap", "", "", "getLayoutId", "goIn", "", "goOut", "onAttachedToWindow", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "show", "statClickEvent", "area", "statShowEvent", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorLinkTopViewConfirmationDialog extends com.bytedance.android.livesdk.widget.c implements g {

    /* renamed from: a, reason: collision with root package name */
    private CompositeDisposable f5570a;

    /* renamed from: b, reason: collision with root package name */
    private final i f5571b;

    /* renamed from: c, reason: collision with root package name */
    private final Room f5572c;
    private final Animation d;
    private final Animation e;
    private final Animation f;
    private final Animation g;
    private com.ss.ugc.live.b.a.c.d h;
    private final User i;
    private int j;
    private com.bytedance.ies.sdk.widgets.a k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorLinkTopViewConfirmationDialog(int r3, com.bytedance.ies.sdk.widgets.a r4, android.content.Context r5, com.bytedance.android.live.base.model.user.User r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r5)
            r2.j = r3
            r2.k = r4
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.f5570a = r3
            com.bytedance.android.live.liveinteract.plantform.a.i$a r3 = com.bytedance.android.live.liveinteract.plantform.a.i.f
            com.bytedance.android.live.liveinteract.plantform.a.i r3 = r3.a()
            r2.f5571b = r3
            java.lang.Class<com.bytedance.android.live.room.m> r3 = com.bytedance.android.live.room.m.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.m.e.a(r3)
            if (r3 != 0) goto L35
            kotlin.jvm.internal.l.a()
        L35:
            java.lang.Class<com.bytedance.android.live.room.m> r4 = com.bytedance.android.live.room.m.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.room.m r3 = (com.bytedance.android.live.room.m) r3
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = r3.getCurrentRoom()
            r2.f5572c = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_bg_in
            java.lang.String r4 = "anim"
            java.lang.String r0 = "ttlive_anchor_link_bottom_dialog_bg_in"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r0)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r5, r3)
            r2.d = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_bg_out
            java.lang.String r0 = "ttlive_anchor_link_bottom_dialog_bg_out"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r0)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r5, r3)
            r2.e = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_in
            java.lang.String r0 = "ttlive_anchor_link_bottom_dialog_in"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r0)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r5, r3)
            r2.f = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_anchor_link_bottom_dialog_out
            java.lang.String r0 = "ttlive_anchor_link_bottom_dialog_out"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r0)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r5, r3)
            r2.g = r3
            com.bytedance.ies.sdk.widgets.a r3 = r2.k
            java.lang.String r4 = "data_message_manager"
            java.lang.Object r3 = r3.e(r4)
            java.lang.Class<com.ss.ugc.live.b.a.c.d> r4 = com.ss.ugc.live.b.a.c.d.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.ss.ugc.live.b.a.c.d r3 = (com.ss.ugc.live.b.a.c.d) r3
            r2.h = r3
            r2.i = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.dialog.AnchorLinkTopViewConfirmationDialog.<init>(int, com.bytedance.ies.sdk.widgets.a, android.content.Context, com.bytedance.android.live.base.model.user.User):void");
    }

    /* renamed from: getType, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: a, reason: from getter */
    public final i getF5571b() {
        return this.f5571b;
    }

    /* renamed from: b, reason: from getter */
    public final Room getF5572c() {
        return this.f5572c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int i = this.j;
        if (i == 1) {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_cancel_invite_confirm_message, "string", "ttlive_anchor_link_dialog_cancel_invite_confirm_message"));
        } else if (i == 2) {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_cancel_apply_confirm_message, "string", "ttlive_anchor_link_dialog_cancel_apply_confirm_message"));
        } else if (i == 3) {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_quit_link_confirm_message, "string", "ttlive_anchor_link_dialog_quit_link_confirm_message"));
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        f();
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnchorLinkTopViewConfirmationDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int j = AnchorLinkTopViewConfirmationDialog.this.getJ();
            if (j != 1) {
                if (j != 2) {
                    if (j != 3) {
                        return;
                    }
                    AnchorLinkTopViewConfirmationDialog.this.a("quit");
                    com.bytedance.android.live.linkpk.c.h().Z = true;
                    i f5571b = AnchorLinkTopViewConfirmationDialog.this.getF5571b();
                    if (f5571b != null) {
                        f5571b.a((Runnable) null, false, "ceiling_view_leave");
                    }
                    AnchorLinkTopViewConfirmationDialog.this.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                if (i.f.a() != null) {
                    i a2 = i.f.a();
                    if (a2 == null) {
                        l.a();
                    }
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(a2.f().o()));
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", "anchor");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
                h a3 = h.a();
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
                l.b(h, "LinkCrossRoomDataHolder.inst()");
                a3.a("livesdk_connectapplycancel_click", map, new Object[]{h.k(), Room.class});
                if (AnchorLinkTopViewConfirmationDialog.this.getF5571b() != null && (!((Collection) ZeusTransformUtils.preCheckCast(AnchorLinkTopViewConfirmationDialog.this.getF5571b().f().m(), Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                    User user = (User) ZeusTransformUtils.preCheckCast(AnchorLinkTopViewConfirmationDialog.this.getF5571b().f().m().get(0), User.class, "com.byted.broadcast.lite");
                    if (AnchorLinkTopViewConfirmationDialog.this.getF5572c() != null) {
                        t e = AnchorLinkTopViewConfirmationDialog.this.getF5571b().e();
                        long j2 = com.bytedance.android.live.linkpk.c.h().f4368c;
                        long liveRoomId = user.getLiveRoomId();
                        String id = user.getId();
                        l.b(id, "applicant.id");
                        String secUid = user.getSecUid();
                        l.b(secUid, "applicant.secUid");
                        e.a(j2, liveRoomId, id, secUid, 1, "ceiling_view_cancel_apply");
                    }
                }
                AnchorLinkTopViewConfirmationDialog.this.dismiss();
                return;
            }
            HashMap hashMap2 = new HashMap();
            if (i.f.a() != null) {
                i a4 = i.f.a();
                if (a4 == null) {
                    l.a();
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(a4.f().o()));
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("connection_type", "anchor");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
            h a5 = h.a();
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
            l.b(h2, "LinkCrossRoomDataHolder.inst()");
            a5.a("livesdk_match_cancel_click", map2, new Object[]{h2.k(), Room.class});
            if (AnchorLinkTopViewConfirmationDialog.this.getF5571b() != null && (!((Collection) ZeusTransformUtils.preCheckCast(AnchorLinkTopViewConfirmationDialog.this.getF5571b().f().j(), Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                if (AnchorLinkTopViewConfirmationDialog.this.i != null) {
                    Iterator<User> it = AnchorLinkTopViewConfirmationDialog.this.getF5571b().f().j().iterator();
                    while (it.hasNext()) {
                        User user2 = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(AnchorLinkTopViewConfirmationDialog.this.i.getSecUid(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(user2.getSecUid(), CharSequence.class, "com.byted.broadcast.lite"))) {
                            t e2 = AnchorLinkTopViewConfirmationDialog.this.getF5571b().e();
                            long j3 = com.bytedance.android.live.linkpk.c.h().f4368c;
                            long liveRoomId2 = user2.getLiveRoomId();
                            String id2 = user2.getId();
                            l.b(id2, "invitee.id");
                            String secUid2 = user2.getSecUid();
                            l.b(secUid2, "invitee.secUid");
                            e2.a(j3, liveRoomId2, id2, secUid2, 0, "ceiling_view_canel_individual");
                        }
                    }
                } else {
                    Iterator<User> it2 = AnchorLinkTopViewConfirmationDialog.this.getF5571b().f().j().iterator();
                    while (it2.hasNext()) {
                        User user3 = (User) ZeusTransformUtils.preCheckCast(it2.next(), User.class, "com.byted.broadcast.lite");
                        if (AnchorLinkTopViewConfirmationDialog.this.getF5572c() != null) {
                            t e3 = AnchorLinkTopViewConfirmationDialog.this.getF5571b().e();
                            long j4 = com.bytedance.android.live.linkpk.c.h().f4368c;
                            long liveRoomId3 = user3.getLiveRoomId();
                            String id3 = user3.getId();
                            l.b(id3, "invitee.id");
                            String secUid3 = user3.getSecUid();
                            l.b(secUid3, "invitee.secUid");
                            e3.a(j4, liveRoomId3, id3, secUid3, 0, "ceiling_view_cancel_all");
                        }
                    }
                }
            }
            AnchorLinkTopViewConfirmationDialog.this.dismiss();
        }
    }

    /* compiled from: AnchorLinkTopViewConfirmationDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AnchorLinkTopViewConfirmationDialog.this.a("continue");
            AnchorLinkTopViewConfirmationDialog.this.e();
        }
    }

    /* compiled from: AnchorLinkTopViewConfirmationDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AnchorLinkTopViewConfirmationDialog.this.e();
        }
    }

    public void show() {
        super.show();
        c();
    }

    private final void c() {
        w a2;
        Room room;
        if (this.j == 3) {
            Map<String, String> d2 = d();
            d2.put("action_type", "show");
            com.bytedance.android.livesdk.chatroom.i a3 = com.bytedance.android.livesdk.chatroom.i.b.a(this.k, 0L);
            if (a3 == null || (a2 = a3.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            h.a().a("livesdk_connection_quit_window", d2, new Object[]{room});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        w a2;
        Room room;
        if (this.j == 3) {
            Map<String, String> d2 = d();
            d2.put("action_type", "click");
            d2.put("click_content", str);
            com.bytedance.android.livesdk.chatroom.i a3 = com.bytedance.android.livesdk.chatroom.i.b.a(this.k, 0L);
            if (a3 == null || (a2 = a3.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            h.a().a("livesdk_connection_quit_window", d2, new Object[]{room});
        }
    }

    private final Map<String, String> d() {
        w a2;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.i a3 = com.bytedance.android.livesdk.chatroom.i.b.a(this.k, 0L);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            map.put("anchor_id", room.getOwnerUserId().toString());
        }
        map.put("room_status", "connection");
        IService a4 = e.a(IInteractService.class);
        l.b(a4, "ServiceManager.getServic…eractService::class.java)");
        String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
        l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
        map.put("anchor_cnt", linkAnchorCount);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        Animation animation = this.g;
        l.b(animation, "animationOut");
        animation.setDuration(250L);
        Animation animation2 = this.g;
        if (animation2 != null) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.bottom_content, "id", "bottom_content")), LinearLayout.class, "com.byted.broadcast.lite")).startAnimation(animation2);
        }
        this.g.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new a(), Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        Animation animation3 = this.e;
        if (animation3 != null) {
            findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).startAnimation(animation3);
        }
    }

    /* compiled from: AnchorLinkTopViewConfirmationDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkTopViewConfirmationDialog$goOut$2", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AnchorLinkTopViewConfirmationDialog.this.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f() {
        Animation animation = this.f;
        l.b(animation, "animationIn");
        animation.setDuration(250L);
        Animation animation2 = this.f;
        if (animation2 != null) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.bottom_content, "id", "bottom_content")), LinearLayout.class, "com.byted.broadcast.lite")).startAnimation(animation2);
        }
        Animation animation3 = this.d;
        if (animation3 != null) {
            findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).startAnimation(animation3);
        }
        Animation animation4 = this.d;
        l.b(animation4, "animationBgIn");
        animation4.setFillAfter(true);
    }

    public void onBackPressed() {
        e();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.ss.ugc.live.b.a.c.d dVar = this.h;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.ss.ugc.live.b.a.c.d dVar = this.h;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.f5570a.dispose();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_anchor_link_top_view_confirmation, "layout", "ttlive_dialog_anchor_link_top_view_confirmation");
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        ca caVar = (ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite");
        if (((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).O == 7 || ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).O == 2) {
            int type = caVar.getType();
            if ((type == 102 || type == 110) && isShowing()) {
                e();
            }
        }
    }
}
