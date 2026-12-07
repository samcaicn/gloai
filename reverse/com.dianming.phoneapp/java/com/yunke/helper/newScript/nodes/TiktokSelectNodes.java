package com.yunke.helper.newScript.nodes;
public final class TiktokSelectNodes {
    public static final com.yunke.helper.newScript.nodes.TiktokSelectNodes a = None;
    public static final String b = "com.ss.android.yumme.video";
    public static final String c = "com.ss.android.yumme.video:id/";
    private static final com.yunke.helper.newScript.core.PageNode d;
    private static final com.yunke.helper.newScript.core.PageNode e;
    private static final com.yunke.helper.newScript.core.PageNode f;
    private static final com.yunke.helper.newScript.core.PageNode g;
    private static final java.util.List h;
    public static final int i;

    static TiktokSelectNodes()
    {
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.a = new com.yunke.helper.newScript.nodes.TiktokSelectNodes();
        int v0_8 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$HOME$1();
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.d = v0_8;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v1_1 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1();
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.e = v1_1;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$PUBLISH_EDIT_PAGE$1 v2_0 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$PUBLISH_EDIT_PAGE$1();
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.f = v2_0;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1 v3_1 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1();
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.g = v3_1;
        com.yunke.helper.newScript.core.PageNode[] v4_1 = new com.yunke.helper.newScript.core.PageNode[4];
        v4_1[0] = v0_8;
        v4_1[1] = v1_1;
        v4_1[2] = v2_0;
        v4_1[3] = v3_1;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.h = kotlin.collections.CollectionsKt.listOf(v4_1);
        com.yunke.helper.newScript.nodes.TiktokSelectNodes.i = 8;
        return;
    }

    private TiktokSelectNodes()
    {
        return;
    }

    public final java.util.List a()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.h;
    }

    public final com.yunke.helper.newScript.core.PageNode b()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.g;
    }

    public final com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.d;
    }

    public final com.yunke.helper.newScript.core.PageNode d()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.e;
    }

    public final com.yunke.helper.newScript.core.PageNode e()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.f;
    }
}
