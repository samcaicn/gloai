package com.bytedance.android.live.emoji.g;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseEmojiViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final HSImageView f4201a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.emoji.c.a f4202b;

    public a(View view) {
        super(view);
        this.f4201a = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.emoji_icon, "id", "emoji_icon")), HSImageView.class, "com.byted.broadcast.lite");
    }

    public void a(final com.bytedance.android.live.base.model.d_.a aVar) {
        if (aVar == null) {
            return;
        }
        if (aVar.a() != 0) {
            this.f4201a.setImageResource(aVar.a());
        } else if (aVar.d() != null) {
            this.f4201a.setImageDrawable(aVar.d());
        } else if (!TextUtils.isEmpty(aVar.b())) {
            l.a(this.f4201a, "file://" + aVar.b());
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.emoji.g.-$$Lambda$a$EOdgegXkxZv-kDdK27lFCRAjgSc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(aVar, view);
            }
        });
        glide.a(this.itemView, aVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.d_.a aVar, View view) {
        com.bytedance.android.live.emoji.c.a aVar2 = this.f4202b;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }

    public void a(com.bytedance.android.live.emoji.c.a aVar) {
        this.f4202b = (com.bytedance.android.live.emoji.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.emoji.c.a.class, "com.byted.broadcast.lite");
    }
}
