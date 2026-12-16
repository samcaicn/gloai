package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GiftGroupCountAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i extends BaseAdapter {
    private final List<com.bytedance.android.livesdk.gift.platform.core.model.b> a;
    private final com.bytedance.android.livesdk.gift.platform.core.model.b b;
    private final a c;

    /* compiled from: GiftGroupCountAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(int i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    public i(List<com.bytedance.android.livesdk.gift.platform.core.model.b> list, a aVar) {
        List<com.bytedance.android.livesdk.gift.platform.core.model.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            this.a = new ArrayList();
        } else {
            this.a = list2;
        }
        this.b = new com.bytedance.android.livesdk.gift.platform.core.model.b();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.livesdk.gift.platform.core.model.b getItem(int i) {
        return (com.bytedance.android.livesdk.gift.platform.core.model.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.core.model.b.class, "com.byted.broadcast.lite");
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return a(i, view, viewGroup);
    }

    private View a(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_gift_group_count, "layout", "ttlive_item_gift_group_count"), viewGroup, false, "com.byted.broadcast.lite");
        }
        final com.bytedance.android.livesdk.gift.platform.core.model.b item = getItem(i);
        ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text_count, "id", "text_count")), TextView.class, "com.byted.broadcast.lite")).setText(String.valueOf(item.a()));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (i.this.c != null) {
                    i.this.c.a(item.a());
                }
            }
        });
        return view;
    }
}
