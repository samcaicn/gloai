package com.bytedance.android.live.textmessage.messagefilter.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.textmessage.messagefilter.DataChangeEvent;
import com.bytedance.android.live.textmessage.messagefilter.DataChangeState;
import com.bytedance.android.live.textmessage.messagefilter.MessageFilterViewModel;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ChatTextWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\u0016\u0010\u0018\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u0019H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\u001f\u0010\u001f\u001a\u00020\u001d2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u001d2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0002\u0010#J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u001dH\u0016J\b\u0010)\u001a\u00020\u001dH\u0016J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/widget/ChatTextWidget;", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/AbsTextWidget;", "Lcom/bytedance/android/live/core/widget/IWidgetShowCallback;", "messageViewModel", "Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;", "(Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;)V", "ITEM_DECORATION_DP", "", "ITEM_VIEW_HEIGHT", "", "isShow", "", "maxMsgListHeight", "value", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;", "messageListView", "getMessageListView", "()Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;", "setMessageListView", "(Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;)V", "minMsgListHeight", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getLayoutId", "getMessageList", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "measureViewHeight", "", "onHide", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessageViewScroll", "scrollType", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/ScrollType;", "onShow", "onUnload", "updateNewMessageHint", "count", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatTextWidget extends AbsTextWidget implements f {
    private final int a;
    private final float b;
    private Room c;
    private boolean d;
    private float e;
    private int f;
    private final MessageFilterViewModel g;

    /* compiled from: ChatTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dataChangeEvent", "Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeEvent;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<DataChangeEvent> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((DataChangeEvent) ZeusTransformUtils.preCheckCast(obj, DataChangeEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(DataChangeEvent dataChangeEvent) {
            if (dataChangeEvent == null || !ChatTextWidget.this.d) {
                return;
            }
            if (dataChangeEvent.getState() == DataChangeState.NEW_INSERT && dataChangeEvent.c() != null) {
                if (((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(ChatTextWidget.this.e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).b() != null) {
                    ChatTextWidget.this.a(dataChangeEvent.c());
                    ChatTextWidget.this.k();
                    return;
                }
                return;
            }
            if (dataChangeEvent.getState() != DataChangeState.OLD_REMOVE || dataChangeEvent.getRemovedMessageId() == 0) {
                return;
            }
            ChatTextWidget.this.a(dataChangeEvent.getRemovedMessageId());
        }
    }

    @Override // com.bytedance.android.live.textmessage.messagefilter.widget.AbsTextWidget
    public LiveMessageRecyclerView d() {
        ViewGroup viewGroup = this.containerView;
        l.b(viewGroup, "containerView");
        LiveMessageRecyclerView liveMessageRecyclerView = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        l.b(liveMessageRecyclerView, "containerView.message_list_view");
        return liveMessageRecyclerView;
    }

    @Override // com.bytedance.android.live.textmessage.messagefilter.widget.AbsTextWidget
    public void d(int i) {
        if (isViewValid()) {
            if (ListScrollState.NORMAL == getK() || i <= 0) {
                View view = this.contentView;
                l.b(view, "contentView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "contentView.hint_view");
                textView.setVisibility(4);
                a(0);
                return;
            }
            a(i);
            String valueOf = i < getD() ? String.valueOf(i) : "99+";
            View view2 = this.contentView;
            l.b(view2, "contentView");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "contentView.hint_view");
            Context context = this.context;
            l.b(context, "context");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_message_filter_chat_message_hint, "string", "ttlive_message_filter_chat_message_hint"), valueOf), CharSequence.class, "com.byted.broadcast.lite"));
            View view3 = this.contentView;
            l.b(view3, "contentView");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "contentView.hint_view");
            if (textView3.getVisibility() != 0) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
                translateAnimation.setDuration(getE());
                View view4 = this.contentView;
                l.b(view4, "contentView");
                ((TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite")).startAnimation((Animation) ZeusTransformUtils.preCheckCast(translateAnimation, Animation.class, "com.byted.broadcast.lite"));
            }
            View view5 = this.contentView;
            l.b(view5, "contentView");
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "contentView.hint_view");
            textView4.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.textmessage.messagefilter.widget.AbsTextWidget
    public void a(ScrollType scrollType) {
        l.d(scrollType, "scrollType");
        if (scrollType == ScrollType.UP) {
            h.a().a("livesdk_comment_message_slide_up", new Object[]{Room.class});
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_text_message_list, "layout", "ttlive_layout_text_message_list");
    }

    @Override // com.bytedance.android.live.textmessage.messagefilter.widget.AbsTextWidget
    public void a(Object[] objArr) {
        ViewGroup viewGroup = this.containerView;
        l.b(viewGroup, "containerView");
        LiveMessageRecyclerView liveMessageRecyclerView = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        l.b(liveMessageRecyclerView, "containerView.message_list_view");
        liveMessageRecyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(f().a(), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup2 = this.containerView;
        l.b(viewGroup2, "containerView");
        ((LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.textmessage.ui.c(1, (int) UIUtils.dip2Px(this.context, this.a)), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup3 = this.containerView;
        l.b(viewGroup3, "containerView");
        LiveMessageRecyclerView liveMessageRecyclerView2 = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup3, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        l.b(liveMessageRecyclerView2, "containerView.message_list_view");
        liveMessageRecyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(e().a(), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        this.e = an.a() * 0.58f;
        this.f = (an.a(this.b) * 2) + an.a(this.a);
        View view = this.contentView;
        l.b(view, "contentView");
        ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        super.a(objArr);
    }

    /* compiled from: ChatTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ChatTextWidget.this.isViewValid()) {
                ChatTextWidget.this.a(ListScrollState.NORMAL);
            }
        }
    }

    public void b(Object[] objArr) {
        MutableLiveData<DataChangeEvent> e;
        k a2;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.c = (aVar == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar)) == null) ? null : a2.a();
        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).a(LayoutInflater.from(this.context));
        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).a(this.c);
        MessageFilterViewModel messageFilterViewModel = this.g;
        if (messageFilterViewModel == null || (e = messageFilterViewModel.e()) == null) {
            return;
        }
        e.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        MutableLiveData<DataChangeEvent> e;
        MessageFilterViewModel messageFilterViewModel = this.g;
        if (messageFilterViewModel == null || (e = messageFilterViewModel.e()) == null) {
            return;
        }
        e.removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        if (((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() == 0) {
            View view = this.contentView;
            l.b(view, "contentView");
            ay.a(view);
            return;
        }
        View view2 = this.contentView;
        l.b(view2, "contentView");
        LiveMessageRecyclerView liveMessageRecyclerView = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        l.b(liveMessageRecyclerView, "contentView.message_list_view");
        if (liveMessageRecyclerView.getHeight() == ((int) this.e)) {
            return;
        }
        View view3 = this.contentView;
        l.b(view3, "contentView");
        ay.c(view3);
        int itemCount = (((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() * an.a(this.b)) + ((((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1) * an.a(this.a));
        if (itemCount < this.f) {
            View view4 = this.contentView;
            l.b(view4, "contentView");
            LiveMessageRecyclerView liveMessageRecyclerView2 = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
            l.b(liveMessageRecyclerView2, "contentView.message_list_view");
            ViewGroup.LayoutParams layoutParams = liveMessageRecyclerView2.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).height = this.f;
            return;
        }
        if (itemCount > this.e) {
            View view5 = this.contentView;
            l.b(view5, "contentView");
            LiveMessageRecyclerView liveMessageRecyclerView3 = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
            l.b(liveMessageRecyclerView3, "contentView.message_list_view");
            ViewGroup.LayoutParams layoutParams2 = liveMessageRecyclerView3.getLayoutParams();
            if (layoutParams2 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).height = (int) this.e;
            return;
        }
        View view6 = this.contentView;
        l.b(view6, "contentView");
        LiveMessageRecyclerView liveMessageRecyclerView4 = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        l.b(liveMessageRecyclerView4, "contentView.message_list_view");
        ViewGroup.LayoutParams layoutParams3 = liveMessageRecyclerView4.getLayoutParams();
        if (layoutParams3 == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).height = itemCount;
    }
}
