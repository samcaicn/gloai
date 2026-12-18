package com.bytedance.android.livesdk.gift.doodle;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.gift.model.DoodleTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DoodleTemplateViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends RecyclerView.ViewHolder {
    private Context a;
    private View b;
    private HSImageView c;
    private h d;

    public f(View view) {
        super(view);
        this.b = view;
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.template_item_image, "id", "template_item_image")), HSImageView.class, "com.byted.broadcast.lite");
    }

    public void a(final DoodleTemplate doodleTemplate) {
        l.a(this.c, doodleTemplate.image);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.doodle.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (glide.this.d != null) {
                    glide.this.d.a(glide.this, doodleTemplate);
                }
            }
        });
    }

    public void a(h hVar) {
        this.d = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
    }

    public void a(boolean z) {
        HSImageView hSImageView;
        int i;
        String str;
        if (this.b == null || (hSImageView = this.c) == null) {
            return;
        }
        hSImageView.setAlpha(z ? 1.0f : 0.75f);
        View view = this.b;
        if (z) {
            i = R.drawable.ttlive_bg_doodle_template_selected;
            str = "ttlive_bg_doodle_template_selected";
        } else {
            i = R.drawable.ttlive_bg_doodle_template_unselected;
            str = "ttlive_bg_doodle_template_unselected";
        }
        view.setBackgroundResource(ZeusTransformUtils.mapRes(i, "drawable", str));
    }
}
