package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TrainingCampLevelBean {
    private List<TrainingCampLevel> list;
    private long time;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class TrainingCampLevel {
        private int count;
        private int id;
        private int level;
        private String name;

        public int getCount() {
            return this.count;
        }

        public int getId() {
            return this.id;
        }

        public int getLevel() {
            return this.level;
        }

        public String getName() {
            return this.name;
        }

        public void setCount(int i) {
            this.count = i;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public List<TrainingCampLevel> getList() {
        return this.list;
    }

    public long getTime() {
        return this.time;
    }

    public void setList(List<TrainingCampLevel> list) {
        this.list = list;
    }

    public void setTime(long j) {
        this.time = j;
    }
}
