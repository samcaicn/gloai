package com.bytedance.android.live.textmessage.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.textmessage.viewholder.config.TextConfig;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import java.lang.ref.WeakReference;

/* compiled from: MessageViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class c extends RecyclerView.ViewHolder {
    protected WeakReference<RecyclerView> b;

    public void a() {
    }

    public abstract void a(b<?> bVar, int i, TextConfig textConfig);

    public void b() {
    }

    public c(View view) {
        super(view);
    }

    public void a(WeakReference<RecyclerView> weakReference) {
        this.b = weakReference;
    }
}
