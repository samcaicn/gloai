package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UpUserBean {
    private UpUserDTO upUser;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class UpUserDTO {
        private String headImage;
        private String name;

        public String getHeadImage() {
            return this.headImage;
        }

        public String getName() {
            return this.name;
        }

        public void setHeadImage(String str) {
            this.headImage = str;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public UpUserDTO getUpUser() {
        return this.upUser;
    }

    public void setUpUser(UpUserDTO upUserDTO) {
        this.upUser = upUserDTO;
    }
}
