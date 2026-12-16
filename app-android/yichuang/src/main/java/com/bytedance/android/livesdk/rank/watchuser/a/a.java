package com.bytedance.android.livesdk.rank.watchuser.a;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;

/* compiled from: AbsAudienceListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<T extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<T> {
    public abstract com.bytedance.android.livesdk.rank.model.a a(int i);

    public abstract void a();

    public abstract void a(com.bytedance.ies.sdk.widgets.a aVar);

    public abstract void a(String str);

    public abstract void a(List<com.bytedance.android.livesdk.rank.model.a> list);

    public abstract void a(boolean z);

    public abstract void b(boolean z);
}
