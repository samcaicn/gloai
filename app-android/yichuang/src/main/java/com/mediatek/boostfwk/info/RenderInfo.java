package com.mediatek.boostfwk.info;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class RenderInfo {
    List<String> knownDepNameList = new ArrayList();
    List<Integer> knownDepTidList = new ArrayList();
    String renderName;
    int renderPid;
    int renderTid;

    public String getRenderName() {
        return this.renderName;
    }

    public int getRenderTid() {
        return this.renderTid;
    }

    public int getRenderPid() {
        return this.renderPid;
    }

    public List<Integer> getKnownDepTidList() {
        return this.knownDepTidList;
    }

    public String getKnownDepNameStr() {
        String result = "";
        for (String name : this.knownDepNameList) {
            if (name != null && name != "") {
                result = result + name + ",";
            }
        }
        return result;
    }

    public int getKnownDepSize() {
        return this.knownDepNameList.size();
    }

    public String toString() {
        String tids = "";
        Iterator<Integer> it = this.knownDepTidList.iterator();
        while (it.hasNext()) {
            int tid = it.next().intValue();
            tids = tids + tid + ",";
        }
        return "render[" + this.renderName + "," + this.renderTid + "," + this.renderPid + "] knownDepName[" + getKnownDepNameStr() + "] knownDepTid[" + tids + "]";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RenderInfo compare = (RenderInfo) obj;
        if (compare.renderTid == this.renderTid) {
            if (this.renderName != null) {
                if (this.renderName.equals(compare.renderName)) {
                    return true;
                }
            } else if (compare.renderName == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int result = this.renderName != null ? this.renderName.hashCode() : 0;
        return (result * 31) + this.renderTid;
    }
}
