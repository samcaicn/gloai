package com.ss.android.ugc.effectmanager.knadapt;

import com.ss.android.ugc.effectmanager.common.a.b;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.c;
import kotlin.jvm.internal.l;
import kotlin.text.Charsets;

/* compiled from: KNJsonConverter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J)\u0010\u0005\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\nH\u0016¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\b\"\u0004\b\u0000\u0010\u00062\u0006\u0010\r\u001a\u0002H\u0006H\u0016¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/ss/android/ugc/effectmanager/knadapt/KNJsonConverter;", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IAndroidJsonConverter;", "jsonConverter", "Lcom/ss/android/ugc/effectmanager/common/listener/IJsonConverter;", "(Lcom/ss/android/ugc/effectmanager/common/listener/IJsonConverter;)V", "convertJsonToObj", "T", "json", "", "cls", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "convertObjToJson", "object", "(Ljava/lang/Object;)Ljava/lang/String;", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class KNJsonConverter implements IAndroidJsonConverter {
    private final b a;

    public KNJsonConverter(b bVar) {
        b jsonConverter = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(jsonConverter, "jsonConverter");
        this.a = jsonConverter;
    }

    @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
    public <T> T a(String json, Class<T> cls) {
        l.d(json, "json");
        l.d(cls, "cls");
        byte[] bytes = json.getBytes(Charsets.b);
        l.b(bytes, "(this as java.lang.String).getBytes(charset)");
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new ByteArrayInputStream(bytes), Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
        try {
            b bVar = this.a;
            byte[] bytes2 = json.getBytes(Charsets.b);
            l.b(bytes2, "(this as java.lang.String).getBytes(charset)");
            T t = (T) bVar.a((InputStream) ZeusTransformUtils.preCheckCast(new ByteArrayInputStream(bytes2), InputStream.class, "com.byted.broadcast.lite"), cls);
            c.a(closeable, th);
            return t;
        } finally {
        }
    }

    @Override // com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter
    public <T> String a(T t) {
        return this.a.a(t);
    }
}
