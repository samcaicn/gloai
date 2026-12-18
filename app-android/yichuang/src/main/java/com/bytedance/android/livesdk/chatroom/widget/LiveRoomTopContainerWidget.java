package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveRoomTopContainerWidget extends LiveRecyclableWidget {
    private static final String a = "com.bytedance.android.livesdk.chatroom.widget.LiveRoomTopContainerWidget";
    private LinearLayout b;
    private int d;
    private int e;
    private int f;
    private List<a> c = new ArrayList();
    private boolean g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {
        Class a;
        int b;
        int c;
        int d;
        int e;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_top_container, "layout", "ttlive_module_live_room_top_container");
    }

    public void a(Object... objArr) {
        this.b = (LinearLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.widget_list_view, "id", "widget_list_view")), LinearLayout.class, "com.byted.broadcast.lite");
        this.g = r.a(this.dataCenter);
        this.d = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f);
        this.e = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 30.0f);
        this.f = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 44.0f);
    }

    private void b() {
        Room room;
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.dataCenter != null && (room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) != null && !room.isStar() && c()) {
        }
    }

    private boolean c() {
        if (this.dataCenter == null || this.dataCenter.e("data_room") == null) {
            return false;
        }
        return ((Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite")).isKoiRoom();
    }

    public void b(Object... objArr) {
        b();
        this.b.removeAllViews();
        try {
            enableSubWidgetManager();
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("LiveRoomTopContainerWidget", e.getMessage());
        }
        d();
        Iterator<a> it = this.c.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.chatroom.view.c cVar = new com.bytedance.android.livesdk.chatroom.view.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = aVar.c;
            layoutParams.leftMargin = aVar.b;
            layoutParams.topMargin = aVar.d;
            layoutParams.bottomMargin = aVar.e;
            layoutParams.gravity = 1;
            this.b.addView(cVar, layoutParams);
            ((com.bytedance.ies.sdk.widgets.g) ZeusTransformUtils.preCheckCast(this.subWidgetManager, com.bytedance.ies.sdk.widgets.g.class, "com.byted.broadcast.lite")).a(cVar, aVar.a, false, (Object[]) null);
        }
        this.containerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.LiveRoomTopContainerWidget.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (LiveRoomTopContainerWidget.this.containerView == null || LiveRoomTopContainerWidget.this.dataCenter == null) {
                    return;
                }
                LiveRoomTopContainerWidget.this.dataCenter.a("cmd_vote_start_animation", Integer.valueOf((int) (LiveRoomTopContainerWidget.this.containerView.getY() + UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveRoomTopContainerWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20.0f))));
                LiveRoomTopContainerWidget.this.containerView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
        });
    }

    private void d() {
        if (this.g) {
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                linearLayout.setPadding((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3.0f), 0, 0, 0);
                return;
            }
            return;
        }
        com.bytedance.android.livesdk.chatroom.view.c cVar = new com.bytedance.android.livesdk.chatroom.view.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d, 1);
        cVar.addView(new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), new FrameLayout.LayoutParams(this.e, 1));
        this.b.addView(cVar, layoutParams);
    }

    public void a_() {
        List<a> list = this.c;
        if (list != null) {
            list.clear();
        }
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }
}
