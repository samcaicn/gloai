package com.yunke.rpa.business.interaction.msgparser;
final class MtMessageParser$anchorNickname$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.business.interaction.msgparser.MtMessageParser$anchorNickname$2 INSTANCE;

    static MtMessageParser$anchorNickname$2()
    {
        com.yunke.rpa.business.interaction.msgparser.MtMessageParser$anchorNickname$2.INSTANCE = new com.yunke.rpa.business.interaction.msgparser.MtMessageParser$anchorNickname$2();
        return;
    }

    public MtMessageParser$anchorNickname$2()
    {
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final String invoke()
    {
        String v3_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        String v0_3 = com.yunke.api.live.model.LivePlatform.MT.getValue();
        com.yunke.base.utils.JsonUtils v1_1 = new StringBuilder();
        v1_1.append("home_platform_login_info");
        v1_1.append(v0_3);
        String v3_1 = v3_7.b(v1_1.toString());
        if ((v3_1 != null) && (v3_1.length() != 0)) {
            String v3_4 = ((com.yunke.api.live.model.LiveLoginInfo) com.yunke.base.utils.JsonUtils.a.b(v3_1, com.yunke.api.live.model.LiveLoginInfo));
            if (v3_4 != null) {
                String v3_5 = v3_4.getName();
                if (v3_5 != null) {
                    return v3_5;
                }
            }
        }
        return "";
    }
}
