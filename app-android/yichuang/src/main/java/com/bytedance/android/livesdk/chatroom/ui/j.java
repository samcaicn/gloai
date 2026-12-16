package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: FansClubMedalAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<com.bytedance.android.live.base.model.b> a;
    private FansClubData b;
    private boolean c;
    private a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FansClubMedalAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void onSelected(com.bytedance.android.live.base.model.b bVar);
    }

    public j(List<com.bytedance.android.live.base.model.b> list, FansClubData fansClubData, a aVar) {
        List<com.bytedance.android.live.base.model.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.c = true;
        if (list2 != null) {
            com.bytedance.android.live.base.model.b bVar = new com.bytedance.android.live.base.model.b();
            if (fansClubData == null) {
                bVar.a(true);
            }
            list2.add(bVar);
        }
        this.a = list2;
        this.b = fansClubData;
        this.d = aVar2;
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_fans_club_medal, "layout", "ttlive_item_fans_club_medal"), viewGroup, false, "com.byted.broadcast.lite"), i);
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite")).a((com.bytedance.android.live.base.model.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.live.base.model.b.class, "com.byted.broadcast.lite"));
    }

    public int getItemCount() {
        List<com.bytedance.android.live.base.model.b> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getItemViewType(int i) {
        return i == this.a.size() - 1 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.b bVar) {
        if (bVar != null) {
            bVar.a(true);
        }
        Iterator<com.bytedance.android.live.base.model.b> it = this.a.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.b bVar2 = (com.bytedance.android.live.base.model.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.b.class, "com.byted.broadcast.lite");
            if (bVar2 != null && !bVar2.equals(bVar)) {
                bVar2.a(false);
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FansClubMedalAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b extends RecyclerView.ViewHolder {
        private HSImageView b;
        private TextView c;
        private TextView d;
        private TextView e;
        private View f;
        private TextView g;
        private com.bytedance.android.live.base.model.b h;
        private int i;

        b(View view, int i) {
            super(view);
            this.i = i;
            this.b = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_medal, "id", "fans_club_medal")), HSImageView.class, "com.byted.broadcast.lite");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.level, "id", "level")), TextView.class, "com.byted.broadcast.lite");
            this.f = view.findViewById(ZeusTransformUtils.mapRes(R.id.selected_icon, "id", "selected_icon"));
            this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_name, "id", "anchor_name")), TextView.class, "com.byted.broadcast.lite");
            this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$j$b$KuVOiAaMzVtAFwPDgBG9oxNM4X8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    j.b.this.b(view2);
                }
            });
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_calub_unselected, "id", "fans_calub_unselected")), TextView.class, "com.byted.broadcast.lite");
            this.g = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$j$b$gLA4yBgVPEmtweseyRiKTr-Fmfo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    j.b.this.a(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(View view) {
            if (j.this.d != null) {
                j.this.d.onSelected(this.h);
            }
            j.this.a(this.h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(View view) {
            if (j.this.d != null) {
                j.this.d.onSelected(null);
            }
            j.this.a(this.h);
        }

        void a(com.bytedance.android.live.base.model.b bVar) {
            this.h = bVar;
            if (this.i == 1) {
                j.this.a(this.g, 0);
                j.this.a((View) this.b, 8);
                j.this.a(this.c, 8);
                j.this.a(this.d, 8);
                j.this.a(this.e, 8);
            } else {
                j.this.a(this.g, 8);
                j.this.a((View) this.b, 0);
                j.this.a(this.c, 0);
                j.this.a(this.d, 0);
                j.this.a(this.e, 0);
                if (bVar.d() != null) {
                    com.bytedance.android.livesdk.chatroom.utils.l.a(this.b, bVar.d().b());
                    this.c.setText(bVar.d().a());
                }
                this.d.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_fans_club_level, "string", "ttlive_fans_club_level"), new Object[]{String.valueOf(bVar.c())}));
                if (bVar.b() != null) {
                    this.e.setText(bVar.b().getNickName());
                }
                if (j.this.c && j.this.b != null && !TextUtils.isEmpty(j.this.b.clubName) && j.this.b.clubName.equals(bVar.d().a())) {
                    bVar.a(true);
                    j.this.c = false;
                }
            }
            if (bVar != null) {
                this.f.setVisibility(bVar.a() ? 0 : 4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }
}
