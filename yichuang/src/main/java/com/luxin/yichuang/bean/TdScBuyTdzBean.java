package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScBuyTdzBean {
    private List<SellerNameDTO> sellerName;
    private UpNameDTO upName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class SellerNameDTO {
        private int downloadStatus;
        private boolean isUp;
        private String name;
        private int type;
        private int userId;

        public int getDownloadStatus() {
            return this.downloadStatus;
        }

        public String getName() {
            return this.name;
        }

        public int getType() {
            return this.type;
        }

        public int getUserId() {
            return this.userId;
        }

        public boolean isUp() {
            return this.isUp;
        }

        public void setDownloadStatus(int i2) {
            this.downloadStatus = i2;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUp(boolean z) {
            this.isUp = z;
        }

        public void setUserId(int i2) {
            this.userId = i2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class UpNameDTO {
        private String name;
        private int userId;

        public String getName() {
            return this.name;
        }

        public int getUserId() {
            return this.userId;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setUserId(int i2) {
            this.userId = i2;
        }
    }

    public List<SellerNameDTO> getSellerName() {
        return this.sellerName;
    }

    public UpNameDTO getUpName() {
        return this.upName;
    }

    public void setSellerName(List<SellerNameDTO> list) {
        this.sellerName = list;
    }

    public void setUpName(UpNameDTO upNameDTO) {
        this.upName = upNameDTO;
    }
}
