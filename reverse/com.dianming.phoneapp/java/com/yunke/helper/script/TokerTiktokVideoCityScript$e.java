package com.yunke.helper.script;
final class TokerTiktokVideoCityScript$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.script.TokerTiktokVideoCityScript$e a;

    static TokerTiktokVideoCityScript$e()
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript$e.a = new com.yunke.helper.script.TokerTiktokVideoCityScript$e();
        return;
    }

    TokerTiktokVideoCityScript$e()
    {
        super(0);
        return;
    }

    public final kotlin.text.Regex a()
    {
        return new kotlin.text.Regex("^(刚刚|\\d+周前|(?:周[一二三四五六日]|星期[一二三四五六日])(?:\\s+\\d{1,2}:\\d{2})?|\\d+小时前|\\d+时前|\\d+分钟前|\\d+分前|昨天.*|前天.*|一天前|\\d+天前|\\d{1,2}-\\d{1,2}|\\d{1,2}月\\d{1,2}日|\\d{4}-\\d{1,2}-\\d{1,2}|\\d{4}年\\d{1,2}月\\d{1,2}日)$");
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
