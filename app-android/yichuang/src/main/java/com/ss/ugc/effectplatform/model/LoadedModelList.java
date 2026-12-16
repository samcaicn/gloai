package com.ss.ugc.effectplatform.model;

import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.l;

/* compiled from: LoadedModelList.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0005J\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0017R&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR<\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "", "()V", "mLoadedModelInfos", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "getMLoadedModelInfos", "()Lbytekn/foundation/collections/SharedMutableMap;", "setMLoadedModelInfos", "(Lbytekn/foundation/collections/SharedMutableMap;)V", "value", "Lbytekn/foundation/utils/Multimap;", "Lcom/ss/ugc/effectplatform/model/LoadedModelList$ModelInfoState;", "requirementModelInfoStateMap", "getRequirementModelInfoStateMap", "()Lbytekn/foundation/utils/Multimap;", "setRequirementModelInfoStateMap", "(Lbytekn/foundation/utils/Multimap;)V", "getDownloadUrl", "Lcom/ss/ugc/effectplatform/model/algorithm/ExtendedUrlModel;", "modelName", "getModelInfoList", "", "ModelInfoState", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class LoadedModelList {
    private c.a.g.c<String, a> a = new c.a.g.c<>();
    private c.a.a.b<String, ModelInfo> b = new c.a.a.b<>(false, 1, (kotlin.jvm.internal.g) null);

    public final c.a.g.c<String, a> a() {
        return this.a;
    }

    public final void a(c.a.g.c<String, a> value) {
        l.d(value, "value");
        this.a = value;
        this.b.clear();
        Collection b = value.b();
        if (b != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, "com.byted.broadcast.lite")).put(aVar.getA().getName(), aVar.getA());
            }
        }
    }

    public final ExtendedUrlModel a(String modelName) {
        l.d(modelName, "modelName");
        Collection b = this.a.b();
        if (b != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                if (l.a((Object) aVar.b(), (Object) modelName)) {
                    return aVar.c();
                }
            }
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("modelName " + modelName + " doesn't exist"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public final Map<String, ModelInfo> b() {
        Collection b;
        if (this.b.isEmpty() && (b = this.a.b()) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                this.b.put(aVar.getA().getName(), aVar.getA());
            }
        }
        return (Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LoadedModelList.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/effectplatform/model/LoadedModelList$ModelInfoState;", "", "modelInfo", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "(Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;)V", "isLoaded", "", "()Z", "setLoaded", "(Z)V", "<set-?>", "getModelInfo", "()Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "name", "", "getName", "()Ljava/lang/String;", "size", "", "getSize", "()Ljava/lang/Integer;", "url", "Lcom/ss/ugc/effectplatform/model/algorithm/ExtendedUrlModel;", "getUrl", "()Lcom/ss/ugc/effectplatform/model/algorithm/ExtendedUrlModel;", "version", "getVersion", "equals", "o", "hashCode", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.model.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private ModelInfo a;

        public a(ModelInfo modelInfo) {
            l.d(modelInfo, "modelInfo");
            this.a = modelInfo;
        }

        /* renamed from: a, reason: from getter */
        public final ModelInfo getA() {
            return this.a;
        }

        public final String b() {
            return this.a.getName();
        }

        public final ExtendedUrlModel c() {
            return this.a.getFile_url();
        }

        public boolean equals(Object o) {
            if (((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")) == o) {
                return true;
            }
            if (o != null) {
                return l.a(this.a, ((a) ZeusTransformUtils.preCheckCast(o, a.class, "com.byted.broadcast.lite")).a);
            }
            throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.LoadedModelList.ModelInfoState");
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }
}
