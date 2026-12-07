package com.yunke.home.model.request;
public final class CreateScriptPromptRequest {
    private final String goods_extra;
    private final String sale_goods;

    public CreateScriptPromptRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sale_goods");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "goods_extra");
        this.sale_goods = p2;
        this.goods_extra = p3;
        return;
    }

    public final String getGoods_extra()
    {
        return this.goods_extra;
    }

    public final String getSale_goods()
    {
        return this.sale_goods;
    }
}
