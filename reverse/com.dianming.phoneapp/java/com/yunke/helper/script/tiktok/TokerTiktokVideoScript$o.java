package com.yunke.helper.script.tiktok;
final class TokerTiktokVideoScript$o extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.script.tiktok.TokerTiktokVideoScript$o a;

    static TokerTiktokVideoScript$o()
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$o.a = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$o();
        return;
    }

    TokerTiktokVideoScript$o()
    {
        super(3);
        return;
    }

    public final String a(com.yunke.repository.model.TokerExecuteVideoModel p2, int p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "video");
        String v3_2 = p2.getAuthor();
        String v2_2 = p2.getTitle();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("正在处理视频: ");
        v4_1.append(v3_2);
        v4_1.append(" - ");
        v4_1.append(v2_2);
        return v4_1.toString();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.repository.model.TokerExecuteVideoModel) p1), ((Number) p2).intValue(), ((Integer) p3));
    }
}
