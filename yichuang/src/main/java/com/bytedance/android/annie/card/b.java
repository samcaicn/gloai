package com.bytedance.android.annie.card;

import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.service.monitor.ComponentMonitorProvider;
import com.bytedance.android.annie.service.monitor.MonitorInjectHelper;
import com.bytedance.ies.web.jsbridge2.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ComponentFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final Map<IHybridComponent.b, a> f1360a = new HashMap();

    /* compiled from: ComponentFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        IHybridComponent createComponent(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, AnnieContext annieContext);
    }

    public b() {
        a(IHybridComponent.b.H5, new a() { // from class: com.bytedance.android.annie.card.-$$Lambda$b$6SB3AujMixprpOiCgfm5tH-i7d4
            @Override // com.bytedance.android.annie.card.b.a
            public final IHybridComponent createComponent(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, AnnieContext annieContext) {
                IHybridComponent a2;
                a2 = b.this.a(context, cardParamVo, iBaseLifecycleCallback, annieContext);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ IHybridComponent a(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, AnnieContext annieContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return new WebComponent(context2, cardParamVo, (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite"), new ComponentMonitorProvider(this, context2) { // from class: com.bytedance.android.annie.card.b.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f1361a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f1362b;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                this.f1362b = this;
                this.f1361a = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.annie.service.monitor.ComponentMonitorProvider
            public List<s> a(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(MonitorInjectHelper.f1728a.b());
                arrayList.addAll(MonitorInjectHelper.f1728a.a(view));
                return arrayList;
            }

            @Override // com.bytedance.android.annie.service.monitor.ComponentMonitorProvider
            public List<IBaseLifecycleCallback> a() {
                return new ArrayList(MonitorInjectHelper.f1728a.a(this.f1361a));
            }
        }, annieContext);
    }

    public boolean a(IHybridComponent.b bVar, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (this.f1360a.containsKey(bVar)) {
            return false;
        }
        this.f1360a.put(bVar, aVar2);
        return true;
    }

    public IHybridComponent a(IHybridComponent.b bVar, CardParamVo cardParamVo, Context context, IBaseLifecycleCallback iBaseLifecycleCallback, AnnieContext annieContext) throws Throwable {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        a aVar = this.f1360a.containsKey(bVar) ? (a) ZeusTransformUtils.preCheckCast(this.f1360a.get(bVar), a.class, "com.byted.broadcast.lite") : null;
        if (aVar == null) {
            aVar = (a) ZeusTransformUtils.preCheckCast(this.f1360a.get(IHybridComponent.b.H5), a.class, "com.byted.broadcast.lite");
        }
        if (aVar == null) {
            return null;
        }
        return aVar.createComponent(context2, cardParamVo, iBaseLifecycleCallback2, annieContext);
    }
}
