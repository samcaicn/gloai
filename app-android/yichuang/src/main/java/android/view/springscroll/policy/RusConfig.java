package android.view.springscroll.policy;

import android.text.TextUtils;
import android.view.springscroll.OplusScrollManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class RusConfig {
    public static Info getInfo(OplusScrollManager mgr) {
        Info info = new Info();
        if (mgr.getWebConfigType() != -1) {
            info.type = mgr.getWebConfigType();
        }
        if (mgr.getWebConfigLevel() != -1) {
            info.level = mgr.getWebConfigLevel();
        }
        if (!TextUtils.isEmpty(mgr.getWebConfigViewName())) {
            info.webNameList.addAll(Arrays.asList(mgr.getWebConfigViewName().split("\\|")));
        }
        if (!TextUtils.isEmpty(mgr.getWebConfigContainerName())) {
            info.webContainerList.addAll(Arrays.asList(mgr.getWebConfigContainerName().split("\\|")));
        }
        if (!TextUtils.isEmpty(mgr.getWebConfigBlackList())) {
            info.blackList.addAll(Arrays.asList(mgr.getWebConfigBlackList().split("\\|")));
        }
        if (!TextUtils.isEmpty(mgr.getWebConfigWhiteList())) {
            info.whiteList.addAll(Arrays.asList(mgr.getWebConfigWhiteList().split("\\|")));
        }
        if (!TextUtils.isEmpty(mgr.getWebConfigBlackHost())) {
            info.blackHost.addAll(Arrays.asList(mgr.getWebConfigBlackHost().split("\\|")));
        }
        info.overScrollerEnableSpringScroll = mgr.isOverScrollerEnableSpringScroll();
        info.highLevelScrollConfig = mgr.getHighLevelScrollConfig();
        return info;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Info {
        public String highLevelScrollConfig;
        public boolean overScrollerEnableSpringScroll;
        public int type;
        public List<String> webNameList = new ArrayList();
        public int level = 1;
        public List<String> webContainerList = new ArrayList();
        public List<String> blackList = new ArrayList();
        public List<String> whiteList = new ArrayList();
        public List<String> blackHost = new ArrayList();

        public String toString() {
            return "Info{type=" + this.type + ", webNameList=" + this.webNameList + ", level=" + this.level + ", webContainerList=" + this.webContainerList + ", blackList=" + this.blackList + ", whiteList=" + this.whiteList + ", blackHost=" + this.blackHost + ", overScrollerEnableSpringScroll=" + this.overScrollerEnableSpringScroll + ", highLevelScrollConfig='" + this.highLevelScrollConfig + '}';
        }
    }
}
