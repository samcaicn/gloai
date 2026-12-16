package com.bytedance.android.openbroadcast.plugin;

import com.bytedance.geckox.Constants;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WrapperUtils.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "destField", "Ljava/lang/reflect/Field;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WrapperUtils$convertModel$4 extends m implements Function1<Field, ab> {
    final /* synthetic */ boolean $base2Wrapper;
    final /* synthetic */ HashMap<String, n<Field, Object>> $baseFieldClassValues;
    final /* synthetic */ T $dest;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperUtils$convertModel$4(HashMap<String, n<Field, Object>> hashMap, boolean z, T t) {
        super(1);
        this.$baseFieldClassValues = hashMap;
        this.$base2Wrapper = z;
        this.$dest = t;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Field) obj);
        return ab.a;
    }

    public final void invoke(Field field) {
        Object convertObject;
        l.e(field, "destField");
        n<Field, Object> nVar = this.$baseFieldClassValues.get(field.getName());
        if (nVar == null) {
            return;
        }
        Field field2 = (Field) nVar.c();
        Object d = nVar.d();
        Class<?> type = field2.getType();
        Class<?> type2 = field.getType();
        WrapperUtils wrapperUtils = WrapperUtils.INSTANCE;
        l.c(type, "baseFieldClass");
        l.c(type2, "destFieldClass");
        convertObject = wrapperUtils.convertObject(d, type, type2, this.$base2Wrapper);
        try {
            field.set(this.$dest, convertObject);
        } catch (Exception e) {
            WrapperUtils.INSTANCE.throwIfDebug(e);
        }
    }
}
