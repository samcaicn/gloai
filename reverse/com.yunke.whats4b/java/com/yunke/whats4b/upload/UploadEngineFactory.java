package com.yunke.whats4b.upload;
public class UploadEngineFactory {
    private static com.yunke.whats4b.upload.UploadEngineFactory mInstance;

    static UploadEngineFactory()
    {
        return;
    }

    private UploadEngineFactory()
    {
        return;
    }

    synthetic UploadEngineFactory(com.yunke.whats4b.upload.UploadEngineFactory$1 p1)
    {
        return;
    }

    public static com.yunke.whats4b.upload.UploadEngineFactory getInstance()
    {
        return com.yunke.whats4b.upload.UploadEngineFactory$UploadEngineFactoryInstance.access$000();
    }

    public com.yunke.whats4b.upload.UploadEngine createUploadEngine(String p3, android.content.Context p4, android.os.Bundle p5, String p6)
    {
        com.yunke.whats4b.upload.MyDBUploadPicture v1_2 = 0;
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (p5 != null) {
                if (!p3.equals("mydb.compress.yunyin_record")) {
                    if (!p3.equals("mydb.upload.yunyin_record")) {
                        if (!p3.equals("mydb.ossupload.file")) {
                            if (!p3.equals("mydb.ossupload.voice")) {
                                if (!p3.equals("mydb.ossupload.video")) {
                                    if (!p3.equals("mydb.ossupload.picture")) {
                                        com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: unknown action ").append(p3).toString());
                                    } else {
                                        com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: create mydb picture engine for ").append(p3).toString());
                                        v1_2 = new com.yunke.whats4b.upload.MyDBUploadPicture(p4, p5);
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: create mydb video engine for ").append(p3).toString());
                                    v1_2 = new com.yunke.whats4b.upload.MyDBUploadVideo(p4, p5);
                                }
                            } else {
                                com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: create mydb voice engine for ").append(p3).toString());
                                v1_2 = new com.yunke.whats4b.upload.MyDBUploadVoice(p4, p5);
                            }
                        } else {
                            com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: create mydb file engine for ").append(p3).toString());
                            v1_2 = new com.yunke.whats4b.upload.MyDBUploadFile(p4, p5);
                        }
                    } else {
                        com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: create mydb call upload engine for ").append(p3).toString());
                        v1_2 = new com.yunke.whats4b.upload.MyDBCallUploadEngine(p4, p5);
                    }
                } else {
                    com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: create mydb call compress engine for ").append(p3).toString());
                    v1_2 = new com.yunke.whats4b.upload.MyDBCallCompressEngine(p4, p5);
                }
                return v1_2;
            } else {
                com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: invalid para for action ").append(p3).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept UploadEngineFactory.createUploadEngine: invalid action ").append(p3).toString());
            return 0;
        }
    }
}
