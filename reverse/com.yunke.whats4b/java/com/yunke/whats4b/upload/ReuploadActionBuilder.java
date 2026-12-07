package com.yunke.whats4b.upload;
 class ReuploadActionBuilder {

    private ReuploadActionBuilder()
    {
        return;
    }

    synthetic ReuploadActionBuilder(com.yunke.whats4b.upload.ReuploadActionBuilder$1 p1)
    {
        return;
    }

    public static com.yunke.whats4b.upload.ReuploadActionBuilder getInstance()
    {
        return com.yunke.whats4b.upload.ReuploadActionBuilder$ReuploadActionBuilderInstance.access$000();
    }

    public void buildReuploadEngine(android.content.Context p5, android.os.Bundle p6, String p7)
    {
        if (p6 != null) {
            String v0_1 = p6.getString("reupload_action_type");
            com.yunke.whats4b.upload.MyDBCallOSSUploadRecallback v1_1 = 0;
            v0_1.hashCode();
            int v2 = -1;
            switch (v0_1.hashCode()) {
                case -2088711410:
                    if (v0_1.equals("oss_upload_picture_cb")) {
                        v2 = 0;
                    } else {
                    }
                    break;
                case -467220120:
                    if (v0_1.equals("oss_upload_mydbcall_cb")) {
                        v2 = 1;
                    } else {
                    }
                    break;
                case 1517731060:
                    if (v0_1.equals("oss_upload_file_cb")) {
                        v2 = 2;
                    } else {
                    }
                    break;
                case 1691623921:
                    if (v0_1.equals("oss_upload_video_cb")) {
                        v2 = 3;
                    } else {
                    }
                    break;
                default:
            }
            switch (v2) {
                case 0:
                case 2:
                case 3:
                    v1_1 = new com.yunke.whats4b.upload.MyDBFileOSSUploadRecallback(p5, p6, p7);
                    break;
                case 1:
                    com.yunke.util.YunkeLog.v(p7, "sip call intercept ReuploadActionBuilder.buildReuploadEngine: create reupload sip call intercept mydb call call back.");
                    v1_1 = new com.yunke.whats4b.upload.MyDBCallOSSUploadRecallback(p5, p6, p7);
                    break;
                default:
                    com.yunke.util.YunkeLog.e(p7, new StringBuilder().append("sip call intercept ReuploadActionBuilder.buildReuploadEngine: unknown reupload action ").append(v0_1).toString());
            }
            if (v1_1 != null) {
                v1_1.doAction();
            }
            return;
        } else {
            return;
        }
    }

    public void saveReuploadInfo(android.content.Context p4, android.os.Bundle p5, String p6)
    {
        com.yunke.whats4b.upload.MyDBCallOSSUploadRecallback v0_1 = p5.getString("reupload_action_type");
        com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("sip call intercept ReuploadActionBuilder.saveReuploadInfo: type=").append(v0_1).toString());
        v0_1.hashCode();
        int v2_0 = -1;
        switch (v0_1.hashCode()) {
            case -2088711410:
                if (v0_1.equals("oss_upload_picture_cb")) {
                    v2_0 = 0;
                } else {
                }
                break;
            case -467220120:
                if (v0_1.equals("oss_upload_mydbcall_cb")) {
                    v2_0 = 1;
                } else {
                }
                break;
            case 1517731060:
                if (v0_1.equals("oss_upload_file_cb")) {
                    v2_0 = 2;
                } else {
                }
                break;
            case 1691623921:
                if (v0_1.equals("oss_upload_video_cb")) {
                    v2_0 = 3;
                } else {
                }
                break;
            default:
        }
        com.yunke.whats4b.upload.MyDBCallOSSUploadRecallback v0_3;
        com.yunke.whats4b.upload.MyDBCallOSSUploadRecallback v4_1;
        switch (v2_0) {
            case 0:
            case 2:
            case 3:
                v0_3 = new com.yunke.whats4b.upload.MyDBFileOSSUploadRecallback(p4, p5, p6);
                v4_1 = v0_3;
                break;
            case 1:
                v0_3 = new com.yunke.whats4b.upload.MyDBCallOSSUploadRecallback(p4, p5, p6);
                break;
            default:
                com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept ReuploadActionBuilder.saveReuploadInfo: unknown reupload action ").append(v0_1).toString());
                v4_1 = 0;
        }
        if (v4_1 != null) {
            v4_1.saveReuploadInfo();
        }
        return;
    }
}
