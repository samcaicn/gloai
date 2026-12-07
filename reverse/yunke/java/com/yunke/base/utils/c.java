package com.yunke.base.utils;
public final class c implements com.google.gson.JsonDeserializer {

    public c()
    {
        return;
    }

    public com.yunke.api.studio.model.BaseComponent a(com.google.gson.JsonElement p3, reflect.Type p4, com.google.gson.JsonDeserializationContext p5)
    {
        this = 0;
        if ((p3 != null) && (p3.isJsonObject())) {
            try {
                timber.log.Timber$a v5_1 = p3.getAsJsonObject();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getAsJsonObject(...)");
                this = com.yunke.base.utils.ComponentParser.a.c(v5_1);
                return this;
            } catch (Exception v4_0) {
                String v3_1 = p3.getAsJsonObject();
                Object[] v0_1 = new StringBuilder();
                v0_1.append("反序列化组件失败: ");
                v0_1.append(v3_1);
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.f(v4_0, v0_1.toString(), v0_3);
            }
        }
        return this;
    }

    public bridge synthetic Object deserialize(com.google.gson.JsonElement p1, reflect.Type p2, com.google.gson.JsonDeserializationContext p3)
    {
        return this.a(p1, p2, p3);
    }
}
