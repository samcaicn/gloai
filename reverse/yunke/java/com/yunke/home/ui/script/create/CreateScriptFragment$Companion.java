package com.yunke.home.ui.script.create;
public final class CreateScriptFragment$Companion {

    private CreateScriptFragment$Companion()
    {
        return;
    }

    public synthetic CreateScriptFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.script.create.CreateScriptFragment newInstance(com.yunke.home.model.response.GoodsBean p3, boolean p4, boolean p5)
    {
        this = new com.yunke.home.ui.script.create.CreateScriptFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p3 != null) {
            v0_1.putParcelable("goods", p3);
        }
        v0_1.putBoolean("return_script_mode", p4);
        v0_1.putBoolean("return_content_only", p5);
        this.setArguments(v0_1);
        return this;
    }
}
