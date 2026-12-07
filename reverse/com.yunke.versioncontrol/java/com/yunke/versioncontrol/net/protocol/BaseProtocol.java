package com.yunke.versioncontrol.net.protocol;
public abstract class BaseProtocol {

    public BaseProtocol()
    {
        return;
    }

    public static synthetic void access$000(com.yunke.versioncontrol.net.protocol.BaseProtocol p0, int p1, H1.e p2, android.view.View p3)
    {
        p0.getDataFromNet(p1, p2, p3);
        return;
    }

    private void getDataFromNet(int p2, H1.e p3, android.view.View p4)
    {
        com.elvishew.xlog.XLog$Log.d("Protocol", "getDataFromNet called getAllLastApp");
        String v2_2 = this.getUrl();
        if ((v2_2.startsWith("http:")) || (v2_2.startsWith("https:"))) {
            com.elvishew.xlog.XLog$Log.d("Protocol", "getDataFromNet called getAllLastApp 222 ".concat(v2_2));
            java.util.Map v4_1 = this.getPostID();
            com.yunke.versioncontrol.net.OkHttpHelper.cancelRequestByTag(Integer.valueOf(v4_1));
            if (v4_1 != 300) {
                com.yunke.versioncontrol.net.OkHttpHelper.postByOkhttpUtils(v2_2, this.getParams(), this.getPostID(), p3);
                return;
            } else {
                com.yunke.versioncontrol.net.OkHttpHelper.getByOkhttpUtils(v2_2, this.getParams(), this.getPostID(), p3);
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.d("Protocol", "getDataFromNet called getAllLastApp 111 ".concat(v2_2));
            return;
        }
    }

    public void getData(int p3, H1.e p4, android.view.View p5)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.net.protocol.BaseProtocol$1(this, p3, p4, p5));
        return;
    }

    public abstract java.util.Map getParams();

    public abstract int getPostID();

    public abstract String getUrl();

    public abstract Object parseJson(String p0);
}
