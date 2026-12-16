package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class XnZbUserBean {
    private List<String> name;
    private List<UserDTO> user;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class UserDTO {
        private String name;
        private Integer vipType2;

        public String getName() {
            return this.name;
        }

        public Integer getVipType2() {
            return this.vipType2;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setVipType2(Integer num) {
            this.vipType2 = num;
        }
    }

    public List<String> getName() {
        return this.name;
    }

    public List<UserDTO> getUser() {
        return this.user;
    }

    public void setName(List<String> list) {
        this.name = list;
    }

    public void setUser(List<UserDTO> list) {
        this.user = list;
    }
}
