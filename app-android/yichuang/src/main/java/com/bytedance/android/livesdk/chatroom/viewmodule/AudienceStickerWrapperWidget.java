package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.presenter.c;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.u;

/* compiled from: AudienceStickerWrapperWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\tH\u0017J\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\u001a\u0010\u0016\u001a\u00020\t2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0018H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/AudienceStickerWrapperWidget;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget;", "Lcom/bytedance/android/livesdk/chatroom/presenter/AudienceStickerPresenter$IView;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "isFirstEnter", "", "addDecorationInternal", "", "roomDecoration", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "record", "getLayoutId", "", "getPresenter", "Lcom/bytedance/android/livesdk/chatroom/presenter/AudienceStickerPresenter;", "getStickerInitAreaBottom", "defaultBottom", "onCreate", "onPause", "onResume", "updateAudienceDecoration", "decorationList", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudienceStickerWrapperWidget extends StickerWrapperWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, c.a {
    private boolean a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_decoration_wrapper, "layout", "ttlive_widget_decoration_wrapper");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void onCreate() {
        super.onCreate();
        a((com.bytedance.android.livesdk.chatroom.presenter.l) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.presenter.c(), com.bytedance.android.livesdk.chatroom.presenter.l.class, "com.byted.broadcast.lite"));
        n().a((com.bytedance.android.livesdk.chatroom.presenter.l) ZeusTransformUtils.preCheckCast(this, j.class, "com.byted.broadcast.lite"));
        if (CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(getJ().getDecorationList(), Collection.class, "com.byted.broadcast.lite"))) {
            return;
        }
        List<? extends RoomDecoration> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = getJ().getDecorationList().iterator();
        while (it.hasNext()) {
            list.add(new RoomDecoration((RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite")));
        }
        b(list);
        this.a = true;
    }

    public void onResume() {
        super.onResume();
        if (!kotlin.jvm.internal.l.a(Build.BRAND, "HUAWEI") || this.a || CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(getJ().getDecorationList(), Collection.class, "com.byted.broadcast.lite"))) {
            return;
        }
        List<? extends RoomDecoration> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = getJ().getDecorationList().iterator();
        while (it.hasNext()) {
            list.add(new RoomDecoration((RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite")));
        }
        b(list);
    }

    public void onPause() {
        super.onPause();
        if (kotlin.jvm.internal.l.a(Build.BRAND, "HUAWEI")) {
            if (this.a) {
                this.a = false;
            }
            View view = this.contentView;
            if (view == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).removeAllViews();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.c.a
    public void a(List<? extends RoomDecoration> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (isViewValid()) {
            Iterator<DecorationView> it = m().iterator();
            while (it.hasNext()) {
                DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite");
                View view = this.contentView;
                if (view == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).removeView((View) ZeusTransformUtils.preCheckCast(decorationView, View.class, "com.byted.broadcast.lite"));
            }
            m().clear();
            if (list2 != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(s.h((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    c(new RoomDecoration((RoomDecoration) ZeusTransformUtils.preCheckCast(it2.next(), RoomDecoration.class, "com.byted.broadcast.lite")), true);
                }
                getJ().setDecorationList(list2);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void a(RoomDecoration roomDecoration, boolean z) {
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            DecorationView decorationView = new DecorationView(viewGroup, roomDecoration, false, false, getD(), null);
            if (roomDecoration.getType() == 1) {
                if (z) {
                    n().a(roomDecoration);
                }
                String content = roomDecoration.getContent();
                if (content == null) {
                    content = "";
                }
                decorationView.setText(content);
            }
            m().add(decorationView);
            View view = this.contentView;
            if (view == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(decorationView, View.class, "com.byted.broadcast.lite"));
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("sticker_id", String.valueOf(roomDecoration.getId()));
            com.bytedance.android.livesdk.log.h.a().a("audience_sticker_show", map, new Object[0]);
            return;
        }
        throw new u("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public int a(int i) {
        if (getD()[1] != 0) {
            return getD()[1];
        }
        return super.a(i);
    }
}
