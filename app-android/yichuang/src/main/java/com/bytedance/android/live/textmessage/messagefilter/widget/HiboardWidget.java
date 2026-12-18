package com.bytedance.android.live.textmessage.messagefilter.widget;

import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.api.IMessageFilterView;
import com.bytedance.android.live.textmessage.api.SlideGuideCallback;
import com.bytedance.android.live.textmessage.messagefilter.MessageFilterViewModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HiboardWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\u001f\u0010\u001b\u001a\u00020\u00132\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00132\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020\u0013H\u0016J\b\u0010#\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u000fH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/widget/HiboardWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/live/textmessage/api/IMessageFilterView;", "()V", "chatTextWidget", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/ChatTextWidget;", "filterEntryWidget", "Lcom/bytedance/android/live/core/widget/IWidgetShowCallback;", "giftTextWidget", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/GiftTextWidget;", "messageFilterViewModel", "Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "slideGuideCallback", "Lcom/bytedance/android/live/textmessage/api/SlideGuideCallback;", "userActionWidget", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/UserActionWidget;", "emptyStatusChanged", "", "isEmpty", "", "(Ljava/lang/Boolean;)V", "getLayoutId", "", "isShow", "onHide", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onShow", "onUnload", "sendShowEvent", "setCallback", "callback", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HiboardWidget extends LiveRecyclableWidget implements IMessageFilterView {
    private GiftTextWidget a;
    private ChatTextWidget b;
    private UserActionWidget c;
    private MessageFilterViewModel d;
    private f e;
    private SlideGuideCallback f;
    private Room g;

    /* compiled from: HiboardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "isEmpty", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<Boolean> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            HiboardWidget.this.a(bool);
        }
    }

    /* compiled from: HiboardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "isShow", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<Boolean> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            SlideGuideCallback slideGuideCallback;
            if (!l.a(bool, true) || (slideGuideCallback = HiboardWidget.this.f) == null) {
                return;
            }
            slideGuideCallback.a();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_hiboard, "layout", "ttlive_layout_hiboard");
    }

    /* compiled from: HiboardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Log.d("message_filter", "message_filter");
        }
    }

    public void a(Object[] objArr) {
        View view = this.contentView;
        l.b(view, "contentView");
        ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_tv, "id", "empty_tv")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(a.a, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    public void b(Object[] objArr) {
        MutableLiveData<Boolean> f;
        MutableLiveData<Boolean> g;
        if (this.d == null) {
            this.d = new MessageFilterViewModel(this.dataCenter, MessageSceneType.ANCHOR_MESSAGE_FILTER);
        }
        MessageFilterViewModel messageFilterViewModel = this.d;
        if (messageFilterViewModel != null) {
            messageFilterViewModel.a();
        }
        this.g = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        MessageFilterViewModel messageFilterViewModel2 = this.d;
        if (messageFilterViewModel2 != null && (g = messageFilterViewModel2.g()) != null) {
            g.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
        }
        MessageFilterViewModel messageFilterViewModel3 = this.d;
        if (messageFilterViewModel3 != null && (f = messageFilterViewModel3.f()) != null) {
            glide.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        }
        enableSubWidgetManager();
        h hVar = this.subWidgetManager;
        this.e = ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).loadBroadcastFilterEntryWidget(this.subWidgetManager, ZeusTransformUtils.mapRes(R.id.filter_entry_container, "id", "filter_entry_container"));
        this.a = new GiftTextWidget(this.d);
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.gift_text_container, "id", "gift_text_container"), (Widget) ZeusTransformUtils.preCheckCast(this.a, Widget.class, "com.byted.broadcast.lite"), false);
        View view = this.contentView;
        l.b(view, "contentView");
        ay.a(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Boolean bool) {
        if (this.isViewValid) {
            if (l.a(bool, true)) {
                View view = this.contentView;
                l.b(view, "contentView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_tv, "id", "empty_tv")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "contentView.empty_tv");
                if (textView.getVisibility() == 8) {
                    View view2 = this.contentView;
                    l.b(view2, "contentView");
                    TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.empty_tv, "id", "empty_tv")), TextView.class, "com.byted.broadcast.lite");
                    l.b(textView2, "contentView.empty_tv");
                    ay.c((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            if (l.a(bool, false)) {
                View view3 = this.contentView;
                l.b(view3, "contentView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.empty_tv, "id", "empty_tv")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "contentView.empty_tv");
                if (textView3.getVisibility() == 0) {
                    View view4 = this.contentView;
                    l.b(view4, "contentView");
                    TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.empty_tv, "id", "empty_tv")), TextView.class, "com.byted.broadcast.lite");
                    l.b(textView4, "contentView.empty_tv");
                    ay.a((View) ZeusTransformUtils.preCheckCast(textView4, View.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    public void a_() {
        MessageFilterViewModel messageFilterViewModel = this.d;
        if (messageFilterViewModel != null) {
            messageFilterViewModel.b();
        }
        this.a = (GiftTextWidget) ZeusTransformUtils.preCheckCast((Object) null, GiftTextWidget.class, "com.byted.broadcast.lite");
        this.b = (ChatTextWidget) ZeusTransformUtils.preCheckCast((Object) null, ChatTextWidget.class, "com.byted.broadcast.lite");
        this.c = (UserActionWidget) ZeusTransformUtils.preCheckCast((Object) null, UserActionWidget.class, "com.byted.broadcast.lite");
    }
}
