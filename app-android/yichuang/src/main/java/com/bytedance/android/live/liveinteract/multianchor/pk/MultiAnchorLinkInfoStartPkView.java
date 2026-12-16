package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorLinkInfoTopSubView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MultiAnchorLinkInfoStartPkView extends FrameLayout {
    private MultiAnchorLinkInfoTopSubView a;
    private MultiAnchorLinkInfoTopSubView b;
    private MultiAnchorLinkInfoTopSubView c;
    private MultiAnchorLinkInfoTopSubView d;
    private com.bytedance.ies.sdk.widgets.a e;
    private a f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(MultiAnchorLinkInfoTopSubView multiAnchorLinkInfoTopSubView);
    }

    public MultiAnchorLinkInfoStartPkView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        a();
    }

    private void a() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_multi_anchor_link_info_start_pk, "layout", "ttlive_view_multi_anchor_link_info_start_pk"), this, true, "com.byted.broadcast.lite");
        this.a = (MultiAnchorLinkInfoTopSubView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.multi_anchor_1, "id", "multi_anchor_1")), MultiAnchorLinkInfoTopSubView.class, "com.byted.broadcast.lite");
        this.b = (MultiAnchorLinkInfoTopSubView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.multi_anchor_2, "id", "multi_anchor_2")), MultiAnchorLinkInfoTopSubView.class, "com.byted.broadcast.lite");
        this.c = (MultiAnchorLinkInfoTopSubView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.multi_anchor_3, "id", "multi_anchor_3")), MultiAnchorLinkInfoTopSubView.class, "com.byted.broadcast.lite");
        this.d = (MultiAnchorLinkInfoTopSubView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.multi_anchor_4, "id", "multi_anchor_4")), MultiAnchorLinkInfoTopSubView.class, "com.byted.broadcast.lite");
        this.a.setStartPk(true);
        this.b.setStartPk(true);
        this.c.setStartPk(true);
        this.d.setStartPk(true);
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.-$$Lambda$MultiAnchorLinkInfoStartPkView$1hHP7MxcIZSJeUTJ1y03VvfMT8Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiAnchorLinkInfoStartPkView.this.d(view);
            }
        });
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.-$$Lambda$MultiAnchorLinkInfoStartPkView$U5tyYsXPJCW_C7fTeolWcGrL7Wk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiAnchorLinkInfoStartPkView.this.c(view);
            }
        });
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.-$$Lambda$MultiAnchorLinkInfoStartPkView$MPBY5spBIBvSKVVlKv0LnL5iHjs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiAnchorLinkInfoStartPkView.this.b(view);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.-$$Lambda$MultiAnchorLinkInfoStartPkView$YWdzNzP1AsQOBa_xP8KNIPvaql0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiAnchorLinkInfoStartPkView.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.d);
        }
    }

    public void setTopSubViewClickListener(a aVar) {
        this.f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void update(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list, com.bytedance.ies.sdk.widgets.a aVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        int i = 0;
        while (true) {
            if (i >= list2.size()) {
                i = 0;
                break;
            } else if (TextUtils.equals(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).a().getId(), room.getOwnerUserId())) {
                break;
            } else {
                i++;
            }
        }
        if (list2.size() > 0) {
            Collections.swap(list2, 0, i);
        }
        this.e = aVar;
        if (list2.size() == 0) {
            this.a.a();
            this.b.a();
            this.c.a();
            this.d.a();
            return;
        }
        if (list2.size() == 1) {
            this.a.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), true, this.e);
            this.b.a();
            this.c.a();
            this.d.a();
            return;
        }
        if (list2.size() == 2) {
            this.a.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), true, this.e);
            this.b.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(1), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, this.e);
            this.c.a();
            this.d.a();
            return;
        }
        if (list2.size() == 3) {
            this.a.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), true, this.e);
            this.b.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(1), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, this.e);
            this.c.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(2), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, this.e);
            this.d.a();
            return;
        }
        if (list2.size() >= 4) {
            this.a.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), true, this.e);
            this.b.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(1), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, this.e);
            this.c.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(2), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, this.e);
            this.d.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list2.get(3), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), false, this.e);
        }
    }

    public int getShowingCount() {
        if (this.a.b()) {
            return 0;
        }
        if (this.b.b()) {
            return 1;
        }
        if (this.c.b()) {
            return 2;
        }
        return this.d.b() ? 3 : 4;
    }
}
