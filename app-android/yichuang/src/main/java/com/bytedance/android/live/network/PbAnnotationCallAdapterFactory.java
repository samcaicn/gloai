package com.bytedance.android.live.network;

import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Retrofit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PbAnnotationCallAdapterFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J:\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/network/PbAnnotationCallAdapterFactory;", "Lcom/bytedance/retrofit2/CallAdapter$Factory;", "originFactory", "(Lcom/bytedance/retrofit2/CallAdapter$Factory;)V", "get", "Lcom/bytedance/retrofit2/CallAdapter;", "returnType", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lcom/bytedance/retrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/bytedance/retrofit2/Retrofit;)Lcom/bytedance/retrofit2/CallAdapter;", "Companion", "livenetwork_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.network.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PbAnnotationCallAdapterFactory extends CallAdapter.Factory {
    public static final a a = new a(null);
    private final CallAdapter.Factory b;

    public PbAnnotationCallAdapterFactory(CallAdapter.Factory factory) {
        l.d(factory, "originFactory");
        this.b = factory;
    }

    /* compiled from: PbAnnotationCallAdapterFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/network/PbAnnotationCallAdapterFactory$Companion;", "", "()V", "create", "Lcom/bytedance/android/live/network/PbAnnotationCallAdapterFactory;", "originFactory", "Lcom/bytedance/retrofit2/CallAdapter$Factory;", "livenetwork_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final PbAnnotationCallAdapterFactory a(CallAdapter.Factory factory) {
            l.d(factory, "originFactory");
            return new PbAnnotationCallAdapterFactory(factory);
        }
    }

    public CallAdapter<?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        Type type = (Type) ZeusTransformUtils.wrapperContextForParams(returnType, Type.class, "com.byted.broadcast.lite");
        Annotation[] annotationArr = annotations != null ? annotations : new Annotation[0];
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Annotation annotation : annotationArr) {
            if (ZeusTransformUtils.instanceOf(annotation, PbRequest.class)) {
                collection.add(annotation);
            }
        }
        PbRequest pbRequest = (PbRequest) ZeusTransformUtils.preCheckCast(s.h((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")), PbRequest.class, "com.byted.broadcast.lite");
        PbRequest.SwitchType value = pbRequest != null ? pbRequest.value() : null;
        if (value == null) {
            return this.b.get(type, annotations, retrofit);
        }
        CallAdapter callAdapter = this.b.get(type, annotations, retrofit);
        return (CallAdapter) ZeusTransformUtils.preCheckCast(callAdapter != null ? new PbRequestCallAdapter(callAdapter, value) : null, CallAdapter.class, "com.byted.broadcast.lite");
    }
}
