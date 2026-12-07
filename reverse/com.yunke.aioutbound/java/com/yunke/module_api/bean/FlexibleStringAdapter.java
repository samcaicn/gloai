package com.yunke.module_api.bean;
public final class FlexibleStringAdapter implements com.google.gson.JsonDeserializer, com.google.gson.JsonSerializer {

    public FlexibleStringAdapter()
    {
        return;
    }

    public bridge synthetic Object deserialize(com.google.gson.JsonElement p1, reflect.Type p2, com.google.gson.JsonDeserializationContext p3)
    {
        return this.deserialize(p1, p2, p3);
    }

    public String deserialize(com.google.gson.JsonElement p1, reflect.Type p2, com.google.gson.JsonDeserializationContext p3)
    {
        if ((p1 != null) && ((!p1.isJsonNull()) && (p1.isJsonPrimitive()))) {
            String v0_0 = p1.getAsString();
            v0_0.getClass();
            if (kotlin.text.StringsKt.u(v0_0, ".0")) {
                v0_0 = kotlin.text.StringsKt.K(v0_0, ".0");
            }
            return v0_0;
        } else {
            return 0;
        }
    }

    public bridge synthetic com.google.gson.JsonElement serialize(Object p1, reflect.Type p2, com.google.gson.JsonSerializationContext p3)
    {
        return this.serialize(((String) p1), p2, p3);
    }

    public com.google.gson.JsonElement serialize(String p1, reflect.Type p2, com.google.gson.JsonSerializationContext p3)
    {
        this = new com.google.gson.JsonPrimitive;
        if (p1 != null) {
            this(p1);
            return this;
        } else {
            this("");
            return this;
        }
    }
}
