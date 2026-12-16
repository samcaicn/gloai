package com.bytedance.android.livesdk.gift.doodle;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DoodleGiftViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends RecyclerView.ViewHolder {
    private Context a;
    private View b;
    private View c;
    private HSImageView d;
    private TextView e;
    private TextView f;
    private h g;

    public e(View view) {
        super(view);
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = view;
        this.c = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_layout, "id", "item_layout"));
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.cover, "id", "cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        int a = bs.a(this.a) / 4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = a;
        view.setLayoutParams(layoutParams);
    }

    public void a(final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f fVar) {
        if (fVar == null) {
            return;
        }
        if (fVar.E().d() == -1) {
            this.itemView.setVisibility(8);
            return;
        }
        this.itemView.setVisibility(0);
        l.a(this.d, fVar.r());
        if (fVar.n() != 0) {
            this.e.setTextColor(fVar.n());
        }
        this.e.setText(fVar.m());
        if (fVar.p() != 0) {
            this.f.setTextColor(fVar.p());
        }
        this.f.setText(String.valueOf(fVar.a()) + "抖币");
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$e$f4_XHVzyXL6TdsTr3Z-Bs_TLDws
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.this.a(fVar, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f fVar, View view) {
        h hVar = this.g;
        if (hVar != null) {
            hVar.a(this, fVar);
        }
    }

    public void a(h hVar) {
        this.g = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
    }

    public void a(boolean z) {
        int i;
        String str;
        View view = this.c;
        if (view == null) {
            return;
        }
        if (z) {
            i = R.drawable.ttlive_bg_item_doodle_panel_selected;
            str = "ttlive_bg_item_doodle_panel_selected";
        } else {
            i = R.drawable.ttlive_bg_item_doodle_panel_unselected;
            str = "ttlive_bg_item_doodle_panel_unselected";
        }
        view.setBackgroundResource(ZeusTransformUtils.mapRes(i, "drawable", str));
    }
}
