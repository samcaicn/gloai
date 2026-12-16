package com.bytedance.android.live.effect;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.effect.a.a;
import com.bytedance.android.live.effect.model.FilterModel;
import com.bytedance.android.live.effect.template.FilterTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveFilterFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    private a.InterfaceC0104a f3970a;

    /* renamed from: b, reason: collision with root package name */
    private List<FilterModel> f3971b;

    /* renamed from: c, reason: collision with root package name */
    private FilterTemplate f3972c;
    private com.bytedance.android.live.effect.a.a d;

    public static f a(a.InterfaceC0104a interfaceC0104a, List<FilterModel> list, FilterTemplate filterTemplate) {
        a.InterfaceC0104a interfaceC0104a2 = (a.InterfaceC0104a) ZeusTransformUtils.wrapperContextForParams(interfaceC0104a, a.InterfaceC0104a.class, "com.byted.broadcast.lite");
        List<FilterModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        f fVar = new f();
        fVar.f3970a = interfaceC0104a2;
        Bundle bundle = new Bundle();
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        fVar.f3971b = list2;
        fVar.f3972c = filterTemplate;
        fVar.setArguments(bundle);
        return fVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_camera_filter_layout, "layout", "ttlive_effect_fragment_camera_filter_layout"), viewGroup, false, "com.byted.broadcast.lite");
        a(inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        com.bytedance.android.live.effect.a.a aVar;
        super.onHiddenChanged(z);
        if (z || (aVar = this.d) == null) {
            return;
        }
        aVar.a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    private void a(View view) {
        final RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rcl_filter, "id", "rcl_filter")), RecyclerView.class, "com.byted.broadcast.lite");
        recyclerView.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false));
        if (this.f3972c == null) {
            this.f3972c = new FilterTemplate();
        }
        if (this.f3972c.getF4013b() != null) {
            recyclerView.addItemDecoration(this.f3972c.getF4013b());
        }
        com.bytedance.android.live.effect.a.a aVar = new com.bytedance.android.live.effect.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f3971b, new a.InterfaceC0104a() { // from class: com.bytedance.android.live.effect.-$$Lambda$f$QKY8JkzOHIBRdSQVsdlCqYJj5KU
            @Override // com.bytedance.android.live.effect.a.a.InterfaceC0104a
            public final void onItemClick(int i) {
                f.this.a(i);
            }
        }, this.f3972c);
        this.d = aVar;
        recyclerView.setAdapter(aVar);
        recyclerView.post(new Runnable() { // from class: com.bytedance.android.live.effect.f.1
            @Override // java.lang.Runnable
            public void run() {
                recyclerView.scrollToPosition(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        a.InterfaceC0104a interfaceC0104a = this.f3970a;
        if (interfaceC0104a != null) {
            interfaceC0104a.onItemClick(i);
        }
    }
}
