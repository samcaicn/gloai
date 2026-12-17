package com.bytedance.android.live.textmessage.messagefilter.widget;

import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.textmessage.messagefilter.MessageFilterViewModel;
import com.bytedance.android.live.textmessage.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UserActionWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001f\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000e2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/widget/UserActionWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/live/core/widget/IWidgetShowCallback;", "messageViewModel", "Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;", "(Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;)V", "currentMesage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "isShow", "", "getLayoutId", "", "onHide", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onNewMessage", "newMessage", "onShow", "onUnload", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UserActionWidget extends LiveRecyclableWidget implements f {
    private boolean a;
    private com.bytedance.android.livesdk.chatroom.textmessage.b<i> b;
    private final MessageFilterViewModel c;

    /* compiled from: UserActionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "newMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
            UserActionWidget.this.a(bVar);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_item_filter_chat_message, "layout", "ttlive_item_filter_chat_message");
    }

    public void a(Object[] objArr) {
        NoMoreSpaceTextView noMoreSpaceTextView;
        NoMoreSpaceTextView noMoreSpaceTextView2;
        View view = this.contentView;
        if (view != null && (noMoreSpaceTextView2 = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite")) != null) {
            noMoreSpaceTextView2.setHeight(an.a(25.0f));
        }
        View view2 = this.contentView;
        l.b(view2, "contentView");
        NoMoreSpaceTextView noMoreSpaceTextView3 = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite");
        if (noMoreSpaceTextView3 != null) {
            noMoreSpaceTextView3.setSingleLine(true);
        }
        View view3 = this.contentView;
        if (view3 != null && (noMoreSpaceTextView = (NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite")) != null) {
            noMoreSpaceTextView.setEllipsize(TextUtils.TruncateAt.END);
        }
        View view4 = this.contentView;
        if (view4 != null) {
            view4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view5 = this.contentView;
        if (view5 != null) {
            view5.setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnLongClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: UserActionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar;
            if (UserActionWidget.this.b == null || !ZeusTransformUtils.instanceOf(UserActionWidget.this.b, com.bytedance.android.livesdk.chatroom.textmessage.b.class) || (bVar = UserActionWidget.this.b) == null) {
                return;
            }
            bVar.d();
        }
    }

    /* compiled from: UserActionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnLongClickListener {
        b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar;
            if (!ZeusTransformUtils.instanceOf(UserActionWidget.this.b, com.bytedance.android.livesdk.chatroom.textmessage.b.class) || (bVar = UserActionWidget.this.b) == null) {
                return false;
            }
            l.b(view, "it");
            bVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            return false;
        }
    }

    public void b(Object[] objArr) {
        MutableLiveData<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> c2;
        MessageFilterViewModel messageFilterViewModel = this.c;
        if (messageFilterViewModel == null || (c2 = messageFilterViewModel.c()) == null) {
            return;
        }
        c2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        Spannable f;
        if (this.isViewValid && this.a) {
            this.b = bVar;
            if (bVar == null || (f = bVar.f()) == null) {
                return;
            }
            View view = this.contentView;
            l.b(view, "contentView");
            ((NoMoreSpaceTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), NoMoreSpaceTextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(f, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        MutableLiveData<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> c2;
        MessageFilterViewModel messageFilterViewModel = this.c;
        if (messageFilterViewModel == null || (c2 = messageFilterViewModel.c()) == null) {
            return;
        }
        c2.removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }
}
