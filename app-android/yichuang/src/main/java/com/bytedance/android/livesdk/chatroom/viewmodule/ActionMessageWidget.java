package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.textmessage.api.ITextMessageService;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ActionMessageWidget extends LiveWidget implements com.ss.ugc.live.b.a.c_.g {
    private Room a;
    private long b;
    private Queue<com.bytedance.android.livesdk.chatroom.textmessage.b> c;
    private AnimatorSet e;
    private ViewGroup f;
    private com.ss.ugc.live.b.a.c_.d g;
    private boolean d = false;
    private View.OnClickListener h = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.ActionMessageWidget.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ZeusTransformUtils.instanceOf(view.getTag(), com.bytedance.android.livesdk.chatroom.textmessage.a_.class)) {
                ((com.bytedance.android.livesdk.chatroom.textmessage.a) ZeusTransformUtils.preCheckCast(view.getTag(), com.bytedance.android.livesdk.chatroom.textmessage.a_.class, "com.byted.broadcast.lite")).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ActionMessageWidget.this.a);
            }
        }
    };

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_action_msg_widget, "layout", "ttlive_view_action_msg_widget");
    }

    public void onCreate() {
        super.onCreate();
        this.b = ((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue();
        this.a = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.c = new ArrayDeque();
        this.f = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.g = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LUCKY_BOX.getIntType(), this);
            this.g.a(MessageType.ROOM_PUSH.getIntType(), this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        com.ss.ugc.live.b.a.c_.d dVar = this.g;
        if (dVar != null) {
            dVar.a(this);
        }
        a();
    }

    private void a() {
        if (!this.c.isEmpty()) {
            this.c.clear();
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        this.e.removeAllListeners();
        this.e.cancel();
        this.e = null;
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.bytedance.android.livesdk.message.model.i iVar = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
        if (a(iVar)) {
            return;
        }
        MessageSceneType messageSceneType = MessageSceneType.AUDIENCE_COMMENT_SECTION;
        if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            messageSceneType = MessageSceneType.ANCHOR_COMMENT_SECTION;
        }
        com.bytedance.android.livesdk.chatroom.textmessage.b<?> textMessage = ((ITextMessageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextMessageService.class), ITextMessageService.class, "com.byted.broadcast.lite")).getTextMessage(iVar, messageSceneType);
        if (textMessage == null) {
            return;
        }
        a(textMessage);
    }

    private void a(com.bytedance.android.livesdk.chatroom.textmessage.b bVar) {
        if (bVar == null) {
            return;
        }
        this.c.add(bVar);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.c.isEmpty() || this.d) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.c.poll(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.chatroom.textmessage.a_.class)) {
            com.bytedance.android.livesdk.chatroom.textmessage.a aVar = (com.bytedance.android.livesdk.chatroom.textmessage.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.chatroom.textmessage.a_.class, "com.byted.broadcast.lite");
            View aVar2 = new com.bytedance.android.livesdk.widget.a(this.context);
            aVar2.setY(this.f.getHeight());
            aVar2.setAbsActionMessage(aVar);
            if (aVar.n()) {
                aVar2.setTag(aVar);
                aVar2.setOnClickListener(this.h);
            } else {
                aVar2.setOnClickListener((View.OnClickListener) null);
            }
            if (aVar2.a()) {
                this.d = true;
                this.f.addView(aVar2);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(aVar2.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams.addRule(14);
                aVar2.setLayoutParams(layoutParams);
                AnimatorSet a2 = a(aVar2, new a(this.f, aVar2));
                this.e = a2;
                a2.start();
                return;
            }
            b();
        }
    }

    private boolean a(com.bytedance.android.livesdk.message.model.i iVar) {
        if (iVar == null || !iVar.isCurrentRoom(this.b) || !iVar.canText()) {
            return true;
        }
        int i = AnonymousClass2.a[iVar.getMessageType().ordinal()];
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.ActionMessageWidget$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.LUCKY_BOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private AnimatorSet a(View view, Animator.AnimatorListener animatorListener) {
        Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        float y = view.getY();
        float dimension = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_obs_land_action_message_bottom_margin, "dimen", "ttlive_obs_land_action_message_bottom_margin")) + ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_obs_land_action_message_height, "dimen", "ttlive_obs_land_action_message_height"));
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(300L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationY", y, y - dimension).setDuration(500L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, duration2);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(300L);
        duration3.setStartDelay(3000L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet, duration3);
        animatorSet2.addListener(animatorListener2);
        return animatorSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a implements Animator.AnimatorListener {
        private ViewGroup b;
        private View c;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        a(ViewGroup viewGroup, View view) {
            this.b = viewGroup;
            this.c = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view;
            ViewGroup viewGroup = this.b;
            if (viewGroup == null || (view = this.c) == null) {
                return;
            }
            viewGroup.removeView(view);
            this.c = null;
            ActionMessageWidget.this.d = false;
            ActionMessageWidget.this.b();
        }
    }
}
