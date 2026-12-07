package com.yunke.base.utils;
final class JsonUtils$gson$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.JsonUtils$gson$2 INSTANCE;

    static JsonUtils$gson$2()
    {
        com.yunke.base.utils.JsonUtils$gson$2.INSTANCE = new com.yunke.base.utils.JsonUtils$gson$2();
        return;
    }

    public JsonUtils$gson$2()
    {
        super(0);
        return;
    }

    public final com.google.gson.Gson invoke()
    {
        return com.android.sdk.net.core.json.GsonUtils.gson().newBuilder().registerTypeAdapter(com.yunke.api.studio.model.BaseComponent, new com.yunke.base.utils.d()).registerTypeHierarchyAdapter(com.yunke.api.studio.model.BaseComponent, new com.yunke.base.utils.c()).serializeNulls().create();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
