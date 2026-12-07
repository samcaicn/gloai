package com.yunke.helper.script.friendinfo;
public final class GetFriendInfoScript {
    public static final com.yunke.helper.script.friendinfo.GetFriendInfoScript a;
    public static final int b;

    static GetFriendInfoScript()
    {
        com.yunke.helper.script.friendinfo.GetFriendInfoScript.a = new com.yunke.helper.script.friendinfo.GetFriendInfoScript();
        return;
    }

    private GetFriendInfoScript()
    {
        return;
    }

    public final Object a(int p2, int p3, String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher v2_1;
        com.yunke.helper.script.friendinfo.FetchContext v0_1 = new com.yunke.helper.script.friendinfo.FetchContext(p4, p5, p3);
        if (p2 == null) {
            v2_1 = com.yunke.helper.script.friendinfo.WechatFriendInfoFetcher.a;
        } else {
            if (p2 == 1) {
                v2_1 = com.yunke.helper.script.friendinfo.DouyinFriendInfoFetcher.a;
            } else {
                if (p2 == 2) {
                    v2_1 = com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher.a;
                } else {
                    if (p2 == 3) {
                        v2_1 = com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher.a;
                    } else {
                        StringBuilder v3_2 = new StringBuilder();
                        v3_2.append("未知的平台类型：");
                        v3_2.append(p2);
                        return v3_2.toString();
                    }
                }
            }
        }
        if (p3 != 1) {
            return v2_1.a(v0_1, p6);
        } else {
            return v2_1.b(v0_1, p6);
        }
    }
}
