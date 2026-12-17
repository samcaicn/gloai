package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.GiftMessageUtils;
import com.bytedance.android.livesdk.widget.LiveOuterMessageRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: GameMsgRecyclerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgRecyclerView;", "Lcom/bytedance/android/livesdk/widget/LiveOuterMessageRecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "initX", "", "initY", "isIntercept", "", "maxHeight", "getMaxHeight", "()I", "setMaxHeight", "(I)V", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "onMeasure", "", "widthSpec", "heightSpec", "GameMsgAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GameMsgRecyclerView extends LiveOuterMessageRecyclerView {
    private int O;
    private float P;
    private float Q;
    private boolean R;

    public GameMsgRecyclerView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ GameMsgRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GameMsgRecyclerView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.GameMsgRecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getMaxHeight, reason: from getter */
    public final int getO() {
        return this.O;
    }

    public final void setMaxHeight(int i) {
        this.O = i;
    }

    public void onMeasure(int widthSpec, int heightSpec) {
        int i = this.O;
        if (i > 0) {
            heightSpec = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
        }
        super.onMeasure(widthSpec, heightSpec);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r1 != 3) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.l.d(r7, r0)
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L10
            android.view.ViewParent r0 = r0.getParent()
            goto L11
        L10:
            r0 = 0
        L11:
            int r1 = r7.getAction()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L54
            if (r1 == r3) goto L4e
            r4 = 2
            if (r1 == r4) goto L22
            r3 = 3
            if (r1 == r3) goto L4e
            goto L67
        L22:
            float r1 = r7.getX()
            float r4 = r6.P
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r4 = r7.getY()
            float r5 = r6.Q
            float r4 = r4 - r5
            float r4 = java.lang.Math.abs(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L46
            boolean r1 = r6.R
            if (r1 != 0) goto L46
            if (r0 == 0) goto L67
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L67
        L46:
            if (r0 == 0) goto L4b
            r0.requestDisallowInterceptTouchEvent(r3)
        L4b:
            r6.R = r3
            goto L67
        L4e:
            if (r0 == 0) goto L67
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L67
        L54:
            float r1 = r7.getX()
            r6.P = r1
            float r1 = r7.getY()
            r6.Q = r1
            r6.R = r2
            if (r0 == 0) goto L67
            r0.requestDisallowInterceptTouchEvent(r3)
        L67:
            boolean r7 = super.dispatchTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.GameMsgRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* compiled from: GameMsgRecyclerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgRecyclerView$GameMsgAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgRecyclerView$GameMsgAdapter$GameMsgViewHolder;", "context", "Landroid/content/Context;", "messageList", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "(Landroid/content/Context;Ljava/util/List;)V", "inflater", "Landroid/view/LayoutInflater;", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "GameMsgViewHolder", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends LiveOuterRecyclerView.a<C0051a> {
        private final LayoutInflater a;
        private final List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> b;

        public /* synthetic */ void a(LiveOuterRecyclerView.v vVar, int i) {
            a((C0051a) ZeusTransformUtils.preCheckCast(vVar, C0051a.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ LiveOuterRecyclerView.v b(ViewGroup viewGroup, int i) {
            return (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(a(viewGroup, i), LiveOuterRecyclerView.v.class, "com.byted.broadcast.lite");
        }

        public a(Context context, List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>> list) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(list2, "messageList");
            this.b = list2;
            LayoutInflater from = LayoutInflater.from(context2);
            l.b(from, "LayoutInflater.from(context)");
            this.a = from;
        }

        public C0051a a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(this.a, ZeusTransformUtils.mapRes(R.layout.ttlive_float_window_msg_item, "layout", "ttlive_float_window_msg_item"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "inflater.inflate(R.layou…_msg_item, parent, false)");
            return new C0051a(inflate);
        }

        public void a(C0051a c0051a, int i) {
            l.d(c0051a, "holder");
            c0051a.a((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.b.get(i), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
        }

        public int b() {
            return this.b.size();
        }

        /* compiled from: GameMsgRecyclerView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgRecyclerView$GameMsgAdapter$GameMsgViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;", "msgView", "Landroid/view/View;", "(Landroid/view/View;)V", "gameMsgText", "Landroid/widget/TextView;", "bind", "", "message", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.GameMsgRecyclerView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0051a extends LiveOuterRecyclerView.v {
            private final TextView q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0051a(View view) {
                super(view);
                l.d(view, "msgView");
                View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text"));
                l.b(findViewById, "msgView.findViewById(R.id.text)");
                this.q = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            }

            public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
                l.d(bVar, "message");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(bVar.f(), CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || n.a(charSequence))) {
                    this.q.setVisibility(0);
                    this.q.setEllipsize(TextUtils.TruncateAt.END);
                    y.a.a(bVar, this.q);
                    return;
                }
                this.q.setVisibility(8);
            }
        }
    }
}
