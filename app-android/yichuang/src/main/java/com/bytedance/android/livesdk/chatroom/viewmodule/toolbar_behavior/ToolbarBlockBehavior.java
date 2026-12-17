package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: ToolbarBlockBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarBlockBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "()V", "block", "", "disposable", "Lio/reactivex/disposables/Disposable;", "logBlockClick", "", "onClick", v.a, "Landroid/view/View;", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarLandscapeBlockEvent;", "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarBlockBehavior implements n.b {
    private boolean a;
    private Disposable b;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* compiled from: ToolbarBlockBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarLandscapeBlockEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<ToolbarLandscapeBlockEvent> {
        final /* synthetic */ View b;

        a(View view) {
            this.b = view;
        }

        public /* synthetic */ void accept(Object obj) {
            a((ToolbarLandscapeBlockEvent) ZeusTransformUtils.preCheckCast(obj, ToolbarLandscapeBlockEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
            ToolbarBlockBehavior toolbarBlockBehavior = ToolbarBlockBehavior.this;
            l.b(toolbarLandscapeBlockEvent, "event");
            toolbarBlockBehavior.a(toolbarLandscapeBlockEvent, this.b);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        c<Boolean> cVar = b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.a = booleanValue;
        view.setSelected(booleanValue);
        com.bytedance.android.livesdk.ak.a.a().a(new ToolbarLandscapeBlockEvent(this.a));
        this.b = com.bytedance.android.livesdk.ak.a.a().a(ToolbarLandscapeBlockEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(view), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent, View view) {
        l.d(toolbarLandscapeBlockEvent, "event");
        l.d(view, v.a);
        c<Boolean> cVar = b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.a = booleanValue;
        view.setSelected(booleanValue);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        boolean z = !this.a;
        this.a = z;
        if (v != null) {
            v.setSelected(z);
        }
        if (this.a) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_block_on, "string", "ttlive_block_on"));
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_block_off, "string", "ttlive_block_off"));
        }
        c<Boolean> cVar = b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        cVar.setValue(Boolean.valueOf(this.a));
        com.bytedance.android.livesdk.ak.a.a().a(new ToolbarLandscapeBlockEvent(this.a));
        a();
    }

    private final void a() {
        h a2 = h.a();
        kotlin.n[] nVarArr = new kotlin.n[2];
        nVarArr[0] = t.a("room_orientation", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        nVarArr[1] = t.a("mute_barrage_type", this.a ? "close" : "open");
        a2.a("livesdk_landscape_mute_gift_barrage_click", ak.a(nVarArr), new Object[]{Room.class, new s().b("live").f("click").a("live_detail")});
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        n.b.CC.$default$b(this, view, aVar);
    }
}
