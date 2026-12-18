package com.bytedance.android.live.textmessage.messagefilter.widget;

import android.content.Context;
import android.text.TextUtils;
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
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.textmessage.messagefilter.DataChangeEvent;
import com.bytedance.android.live.textmessage.messagefilter.DataChangeState;
import com.bytedance.android.live.textmessage.messagefilter.MessageFilterViewModel;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: GiftTextWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0016\u0010\u0018\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u0019H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\u001f\u0010!\u001a\u00020\u001d2\u0010\u0010\"\u001a\f\u0012\u0006\b\u0001\u0012\u00020$\u0018\u00010#H\u0016¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\u00020\u001d2\u0010\u0010\"\u001a\f\u0012\u0006\b\u0001\u0012\u00020$\u0018\u00010#H\u0016¢\u0006\u0002\u0010%J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\b\u0010-\u001a\u00020\u001dH\u0016J\b\u0010.\u001a\u00020\u001dH\u0016J\u0010\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\tH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/widget/GiftTextWidget;", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/AbsTextWidget;", "Lcom/bytedance/android/live/core/widget/IWidgetShowCallback;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "messageViewModel", "Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;", "(Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;)V", "ITEM_DECORATION_DP", "", "ITEM_VIEW_HEIGHT", "isShow", "", "maxMsgListHeight", "value", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;", "messageListView", "getMessageListView", "()Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;", "setMessageListView", "(Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getLayoutId", "getMessageList", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "measureViewHeight", "", "onChanged", "kvData", "onHide", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessageViewScroll", "scrollType", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/ScrollType;", "onNormalGiftEndEvent", "endEvent", "Lcom/bytedance/android/livesdk/chatroom/event/NormalGiftEndEvent;", "onShow", "onUnload", "updateNewMessageHint", "count", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftTextWidget extends AbsTextWidget implements Observer<d>, f {
    private Room c;
    private boolean d;
    private final MessageFilterViewModel f;
    private final int a = 8;
    private final int b = 36;
    private int e = an.a(126.0f);

    /* compiled from: GiftTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dataChangeEvent", "Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeEvent;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<DataChangeEvent> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((DataChangeEvent) ZeusTransformUtils.preCheckCast(obj, DataChangeEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(DataChangeEvent dataChangeEvent) {
            if (dataChangeEvent == null || !GiftTextWidget.this.d) {
                return;
            }
            if (dataChangeEvent.getState() == DataChangeState.NEW_INSERT && dataChangeEvent.c() != null) {
                GiftTextWidget.this.a(dataChangeEvent.c());
                GiftTextWidget.this.k();
            } else {
                if (dataChangeEvent.getState() != DataChangeState.OLD_REMOVE || dataChangeEvent.getRemovedMessageId() == 0) {
                    return;
                }
                GiftTextWidget.this.a(dataChangeEvent.getRemovedMessageId());
            }
        }
    }

    public GiftTextWidget(MessageFilterViewModel messageFilterViewModel) {
        this.f = messageFilterViewModel;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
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
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_message_filter_gift_message_hint, "string", "ttlive_message_filter_gift_message_hint"), valueOf), CharSequence.class, "com.byted.broadcast.lite"));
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
            h.a().a("livesdk_gift_message_slide_up", new Object[]{Room.class});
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
        View view = this.contentView;
        l.b(view, "contentView");
        ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        super.a(objArr);
    }

    /* compiled from: GiftTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (GiftTextWidget.this.isViewValid()) {
                GiftTextWidget.this.a(ListScrollState.NORMAL);
            }
        }
    }

    public void b(Object[] objArr) {
        MutableLiveData<DataChangeEvent> d;
        k a2;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.c = (aVar == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar)) == null) ? null : a2.a();
        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).a(LayoutInflater.from(this.context));
        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).a(this.c);
        MessageFilterViewModel messageFilterViewModel = this.f;
        if (messageFilterViewModel != null && (d = messageFilterViewModel.d()) != null) {
            d.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a("data_normal_gift_end_event", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        MutableLiveData<DataChangeEvent> d;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        MessageFilterViewModel messageFilterViewModel = this.f;
        if (messageFilterViewModel == null || (d = messageFilterViewModel.d()) == null) {
            return;
        }
        d.removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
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
        if (liveMessageRecyclerView.getHeight() >= this.e) {
            return;
        }
        View view3 = this.contentView;
        l.b(view3, "contentView");
        ay.c(view3);
        int itemCount = (((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() * an.a(this.b)) + ((((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(e().a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1) * an.a(this.a));
        if (itemCount > this.e) {
            View view4 = this.contentView;
            l.b(view4, "contentView");
            LiveMessageRecyclerView liveMessageRecyclerView2 = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
            l.b(liveMessageRecyclerView2, "contentView.message_list_view");
            ViewGroup.LayoutParams layoutParams = liveMessageRecyclerView2.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).height = this.e;
            return;
        }
        View view5 = this.contentView;
        l.b(view5, "contentView");
        LiveMessageRecyclerView liveMessageRecyclerView3 = (LiveMessageRecyclerView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.message_list_view, "id", "message_list_view")), LiveMessageRecyclerView.class, "com.byted.broadcast.lite");
        l.b(liveMessageRecyclerView3, "contentView.message_list_view");
        ViewGroup.LayoutParams layoutParams2 = liveMessageRecyclerView3.getLayoutParams();
        if (layoutParams2 == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).height = itemCount;
    }

    public void a(d dVar) {
        if (dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite")) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        if (a2.hashCode() == -1833053846 && a2.equals("data_normal_gift_end_event")) {
            Object a3 = dVar.a((Object) null);
            if (ZeusTransformUtils.instanceOf(a3, ag.class)) {
                a((ag) ZeusTransformUtils.preCheckCast(a3, ag.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void a(ag agVar) {
        if (!isViewValid() || agVar == null) {
            return;
        }
        User f = agVar.f();
        String g = agVar.g();
        long h = agVar.h();
        if (g == null || f == null) {
            return;
        }
        az azVar = new az();
        azVar.a(f);
        azVar.a(g);
        azVar.a(h);
        Object e = this.dataCenter.e("data_room_id");
        if (e == null) {
            l.a();
        }
        azVar.b(((Number) ZeusTransformUtils.preCheckCast(e, Number.class, "com.byted.broadcast.lite")).longValue());
        azVar.d(agVar.a());
        azVar.a(agVar.b());
        azVar.b(agVar.c());
        azVar.c(agVar.d());
        azVar.a(agVar.i());
        azVar.setBaseMessage(agVar.e());
        azVar.a(agVar.j());
        MessageFilterViewModel messageFilterViewModel = this.f;
        if (messageFilterViewModel != null) {
            messageFilterViewModel.onMessage((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(azVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
        }
    }
}
