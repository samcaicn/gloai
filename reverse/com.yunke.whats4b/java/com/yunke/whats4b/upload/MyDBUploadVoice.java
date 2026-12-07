package com.yunke.whats4b.upload;
public class MyDBUploadVoice extends com.yunke.whats4b.upload.MyDBUploadFileBase {

    public MyDBUploadVoice(android.content.Context p1, android.os.Bundle p2)
    {
        super(p1, p2);
        return;
    }

    protected boolean checkExist(String p1, boolean p2)
    {
        return 0;
    }

    protected String getClassifyType()
    {
        return "voice";
    }

    public bridge synthetic void start()
    {
        super.start();
        return;
    }
}
