package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UpTdscBean {
    private TeamBianpaiAuthDTO TeamBianpaiAuth;
    private int count;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class TeamBianpaiAuthDTO {
        private Long createDate;
        private int daoruTimeOutPt;
        private int daoruTimeOutTy;
        private int gongnengOutDayPutong;
        private int gongnengOutDayTeyao;
        private int id;
        private int isShow;
        private String jianjie;
        private int number;
        private int outStatus;
        private int size;
        private int status;
        private int switch1;
        private int teamPriceId;
        private int timeOutDayPutong;
        private int timeOutDayTeyao;
        private String timeout;
        private int userId;
    }

    public int getCount() {
        return this.count;
    }

    public TeamBianpaiAuthDTO getTeamBianpaiAuth() {
        return this.TeamBianpaiAuth;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setTeamBianpaiAuth(TeamBianpaiAuthDTO teamBianpaiAuthDTO) {
        this.TeamBianpaiAuth = teamBianpaiAuthDTO;
    }
}
