package com.yunke.rpa.business.interaction.msgparser;
final class KSWssMessageParser$parse$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $scWebFeedPush;

    public KSWssMessageParser$parse$2(kotlin.jvm.internal.Ref$ObjectRef p1)
    {
        this.$scWebFeedPush = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        kotlinx.coroutines.flow.q v0_8 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) this.$scWebFeedPush.element).getCommentFeeds().getUser().getUserName();
        String v3_5 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SCWebFeedPush) this.$scWebFeedPush.element).getCommentFeeds().getContent();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("弹幕： ");
        v1_1.append(v0_8);
        v1_1.append(" ： ");
        v1_1.append(v3_5);
        String v3_6 = v1_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_6, "message");
        h.a.a.setValue(v3_6);
        return;
    }
}
