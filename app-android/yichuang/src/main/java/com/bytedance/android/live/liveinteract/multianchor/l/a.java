package com.bytedance.android.live.liveinteract.multianchor.l;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.multianchor.l.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorLinkExpandViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f5727a;

    /* renamed from: b, reason: collision with root package name */
    private InterfaceC0126a f5728b;

    /* compiled from: AnchorLinkExpandViewHolder.java */
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.l.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0126a {
        void a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, InterfaceC0126a interfaceC0126a) {
        super(view);
        final InterfaceC0126a interfaceC0126a2 = (InterfaceC0126a) ZeusTransformUtils.wrapperContextForParams(interfaceC0126a, InterfaceC0126a.class, "com.byted.broadcast.lite");
        this.f5727a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_expand, "id", "tv_expand")), TextView.class, "com.byted.broadcast.lite");
        this.f5728b = interfaceC0126a2;
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$a$ncr2SL_5ztX06s4bz0ljST5qFfo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.a(a.InterfaceC0126a.this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(InterfaceC0126a interfaceC0126a, View view) {
        ((InterfaceC0126a) ZeusTransformUtils.wrapperContextForParams(interfaceC0126a, InterfaceC0126a.class, "com.byted.broadcast.lite")).a();
    }

    public void a(String str) {
        this.f5727a.setText(str);
    }
}
