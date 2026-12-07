package com.yunke.whats4b.upload;
abstract class ReuploadAction {
    private android.content.Context mContext;
    private android.os.Bundle mPara;

    ReuploadAction(android.content.Context p2, android.os.Bundle p3)
    {
        this.mContext = 0;
        this.mPara = 0;
        this.mContext = p2;
        this.mPara = p3;
        return;
    }

    public abstract boolean doAction();

    protected android.content.Context getmContext()
    {
        return this.mContext;
    }

    protected int getmParaInt(String p2)
    {
        int v2_3;
        if (!android.text.TextUtils.isEmpty(p2)) {
            v2_3 = Integer.valueOf(this.mPara.getInt(p2));
        } else {
            v2_3 = 0;
        }
        return v2_3.intValue();
    }

    protected String getmParaString(String p2)
    {
        String v2_1;
        if (!android.text.TextUtils.isEmpty(p2)) {
            v2_1 = this.mPara.getString(p2);
        } else {
            v2_1 = 0;
        }
        return v2_1;
    }

    public abstract void saveReuploadInfo();
}
