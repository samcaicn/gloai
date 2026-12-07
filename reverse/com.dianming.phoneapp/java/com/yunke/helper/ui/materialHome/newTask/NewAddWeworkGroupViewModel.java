package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddWeworkGroupViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int $stable = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus addGrowType;
    private final androidx.compose.runtime.MutableState endTime$delegate;
    private final androidx.compose.runtime.MutableState groupAdmin$delegate;
    private final androidx.compose.runtime.MutableState groupMemberMode$delegate;
    private final androidx.compose.runtime.MutableState groupNameText$delegate;
    private final androidx.compose.runtime.MutableState groupRemarkText$delegate;
    private final androidx.compose.runtime.MutableState groupTagText$delegate;
    private final androidx.compose.runtime.MutableState groupWechatFriendText$delegate;
    private final androidx.compose.runtime.MutableState groupWeworkFriendText$delegate;
    private final androidx.compose.runtime.MutableState internalStaffFriendText$delegate;
    private final androidx.compose.runtime.MutableState joinNoticeEnabled$delegate;
    private final androidx.compose.runtime.MutableState joinNoticeText$delegate;
    private long lastSubmitTime;
    private final androidx.compose.runtime.MutableState notEditGroupName$delegate;
    private final androidx.compose.runtime.MutableState notGroupAdd$delegate;
    private final androidx.compose.runtime.MutableState startTime$delegate;

    static NewAddWeworkGroupViewModel()
    {
        return;
    }

    public NewAddWeworkGroupViewModel()
    {
        this.addGrowType = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.groupNameText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.groupRemarkText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.groupWechatFriendText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.groupWeworkFriendText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.internalStaffFriendText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.groupTagText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.groupMemberMode$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(1), 0, 2, 0);
        androidx.compose.runtime.MutableState v3_8 = Boolean.FALSE;
        this.joinNoticeEnabled$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_8, 0, 2, 0);
        this.joinNoticeText$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.notEditGroupName$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_8, 0, 2, 0);
        this.notGroupAdd$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_8, 0, 2, 0);
        this.groupAdmin$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.startTime$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.endTime$delegate = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        return;
    }

    private final java.util.List parseMemberList(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            java.util.ArrayList v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {"、"}), 0, 0, 6, 0);
            java.util.Iterator v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
            java.util.ArrayList v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
            }
            java.util.ArrayList v8_4 = new java.util.ArrayList();
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                Object v1_5 = v0_3.next();
                if (((String) v1_5).length() > 0) {
                    v8_4.add(v1_5);
                }
            }
            return v8_4;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final void setEndTime(String p2)
    {
        this.endTime$delegate.setValue(p2);
        return;
    }

    private final void setGroupAdmin(String p2)
    {
        this.groupAdmin$delegate.setValue(p2);
        return;
    }

    private final void setGroupMemberMode(int p2)
    {
        this.groupMemberMode$delegate.setValue(Integer.valueOf(p2));
        return;
    }

    private final void setGroupNameText(String p2)
    {
        this.groupNameText$delegate.setValue(p2);
        return;
    }

    private final void setGroupRemarkText(String p2)
    {
        this.groupRemarkText$delegate.setValue(p2);
        return;
    }

    private final void setGroupTagText(String p2)
    {
        this.groupTagText$delegate.setValue(p2);
        return;
    }

    private final void setGroupWechatFriendText(String p2)
    {
        this.groupWechatFriendText$delegate.setValue(p2);
        return;
    }

    private final void setGroupWeworkFriendText(String p2)
    {
        this.groupWeworkFriendText$delegate.setValue(p2);
        return;
    }

    private final void setInternalStaffFriendText(String p2)
    {
        this.internalStaffFriendText$delegate.setValue(p2);
        return;
    }

    private final void setJoinNoticeEnabled(boolean p2)
    {
        this.joinNoticeEnabled$delegate.setValue(Boolean.valueOf(p2));
        return;
    }

    private final void setJoinNoticeText(String p2)
    {
        this.joinNoticeText$delegate.setValue(p2);
        return;
    }

    private final void setNotEditGroupName(boolean p2)
    {
        this.notEditGroupName$delegate.setValue(Boolean.valueOf(p2));
        return;
    }

    private final void setNotGroupAdd(boolean p2)
    {
        this.notGroupAdd$delegate.setValue(Boolean.valueOf(p2));
        return;
    }

    private final void setStartTime(String p2)
    {
        this.startTime$delegate.setValue(p2);
        return;
    }

    public final com.yunke.common.net.entity.PostAddWeWorkGroupModel buildSubmitModel(String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskName");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        if (this.getGroupMemberMode() != 0) {
            if (!android.text.TextUtils.isEmpty(this.getGroupTagText())) {
                com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_14 = this.parseMemberList(this.getGroupTagText()).iterator();
                while (v2_14.hasNext()) {
                    v1_2.add(new com.yunke.common.net.entity.GroupMember(4, kotlin.text.StringsKt.trim(((String) v2_14.next())).toString(), 1));
                }
            }
        } else {
            if (!android.text.TextUtils.isEmpty(this.getGroupWechatFriendText())) {
                com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_19 = this.parseMemberList(this.getGroupWechatFriendText()).iterator();
                while (v2_19.hasNext()) {
                    v1_2.add(new com.yunke.common.net.entity.GroupMember(3, kotlin.text.StringsKt.trim(((String) v2_19.next())).toString(), 1));
                }
            }
            if (!android.text.TextUtils.isEmpty(this.getGroupWeworkFriendText())) {
                com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_24 = this.parseMemberList(this.getGroupWeworkFriendText()).iterator();
                while (v2_24.hasNext()) {
                    v1_2.add(new com.yunke.common.net.entity.GroupMember(2, kotlin.text.StringsKt.trim(((String) v2_24.next())).toString(), 1));
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(this.getInternalStaffFriendText())) {
            com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_30 = this.parseMemberList(this.getInternalStaffFriendText()).iterator();
            while (v2_30.hasNext()) {
                v1_2.add(new com.yunke.common.net.entity.GroupMember(1, kotlin.text.StringsKt.trim(((String) v2_30.next())).toString(), 1));
            }
        }
        if (!android.text.TextUtils.isEmpty(this.getGroupAdmin())) {
            com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_35 = this.parseMemberList(this.getGroupAdmin()).iterator();
            while (v2_35.hasNext()) {
                int v7_14 = kotlin.text.StringsKt.trim(((String) v2_35.next())).toString();
                String v8_2 = v1_2.iterator();
                while (v8_2.hasNext()) {
                    String v9_3 = v8_2.next();
                    String v10_3 = ((com.yunke.common.net.entity.GroupMember) v9_3);
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v10_3.getNickname(), v7_14)) && (v10_3.getType() == 1)) {
                    }
                    String v9_4 = ((com.yunke.common.net.entity.GroupMember) v9_3);
                    if (v9_4 == null) {
                        v1_2.add(new com.yunke.common.net.entity.GroupMember(1, v7_14, 3));
                    } else {
                        v9_4.setAction(3);
                    }
                }
                v9_3 = 0;
            }
        }
        com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_38;
        if (android.text.TextUtils.isEmpty(this.getGroupTagText())) {
            v2_38 = "1";
        } else {
            v2_38 = "3";
        }
        int v11_0;
        String v9_0 = v2_38;
        String v10_0 = kotlin.text.StringsKt.trim(this.getGroupNameText()).toString();
        if (!android.text.TextUtils.isEmpty(this.getGroupRemarkText())) {
            v11_0 = kotlin.text.StringsKt.trim(this.getGroupRemarkText()).toString();
        } else {
            v11_0 = 0;
        }
        String v15;
        com.yunke.common.net.entity.PostAddWeWorkGroupModel v2_8 = this.getNotEditGroupName();
        String v3_0 = this.getNotGroupAdd();
        if ((this.getGroupMemberMode() != 1) || ((!this.getJoinNoticeEnabled()) || (android.text.TextUtils.isEmpty(this.getJoinNoticeText())))) {
            v15 = 0;
        } else {
            v15 = kotlin.text.StringsKt.trim(this.getJoinNoticeText()).toString();
        }
        java.util.ArrayList v16;
        if (!v1_2.isEmpty()) {
            v16 = v1_2;
        } else {
            v16 = 0;
        }
        return new com.yunke.common.net.entity.PostAddWeWorkGroupModel("APP", "2", 25, p18, 0, "0", this.getStartTime(), this.getEndTime(), 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.entity.GroupConfig(1, v9_0, v10_0, v11_0, Integer.valueOf(1), Integer.valueOf(v2_8), Integer.valueOf(v3_0), v15, v16)), 272, 0);
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getAddGrowType()
    {
        return this.addGrowType;
    }

    public final String getEndTime()
    {
        return ((String) this.endTime$delegate.getValue());
    }

    public final String getGroupAdmin()
    {
        return ((String) this.groupAdmin$delegate.getValue());
    }

    public final int getGroupMemberMode()
    {
        return ((Number) this.groupMemberMode$delegate.getValue()).intValue();
    }

    public final String getGroupNameText()
    {
        return ((String) this.groupNameText$delegate.getValue());
    }

    public final String getGroupRemarkText()
    {
        return ((String) this.groupRemarkText$delegate.getValue());
    }

    public final String getGroupTagText()
    {
        return ((String) this.groupTagText$delegate.getValue());
    }

    public final String getGroupWechatFriendText()
    {
        return ((String) this.groupWechatFriendText$delegate.getValue());
    }

    public final String getGroupWeworkFriendText()
    {
        return ((String) this.groupWeworkFriendText$delegate.getValue());
    }

    public final String getInternalStaffFriendText()
    {
        return ((String) this.internalStaffFriendText$delegate.getValue());
    }

    public final boolean getJoinNoticeEnabled()
    {
        return ((Boolean) this.joinNoticeEnabled$delegate.getValue()).booleanValue();
    }

    public final String getJoinNoticeText()
    {
        return ((String) this.joinNoticeText$delegate.getValue());
    }

    public final boolean getNotEditGroupName()
    {
        return ((Boolean) this.notEditGroupName$delegate.getValue()).booleanValue();
    }

    public final boolean getNotGroupAdd()
    {
        return ((Boolean) this.notGroupAdd$delegate.getValue()).booleanValue();
    }

    public final String getStartTime()
    {
        return ((String) this.startTime$delegate.getValue());
    }

    public final void loadTaskData(com.yunke.common.net.entity.PostAddWeWorkGroupModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "model");
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel$loadTaskData$1 v0_7 = System.currentTimeMillis();
        if ((v0_7 - this.lastSubmitTime) >= 2000) {
            this.lastSubmitTime = v0_7;
            com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel$loadTaskData$1 v0_2 = com.yunke.util.GsonUtils.a.d(p7);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("PostAddWeWorkGroupModel===");
            v1_1.append(v0_2);
            com.yunke.util.j.c("loadTaskData", v1_1.toString());
            com.yunke.common.net.d.D().a(p7).enqueue(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel$loadTaskData$1(this));
            return;
        } else {
            com.yunke.util.j.a("loadTaskData", "提交过于频繁，2秒内只能提交一次");
            return;
        }
    }

    public final void updateEndTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "time");
        this.setEndTime(p2);
        return;
    }

    public final void updateGroupAdminText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setGroupAdmin(p2);
        return;
    }

    public final void updateGroupMemberMode(int p2)
    {
        this.setGroupMemberMode(p2);
        if (p2 != 1) {
            this.setJoinNoticeEnabled(0);
            this.setJoinNoticeText("");
        }
        return;
    }

    public final void updateGroupNameText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setGroupNameText(p2);
        return;
    }

    public final void updateGroupRemarkText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setGroupRemarkText(p2);
        return;
    }

    public final void updateGroupTagText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setGroupTagText(p2);
        return;
    }

    public final void updateGroupWechatFriendTextText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setGroupWechatFriendText(p2);
        return;
    }

    public final void updateGroupWeworkFriendTextText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setGroupWeworkFriendText(p2);
        return;
    }

    public final void updateInternalStaffFriendText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setInternalStaffFriendText(p2);
        return;
    }

    public final void updateJoinNoticeEnabled(boolean p1)
    {
        this.setJoinNoticeEnabled(p1);
        if (p1 == null) {
            this.setJoinNoticeText("");
        }
        return;
    }

    public final void updateJoinNoticeText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.setJoinNoticeText(p2);
        return;
    }

    public final void updateNotEditGroupNameStatus(boolean p1)
    {
        this.setNotEditGroupName(p1);
        return;
    }

    public final void updateNotGroupAddStatus(boolean p1)
    {
        this.setNotGroupAdd(p1);
        return;
    }

    public final void updateStartTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "time");
        this.setStartTime(p2);
        return;
    }
}
