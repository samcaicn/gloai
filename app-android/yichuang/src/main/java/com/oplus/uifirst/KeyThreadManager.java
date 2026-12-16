package com.oplus.uifirst;

import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IntArray;
import android.util.Log;
import android.util.Pair;
import com.oplus.filter.DynamicFilterManager;
import com.oplus.uifirst.ThreadSnooper;
import com.oplus.uifirst.Utils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class KeyThreadManager {
    private static final String ALL_PACKAGE_NAME = "*";
    private static final String DISABLED_OP = "disabled";
    private static final KeyThreadStat DISABLED_UX_STAT = new KeyThreadStat();
    private static final String GROUP_TAG = "group_";
    private static final String MEMBER_TAG = "member ";
    private static final String TAG = "OplusUIFirst_KT";
    private static KeyThreadManager mInstance;
    private final OplusUIFirstManager mUifManager;
    private final ArrayMap<App, KeyThreadStat> mKeyThreadStatMap = new ArrayMap<>();
    private final ArrayMap<Integer, Pair<String[], Integer>> mGroupPatterns = new ArrayMap<>();
    private ThreadSnooper.Listener mListener = new ThreadSnooper.Listener() { // from class: com.oplus.uifirst.KeyThreadManager.1
        @Override // com.oplus.uifirst.ThreadSnooper.Listener
        public void onThreadMatched(int uid, int pid, int tid, String oldName, String newName, Object data, int matchState) {
            if (Utils.DEBUG) {
                Log.d(KeyThreadManager.TAG, "onThreadMatched uid:" + uid + ", pid:" + pid + ", tid:" + tid + ", oldName:" + oldName + ", newName:" + newName + ", data:" + data + ", matchState:" + matchState);
            }
            Utils.ThreadOp op = (Utils.ThreadOp) data;
            synchronized (KeyThreadManager.this.mGlThreadManager) {
                KeyThreadManager.this.handleThreadMatched(op, uid, pid, tid, newName, matchState);
            }
        }
    };
    private final ThreadSnooper mThreadSnooper = ThreadSnooper.getInstance();
    private final GlThreadManager mGlThreadManager = GlThreadManager.getInstance();

    public static KeyThreadManager getInstance() {
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void initialize(OplusUIFirstManager uifManager) {
        mInstance = new KeyThreadManager(uifManager);
    }

    private KeyThreadManager(OplusUIFirstManager uifManager) {
        this.mUifManager = uifManager;
        String config = this.mUifManager.getFilterConfig(DynamicFilterManager.FILTER_KEY_THREAD, ALL_PACKAGE_NAME);
        List<Utils.ThreadOp> ops = null;
        if (config != null && (ops = Utils.parseThreadOp(config)) != null && ops.size() > 0) {
            ops = Utils.filterOutSoc(ops);
            ops = ops.isEmpty() ? ops : Utils.filterOutPrj(ops);
            Iterator<Utils.ThreadOp> it = ops.iterator();
            if (it.hasNext() && DISABLED_OP.equals(it.next().mOp)) {
                ops = null;
            }
        }
        if (ops == null || ops.size() <= 0) {
            return;
        }
        for (Utils.ThreadOp op : ops) {
            String mode = op.mMode;
            if (mode.startsWith(GROUP_TAG)) {
                String[] groupArgs = mode.substring(GROUP_TAG.length()).split("\\s+");
                if (groupArgs.length == 2) {
                    try {
                        int groupId = Integer.parseInt(groupArgs[0]);
                        try {
                            int level = Integer.parseInt(groupArgs[1]);
                            String[] patterns = op.mPattern.split("\\|");
                            this.mGroupPatterns.put(Integer.valueOf(groupId), new Pair<>(patterns, Integer.valueOf(level)));
                        } catch (NumberFormatException e) {
                        }
                    } catch (NumberFormatException e2) {
                    }
                }
            }
            this.mThreadSnooper.registerListener(this.mListener, 1000000, op.mPattern, op);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeApp(App app) {
        this.mKeyThreadStatMap.remove(app);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeUid(App app, int uid) {
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat == DISABLED_UX_STAT) {
            this.mThreadSnooper.unbanSnoopOnUid(uid);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removePid(App app, int uid, int pid) {
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat == null || stat == DISABLED_UX_STAT) {
            return;
        }
        Iterator<KeyThreadStat.GroupTask> it = stat.mGroupTasks.iterator();
        while (it.hasNext()) {
            KeyThreadStat.GroupTask groupTask = it.next();
            boolean previous = groupTask.isEnabled();
            stat.removeProcessForGroup(groupTask, pid);
            if (previous && !groupTask.isEnabled()) {
                resetUxForGroupTask(app, groupTask, groupTask.isEnabled(), uid);
            }
        }
    }

    void setUxForGroupTask(KeyThreadStat.GroupTask groupTask, int pid, int ux) {
        if (!groupTask.isEnabled()) {
            return;
        }
        for (int i = 0; i < groupTask.mKeyTasks.size(); i++) {
            ArraySet<Task> tasks = groupTask.mKeyTasks.valueAt(i);
            for (int j = 0; j < tasks.size(); j++) {
                Task task = tasks.valueAt(j);
                int pid_ = task.mPid;
                int tid_ = task.mTid;
                if (pid_ == pid) {
                    Utils.forceUxThreadValue(pid_, tid_, ux);
                }
            }
        }
        for (int i2 = 0; i2 < groupTask.mMemberTasks.size(); i2++) {
            Task task2 = groupTask.mMemberTasks.valueAt(i2);
            int pid_2 = task2.mPid;
            int tid_2 = task2.mTid;
            if (pid_2 == pid) {
                Utils.forceUxThreadValue(pid_2, tid_2, ux);
            }
        }
    }

    void resetUxForGroupTask(App app, KeyThreadStat.GroupTask groupTask, boolean enabled, int uid) {
        for (int i = 0; i < groupTask.mKeyTasks.size(); i++) {
            ArraySet<Task> tasks = groupTask.mKeyTasks.valueAt(i);
            for (int j = 0; j < tasks.size(); j++) {
                Task task = tasks.valueAt(j);
                int pid_ = task.mPid;
                int tid_ = task.mTid;
                if (enabled) {
                    this.mGlThreadManager.addKeyThread(app, pid_, tid_, uid);
                } else {
                    this.mGlThreadManager.removeKeyThread(app, pid_, tid_);
                }
            }
        }
        for (int i2 = 0; i2 < groupTask.mMemberTasks.size(); i2++) {
            Task task2 = groupTask.mMemberTasks.valueAt(i2);
            int pid_2 = task2.mPid;
            int tid_2 = task2.mTid;
            if (enabled) {
                this.mGlThreadManager.addKeyThread(app, pid_2, tid_2, uid);
            } else {
                this.mGlThreadManager.removeKeyThread(app, pid_2, tid_2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUxForKeyThreadOfApp(App app, int ux) {
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat == null || stat == DISABLED_UX_STAT) {
            return;
        }
        Iterator<KeyThreadStat.GroupTask> it = stat.mGroupTasks.iterator();
        while (it.hasNext()) {
            KeyThreadStat.GroupTask groupTask = it.next();
            if (groupTask.isEnabled()) {
                for (int i = 0; i < groupTask.mKeyTasks.size(); i++) {
                    ArraySet<Task> tasks = groupTask.mKeyTasks.valueAt(i);
                    Iterator<Task> it2 = tasks.iterator();
                    while (it2.hasNext()) {
                        Task task = it2.next();
                        Utils.forceUxThreadValue(task.mPid, task.mTid, ux);
                    }
                }
                Iterator<Task> it3 = groupTask.mMemberTasks.iterator();
                while (it3.hasNext()) {
                    Task task2 = it3.next();
                    Utils.forceUxThreadValue(task2.mPid, task2.mTid, ux);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUxForKeyThread(App app, int pid, int ux) {
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat == null || stat == DISABLED_UX_STAT) {
            return;
        }
        Iterator<KeyThreadStat.GroupTask> it = stat.mGroupTasks.iterator();
        while (it.hasNext()) {
            KeyThreadStat.GroupTask groupTask = it.next();
            setUxForGroupTask(groupTask, pid, ux);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean containsKeyThread(App app, int pid, int tid) {
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat == null || stat == DISABLED_UX_STAT) {
            return false;
        }
        Iterator<KeyThreadStat.GroupTask> it = stat.mGroupTasks.iterator();
        while (it.hasNext()) {
            KeyThreadStat.GroupTask groupTask = it.next();
            if (stat.isTaskInGroup(groupTask, pid, tid)) {
                return true;
            }
        }
        return false;
    }

    public static String verifyConfig(ArrayList<String> tags, ArrayList<String> values) {
        Pattern pkgPn;
        String prefix;
        if (tags.size() != values.size()) {
            return "config tags and values size don't match";
        }
        Pattern pkgPn2 = Pattern.compile("^[a-zA-Z]+[0-9a-zA-Z_]*(\\.[a-zA-Z]+[0-9a-zA-Z_]*)*$");
        Iterator<String> it = tags.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (!s.equals(ALL_PACKAGE_NAME) && !pkgPn2.matcher(s).find()) {
                return s + " is invalid package name";
            }
        }
        for (int i = 0; i < tags.size(); i++) {
            for (int j = 0; j < tags.size(); j++) {
                if (i != j && tags.get(i).equals(tags.get(j))) {
                    return "duplicate package name: " + tags.get(i);
                }
            }
        }
        Iterator<String> it2 = values.iterator();
        while (it2.hasNext()) {
            String s2 = it2.next();
            if (s2 != null) {
                if (!s2.startsWith("[{")) {
                    return s2 + "\ndoesn't start with \"[{\"";
                }
                if (!s2.endsWith("}]")) {
                    return s2 + "\ndoesn't end with \"}]\"";
                }
            }
        }
        Pattern prjNumPn = Pattern.compile("^[0-9A-Z]+$");
        Pattern socNamePn = Pattern.compile("^[\\S]+$");
        ArraySet<String> patternSet = new ArraySet<>();
        Iterator<String> it3 = values.iterator();
        while (it3.hasNext()) {
            String s3 = it3.next();
            if (s3 != null) {
                try {
                    Pair<List<Utils.ThreadOp>, String> p = Utils.parseThreadOpRaw(s3);
                    if (p.second != null) {
                        try {
                            return s3 + "\n" + ((String) p.second);
                        } catch (IOException e) {
                            ioe = e;
                            return s3 + "\n" + ioe.getMessage();
                        }
                    }
                    List<Utils.ThreadOp> ops = (List) p.first;
                    IntArray groupIdArray = new IntArray();
                    IntArray memberGroupIdArray = new IntArray();
                    for (Utils.ThreadOp op : ops) {
                        Iterator<String> it4 = it3;
                        if (!TextUtils.isEmpty(op.mSocName) && !TextUtils.isEmpty(op.mPrjNum)) {
                            String socName = op.mSocName.split("\\|")[0];
                            String projectNum = op.mPrjNum.split("\\|")[0];
                            return s3 + "\ncontains both soc and project is illegal: " + socName + " " + projectNum;
                        }
                        if (TextUtils.isEmpty(op.mSocName)) {
                            pkgPn = pkgPn2;
                        } else {
                            String[] socNames = op.mSocName.split("\\|");
                            int length = socNames.length;
                            pkgPn = pkgPn2;
                            int i2 = 0;
                            while (i2 < length) {
                                int i3 = length;
                                String socName2 = socNames[i2];
                                if (socNamePn.matcher(socName2).matches()) {
                                    i2++;
                                    length = i3;
                                } else {
                                    return s3 + "\ncontains illegal SOC name: " + socName2;
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(op.mPrjNum)) {
                            String[] projectNums = op.mPrjNum.split("\\|");
                            int length2 = projectNums.length;
                            int i4 = 0;
                            while (i4 < length2) {
                                int i5 = length2;
                                String prjNum = projectNums[i4];
                                if (prjNumPn.matcher(prjNum).find()) {
                                    i4++;
                                    length2 = i5;
                                } else {
                                    return s3 + "\ncontains illegal project number: " + prjNum;
                                }
                            }
                        }
                        if (!op.mOp.equals("ux")) {
                            Pattern prjNumPn2 = prjNumPn;
                            if (op.mOp.equals(DISABLED_OP)) {
                                if (!TextUtils.isEmpty(op.mPattern) || !TextUtils.isEmpty(op.mEvent)) {
                                    return s3 + "\ncontains impure disabled op";
                                }
                                it3 = it4;
                                pkgPn2 = pkgPn;
                                prjNumPn = prjNumPn2;
                            } else {
                                return s3 + "\ncontains unknown op: " + op.mOp;
                            }
                        } else {
                            try {
                                byte[] data = op.mPattern.getBytes(StandardCharsets.UTF_8);
                                try {
                                    if (data.length >= 256) {
                                        return s3 + "\npattern length longer than 256: " + op.mPattern;
                                    }
                                    Pattern.compile(op.mPattern);
                                    if (op.mPattern.contains("\\d")) {
                                        return s3 + "\ncontains digit regex: " + op.mPattern;
                                    }
                                    String[] subPatterns = op.mPattern.split(Pattern.quote(")|("));
                                    int length3 = subPatterns.length;
                                    int i6 = 0;
                                    while (i6 < length3) {
                                        String sp = subPatterns[i6];
                                        Pattern prjNumPn3 = prjNumPn;
                                        try {
                                            patternSet.add(sp);
                                            i6++;
                                            prjNumPn = prjNumPn3;
                                        } catch (Exception e2) {
                                            return s3 + "\ncontains illegal pattern: " + op.mPattern;
                                        }
                                    }
                                    Pattern prjNumPn4 = prjNumPn;
                                    if (patternSet.size() > 15) {
                                        return s3 + "\nexceeds 15 subpatterns";
                                    }
                                    for (int i7 = 0; i7 < subPatterns.length; i7++) {
                                        if (i7 == 0) {
                                            prefix = "(^";
                                        } else {
                                            prefix = "^";
                                        }
                                        if (!subPatterns[i7].startsWith(prefix)) {
                                            return s3 + "\n" + subPatterns[i7] + " doesn't start with '^'";
                                        }
                                    }
                                    if (op.mEvent.endsWith(" ")) {
                                        return s3 + "\nends with space";
                                    }
                                    if (!op.mEvent.equals("start_p")) {
                                        return s3 + "\nonly supports event of start_p";
                                    }
                                    String mode = op.mMode;
                                    if (mode.startsWith(GROUP_TAG)) {
                                        try {
                                            String[] groupArgs = mode.substring(GROUP_TAG.length()).split("\\s+");
                                            if (groupArgs.length != 2) {
                                                return s3 + "\nmode group contains invalid argument";
                                            }
                                            int groupId = Integer.parseInt(groupArgs[0]);
                                            int level = Integer.parseInt(groupArgs[1]);
                                            if (groupIdArray.contains(groupId)) {
                                                return s3 + "\nduplicate group id: " + groupId;
                                            }
                                            String[] patterns = op.mPattern.split("\\|");
                                            if (level != 0 && level <= patterns.length) {
                                                groupIdArray.add(groupId);
                                            }
                                            return s3 + "\ngroup contains invalid level: " + level;
                                        } catch (NumberFormatException e3) {
                                            return s3 + "\nmode group contains invalid id";
                                        }
                                    }
                                    if (mode.startsWith(MEMBER_TAG)) {
                                        String[] groupIds = mode.substring(MEMBER_TAG.length()).split("\\s+");
                                        if (groupIds.length <= 0) {
                                            return s3 + "\nmode member contains invalid id";
                                        }
                                        int length4 = groupIds.length;
                                        int i8 = 0;
                                        while (i8 < length4) {
                                            try {
                                                int id = Integer.parseInt(groupIds[i8]);
                                                int i9 = length4;
                                                if (memberGroupIdArray.contains(id)) {
                                                    return s3 + "\nduplicate group id: " + id;
                                                }
                                                memberGroupIdArray.add(id);
                                                i8++;
                                                length4 = i9;
                                            } catch (NumberFormatException e4) {
                                                return s3 + "\nmode member contains invalid id";
                                            }
                                        }
                                    } else {
                                        return s3 + "\ncontains unknown mode: " + op.mMode;
                                    }
                                    if (op.mDelay > 10000) {
                                        return s3 + "\ncontains too long delay: " + op.mDelay;
                                    }
                                    it3 = it4;
                                    pkgPn2 = pkgPn;
                                    prjNumPn = prjNumPn4;
                                } catch (Exception e5) {
                                }
                            } catch (Exception e6) {
                            }
                        }
                    }
                    Iterator<String> it5 = it3;
                    Pattern pkgPn3 = pkgPn2;
                    Pattern prjNumPn5 = prjNumPn;
                    for (int i10 = 0; i10 < memberGroupIdArray.size(); i10++) {
                        int id2 = memberGroupIdArray.get(i10);
                        if (!groupIdArray.contains(id2)) {
                            return s3 + "\nmember's group id: " + id2 + " doesn't exist";
                        }
                    }
                    it3 = it5;
                    pkgPn2 = pkgPn3;
                    prjNumPn = prjNumPn5;
                } catch (IOException e7) {
                    ioe = e7;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleProcessStart(String packageName, int uid, int pid, boolean isolated, String processName) {
        App app = App.obtain(packageName, uid);
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat == null) {
            stat = createOriginalStat(app, pid);
            this.mKeyThreadStatMap.put(app, stat);
        }
        if (stat == DISABLED_UX_STAT) {
            this.mThreadSnooper.banSnoopOnUid(uid);
        }
    }

    void handleThreadMatched(Utils.ThreadOp op, int uid, int pid, int tid, String name, int matchState) {
        App app = this.mGlThreadManager.getAppByUid(uid);
        if (app == null) {
            Log.e(TAG, "Unknown app for uid: " + uid);
            return;
        }
        KeyThreadStat stat = this.mKeyThreadStatMap.get(app);
        if (stat != null && stat != DISABLED_UX_STAT) {
            String mode = op.mMode;
            if (mode.startsWith(GROUP_TAG)) {
                String[] groupArgs = mode.substring(GROUP_TAG.length()).split("\\s+");
                if (groupArgs.length != 2) {
                    return;
                }
                try {
                    int groupId = Integer.parseInt(groupArgs[0]);
                    KeyThreadStat.GroupTask groupTask = stat.findGroupById(groupId);
                    if (groupTask == null) {
                        return;
                    }
                    boolean previous = groupTask.isEnabled();
                    switch (matchState) {
                        case 1:
                            stat.addKeyTaskToGroup(groupTask, pid, tid, name);
                            if (previous) {
                                this.mGlThreadManager.addKeyThread(app, pid, tid, uid);
                                return;
                            } else {
                                if (!previous && groupTask.isEnabled()) {
                                    resetUxForGroupTask(app, groupTask, groupTask.isEnabled(), uid);
                                    return;
                                }
                                return;
                            }
                        case 2:
                            stat.removeKeyTaskForGroup(groupTask, pid, tid);
                            if (previous && !isSysUxThread(name)) {
                                this.mGlThreadManager.removeKeyThread(app, pid, tid);
                            }
                            if (previous && !groupTask.isEnabled()) {
                                resetUxForGroupTask(app, groupTask, groupTask.isEnabled(), uid);
                                return;
                            }
                            return;
                        case 3:
                            stat.removeKeyTaskForGroup(groupTask, pid, tid);
                            stat.addKeyTaskToGroup(groupTask, pid, tid, name);
                            if (groupTask.isEnabled() != previous) {
                                resetUxForGroupTask(app, groupTask, groupTask.isEnabled(), uid);
                                return;
                            } else {
                                if (groupTask.isEnabled()) {
                                    this.mGlThreadManager.addKeyThread(app, pid, tid, uid);
                                    return;
                                }
                                return;
                            }
                        default:
                            return;
                    }
                } catch (NumberFormatException e) {
                    return;
                }
            }
            if (mode.startsWith(MEMBER_TAG)) {
                String[] groupIds = mode.substring(MEMBER_TAG.length()).split("\\s+");
                if (groupIds.length <= 0) {
                    return;
                }
                for (String groupId2 : groupIds) {
                    try {
                        int id = Integer.parseInt(groupId2);
                        KeyThreadStat.GroupTask groupTask2 = stat.findGroupById(id);
                        if (groupTask2 != null) {
                            switch (matchState) {
                                case 1:
                                    stat.addMemberTaskToGroup(groupTask2, pid, tid);
                                    if (groupTask2.isEnabled()) {
                                        this.mGlThreadManager.addKeyThread(app, pid, tid, uid);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 2:
                                    stat.removeMemberTaskForGroup(groupTask2, pid, tid);
                                    if (groupTask2.isEnabled() && !isSysUxThread(name)) {
                                        this.mGlThreadManager.removeKeyThread(app, pid, tid);
                                        break;
                                    }
                                    break;
                            }
                        }
                    } catch (NumberFormatException e2) {
                    }
                }
            }
        }
    }

    boolean isSysUxThread(String name) {
        if (Utils.getVendorPlatform() == Platform.MTK) {
            String[] maliName = {"mali-event-hand", "mali-mem-purge", "mali-cpu-comman", "mali-compiler", "mali-cmar-backe"};
            for (String n : maliName) {
                if (n.equals(name)) {
                    return true;
                }
            }
        }
        return false;
    }

    KeyThreadStat createOriginalStat(App app, int pid) {
        boolean disaleUx = this.mUifManager.inFilter(DynamicFilterManager.FILTER_UI_FIRST_BLACK, app.mPackageName);
        if (disaleUx) {
            KeyThreadStat stat = DISABLED_UX_STAT;
            return stat;
        }
        String config = this.mUifManager.getFilterConfig(DynamicFilterManager.FILTER_KEY_THREAD, app.mPackageName);
        if (config == null) {
            KeyThreadStat stat2 = newDefaultStat();
            return stat2;
        }
        List<Utils.ThreadOp> ops = Utils.parseThreadOp(config);
        if (ops != null && ops.size() > 0) {
            ops = Utils.filterOutSoc(ops);
            if (!ops.isEmpty()) {
                ops = Utils.filterOutPrj(ops);
            }
        }
        if (ops == null || ops.size() <= 0) {
            KeyThreadStat stat3 = newDefaultStat();
            return stat3;
        }
        KeyThreadStat stat4 = DISABLED_UX_STAT;
        return stat4;
    }

    KeyThreadStat newDefaultStat() {
        KeyThreadStat stat = new KeyThreadStat();
        stat.mGroupTasks = new ArraySet<>();
        for (int i = 0; i < this.mGroupPatterns.size(); i++) {
            int groupId = this.mGroupPatterns.keyAt(i).intValue();
            Pair<String[], Integer> pair = this.mGroupPatterns.valueAt(i);
            String[] patterns = (String[]) pair.first;
            KeyThreadStat.GroupTask groupTask = new KeyThreadStat.GroupTask();
            groupTask.mId = groupId;
            groupTask.mSwitchLevel = ((Integer) pair.second).intValue();
            groupTask.mCurrentLevel = 0;
            groupTask.mKeyTasks = new ArrayMap<>();
            for (String pattern : patterns) {
                groupTask.mKeyTasks.put(pattern, new ArraySet<>());
            }
            groupTask.mMemberTasks = new ArraySet<>();
            stat.mGroupTasks.add(groupTask);
        }
        return stat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class KeyThreadStat {
        ArraySet<GroupTask> mGroupTasks;

        KeyThreadStat() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class GroupTask {
            int mCurrentLevel;
            int mId;
            ArrayMap<String, ArraySet<Task>> mKeyTasks;
            ArraySet<Task> mMemberTasks;
            int mSwitchLevel;

            GroupTask() {
            }

            boolean isEnabled() {
                return this.mCurrentLevel >= this.mSwitchLevel;
            }

            public int hashCode() {
                return this.mId;
            }

            public boolean equals(Object o) {
                if (!(o instanceof GroupTask)) {
                    return false;
                }
                GroupTask gt = (GroupTask) o;
                return gt.mId == this.mId;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append("id: ").append(this.mId).append("\n");
                sb.append("switch level: ").append(this.mSwitchLevel).append("\n");
                sb.append("current level: ").append(this.mCurrentLevel).append("\n");
                sb.append("key tasks: ").append(this.mKeyTasks).append("\n");
                sb.append("member tasks: ").append(Arrays.toString(this.mMemberTasks.toArray())).append("\n");
                return sb.toString();
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("group tasks: \n").append(Arrays.toString(this.mGroupTasks.toArray())).append("\n");
            return sb.toString();
        }

        GroupTask findGroupById(int id) {
            Iterator<GroupTask> it = this.mGroupTasks.iterator();
            while (it.hasNext()) {
                GroupTask gt = it.next();
                if (gt.mId == id) {
                    return gt;
                }
            }
            return null;
        }

        void updateCurrLevel(GroupTask groupTask) {
            ArrayMap<String, ArraySet<Task>> keyTasks = groupTask.mKeyTasks;
            int level = 0;
            for (int i = 0; i < keyTasks.size(); i++) {
                ArraySet<Task> tasks = keyTasks.valueAt(i);
                if (!tasks.isEmpty()) {
                    level++;
                }
            }
            groupTask.mCurrentLevel = level;
        }

        void addKeyTaskToGroup(GroupTask groupTask, int pid, int tid, String name) {
            ArrayMap<String, ArraySet<Task>> keyTasks = groupTask.mKeyTasks;
            int i = 0;
            while (true) {
                if (i >= keyTasks.size()) {
                    break;
                }
                String regular = keyTasks.keyAt(i);
                ArraySet<Task> tasks = keyTasks.valueAt(i);
                boolean matched = Pattern.matches(regular, name);
                if (!matched) {
                    i++;
                } else {
                    tasks.add(new Task(pid, tid));
                    break;
                }
            }
            updateCurrLevel(groupTask);
        }

        void removeKeyTaskForGroup(GroupTask groupTask, int pid, int tid) {
            ArrayMap<String, ArraySet<Task>> keyTasks = groupTask.mKeyTasks;
            Task task = new Task(pid, tid);
            int i = 0;
            while (true) {
                if (i >= keyTasks.size()) {
                    break;
                }
                ArraySet<Task> tasks = keyTasks.valueAt(i);
                int index = tasks.indexOf(task);
                if (index < 0) {
                    i++;
                } else {
                    tasks.removeAt(index);
                    break;
                }
            }
            updateCurrLevel(groupTask);
        }

        boolean isTaskInGroup(GroupTask groupTask, int pid, int tid) {
            ArrayMap<String, ArraySet<Task>> keyTasks = groupTask.mKeyTasks;
            Task task = new Task(pid, tid);
            for (int i = 0; i < keyTasks.size(); i++) {
                ArraySet<Task> tasks = keyTasks.valueAt(i);
                if (tasks.contains(task)) {
                    return true;
                }
            }
            return groupTask.mMemberTasks.contains(task);
        }

        void addMemberTaskToGroup(GroupTask groupTask, int pid, int tid) {
            Task task = new Task(pid, tid);
            groupTask.mMemberTasks.add(task);
        }

        void removeMemberTaskForGroup(GroupTask groupTask, int pid, int tid) {
            Task task = new Task(pid, tid);
            groupTask.mMemberTasks.remove(task);
        }

        void removeProcessForGroup(GroupTask groupTask, int pid) {
            ArrayMap<String, ArraySet<Task>> keyTasks = groupTask.mKeyTasks;
            for (int i = 0; i < keyTasks.size(); i++) {
                ArraySet<Task> set = keyTasks.valueAt(i);
                Iterator<Task> iterator = set.iterator();
                while (iterator.hasNext()) {
                    Task task = iterator.next();
                    int pid_ = task.mPid;
                    if (pid_ == pid) {
                        iterator.remove();
                    }
                }
            }
            updateCurrLevel(groupTask);
            Iterator<Task> iterator2 = groupTask.mMemberTasks.iterator();
            while (iterator2.hasNext()) {
                Task task2 = iterator2.next();
                int pid_2 = task2.mPid;
                if (pid_2 == pid) {
                    iterator2.remove();
                }
            }
        }
    }
}
