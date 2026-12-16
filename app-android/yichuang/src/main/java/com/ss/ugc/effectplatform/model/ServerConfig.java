package com.ss.ugc.effectplatform.model;

import com.ss.ugc.effectplatform.model.LoadedModelList;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ServerConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000bR&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/ss/ugc/effectplatform/model/ServerConfig;", "", "data", "Lbytekn/foundation/utils/Multimap;", "", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "(Lbytekn/foundation/utils/Multimap;)V", "getData", "()Lbytekn/foundation/utils/Multimap;", "setData", "loadedModelList", "Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "checkContent", "", "getLoadedModelList", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ServerConfig {
    private LoadedModelList a;
    private c.a.g.c<String, ModelInfo> b;

    public ServerConfig(c.a.g.c<String, ModelInfo> data) {
        l.d(data, "data");
        this.b = data;
    }

    public final LoadedModelList a() {
        LoadedModelList loadedModelList = this.a;
        if (loadedModelList != null) {
            return loadedModelList;
        }
        ServerConfig serverConfig = (ServerConfig) ZeusTransformUtils.preCheckCast(this, ServerConfig.class, "com.byted.broadcast.lite");
        b();
        LoadedModelList loadedModelList2 = new LoadedModelList();
        c.a.g.c<String, LoadedModelList.a> cVar = new c.a.g.c<>();
        Iterator it = this.b.a().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            Iterator it2 = this.b.a(str).iterator();
            while (it2.hasNext()) {
                cVar.a(str, new LoadedModelList.a((ModelInfo) ZeusTransformUtils.preCheckCast(it2.next(), ModelInfo.class, "com.byted.broadcast.lite")));
            }
        }
        loadedModelList2.a(cVar);
        serverConfig.a = loadedModelList2;
        return loadedModelList2;
    }

    public final void b() {
        ModelInfo modelInfo;
        String name;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Collection b = this.b.b();
        if (b != null) {
            Iterator it = b.iterator();
            while (it.hasNext() && (name = (modelInfo = (ModelInfo) ZeusTransformUtils.preCheckCast(it.next(), ModelInfo.class, "com.byted.broadcast.lite")).getName()) != null) {
                if (map.containsKey(name)) {
                    if (!l.a(ZeusTransformUtils.preCheckCast(map.get(name), String.class, "com.byted.broadcast.lite"), (Object) modelInfo.getVersion())) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("model " + name + " has different versions in ServerTable,Please modify the file to the correct format "), Throwable.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    map.put(name, modelInfo.getVersion());
                }
            }
        }
    }
}
