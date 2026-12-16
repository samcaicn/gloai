package com.ss.avframework.livestreamv2.tinyjson;

import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: definition.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", "", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "getField", "()Ljava/lang/reflect/Field;", "DirectType", "List", "Map", "Struct", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$DirectType;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$Struct;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$List;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$Map;", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class ReflectType {
    private final Field a;

    /* compiled from: definition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$DirectType;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "Ljava/lang/Class;", "", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/Class;Ljava/lang/reflect/Field;)V", "getType", "()Ljava/lang/Class;", "velive_release"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.ss.avframework.livestreamv2.tinyjson.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends ReflectType {
        private final Class<? extends Object> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends Object> type, Field field) {
            super(field, null);
            l.e(type, "type");
            l.e(field, "field");
            this.a = type;
        }

        public final Class<? extends Object> getType() {
            return this.a;
        }
    }

    private ReflectType(Field field) {
        this.a = field;
    }

    public /* synthetic */ ReflectType(Field field, kotlin.jvm.internal.g gVar) {
        this(field);
    }

    /* renamed from: a, reason: from getter */
    public final Field getA() {
        return this.a;
    }

    /* compiled from: definition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$Struct;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", "clazz", "Ljava/lang/Class;", "", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/Class;Ljava/lang/reflect/Field;)V", "getClazz", "()Ljava/lang/Class;", "velive_release"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.ss.avframework.livestreamv2.tinyjson.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d extends ReflectType {
        private final Class<? extends Object> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Class<? extends Object> clazz, Field field) {
            super(field, null);
            l.e(clazz, "clazz");
            this.a = clazz;
        }

        public final Class<? extends Object> b() {
            return this.a;
        }
    }

    /* compiled from: definition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$List;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", "memberType", "Ljava/lang/reflect/Type;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Field;)V", "getMemberType", "()Ljava/lang/reflect/Type;", "velive_release"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.ss.avframework.livestreamv2.tinyjson.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends ReflectType {
        private final Type a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Type type, Field field) {
            super(field, null);
            Type memberType = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            l.e(memberType, "memberType");
            l.e(field, "field");
            this.a = memberType;
        }

        /* renamed from: b, reason: from getter */
        public final Type getA() {
            return this.a;
        }
    }

    /* compiled from: definition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType$Map;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectType;", "valueType", "Ljava/lang/reflect/Type;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Field;)V", "getValueType", "()Ljava/lang/reflect/Type;", "velive_release"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.ss.avframework.livestreamv2.tinyjson.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends ReflectType {
        private final Type a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Type type, Field field) {
            super(field, null);
            Type valueType = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            l.e(valueType, "valueType");
            l.e(field, "field");
            this.a = valueType;
        }

        /* renamed from: b, reason: from getter */
        public final Type getA() {
            return this.a;
        }
    }
}
