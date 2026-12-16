package com.ss.ugc.effectplatform.bridge.jsonconverter;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IJsonConverter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u0002H\b\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0086\b¢\u0006\u0002\u0010\u000bJ+\u0010\f\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\b0\u000e¢\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\u0004\u0018\u00010\n\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u0002H\bH\u0086\b¢\u0006\u0002\u0010\u0012J-\u0010\u0013\u001a\u0004\u0018\u00010\n\"\b\b\u0000\u0010\b*\u00020\u00012\u0006\u0010\u0011\u001a\u0002H\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\b0\u000e¢\u0006\u0002\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "", "iJsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IAndroidJsonConverter;", "(Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IAndroidJsonConverter;)V", "getIJsonConverter", "()Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IAndroidJsonConverter;", "convertJsonToObj", "T", "json", "", "(Ljava/lang/String;)Ljava/lang/Object;", "convertJsonToObject", "cls", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "convertObjToJson", "obj", "(Ljava/lang/Object;)Ljava/lang/String;", "convertObjectToJson", "(Ljava/lang/Object;Lkotlin/reflect/KClass;)Ljava/lang/String;", "effect_bridge_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class IJsonConverter {
    private final IAndroidJsonConverter a;

    public IJsonConverter(IAndroidJsonConverter iAndroidJsonConverter) {
        IAndroidJsonConverter iJsonConverter = (IAndroidJsonConverter) ZeusTransformUtils.wrapperContextForParams(iAndroidJsonConverter, IAndroidJsonConverter.class, "com.byted.broadcast.lite");
        l.d(iJsonConverter, "iJsonConverter");
        this.a = iJsonConverter;
    }

    /* renamed from: a, reason: from getter */
    public final IAndroidJsonConverter getA() {
        return this.a;
    }
}
