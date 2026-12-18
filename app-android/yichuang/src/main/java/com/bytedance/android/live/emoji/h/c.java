package com.bytedance.android.live.emoji.h;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: EmojiSelectPanel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends ConstraintLayout implements com.bytedance.android.live.emoji.c.a {

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f4207a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.emoji.a_.a f4208b;

    /* renamed from: c, reason: collision with root package name */
    private RtlViewPagerShower f4209c;
    private com.bytedance.android.live.emoji.api.a_.a d;
    private int e;
    private int f;
    private int g;
    private boolean h;
    private int i;
    private int j;
    private int k;
    private int l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r0 = r2.getLayoutResource()
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.emoji.h.c.<init>(android.content.Context):void");
    }

    public void setOnEmojiSelectListener(com.bytedance.android.live.emoji.api.a_.a aVar) {
        this.d = (com.bytedance.android.live.emoji.api.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.emoji.api.a_.a.class, "com.byted.broadcast.lite");
    }

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_emoji_select_panel, "layout", "ttlive_view_emoji_select_panel");
    }

    public void a(boolean z, int i) {
        this.h = z;
        int i2 = z ? 3 : 2;
        this.i = i2;
        int i3 = z ? 6 : 12;
        this.j = i3;
        this.k = i2 * i3;
        this.l = i;
        a();
        b();
    }

    private void a() {
        this.f4207a = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.list, "id", "list")), RecyclerView.class, "com.byted.broadcast.lite");
        this.f4209c = (RtlViewPagerShower) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower")), RtlViewPagerShower.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.emoji.a_.a aVar = new com.bytedance.android.live.emoji.a_.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i, this.j, this.h, this.l);
        this.f4208b = aVar;
        aVar.a(this);
        this.f4207a.setAdapter(this.f4208b);
        this.f4207a.setLayoutManager(new SSGridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i, 0, false));
        this.f4207a.setHasFixedSize(true);
        this.f4207a.setItemViewCacheSize(36);
        c();
        this.f4209c.setMargin((int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_pager_shower_margin, "dimen", "ttlive_pager_shower_margin")));
        this.f4209c.a(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_emoji_panel_dot_normal, "drawable", "ttlive_emoji_panel_dot_normal")), ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_emoji_panel_dot_selected, "drawable", "ttlive_emoji_panel_dot_selected")));
    }

    private void b() {
        a(com.bytedance.android.live.emoji.a_.a().b());
    }

    private void a(List<com.bytedance.android.live.base.model.d_.a> list) {
        List<com.bytedance.android.live.base.model.d_.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        this.f4208b.a(list2);
        this.f4208b.notifyDataSetChanged();
        int size = (list2.size() / this.k) + 1;
        this.g = size;
        this.f4209c.a(size, this.e);
    }

    private void c() {
        com.bytedance.android.livesdk.widget.CommonBottomDialog.a aVar = new com.bytedance.android.livesdk.widget.CommonBottomDialog.a() { // from class: com.bytedance.android.live.emoji.h.c.1
            public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                c.this.f = super.findTargetSnapPosition(layoutManager, i, i2);
                c cVar = c.this;
                cVar.a(cVar.f);
                return c.this.f;
            }

            public View findSnapView(RecyclerView.LayoutManager layoutManager) {
                View findSnapView = super.findSnapView(layoutManager);
                if (findSnapView == null) {
                    return null;
                }
                c.this.f = layoutManager.getPosition(findSnapView);
                c cVar = c.this;
                cVar.a(cVar.f);
                return findSnapView;
            }
        };
        aVar.setRow(this.i).setColumn(this.j);
        aVar.attachToRecyclerView(this.f4207a);
        this.f4207a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.live.emoji.h.c.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    return;
                }
                c cVar = c.this;
                cVar.a(cVar.f);
                super.onScrollStateChanged(recyclerView, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        int i2 = i / this.k;
        if (i2 < 0 || i2 >= this.g) {
            return;
        }
        this.e = i2;
        this.f4209c.a(i2);
    }

    @Override // com.bytedance.android.live.emoji.c.a
    public void a(com.bytedance.android.live.base.model.d_.a aVar) {
        if (aVar == null || this.d == null) {
            return;
        }
        if (aVar.a() == ZeusTransformUtils.mapRes(R.drawable.ttlive_emoji_ic_input_delete, "drawable", "ttlive_emoji_ic_input_delete")) {
            this.d.a();
        } else {
            this.d.a(aVar);
        }
    }
}
