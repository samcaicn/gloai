package com.luxin.yichuang.net.requestBean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class KsPushResultBean {
    private ContentBean content;
    private String hostName;
    private int result;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class ContentBean {
        private String envokeKsnebulaFaceVerifyUrl;
        private String envokeKwaiFaceVerifyUrl;
        private String liveStreamName;
        private String pushUrl;
        private String qrCodeFaceVerifyUrl;
        private String status;
        private String statusMsg;
        private String verifyErrorCode;
        private String verifyErrorMsg;

        public ContentBean() {
        }

        public String getEnvokeKsnebulaFaceVerifyUrl() {
            return this.envokeKsnebulaFaceVerifyUrl;
        }

        public String getEnvokeKwaiFaceVerifyUrl() {
            return this.envokeKwaiFaceVerifyUrl;
        }

        public String getLiveStreamName() {
            return this.liveStreamName;
        }

        public String getPushUrl() {
            return this.pushUrl;
        }

        public String getQrCodeFaceVerifyUrl() {
            return this.qrCodeFaceVerifyUrl;
        }

        public String getStatus() {
            return this.status;
        }

        public String getStatusMsg() {
            return this.statusMsg;
        }

        public String getVerifyErrorCode() {
            return this.verifyErrorCode;
        }

        public String getVerifyErrorMsg() {
            return this.verifyErrorMsg;
        }

        public void setEnvokeKsnebulaFaceVerifyUrl(String str) {
            this.envokeKsnebulaFaceVerifyUrl = str;
        }

        public void setEnvokeKwaiFaceVerifyUrl(String str) {
            this.envokeKwaiFaceVerifyUrl = str;
        }

        public void setLiveStreamName(String str) {
            this.liveStreamName = str;
        }

        public void setPushUrl(String str) {
            this.pushUrl = str;
        }

        public void setQrCodeFaceVerifyUrl(String str) {
            this.qrCodeFaceVerifyUrl = str;
        }

        public void setStatus(String str) {
            this.status = str;
        }

        public void setStatusMsg(String str) {
            this.statusMsg = str;
        }

        public void setVerifyErrorCode(String str) {
            this.verifyErrorCode = str;
        }

        public void setVerifyErrorMsg(String str) {
            this.verifyErrorMsg = str;
        }
    }

    public ContentBean getContent() {
        return this.content;
    }

    public String getHostName() {
        return this.hostName;
    }

    public int getResult() {
        return this.result;
    }

    public void setContent(ContentBean contentBean) {
        this.content = contentBean;
    }

    public void setHostName(String str) {
        this.hostName = str;
    }

    public void setResult(int i) {
        this.result = i;
    }
}
