package com.bytedance.android.live.textmessage.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ActionMessageViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends c {
    private ImageView a;
    private ImageView c;
    private TextView d;
    private View e;
    private View.OnClickListener f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, View.OnClickListener onClickListener) {
        super(view);
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        this.a = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon")), ImageView.class, "com.byted.broadcast.lite");
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.right_icon, "id", "right_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.notify_content, "id", "notify_content"));
        this.f = onClickListener2;
    }

    @Override // com.bytedance.android.live.textmessage.viewholder.c
    public void a(b<?> bVar, int i, TextConfig textConfig) {
        if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.chatroom.textmessage.a_.class)) {
            this.d.setAlpha(1.0f);
            textConfig.a(this.d);
            com.bytedance.android.livesdk.chatroom.textmessage.a aVar = (com.bytedance.android.livesdk.chatroom.textmessage.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.chatroom.textmessage.a_.class, "com.byted.broadcast.lite");
            if (aVar.k() != null) {
                l.a(this.a, aVar.k(), this.a.getWidth(), this.a.getHeight());
            } else if (aVar.l() > 0) {
                this.a.setImageResource(aVar.l());
            } else {
                this.a.setBackgroundResource(aVar.q());
            }
            if (aVar.o() != null) {
                an.a(this.c, (Drawable) null);
                l.a(this.c, aVar.o());
            }
            if (!aVar.n()) {
                this.c.setVisibility(8);
            }
            if (!TextUtils.isEmpty(aVar.f())) {
                this.d.setText(aVar.f());
            } else {
                this.d.setText("");
            }
            if (aVar.p() != null) {
                ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).loadNinePatchDrawable(aVar.p(), this.itemView, com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), null);
            } else if (!TextUtils.isEmpty(aVar.m())) {
                try {
                    ((GradientDrawable) ZeusTransformUtils.preCheckCast(this.e.getBackground(), GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(aVar.m()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (aVar.n()) {
                this.itemView.setTag(aVar);
                this.itemView.setOnClickListener(this.f);
            } else {
                this.itemView.setOnClickListener(null);
            }
        }
    }
}
