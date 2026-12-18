package com.bytedance.android.livesdk.feed.banner;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.live.c;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: BannerRankingViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    ImageView a;
    ImageView b;
    TextView c;
    List<ImageView> d;
    boolean e;
    private final View f;
    private final int[] g;

    /* JADX WARN: Multi-variable type inference failed */
    public a(View view, boolean z) {
        this.e = z;
        this.f = view;
        this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rank_title, "id", "rank_title")), TextView.class, "com.byted.broadcast.lite");
        this.a = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rank_icon, "id", "rank_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rank_backgroung, "id", "rank_backgroung")), ImageView.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList(3);
        this.d = arrayList;
        arrayList.add(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_0, "id", "avatar_0")));
        this.d.add(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_1, "id", "avatar_1")));
        this.d.add(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_2, "id", "avatar_2")));
        if (!z) {
            this.g = new int[]{ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_avatar_golden_border, "drawable", "ttlive_bg_avatar_golden_border"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_avatar_silver_border, "drawable", "ttlive_bg_avatar_silver_border"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_avatar_bronze_border, "drawable", "ttlive_bg_avatar_bronze_border")};
            return;
        }
        this.b.setVisibility(0);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rank_crown, "id", "rank_crown")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        this.c.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_s5, "color", "ttlive_core_s5")));
        this.c.setTextSize(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f));
        Iterator<ImageView> it = this.d.iterator();
        while (it.hasNext()) {
            ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(it.next(), ImageView.class, "com.byted.broadcast.lite");
            int b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 54.0f);
            int b2 = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 10.0f);
            int b3 = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3.0f);
            imageView3.getLayoutParams().height = b;
            imageView3.getLayoutParams().width = b;
            if (ZeusTransformUtils.instanceOf(imageView3.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(imageView3.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams.topMargin = b3;
                layoutParams.leftMargin = -((int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f));
                imageView3.setLayoutParams(layoutParams);
            }
            imageView3.setPadding(imageView3.getPaddingLeft(), b2, imageView3.getRight(), b2);
        }
        this.g = new int[]{ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_avatar_new_golden_border, "drawable", "ttlive_bg_avatar_new_golden_border"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_avatar_new_silver_border, "drawable", "ttlive_bg_avatar_new_silver_border"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_avatar_new_bronze_border, "drawable", "ttlive_bg_avatar_new_bronze_border")};
    }

    public void a(final c cVar) {
        if (this.e) {
            z.b(this.b, cVar.e);
        }
        z.b(this.a, cVar.a);
        this.c.setText(cVar.b);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.banner.a_.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    Uri parse = Uri.parse(cVar.d);
                    if (e.a(m.class) != null) {
                        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), parse);
                    }
                } catch (Exception unused) {
                }
            }
        });
        int max = Math.max(0, this.d.size() - (cVar.c == null ? 0 : cVar.c.size()));
        for (int i = 0; i < this.d.size(); i++) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.d.get(i), ImageView.class, "com.byted.broadcast.lite");
            if (i < max) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                int[] iArr = this.g;
                if (i < iArr.length) {
                    imageView.setBackgroundResource(iArr[i]);
                }
                z.a(imageView, ((com.bytedance.android.live.base.model.live.b) ZeusTransformUtils.preCheckCast(cVar.c.get(i - max), com.bytedance.android.live.base.model.live.b.class, "com.byted.broadcast.lite")).c);
            }
        }
    }
}
