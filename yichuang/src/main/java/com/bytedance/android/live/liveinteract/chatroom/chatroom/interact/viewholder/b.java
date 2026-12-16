package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PKExpandCollapseViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f5161a;

    /* renamed from: b, reason: collision with root package name */
    private final ImageView f5162b;

    /* renamed from: c, reason: collision with root package name */
    private a f5163c;

    /* compiled from: PKExpandCollapseViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, a aVar) {
        super(view);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.f5161a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.expand_collapse_text, "id", "expand_collapse_text")), TextView.class, "com.byted.broadcast.lite");
        this.f5162b = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.expand_collapse_icon, "id", "expand_collapse_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.f5163c = aVar2;
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$b$drl4tDybfTes0KNPs379cQcR24w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.a(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f5163c.e();
    }

    public void a(boolean z) {
        if (z) {
            this.f5161a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_list_collapse_title, "string", "ttlive_live_user_list_collapse_title"));
            this.f5162b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_userlist_collapse_icon, "drawable", "ttlive_pk_userlist_collapse_icon"));
        } else {
            this.f5161a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_list_expend_title, "string", "ttlive_live_user_list_expend_title"));
            this.f5162b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_userlist_expand_icon, "drawable", "ttlive_pk_userlist_expand_icon"));
        }
    }
}
